package com.schuber.parent.ai

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.databinding.ActivityAiChatBinding

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

class AIChatActivity : BaseActivity() {

    private lateinit var binding: ActivityAiChatBinding
    private val messages = mutableListOf<ChatMessage>()
    private lateinit var chatAdapter: ChatAdapter

    override fun getLayoutResId() = R.layout.activity_ai_chat

    override fun initViews() {
        binding = ActivityAiChatBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        chatAdapter = ChatAdapter(messages)
        binding.rvChat.apply {
            adapter = chatAdapter
            layoutManager = LinearLayoutManager(this@AIChatActivity).apply {
                stackFromEnd = true
            }
        }
        // Welcome message
        addBotMessage("Hi! I'm Schuber AI 🚐\nI can help you track your child's van, check attendance, or answer questions about your route. How can I help?")
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.btnSend.setOnClickListener { sendMessage() }
        binding.etMessage.setOnEditorActionListener { _, _, _ -> sendMessage(); true }

        // Suggested chips
        binding.chipLocation.setOnClickListener { sendUserMessage("Where is my child right now?") }
        binding.chipDelay.setOnClickListener   { sendUserMessage("Why is the van late?") }
        binding.chipDriver.setOnClickListener  { sendUserMessage("How do I contact the driver?") }
        binding.chipAttendance.setOnClickListener { sendUserMessage("Show me today's attendance") }
    }

    private fun sendMessage() {
        val text = binding.etMessage.text?.toString()?.trim() ?: ""
        if (text.isEmpty()) return
        binding.etMessage.setText("")
        sendUserMessage(text)
    }

    private fun sendUserMessage(text: String) {
        addMessage(ChatMessage(text, isUser = true))
        binding.root.postDelayed({ generateAIResponse(text) }, 800)
    }

    private fun generateAIResponse(userMessage: String) {
        val response = when {
            userMessage.contains("where", true) || userMessage.contains("location", true) ->
                "📍 Arjun's van is currently near Koramangala 5th Block.\nETA to your location: ~8 minutes.\nDriver: Rajesh Kumar | KA 01 AB 1234"
            userMessage.contains("late", true) || userMessage.contains("delay", true) ->
                "🕐 There's a 10-minute delay today due to heavy traffic on the Outer Ring Road near Marathahalli. The van should arrive by 8:05 AM."
            userMessage.contains("driver", true) || userMessage.contains("contact", true) ->
                "📞 You can call driver Rajesh Kumar at +91 98765 43210, or tap the 'Call Driver' button on the Home screen."
            userMessage.contains("attendance", true) ->
                "📋 Today's attendance for Arjun:\n✅ Boarded at 7:45 AM\n🚐 In transit\n⏳ Estimated arrival at school: 8:30 AM"
            userMessage.contains("sos", true) || userMessage.contains("emergency", true) ->
                "🚨 For emergencies, use the red SOS button visible on every screen. This immediately alerts the driver, school, and emergency services."
            userMessage.contains("payment", true) || userMessage.contains("subscription", true) ->
                "💳 Your current plan: Yearly (expires Dec 2025). To manage payments, go to Settings → Subscription & Payments."
            else ->
                "I understand your query: \"$userMessage\"\n\nOur support team will get back to you within a few minutes. Is there anything else I can help with?"
        }
        addBotMessage(response)
    }

    private fun addBotMessage(text: String) = addMessage(ChatMessage(text, isUser = false))

    private fun addMessage(msg: ChatMessage) {
        messages.add(msg)
        chatAdapter.notifyItemInserted(messages.size - 1)
        binding.rvChat.scrollToPosition(messages.size - 1)
    }

    inner class ChatAdapter(private val data: List<ChatMessage>) :
        RecyclerView.Adapter<RecyclerView.ViewHolder>() {

        override fun getItemViewType(pos: Int) = if (data[pos].isUser) 1 else 0
        override fun getItemCount() = data.size

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
            val layout = if (viewType == 1) R.layout.item_chat_user else R.layout.item_chat_bot
            val view = LayoutInflater.from(parent.context).inflate(layout, parent, false)
            return object : RecyclerView.ViewHolder(view) {}
        }

        override fun onBindViewHolder(holder: RecyclerView.ViewHolder, pos: Int) {
            holder.itemView.findViewById<TextView>(R.id.tvMessage).text = data[pos].text
        }
    }
}
