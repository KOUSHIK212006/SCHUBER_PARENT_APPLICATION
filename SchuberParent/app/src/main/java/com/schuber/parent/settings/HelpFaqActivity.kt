package com.schuber.parent.settings

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.databinding.ActivityHelpFaqBinding

data class FaqItem(val question: String, val answer: String, var isExpanded: Boolean = false)

class HelpFaqActivity : BaseActivity() {
    private lateinit var binding: ActivityHelpFaqBinding
    override fun getLayoutResId() = R.layout.activity_help_faq

    private val faqs = listOf(
        FaqItem("How does real-time tracking work?", "Schuber uses GPS installed on the school van to update your child's location every 5 seconds. You can see the live position on the map in the Home dashboard."),
        FaqItem("What is the SOS button?", "The red SOS button (visible on every screen) sends an instant emergency alert to the driver, school admin, and our dispatch center. Use it for any urgent situation."),
        FaqItem("How do I set a pickup location?", "Go to Settings → Pickup & Drop Locations. Tap the map to drag the pin to your preferred pickup point, set a time, and save."),
        FaqItem("Can I add multiple children?", "Yes! Go to My Children from the home menu. You can add up to 3 children on the Monthly plan and 5 on the Yearly plan."),
        FaqItem("What if the driver doesn't show up?", "First try calling the driver directly. If unreachable, use the SOS button or contact support from Settings → Support."),
        FaqItem("How are boarding notifications sent?", "When the driver marks your child as boarded in the Driver App, you receive a real-time push notification. Make sure notifications are enabled in your phone settings."),
        FaqItem("How do I cancel my subscription?", "Go to Settings → Subscription & Payments → Cancel Plan. Your access continues until the billing period ends."),
        FaqItem("Is my child's location data secure?", "Yes. All location data is encrypted in transit and at rest. We never share your data with third parties."),
        FaqItem("What does 'Lost & Found' do?", "If your child loses an item on the van, you can report it here. The driver and school are notified. You can track the status from Reported → Found → Returned."),
        FaqItem("How do I reach customer support?", "Go to Settings → Support to send a message or call our support line. We respond within 2 hours on business days."),
    )

    override fun initViews() {
        binding = ActivityHelpFaqBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.rvFaq.adapter = FaqAdapter(faqs.toMutableList())
    }

    override fun setupObservers() {}
    override fun setupListeners() {}

    inner class FaqAdapter(private val items: MutableList<FaqItem>) :
        RecyclerView.Adapter<FaqAdapter.VH>() {

        override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
            val view = LayoutInflater.from(p.context).inflate(R.layout.item_faq, p, false)
            return VH(view)
        }

        override fun getItemCount() = items.size

        override fun onBindViewHolder(h: VH, pos: Int) {
            val item = items[pos]
            h.tvQuestion.text = item.question
            h.tvAnswer.text   = item.answer
            h.tvAnswer.visibility = if (item.isExpanded) View.VISIBLE else View.GONE
            h.tvArrow.text    = if (item.isExpanded) "▲" else "▼"
            h.itemView.setOnClickListener {
                item.isExpanded = !item.isExpanded
                notifyItemChanged(pos)
            }
        }

        inner class VH(view: View) : RecyclerView.ViewHolder(view) {
            val tvQuestion: TextView = view.findViewById(R.id.tvQuestion)
            val tvAnswer: TextView   = view.findViewById(R.id.tvAnswer)
            val tvArrow: TextView    = view.findViewById(R.id.tvArrow)
        }
    }
}
