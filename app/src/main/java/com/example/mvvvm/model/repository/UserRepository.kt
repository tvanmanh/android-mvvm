package com.example.mvvvm.model.repository

import android.content.Context
import com.example.mvvvm.model.database.KeyValueDB
import com.example.mvvvm.model.model.UserCredentials
import javax.inject.Singleton

@Singleton
class UserRepository {
    fun getUserCredentials(context: Context): UserCredentials {
        val email = KeyValueDB.getUserEmail(context)
        val password = KeyValueDB.getUserPwd(context)

        return UserCredentials(email ?: "", password ?: "")
    }

    fun saveUserCredentials(context: Context, credentials: UserCredentials) {
        KeyValueDB.putUserEmail(context, credentials.email)
        KeyValueDB.putUserPwd(context, credentials.password)
    }

    fun resetCredentials(context: Context) {
        KeyValueDB.putUserEmail(context, "")
        KeyValueDB.putUserPwd(context, "")
    }
}