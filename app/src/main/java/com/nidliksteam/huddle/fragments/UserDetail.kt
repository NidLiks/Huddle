package com.nidliksteam.huddle.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.database.FirebaseDatabase
import com.nidliksteam.huddle.Utils
import com.nidliksteam.huddle.activities.MainActivity
import com.nidliksteam.huddle.databinding.FragmentUserDetailBinding
import com.nidliksteam.huddle.models.Users

class UserDetail : Fragment() {

    private var _binding: FragmentUserDetailBinding? = null
    private val binding get() = _binding!!
    
    private var user_name = ""
    private var userNumber = ""
    private var userId = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserDetailBinding.inflate(inflater, container, false)

        // Получаем данные из Bundle ПЕРЕД установкой слушателя
        arguments?.let { bundle ->
            userNumber = bundle.getString("number").toString() // Исправлен ключ
            userId = Utils.getUserId()
        }

        binding.btnContinue.setOnClickListener {
            user_name = binding.etUsername.text.toString().trim()
            if (user_name.isEmpty()){
                binding.etUsername.error = "Ваш юзернейм не может быть пустым!"
            } else {
                val user = Users(userNumber, userId, user_name)
                FirebaseDatabase.getInstance()
                    .getReference("AllUsers")
                    .child("Users")
                    .child(userId) // Сохраняем по UID, чтобы не затирать других
                    .setValue(user)
                    .addOnSuccessListener {
                        startActivity(Intent(requireContext(), MainActivity::class.java))
                        requireActivity().finishAffinity()
                    }
                    .addOnFailureListener {
                        Toast.makeText(requireContext(), "Ошибка сохранения", Toast.LENGTH_SHORT).show()
                    }
            }
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}