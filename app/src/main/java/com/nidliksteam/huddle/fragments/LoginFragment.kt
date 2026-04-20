package com.nidliksteam.huddle.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.nidliksteam.huddle.R
import com.nidliksteam.huddle.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    lateinit var binding: FragmentLoginBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLoginBinding.inflate(layoutInflater)

        binding.btnContinue.setOnClickListener {
            val number = binding.etNumber.text.toString()
            if(number.isEmpty() || number.length != 10){
                Toast.makeText(
                    requireContext(),
                    "Введите корректный номер!",
                    Toast.LENGTH_SHORT).show()
            } else {
                val bundle = Bundle()
                bundle.putString("number", number)
                findNavController().navigate(R.id.action_loginFragment_to_OTPFragment, bundle)
            }
        }

        return binding.root
    }
}