package com.example.contact.models

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

open class ContactsData : ViewModel() {
    val cName: MutableLiveData<String> by lazy {
        MutableLiveData<String>()
    }
    val cEmail: MutableLiveData<String> by lazy {
        MutableLiveData<String>()
    }
}