package com.shilpakala

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.shilpakala.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentLoginBinding.inflate(inflater, container, false)

        // LOGIN BUTTON
        binding.btnLogin.setOnClickListener {

            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            // Email Empty
            if (email.isEmpty()) {
                binding.etEmail.error = "Enter email"
                return@setOnClickListener
            }

            // Invalid Email
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.etEmail.error = "Enter valid email"
                return@setOnClickListener
            }

            // Password Empty
            if (password.isEmpty()) {
                binding.passwordLayout.error = "Enter password"
                return@setOnClickListener
            }

            // Password Length Validation
            if (password.length < 6) {
                binding.passwordLayout.error =
                    "Password must contain minimum 6 characters"
                return@setOnClickListener
            } else {
                binding.passwordLayout.error = null
            }

            Toast.makeText(
                requireContext(),
                "Login Successful",
                Toast.LENGTH_SHORT
            ).show()

            // Navigate to Home
            findNavController().navigate(R.id.homeFragment)
        }

        // CREATE ACCOUNT CLICK
        binding.tvCreateAccount.setOnClickListener {

            findNavController().navigate(
                R.id.action_loginFragment_to_registerFragment
            )
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}