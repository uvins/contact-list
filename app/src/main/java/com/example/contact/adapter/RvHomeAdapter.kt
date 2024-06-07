package com.example.contact.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.contact.DetailActivity
import com.example.contact.databinding.ContactItemBinding
import com.example.contact.models.Contacts
import com.example.contact.models.ContactsData

class RvHomeAdapter(private val context: Context, private val contactList: ArrayList<Contacts>) : RecyclerView.Adapter<RvHomeAdapter.ViewHolder>() {
    class ViewHolder(val binding: ContactItemBinding) : RecyclerView.ViewHolder(binding.root) {

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder((ContactItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)))
    }

    override fun getItemCount(): Int {
        return contactList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentItem = contactList[position]
        val intent = Intent(context, DetailActivity::class.java)

        holder.apply {
            binding.apply {
                cardName.text = currentItem.name
                cardEmail.text = currentItem.email

                cardName.setOnClickListener {
                    context.startActivity(intent.apply {
                        putExtra("cName", cardName.text)
                        putExtra("cEmail", cardEmail.text)
                    })
                }
            }
        }
    }
}