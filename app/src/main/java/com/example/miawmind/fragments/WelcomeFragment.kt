package com.example.miawmind.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.miawmind.R
import com.example.miawmind.databinding.FragmentWelcomeBinding


class WelcomeFragment : Fragment() {
    private lateinit var binding: FragmentWelcomeBinding
    private var nickname: String? = ""
    private var genre: String? = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            nickname = it.getString("ARG_NICKNAME")
            genre = it.getString("ARG_GENRE")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentWelcomeBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.tvSectionTitle.text =
            getString(R.string.personalized_welcome, nickname, getGenreWelcomeSpanish(genre ?: ""))
    }

    companion object {
        @JvmStatic
        fun newInstance(nickname: String, genre: String) =
            WelcomeFragment().apply {
                arguments = Bundle().apply {
                    putString("ARG_NICKNAME", nickname)
                    putString("ARG_GENRE", genre)
                }
            }
    }

    private fun getGenreWelcomeSpanish(genre : String) : String {
        return when(genre){
            getString(R.string.female) ->{
                getString(R.string.female_spanish_welcome)
            }
            getString(R.string.male) -> {
                getString(R.string.male_spanish_welcome)
            }
            getString(R.string.non_binarie) -> {
                getString(R.string.non_binarie_spanish_welcome)
            }
            else -> getString(R.string.unknown)
        }
    }
}