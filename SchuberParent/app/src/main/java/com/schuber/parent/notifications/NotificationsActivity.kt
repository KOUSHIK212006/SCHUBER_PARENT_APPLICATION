package com.schuber.parent.notifications

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.databinding.ActivityNotificationsBinding
import com.schuber.parent.notifications.adapters.NotificationAdapter

class NotificationsActivity : BaseActivity() {

    private lateinit var binding: ActivityNotificationsBinding
    private val viewModel: NotificationsViewModel by viewModels()
    private lateinit var adapter: NotificationAdapter

    override fun getLayoutResId() = R.layout.activity_notifications

    override fun initViews() {
        binding = ActivityNotificationsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        adapter = NotificationAdapter(
            onItemClick = { /* open detail if needed */ },
            onMarkRead  = { id -> viewModel.markAsRead(id) }
        )
        binding.rvNotifications.adapter = adapter
    }

    override fun setupObservers() {
        viewModel.notifications.observe(this) { items ->
            adapter.submitList(items)
            if (items.isEmpty()) { binding.layoutEmpty.show(); binding.rvNotifications.hide() }
            else { binding.layoutEmpty.hide(); binding.rvNotifications.show() }
        }
        viewModel.unreadCount.observe(this) { count ->
            binding.toolbar.subtitle = if (count > 0) "$count unread" else "All caught up"
        }
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
    }

    override fun setupListeners() {
        binding.chipAll.setOnClickListener   { viewModel.setFilter(NotifFilter.ALL) }
        binding.chipToday.setOnClickListener { viewModel.setFilter(NotifFilter.TODAY) }
        binding.chipWeek.setOnClickListener  { viewModel.setFilter(NotifFilter.WEEK) }
        binding.btnMarkAllRead.setOnClickListener { viewModel.markAllAsRead() }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_notifications, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_mark_all_read) { viewModel.markAllAsRead(); return true }
        return super.onOptionsItemSelected(item)
    }
}
