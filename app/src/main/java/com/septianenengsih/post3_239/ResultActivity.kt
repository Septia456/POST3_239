package com.septianenengsih.post3_239

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.septianenengsih.post3_239.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val email = intent.getStringExtra(DATA_EMAIL)
        val age = intent.getStringExtra(DATA_AGE)
        val jk = intent.getStringExtra(DATA_JK)

        binding.tvResultFullName.text = "Full Name: $nama"
        binding.tvResultUsername.text = "Username: $username"
        binding.tvResultEmail.text = "Email: $email"
        binding.tvResultAge.text = "Age: $age"
        binding.tvResultGender.text = "Gender: $jk"

    }

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_EMAIL = "data_email"
        const val DATA_AGE = "data_age"
        const val DATA_JK = "data_jk"
        const val DATA_PASSWORD = "data_password"
    }
}

