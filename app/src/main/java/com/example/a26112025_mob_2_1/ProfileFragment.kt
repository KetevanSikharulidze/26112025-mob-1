package com.example.a26112025_mob_2_1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.a26112025_mob_2_1.databinding.FragmentProfileBinding
import com.google.firebase.auth.FirebaseAuth

class ProfileFragment : Fragment() {

    lateinit var binding : FragmentProfileBinding
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

        userEmailTV.text = auth.currentUser!!.email
        userUidTV.text = auth.currentUser!!.uid

        logoutBtn.setOnClickListener {
            auth.signOut()
            parentFragmentManager.beginTransaction().replace(R.id.main, LoginFragment()).commit()
        }


    }
}