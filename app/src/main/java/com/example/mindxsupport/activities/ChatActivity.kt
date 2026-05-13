package com.example.mindxsupport.activities

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mindxsupport.R
import com.example.mindxsupport.adapters.ChatAdapter
import com.example.mindxsupport.models.ChatMessage
import com.example.mindxsupport.utils.ChatStorage
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.*

class ChatActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ChatAdapter
    private lateinit var messageList: ArrayList<ChatMessage>
    private lateinit var txtTyping: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val userName = intent.getStringExtra("user_name") ?: "Customer"

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = userName
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        recyclerView = findViewById(R.id.recyclerChat)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val btnSend = findViewById<FloatingActionButton>(R.id.btnSend)
        txtTyping = findViewById(R.id.txtTyping)

        val btnQuickCatalog = findViewById<Button>(R.id.btnQuickCatalog)
        val btnQuickPrice = findViewById<Button>(R.id.btnQuickPrice)
        val btnQuickAgent = findViewById<Button>(R.id.btnQuickAgent)

        // Use ChatStorage to get messages for this specific user
        messageList = ChatStorage.getMessages(userName)

        // Add welcome message only if it's a new chat
        if (messageList.isEmpty()) {
            val time = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            messageList.add(
                ChatMessage(
                    "Hello $userName! How can we help you with your jewelry needs today?",
                    false,
                    time
                )
            )
        }

        adapter = ChatAdapter(messageList)

        val layoutManager = LinearLayoutManager(this)
        layoutManager.stackFromEnd = true
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = adapter

        // Disable send button initially if empty
        btnSend.isEnabled = etMessage.text.toString().trim().isNotEmpty()

        // Listen for text changes to enable/disable send button
        etMessage.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                btnSend.isEnabled = s?.toString()?.trim()?.isNotEmpty() == true
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnSend.setOnClickListener {
            val text = etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                sendMessage(text)
                etMessage.text.clear()
            }
        }

        btnQuickCatalog.setOnClickListener { sendMessage("Show me catalog") }
        btnQuickPrice.setOnClickListener { sendMessage("Check today's gold price") }
        btnQuickAgent.setOnClickListener { sendMessage("I want to talk to an agent") }
    }

    private fun sendMessage(text: String) {
        val time = SimpleDateFormat("hh:mm a", Locale.getDefault())
            .format(Date())

        // 1. Add USER message
        messageList.add(ChatMessage(text, true, time))
        adapter.notifyItemInserted(messageList.size - 1)
        recyclerView.scrollToPosition(messageList.size - 1)

        // 2. Show typing
        txtTyping.visibility = View.VISIBLE

        // 3. Delay AI reply
        Handler(Looper.getMainLooper()).postDelayed({

            txtTyping.visibility = View.GONE

            val aiReply = getAIResponse(text)

            val aiTime = SimpleDateFormat("hh:mm a", Locale.getDefault())
                .format(Date())

            // 4. Add AI message
            messageList.add(ChatMessage(aiReply, false, aiTime))
            adapter.notifyItemInserted(messageList.size - 1)
            recyclerView.scrollToPosition(messageList.size - 1)

        }, 1500)
    }

    private fun getAIResponse(message: String): String {

        val msg = message.lowercase()

        return when {

            msg.contains("hi") || msg.contains("hello") ->
                "Hello! How can I help you today?"

            msg.contains("gold") ->
                "Yes, we have gold collections. Would you like to see designs?"

            msg.contains("price") ->
                "Prices vary based on design. Today's 22k gold rate is ₹6,250/gm."

            msg.contains("ring") ->
                "We have beautiful rings available in multiple styles."

            msg.contains("silver") ->
                "Yes, silver items are available. Want to see options?"
            
            msg.contains("catalog") ->
                "Sure! Sending you our latest festive jewelry catalog..."

            msg.contains("agent") ->
                "Connecting you to a support agent. Please wait a moment..."

            else ->
                listOf(
                    "Let me check that for you.",
                    "Can you give more details?",
                    "Sure, I’ll help you with that.",
                    "Our team will assist you shortly."
                ).random()
        }
    }
}