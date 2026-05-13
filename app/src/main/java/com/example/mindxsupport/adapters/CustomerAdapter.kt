package com.example.mindxsupport.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mindxsupport.R

data class Customer(val name: String, val status: String)

class CustomerAdapter(
    private val customerList: List<Customer>,
    private val onClick: (Customer) -> Unit
) : RecyclerView.Adapter<CustomerAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.txtCustomerName)
        val status: TextView = view.findViewById(R.id.txtCustomerStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_customer, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val customer = customerList[position]
        holder.name.text = customer.name
        holder.status.text = customer.status
        holder.itemView.setOnClickListener { onClick(customer) }
    }

    override fun getItemCount() = customerList.size
}