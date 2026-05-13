package com.example.mindxsupport.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mindxsupport.R

data class RecentChat(val name: String, val lastMessage: String, val time: String)

class RecentChatAdapter(
    private val chatList: List<RecentChat>,
    private val onClick: (RecentChat) -> Unit
) : RecyclerView.Adapter<RecentChatAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.txtCustomerName)
        val lastMessage: TextView = view.findViewById(R.id.txtLastMessage)
        val time: TextView = view.findViewById(R.id.txtTime)
        val initial: TextView = view.findViewById(R.id.txtInitial)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_chat_preview, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val chat = chatList[position]
        holder.name.text = chat.name
        holder.lastMessage.text = chat.lastMessage
        holder.time.text = chat.time
        holder.initial.text = if (chat.name.isNotEmpty()) chat.name[0].toString() else "?"

        holder.itemView.setOnClickListener { onClick(chat) }
    }

    override fun getItemCount() = chatList.size
}