package com.example.miawmind.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.miawmind.R
import com.example.miawmind.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private lateinit var binding: FragmentProfileBinding

    private var usrName : String? = ""
    private var usrLastname : String? = ""
    private var usrNickname : String? = ""
    private var usrEmail : String? = ""
    private var usrGenre : String? = ""
    private var usrCountry : String? = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            usrName = it.getString("ARG_NAME")
            usrLastname = it.getString("ARG_LASTNAME")
            usrNickname = it.getString("ARG_NICKNAME")
            usrEmail = it.getString("ARG_EMAIL")
            usrGenre = it.getString("ARG_GENRE")
            usrCountry = it.getString("ARG_COUNTRY")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentProfileBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvName.text = getString(R.string.show_usr_name, usrName)
        binding.tvLastName.text = getString(R.string.show_usr_lastname, usrLastname)
        binding.tvNickname.text = getString(R.string.show_usr_nickname, usrNickname)
        binding.tvEmail.text = getString(R.string.show_usr_email, usrEmail)
        binding.tvGenre.text = getString(R.string.show_usr_genre, usrGenre)
        binding.tvCountry.text = getString(R.string.show_usr_country, usrCountry)
    }

    companion object {
        @JvmStatic
        fun newInstance(name: String,
                        lastName: String,
                        nickname: String,
                        email: String,
                        genre: String,
                        country: String) =
            ProfileFragment().apply {
                arguments = Bundle().apply {
                    putString("ARG_NAME", name)
                    putString("ARG_LASTNAME", lastName)
                    putString("ARG_NICKNAME", nickname)
                    putString("ARG_EMAIL", email)
                    putString("ARG_GENRE", genre)
                    putString("ARG_COUNTRY", country)
                }
            }
    }
}
