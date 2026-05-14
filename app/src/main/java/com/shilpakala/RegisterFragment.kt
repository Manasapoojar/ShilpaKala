package com.shilpakala

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.shilpakala.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentRegisterBinding.inflate(inflater, container, false)

        binding.btnRegister.setOnClickListener {

            val username = binding.etUsername.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            // EMPTY FIELD CHECK

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    requireContext(),
                    "Fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // PASSWORD VALIDATION

            if (password.length < 6) {

                binding.etPassword.error =
                    "Password must contain minimum 6 characters"

                return@setOnClickListener
            }

            // SUCCESS

            Toast.makeText(
                requireContext(),
                "Account Created",
                Toast.LENGTH_SHORT
            ).show()

            findNavController().navigate(
                R.id.action_registerFragment_to_loginFragment
            )
        }

        binding.tvLogin.setOnClickListener {

            findNavController().navigate(
                R.id.action_registerFragment_to_loginFragment
            )
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}