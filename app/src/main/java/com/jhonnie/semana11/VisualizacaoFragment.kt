package com.jhonnie.semana11

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.activityViewModels
import kotlin.getValue

class VisualizacaoFragment : Fragment() {

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_visualizacao, container, false)
        val tvnome = view.findViewById<TextView>(R.id.tvTitleNome)
        val tvemail = view.findViewById<TextView>(R.id.tvTitleEmail)
        val tvtelefone = view.findViewById<TextView>(R.id.tvTitleTelefone)
        val tvendereco = view.findViewById<TextView>(R.id.tvTitleEndereco)

        sharedViewModel.cliente.observe(viewLifecycleOwner){
            cliente ->
            tvnome.text = "Nome: ${cliente.nome}"
            tvemail.text = ""
            tvtelefone.text = ""
            tvendereco.text = ""
        }

        return view
    }
}