package com.jhonnie.semana11

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.activityViewModels


class CadastroFragment : Fragment() {

    private val sharedViewModel: SharedViewModel by activityViewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_cadastro, container, false)
        val nome = view.findViewById<EditText>(R.id.etNome)
        val email = view.findViewById<EditText>(R.id.etEmail)
        val telefone = view.findViewById<EditText>(R.id.etTelefone)
        val endereco = view.findViewById<EditText>(R.id.etEndereco)
        val btn = view.findViewById<Button>(R.id.btSalvar)
        btn.setOnClickListener {
            sharedViewModel.setCliente(
                nome.text.toString(),
                email.text.toString(),
                telefone.text.toString(),
                endereco.text.toString(),
            )
        }
        return view
    }

}