package com.example.authapp

import android.content.Context
import android.content.SharedPreferences

class PrefManager private constructor(context: Context) {
    private val sharedPreferences: SharedPreferences

    companion object {
        private const val PREFS_FILENAME = "AuthAppPrefs" // nama file shared preferences
        private const val KEY_IS_LOGGED_IN = "isLoggedIn" // tempat menyimpan key untuk status login
        private const val KEY_USERNAME = "username" // tempat menyimpan key untuk username
        private const val KEY_PASSWORD = "password" // tempat menyimpan key untuk password

        @Volatile
        private var instance: PrefManager? = null
        fun getInstance(context: Context): PrefManager {
            // memeriksa apakah instance sudah ada atau belum
            // jika belum, maka akan membuat instance baru dengan menggunakan synchronized
            return instance ?: synchronized(this) {
                instance ?: PrefManager(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }

    init {
        // inisialisasi shared preferences dengan nama file dan mode akses
        sharedPreferences = context.getSharedPreferences(PREFS_FILENAME,
            Context.MODE_PRIVATE)
    }
    fun setLoggedIn(isLoggedIn: Boolean) {
        // menyimpan status login ke shared preferences
        val editor = sharedPreferences.edit()
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)
        editor.apply()
    }
    fun isLoggedIn(): Boolean {
        // memeriksa apakah status login ada di shared preferences
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }
    fun saveUsername(username: String) {
        // menyimpan username ke shared preferences
        val editor = sharedPreferences.edit()
        editor.putString(KEY_USERNAME, username)
        editor.apply()
    }
    fun savePassword(password: String) {
        // menyimpan password ke shared preferences
        val editor = sharedPreferences.edit()
        editor.putString(KEY_PASSWORD, password)
        editor.apply()
    }
    fun getUsername(): String {
        // mengambil username dari shared preferences
        return sharedPreferences.getString(KEY_USERNAME, "") ?: ""
    }
    fun getPassword(): String {
        // mengambil password dari shared preferences
        return sharedPreferences.getString(KEY_PASSWORD, "") ?: ""
    }
    fun clear() {
        // menghapus semua data yang ada pada shared preferences
        val editor = sharedPreferences.edit()
        editor.clear()
        editor.apply()
    }
}