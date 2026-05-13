package com.example.mindxsupport.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mindxsupport.R
import com.example.mindxsupport.models.ChatMessage

class ChatAdapter(private val messageList: List<ChatMessage>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val USER_VIEW = 1
    private val AI_VIEW = 2

    override fun getItemViewType(position: Int): Int {
        return if (messageList[position].isUser) USER_VIEW else AI_VIEW
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {

        return if (viewType == USER_VIEW) {

            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_user_message, parent, false)

            UserViewHolder(view)

        } else {

            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_ai_message, parent, false)

            AIViewHolder(view)
        }
    }

    override fun getItemCount(): Int = messageList.size

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        val message = messageList[position]

        if (holder is UserViewHolder) {
            holder.message.text = message.message
            holder.time.text = message.time
        }

        if (holder is AIViewHolder) {
            holder.message.text = message.message
            holder.time.text = message.time
        }
    }

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val message: TextView = itemView.findViewById(R.id.txtMessage)
        val time: TextView = itemView.findViewById(R.id.txtTime)
    }

    class AIViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val message: TextView = itemView.findViewById(R.id.txtMessage)
        val time: TextView = itemView.findViewById(R.id.txtTime)
    }
}