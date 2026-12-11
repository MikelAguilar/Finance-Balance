package com.miguelaguilar.financebalance.utils

import android.text.TextUtils
import android.util.Log
import java.util.Locale

class LogUtils {
    companion object {
        val VERBOSE: Int = 1
        val DEBUG: Int = 2
        val INFO: Int = 3
        val WARN: Int = 4
        val ERROR: Int = 5
        val NOTHING: Int = 6
        var LEVEL: Int = VERBOSE

        fun setLevel(Level: Int) {
            LEVEL = Level
        }

        fun v(TAG: String, msg: String?) {
            if (LEVEL <= VERBOSE && !TextUtils.isEmpty(msg)) {
                MyLog(VERBOSE, TAG, msg)
            }
        }

        fun d(TAG: String, msg: String?) {
            if (LEVEL <= DEBUG && !TextUtils.isEmpty(msg)) {
                MyLog(DEBUG, TAG, msg)
            }
        }

        fun i(TAG: String, msg: String?) {
            if (LEVEL <= INFO && !TextUtils.isEmpty(msg)) {
                MyLog(INFO, TAG, msg)
            }
        }

        fun w(TAG: String, msg: String?) {
            if (LEVEL <= WARN && !TextUtils.isEmpty(msg)) {
                MyLog(WARN, TAG, msg)
            }
        }

        fun e(TAG: String, msg: String?) {
            if (LEVEL <= ERROR && !TextUtils.isEmpty(msg)) {
                MyLog(ERROR, TAG, msg)
            }
        }

        private fun MyLog(type: Int, TAG: String, msg: String?) {
            val stackTrace = Thread.currentThread().stackTrace

            val index = 4
            val className = stackTrace[index].fileName
            var methodName = stackTrace[index].methodName
            val lineNumber = stackTrace[index].lineNumber

            methodName =
                methodName.substring(0, 1).uppercase(Locale.getDefault()) + methodName.substring(1)

            val stringBuilder = StringBuilder()
            stringBuilder.append("[ (").append(className).append(":").append(lineNumber).append(")#")
                .append(methodName).append(" ] ")
            stringBuilder.append(msg)
            val logStr = stringBuilder.toString()
            when (type) {
                VERBOSE -> Log.v(TAG, logStr)
                DEBUG -> Log.d(TAG, logStr)
                INFO -> Log.i(TAG, logStr)
                WARN -> Log.w(TAG, logStr)
                ERROR -> Log.e(TAG, logStr)
                else -> {}
            }
        }
    }
}