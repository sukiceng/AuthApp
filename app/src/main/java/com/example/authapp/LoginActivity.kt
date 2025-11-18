package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PrefManager.getInstance(this) // Memanggil getInstance() dari PrefManager


        with(binding) {
            // btnLogin memiliki fungsi untuk melakukan login jika username dan password yang diinputkan sesuai dengan yang tersimpan di shared preferences
            btnLogin.setOnClickListener {
                val username = edtUsername.text.toString() // tempat menyimpan username yang diinputkan menjadi string
                val password = edtPassword.text.toString() // tempat menyimpan password yang diinputkan menjadi string
                // Validasi input username dan password
                if (username.isEmpty() || password.isEmpty()) {
                    // Warning jika kolom input kosong
                    Toast.makeText(
                        this@LoginActivity,
                        "Mohon isi semua data",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    // Jika input valid, akan memeriksa apakah username dan password sesuai dengan yang tersimpan di shared preferences
                    if (isValidUsernamePassword()) {
                        prefManager.setLoggedIn(true)
                        checkLoginStatus()
                    } else {
                        // Warning jika username atau password salah
                        Toast.makeText(
                            this@LoginActivity, "Username atau password salah", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            txtRegister.setOnClickListener {
                // Jika tombol "Register" ditekan, akan berpindah ke RegisterActivity
                startActivity(
                    Intent(
                        this@LoginActivity,
                        RegisterActivity::class.java
                    )
                )
            }
        }
    }
    private fun isValidUsernamePassword(): Boolean{
        val username = prefManager.getUsername() // mengambil username dari shared preferences
        val password = prefManager.getPassword() // mengambil password dari shared preferences
        val inputUsername = binding.edtUsername.text.toString() // mengambil username yang diinputkan dari EditText menjadi string
        val inputPassword = binding.edtPassword.text.toString() // mengambil password yang diinputkan dari EditText menjadi string
        return username == inputUsername && password == inputPassword // mengembalikan nilai true jika username dan password sesuai dengan yang tersimpan di shared preferences

    }
    // Fungsi untuk memeriksa status login
    private fun checkLoginStatus() {
        val isLoggedIn = prefManager.isLoggedIn() // Memanggil fungsi isLoggedIn() dari PrefManager untuk memeriksa status login
        if (isLoggedIn) {
            // Jika login berhasil, akan menampilkan pesan toast dan diarahkan menuju MainActivity
            Toast.makeText(this@LoginActivity, "Login berhasil",
                Toast.LENGTH_SHORT).show()
            startActivity(Intent(this@LoginActivity,
                MainActivity::class.java))
            finish()
        } else {
            // Jika login gagal, akan menampilkan pesan toast
            Toast.makeText(this@LoginActivity, "Login gagal",
                Toast.LENGTH_SHORT).show()
        }
    }
}