package com.example.contact.ui.home

import android.os.Bundle
import android.provider.ContactsContract.Data
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.contact.adapter.RvHomeAdapter
import com.example.contact.databinding.FragmentHomeBinding
import com.example.contact.models.Contacts
import com.example.contact.models.ContactsData
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!
    private lateinit var contactsList: ArrayList<Contacts>
    private var firebaseRef: DatabaseReference = FirebaseDatabase.getInstance().getReference("test")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        contactsList = arrayListOf()

        fetchData()

        binding.rvContacts.apply {
            setHasFixedSize(false)

            layoutManager = LinearLayoutManager(context)
        }

        return root
    }

    private fun fetchData() {
        firebaseRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                contactsList.clear()

                if (snapshot.exists()) {
                    for (contactSnap in snapshot.children) {
                        val contacts = contactSnap.getValue(Contacts::class.java)

                        println(contacts)

                        contactsList.add(contacts!!)
                    }

                    println(contactsList)
                }

                val rvAdapter = context?.let { RvHomeAdapter(it, contactsList) }

                binding.rvContacts.adapter = rvAdapter
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "error : $error", Toast.LENGTH_SHORT).show()
            }

        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}