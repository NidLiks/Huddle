package com.nidliksteam.huddle.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.nidliksteam.huddle.viewmodels.AuthViewModel
import com.nidliksteam.huddle.R
import com.nidliksteam.huddle.databinding.FragmentOTPBinding
import kotlinx.coroutines.launch

class OTPFragment : Fragment() {

    private var _binding: FragmentOTPBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AuthViewModel by viewModels()
    private lateinit var number: String



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOTPBinding.inflate(inflater, container, false)



        if (getUserNumber()) {
            Toast.makeText(
                requireContext(),
                "Отправляем код...",
                Toast.LENGTH_SHORT
            )
                .show()
            sendOTP()
        }

        onLoginButtonClicked()
        onBackPressed()
        return binding.root
    }

    private fun onBackPressed() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigate(R.id.action_OTPFragment_to_loginFragment)
        }
    }

    private fun onLoginButtonClicked() {
        binding.btnContinue.setOnClickListener {
            val otp = binding.etOtp.text.toString()
            if (otp.length != 6) {
                Toast.makeText(
                    requireContext(),
                    "Неверный формат кода!",
                    Toast.LENGTH_SHORT
                )
                    .show()
            } else {
                Toast.makeText(
                    requireContext(),
                    "Проверка кода...",
                    Toast.LENGTH_SHORT
                )
                    .show()
                verifyOTP(otp)
            }
        }
    }

    private fun verifyOTP(otp: String) {
        if (::number.isInitialized) {
            viewModel.apply {
                signInWithPhoneAuthCredential(otp, requireActivity())
                lifecycleScope.launch {
                    isSignedIn.collect {
                        if (it && ::number.isInitialized) {
                            Toast.makeText(
                                requireContext(),
                                "Успешный вход! :)",
                                Toast.LENGTH_SHORT
                            )
                                .show()
                            val bundle = Bundle()
                            bundle.putString("number", number)
                            findNavController().navigate(R.id.action_OTPFragment_to_userDetail)

                        } else {
                            Toast.makeText(
                                requireContext(),
                                "Ошибка входа! :(",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }
    }

    private fun sendOTP() {
        if (::number.isInitialized) {
            viewModel.apply {
                sendOTP(number, requireActivity())
                lifecycleScope.launch {
                    otpSent.collect {
                        if (it) {
                            Toast.makeText(
                                requireContext(),
                                "Код отправлен! :)",
                                Toast.LENGTH_SHORT
                            )
                                .show()
                        }
                    }
                }
            }
        }
    }

    private fun getUserNumber(): Boolean {
        val num = arguments?.getString("number")
        return if (num != null) {
            number = num
            binding.number.text = "+7 $number"
            true
        } else {
            Toast.makeText(requireContext(), "Ошибка: номер не получен", Toast.LENGTH_SHORT)
                .show()
            findNavController().popBackStack()
            false
        }
    }
}