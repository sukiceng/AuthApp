package com.example.authapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefManager: PrefManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefManager = PrefManager.getInstance(this) // Memanggil getInstance() dari PrefManager
        checkLoginStatus() // Memanggil fungsi checkLoginStatus() untuk memeriksa status login
        with(binding) {
            txtUsername.text =
                prefManager.getUsername() // Mengambil username dari shared preferences dan menampilkannya pada TextView
            btnLogout.setOnClickListener {
                // Menghapus status login dan berpindah ke LoginActivity
                prefManager.setLoggedIn(false)
                startActivity(Intent(this@MainActivity, LoginActivity::class.java))
                finish()
            }
            // Menghapus data username dan password dari shared preferences dan berpindah ke LoginActivity
            btnClear.setOnClickListener {
                prefManager.clear()
                finish()
            }
        }
    }

    // Fungsi untuk memeriksa status login
    fun checkLoginStatus() {
        val isLoggedIn =
            prefManager.isLoggedIn() // Memanggil fungsi isLoggedIn() dari PrefManager untuk memeriksa status login
        if (!isLoggedIn) {
            // Jika belum login, akan diarahkan ke LoginActivity
            startActivity(Intent(this@MainActivity, LoginActivity::class.java))
            finish()
        }
    }
}
