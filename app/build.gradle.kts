plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.jetbrainsKotlinSerialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.plugin)
}

android {
    namespace = "com.miguelaguilar.financebalance"
    compileSdk {
        version = release(37) { minorApiLevel = 2 }
    }

    defaultConfig {
        applicationId = "com.miguelaguilar.financebalance"
        minSdk = 31
        targetSdk = 37
        versionCode = 10001
        versionName = "1.00.01"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    // Imágenes y arte propio: viven en el repositorio privado Finance-Balance-Assets,
    // clonado en app/brand. Guía: codigo/GUIA-recursos-graficos.md
    sourceSets {
        getByName("main") {
            res.directories.add("brand/res")
        }
    }
}

check(layout.projectDirectory.dir("brand/res").asFile.isDirectory) {
    "Falta app/brand/res. Clona el repositorio privado de imágenes en app/brand: " +
        "git clone https://github.com/MikelAguilar/Finance-Balance-Assets.git app/brand"
}

dependencies {
    //ConstraintLayout
    implementation(libs.constraint.layout)
    
    //UI
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)

    //Core
    implementation(libs.androidx.core.ktx)

    //Testing
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    //UI Testing
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)


    //Viewmodel
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    //Navigation
    implementation(libs.navigation.compose)

    //Serialization
    implementation(libs.kotlinx.serialization.json)

    //Hilt
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation)
    implementation(libs.hilt.navigation.compose)
    ksp(libs.hilt.compiler)

    //Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.adapter)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)

    //Lottie
    implementation(libs.lottie.compose)
    
    //Moshi
    implementation(libs.converter.moshi)
    implementation(libs.moshi.kotlin)
    ksp(libs.moshi.kotlin.codegen)

    //DataStore
    implementation(libs.datastore.preferences)

    //Biometric
    implementation(libs.biometric)
    
    // Hilt (Dagger 2.61) aún no lee metadatos de Kotlin 2.5: https://github.com/google/dagger/issues/5415
    constraints {
        ksp(libs.kotlin.metadata.jvm)
    }

}