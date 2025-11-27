package com.example.a26112025_mob_2_1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.a26112025_mob_2_1.databinding.FragmentLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    lateinit var binding : FragmentLoginBinding

    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding){
        super.onViewCreated(view, savedInstanceState)

        loginBtn.setOnClickListener {

            val email = loginEmailET.text.toString()
            val password = loginPasswordET.text.toString()

            if (email.isEmpty() || password.isEmpty()){
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email,password).addOnCompleteListener {
                if(it.isSuccessful){
                    replaceFragment(ProfileFragment())
                } else {
                    Toast.makeText(context, it.exception!!.message, Toast.LENGTH_SHORT).show()
                }
            }

        }

        notRegisteredYetGoToSignUpTV.setOnClickListener {
            replaceFragment(SignUpFragment())
        }

        forgotPasswordTV.setOnClickListener {
            replaceFragment(ForgotPasswordFragment())
        }
    }

    private fun replaceFragment(f: Fragment){
        parentFragmentManager.beginTransaction().replace(R.id.main,f).commit()
    }

}