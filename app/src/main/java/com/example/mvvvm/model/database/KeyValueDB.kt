package com.example.mvvvm.model.database

import android.content.Context
import android.content.SharedPreferences

object KeyValueDB {
    private const val PREF_NAME = "prefs-mvvvm"
    const val USER_EMAIL = "user_email"
    const val USER_PWD = "user_pwd"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun putUserEmail(context: Context, email: String) {
        val editor = getPrefs(context).edit()
        editor.putString(USER_EMAIL, email)
        editor.apply()
    }

    fun getUserEmail(context: Context): String? {
        return getPrefs(context).getString(USER_EMAIL, "")
    }

    fun putUserPwd(context: Context, password: String) {
        val editor = getPrefs(context).edit()
        editor.putString(USER_PWD, password)
        editor.apply()
    }

    fun getUserPwd(context: Context): String? {
        return getPrefs(context).getString(USER_PWD, "")
    }
}