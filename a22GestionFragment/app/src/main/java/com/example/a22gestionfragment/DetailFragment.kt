package com.example.a22gestionfragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val bundle = arguments
        if (bundle != null && bundle.containsKey(KEY_OBRA_NAME)) {
            showSelectedObra(bundle.getString(KEY_OBRA_NAME))
        }
    }

    fun showSelectedObra(obraName: String?) {
        val textViewObraName = view?.findViewById<TextView>(R.id.textViewCountryName)
        textViewObraName?.text = obraName
    }

    companion object {
        const val KEY_OBRA_NAME: String = "KEY_OBRA_NAME"
    }
}
