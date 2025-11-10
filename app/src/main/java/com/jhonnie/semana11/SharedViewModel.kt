package com.jhonnie.semana11

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

data class Cliente(
    val nome: String,
    val email: String,
    val telefone: String,
    val endereco: String
)

class SharedViewModel : ViewModel(){
    private val _cliente = MutableLiveData<Cliente>()
    val cliente: LiveData<Cliente> = _cliente

    fun setCliente(nome: String, email: String, telefone: String, endereco: String){
        _cliente.value = Cliente(nome, email, telefone, endereco)
    }
}