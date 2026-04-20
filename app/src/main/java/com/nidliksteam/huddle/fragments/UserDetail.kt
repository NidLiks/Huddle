package com.nidliksteam.huddle.fragments

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.firebase.database.FirebaseDatabase
import com.nidliksteam.huddle.Utils
import com.nidliksteam.huddle.activities.MainActivity
import com.nidliksteam.huddle.databinding.FragmentUserDetailBinding
import com.nidliksteam.huddle.models.Users

class UserDetail : Fragment() {

    private lateinit var binding: FragmentUserDetailBinding
    var user_name = ""
    var userNumber = ""
    var userId = ""

    override fun onLowMemory() {
        super.onLowMemory()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentUserDetailBinding.inflate(layoutInflater)

        getDetails()

        return binding.root
    }

    private fun getDetails() {
        binding.btnContinue.setOnClickListener {
            user_name = binding.etUsername.text.toString()
            if (user_name.length == 0){
                binding.etUsername.error = "Ваш юзернейм не может быть пустым!"
            } else {
                val user = Users(userNumber, userId, user_name)
                FirebaseDatabase.getInstance()
                    .getReference("AllUsers")
                    .child("Users")
                    .setValue(user)
                    .addOnSuccessListener {  }
                    .addOnFailureListener {  }
                startActivity(Intent(requireContext(), MainActivity::class.java))
                requireActivity().finishAffinity()
            }
        }
        val bundle = arguments
        Log.d("err", bundle.toString())
        if (bundle != null) {
            userNumber = bundle.getString("phoneNumber").toString()
            userId = Utils.getUserId()
        }
    }
}