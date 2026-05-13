package com.example.mindxsupport.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mindxsupport.R
import com.example.mindxsupport.activities.ChatActivity
import com.example.mindxsupport.adapters.Customer
import com.example.mindxsupport.adapters.CustomerAdapter

class CustomersFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_customers, container, false)
        
        val rvCustomers = view.findViewById<RecyclerView>(R.id.rvCustomers)
        
        val dummyCustomers = listOf(
            Customer("Arun Kumar", "Active Now"),
            Customer("Leela Vathi", "Active 5m ago"),
            Customer("Rahul Dravid", "Active 2h ago"),
            Customer("Suresh Raina", "Offline"),
            Customer("MS Dhoni", "Active Now")
        )
        
        rvCustomers.layoutManager = LinearLayoutManager(requireContext())
        rvCustomers.adapter = CustomerAdapter(dummyCustomers) { customer ->
            val intent = Intent(requireContext(), ChatActivity::class.java)
            intent.putExtra("user_name", customer.name)
            startActivity(intent)
        }
        
        return view
    }
}