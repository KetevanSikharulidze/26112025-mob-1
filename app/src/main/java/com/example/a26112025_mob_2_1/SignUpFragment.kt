package com.example.a26112025_mob_2_1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.a26112025_mob_2_1.databinding.FragmentSignUpBinding
import com.google.firebase.auth.FirebaseAuth

class SignUpFragment : Fragment() {

    lateinit var binding : FragmentSignUpBinding

    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSignUpBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.apply {

            signUpBtn.setOnClickListener {

                val email = signUpEmailET.text.toString()
                val password = signUpPasswordET.text.toString()

                if (email.isEmpty() || password.isEmpty() || !email.contains('@') || password.contains(' ')) {
                    return@setOnClickListener
                }

                auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener { result ->
                    if (result.isSuccessful){
                        replaceFragment(ProfileFragment())
                    } else {
                        Toast.makeText(context, result.exception!!.message, Toast.LENGTH_SHORT).show()
                    }
                }

            }

            alreadyRegisteredLogInTV.setOnClickListener {
                replaceFragment(LoginFragment())
            }

        }
    }

    private fun replaceFragment(f : Fragment){
        parentFragmentManager
            .beginTransaction()
            .replace(R.id.main,f)
            .commit()
    }
}