package com.example.authapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.authapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefManager = PrefManager.getInstance(this) // Memanggil getInstance() dari PrefManager


        with(binding) {
            btnRegister.setOnClickListener {
                val username = edtUsername.text.toString() // tempat menyimpan username yang diinputkan menjadi string
                val password = edtPassword.text.toString() // tempat menyimpan password yang diinputkan menjadi string
                val confirmPassword = edtPasswordConfirm.text.toString() // tempat menyimpan konfirmasi password yang diinputkan menjadi string
                // Validasi input username dan password
                if (username.isEmpty() || password.isEmpty() ||
                    confirmPassword.isEmpty()
                ) {
                    // Jika salah satu input kosong, akan menampilkan pesan toast
                    Toast.makeText(
                        this@RegisterActivity,
                        "Mohon isi semua data",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (password != confirmPassword) {
                    // Jika password dan konfirmasi password tidak sama, akan menampilkan pesan toast
                    Toast.makeText(
                        this@RegisterActivity, "Password tidak sama",
                        Toast.LENGTH_SHORT
                    )
                        .show()
                } else {
                    // Jika input valid, akan menyimpan data username dan password ke shared preferences
                    prefManager.saveUsername(username)
                    prefManager.savePassword(password)
                    prefManager.setLoggedIn(true)
                    checkLoginStatus()
                }
            }
            txtLogin.setOnClickListener {
                // Jika tombol "Login" ditekan, akan berpindah ke LoginActivity
                startActivity(
                    Intent(
                        this@RegisterActivity,
                        LoginActivity::class.java
                    )
                )
            }
        }
    }
    // Letakkan fungsi checkLoginStatus diluar "with(binding)"
    private fun checkLoginStatus() {
        // Ini adalah fungsi untuk memeriksa status login
        val isLoggedIn = prefManager.isLoggedIn() // Memanggil fungsi isLoggedIn() dari PrefManager untuk memeriksa status login
        if (isLoggedIn) {
            // Jika status login true, akan menampilkan pesan toast dan berpindah ke MainActivity
            Toast.makeText(this@RegisterActivity, "Registrasi berhasil",
                Toast.LENGTH_SHORT).show()
            startActivity(Intent(this@RegisterActivity, MainActivity::class.java))
            finish()
        } else {
            // Jika status login false, akan menampilkan pesan toast
            Toast.makeText(this@RegisterActivity, "Registrasi gagal",
                Toast.LENGTH_SHORT).show()
        }
    }
}


