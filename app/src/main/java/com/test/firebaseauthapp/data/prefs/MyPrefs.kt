package com.test.firebaseauthapp.data.prefs

import android.content.Context

class MyPrefs(context: Context) {

    private val prefs = context.getSharedPreferences("prefs", Context.MODE_PRIVATE)
    private val prefsEdit = prefs.edit()

    var token: String
        get() = prefs.getString("token","")?:""
        set(value) = prefsEdit.putString("token",value).apply()

    fun clearToken(){
        prefsEdit.remove("token").apply()
    }
}