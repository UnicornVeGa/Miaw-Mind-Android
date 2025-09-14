package com.example.miawmind.authentication

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.miawmind.MainActivity
import com.example.miawmind.R
import com.example.miawmind.databinding.ActivityRegistrationBinding
import java.util.regex.Matcher
import java.util.regex.Pattern

class RegistrationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistrationBinding
    private var registered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRegistrationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val data = arrayListOf(getString(R.string.non_selected),
            getString(R.string.mexico),
            getString(R.string.columbia),
            getString(R.string.canada),
            getString(R.string.argentina),
            getString(R.string.france),
            getString(R.string.denmark),
            getString(R.string.usa),
            getString(R.string.venezuela),
            getString(R.string.spain))

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, data).also {
            it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinner.adapter = adapter

        val regexPattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
        val pattern: Pattern = Pattern.compile(regexPattern)
        var matcher: Matcher

        binding.btNext.setOnClickListener {
            // Validations:
            if (binding.etName.text.toString().isEmpty() ||
                binding.etLastName.text.toString().isEmpty() ||
                binding.etNickname.text.toString().isEmpty() ||
                binding.etEmail.text.toString().isEmpty() ||
                binding.etPassword.toString().isEmpty() ||
                binding.etPasswordConfirm.toString().isEmpty() ||
                binding.rgGenre.checkedRadioButtonId == -1 ||
                binding.spinner.selectedItem == getString(R.string.non_selected)
            ) {
                Toast.makeText(this, getString(R.string.fill_spaces_msg), Toast.LENGTH_SHORT).show()
            } else {
                matcher = pattern.matcher(binding.etEmail.text.toString())
                if(!(matcher.matches())){
                    Toast.makeText(
                        this,
                        getString(R.string.invalid_email_msg),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.etPassword.text.toString().length < 6) {
                    Toast.makeText(
                        this,
                        getString(R.string.invalid_pass_msg),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.etPassword.text.toString() != binding.etPasswordConfirm.text.toString()) {
                    Toast.makeText(this, getString(R.string.passwords_error_msg), Toast.LENGTH_SHORT).show()
                } else if (binding.cbTerms.isChecked.not()) {
                    Toast.makeText(
                        this,
                        getString(R.string.acept_terms_conditions_msg),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(this,
                        getString(R.string.successful_registered_msg), Toast.LENGTH_SHORT).show()
                    val mainIntent = Intent(this, MainActivity::class.java).apply {
                        putExtra("EXTRA_NAME_KEY",binding.etName.text.toString())
                        putExtra("EXTRA_LAST_NAME_KEY",binding.etLastName.text.toString())
                        putExtra("EXTRA_NICKNAME_KEY",binding.etNickname.text.toString())
                        putExtra("EXTRA_EMAIL_KEY",binding.etEmail.text.toString())
                        putExtra("EXTRA_PASSWORD_KEY",binding.etPassword.text.toString())
                        putExtra("EXTRA_GENRE_KEY",getRGGGenreLabel(binding.rgGenre.checkedRadioButtonId))
                        putExtra("EXTRA_COUNTRY_KEY",binding.spinner.selectedItem.toString())
                    }
                    registered = true
                    startActivity(mainIntent)
                    finish()
                }
            }
        }
    }

    override fun onRestart() {
        super.onRestart()
        if (registered){
            val mainIntent = Intent(this, MainActivity::class.java).apply {
                putExtra("EXTRA_NAME_KEY",binding.etName.text.toString())
                putExtra("EXTRA_LAST_NAME_KEY",binding.etLastName.text.toString())
                putExtra("EXTRA_NICKNAME_KEY",binding.etNickname.text.toString())
                putExtra("EXTRA_EMAIL_KEY",binding.etEmail.text.toString())
                putExtra("EXTRA_PASSWORD_KEY",binding.etPassword.text.toString())
                putExtra("EXTRA_GENRE_KEY",getRGGGenreLabel(binding.rgGenre.checkedRadioButtonId))
                putExtra("EXTRA_COUNTRY_KEY",binding.spinner.selectedItem.toString())
            }
            startActivity(mainIntent)
            finish()
        }
    }

    private fun getRGGGenreLabel(id : Int) : String {
        return when(id){
            R.id.rbWoman ->{
                getString(R.string.female)
            }
            R.id.rbMan -> {
                getString(R.string.male)
            }
            R.id.rbNonBinarie -> {
                getString(R.string.non_binarie)
            }
            else -> getString(R.string.unknown)
        }
    }
}