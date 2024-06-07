package com.example.contact

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.viewModels
import com.example.contact.databinding.ActivityDetailBinding
import com.example.contact.databinding.ActivityMainBinding
import com.example.contact.models.ContactsData

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Принимаем данные из Intent
        val name = intent.getSerializableExtra("cName")
        val email = intent.getSerializableExtra("cEmail")

        binding.contactName.text = name.toString()
        binding.contactEmail.text = email.toString()

        binding.backBtn.setOnClickListener {
            this.startActivity(Intent(this, MainActivity::class.java))
        }
    }
}
