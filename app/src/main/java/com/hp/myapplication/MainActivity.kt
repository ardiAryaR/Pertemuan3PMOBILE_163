package com.hp.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.hp.myapplication.ResultActivity.Companion.DATA_FULLNAME
import com.hp.myapplication.ResultActivity.Companion.DATA_USERNAME
import com.hp.myapplication.ResultActivity.Companion.DATA_AGE
import com.hp.myapplication.ResultActivity.Companion.DATA_EMAIL
import com.hp.myapplication.ResultActivity.Companion.DATA_GENDER
import com.hp.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var gender = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            Submit.setOnClickListener {

                val fullName = FullName.text.toString().trim()
                val username = Username.text.toString().trim()
                val age = Age.text.toString().trim()
                val email = Email.text.toString().trim()
                val password = Password.text.toString()
                val confirmPassword = ConfirmPassword.text.toString()

                gender = when {
                    Male.isChecked -> "Laki-laki"
                    Female.isChecked -> "Perempuan"
                    else -> ""
                }

                if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() ||
                    email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()
                ) {
                    Toast.makeText(this@MainActivity, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(this@MainActivity, "Format email tidak valid!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }


                if (password != confirmPassword) {
                    Toast.makeText(this@MainActivity, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                if (gender.isEmpty()) {
                    Toast.makeText(this@MainActivity, "Pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val intent = Intent(this@MainActivity, ResultActivity::class.java).apply {
                    putExtra(DATA_FULLNAME, fullName)
                    putExtra(DATA_USERNAME, username)
                    putExtra(DATA_AGE, age)
                    putExtra(DATA_EMAIL, email)
                    putExtra(DATA_GENDER, gender)
                }

                startActivity(intent)
            }
        }
    }
}
