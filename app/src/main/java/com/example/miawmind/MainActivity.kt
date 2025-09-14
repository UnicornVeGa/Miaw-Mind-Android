package com.example.miawmind

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.miawmind.databinding.ActivityMainBinding
import com.example.miawmind.fragments.GamesFragment
import com.example.miawmind.fragments.ProfileFragment
import com.example.miawmind.fragments.ShopFragment
import com.example.miawmind.fragments.WelcomeFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        intent.extras?.let{
            val usrName = intent.getStringExtra("EXTRA_NAME_KEY")
            val usrLastname = intent.getStringExtra("EXTRA_LAST_NAME_KEY")
            val usrNickname = intent.getStringExtra("EXTRA_NICKNAME_KEY")
            val usrEmail = intent.getStringExtra("EXTRA_EMAIL_KEY")
            //val usrPassword = intent.getStringExtra("EXTRA_PASSWORD_KEY")
            val usrGenre = intent.getStringExtra("EXTRA_GENRE_KEY")
            val usrCountry = intent.getStringExtra("EXTRA_COUNTRY_KEY")

            loadFragment(WelcomeFragment.newInstance(usrNickname?:"", usrGenre?: ""))

            binding.navigationNav.setOnItemSelectedListener {
                when(it.itemId){
                    R.id.my_kittens -> {
                        loadFragment(WelcomeFragment.newInstance(usrNickname?:"",usrGenre?: ""))
                        return@setOnItemSelectedListener true
                    }
                    R.id.games -> {
                        loadFragment(GamesFragment.newInstance())
                        return@setOnItemSelectedListener true
                    }
                    R.id.shop -> {
                        loadFragment(ShopFragment.newInstance())
                        return@setOnItemSelectedListener true
                    }
                    R.id.my_profile -> {
                        loadFragment(ProfileFragment.newInstance(usrName?:"", usrLastname?: "",
                            usrNickname?: "",usrEmail?: "",usrGenre?: "",usrCountry?: ""))
                        return@setOnItemSelectedListener true
                    }
                    else -> return@setOnItemSelectedListener false
                }
            }
        }
    }

    private fun loadFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction().replace(R.id.container,fragment).commit()
    }
}