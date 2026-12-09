package com.example.a22gestionfragment

import android.R
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.ListFragment

class MasterFragment : ListFragment() {
    private var mOnMasterSelectedListener: OnMasterSelectedListener? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val obras = Shakespeare.TITLES
        val obrasAdapter = ArrayAdapter(
            requireContext(),
            R.layout.simple_list_item_1,
            obras
        )
        listAdapter = obrasAdapter
        listView.choiceMode = ListView.CHOICE_MODE_SINGLE
    }

    override fun onListItemClick(l: ListView, v: View, position: Int, id: Long) {
        super.onListItemClick(l, v, position, id)
        mOnMasterSelectedListener?.onItemSelected(position)
    }

    fun setOnMasterSelectedListener(listener: OnMasterSelectedListener?) {
        mOnMasterSelectedListener = listener
    }

    interface OnMasterSelectedListener {
        fun onItemSelected(position: Int)
    }
}
