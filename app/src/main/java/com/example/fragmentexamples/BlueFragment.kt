package com.example.fragmentexamples

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.navigation.fragment.findNavController

class BlueFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_blue, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val items = (1..50).map { "Item $it" }
        val listView = view.findViewById<ListView>(R.id.list_view)
        listView.adapter = ArrayAdapter(requireContext(),
            android.R.layout.simple_list_item_1, items)
        listView.onItemClickListener = object : AdapterView.OnItemClickListener {
            override fun onItemClick(
                p0: AdapterView<*>?,
                p1: View?,
                p2: Int,
                p3: Long
            ) {
//                if (activity is MainActivity)
//                    (activity as MainActivity).updateContentFragment(items[p2])

                val bundle = Bundle()
                bundle.putString("selected_item", items[p2])
                findNavController().navigate(R.id.action_blueFragment_to_redFragment, bundle)
            }
        }

        view.findViewById<Button>(R.id.button_open).setOnClickListener {
            findNavController().navigate(R.id.action_blueFragment_to_greenFragment)
        }
    }
}