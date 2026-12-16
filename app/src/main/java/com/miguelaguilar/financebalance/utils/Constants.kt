package com.miguelaguilar.financebalance.utils

import android.os.Build

const val BASE_URL : String = "https://api.risteyra.com/"

//Device Info
val DEVICE_NAME: String = "${Build.MANUFACTURER} ${Build.MODEL} ${Build.DEVICE}"
val DEVICE_ID: String = "Android ${Build.VERSION.RELEASE}  ${Build.DEVICE}"