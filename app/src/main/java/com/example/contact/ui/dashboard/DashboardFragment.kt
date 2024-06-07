package com.example.contact.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.contact.databinding.FragmentDashboardBinding
import com.example.contact.models.Contacts
import com.google.firebase.database.FirebaseDatabase

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val editName = binding.name
        val editEmail = binding.email

        val button = binding.button

        val firebaseRef = FirebaseDatabase.getInstance().getReference("test")

        button.setOnClickListener {
            val name = editName.text.toString()
            val email = editEmail.text.toString()

            if (name.isEmpty()) editName.error = "write a name"
            if (email.isEmpty()) editName.error = "write a email"

            val userId = firebaseRef.push().key!!
            val users = Contacts(userId, name, email)

            firebaseRef.child(userId).setValue(users)
                .addOnCompleteListener {
                    editEmail.text.clear()
                    editName.text.clear()
                }
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}