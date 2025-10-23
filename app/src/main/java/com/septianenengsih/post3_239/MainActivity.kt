package com.septianenengsih.post3_239

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.septianenengsih.post3_239.ResultActivity.Companion.DATA_AGE
import com.septianenengsih.post3_239.ResultActivity.Companion.DATA_EMAIL
import com.septianenengsih.post3_239.ResultActivity.Companion.DATA_JK
import com.septianenengsih.post3_239.ResultActivity.Companion.DATA_NAMA
import com.septianenengsih.post3_239.ResultActivity.Companion.DATA_PASSWORD
import com.septianenengsih.post3_239.ResultActivity.Companion.DATA_USERNAME
import com.septianenengsih.post3_239.databinding.ActivityMainBinding
import kotlin.time.Duration.Companion.milliseconds


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var nama = ""
    private var username = ""
    private var age = 0
    private var mail = ""
    private var jk = ""
    private var password = ""
    private var confirmPassword = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply{
            btnSubmit.setOnClickListener {
                nama = etFullName.text.toString()
                username = etUsername.text.toString()
                age = etAge.text.toString().toInt()
                mail = etEmail.text.toString()

                jk = if (rbMale.isChecked) {
                    "Laki-laki"
                } else if (rbFemale.isChecked) {
                    "Perempuan"
                } else {
                    "Liar"
                }

                password = etPassword.text.toString()
                confirmPassword = etConfirmPassword.text.toString()


                if (password != confirmPassword) {
                    etConfirmPassword.error = "Password anda tidak sama"
                } else {
                    val intent = Intent(this@MainActivity, ResultActivity::class.java)
                        .putExtra(DATA_NAMA, nama)
                        .putExtra(DATA_USERNAME, username)
                        .putExtra(DATA_EMAIL, mail)
                        .putExtra(DATA_AGE, age)
                        .putExtra(DATA_JK, jk)
                        .putExtra(DATA_PASSWORD, password)
                    startActivity(intent)
                }
            }
        }

    }
}