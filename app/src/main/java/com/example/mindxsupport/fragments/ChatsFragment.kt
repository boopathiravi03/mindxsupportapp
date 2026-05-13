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
import com.example.mindxsupport.adapters.RecentChat
import com.example.mindxsupport.adapters.RecentChatAdapter

class ChatsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_chats, container, false)
        
        val rvChats = view.findViewById<RecyclerView>(R.id.rvChats)
        
        val dummyChats = listOf(
            RecentChat("Arun Kumar", "Looking for gold chain", "10:45 AM"),
            RecentChat("Leela Vathi", "Do you have silver anklets?", "09:30 AM"),
            RecentChat("Rahul Dravid", "What is the price of 24k gold?", "Yesterday"),
            RecentChat("Suresh Raina", "Thanks for the help!", "Monday"),
            RecentChat("MS Dhoni", "Check the latest designs", "12/10/23")
        )
        
        rvChats.layoutManager = LinearLayoutManager(requireContext())
        rvChats.adapter = RecentChatAdapter(dummyChats) { chat ->
            val intent = Intent(requireContext(), ChatActivity::class.java)
            intent.putExtra("user_name", chat.name)
            startActivity(intent)
        }
        
        return view
    }
}