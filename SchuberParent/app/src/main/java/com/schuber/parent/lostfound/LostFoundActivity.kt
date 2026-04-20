package com.schuber.parent.lostfound

import android.content.Intent
import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.databinding.ActivityLostFoundBinding
import com.schuber.parent.lostfound.adapters.LostItemAdapter

class LostFoundActivity : BaseActivity() {

    private lateinit var binding: ActivityLostFoundBinding
    private val viewModel: LostFoundViewModel by viewModels()
    private lateinit var adapter: LostItemAdapter

    override fun getLayoutResId() = R.layout.activity_lost_found

    override fun initViews() {
        binding = ActivityLostFoundBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        adapter = LostItemAdapter { item ->
            // Open detail – for now show a snackbar
            binding.root.let {
                com.google.android.material.snackbar.Snackbar.make(it, "Status: ${item.status}", com.google.android.material.snackbar.Snackbar.LENGTH_SHORT).show()
            }
        }
        binding.rvLostItems.adapter = adapter
    }

    override fun setupObservers() {
        viewModel.items.observe(this) { items ->
            adapter.submitList(items)
            if (items.isEmpty()) { binding.layoutEmpty.show(); binding.rvLostItems.hide() }
            else { binding.layoutEmpty.hide(); binding.rvLostItems.show() }
        }
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
    }

    override fun setupListeners() {
        binding.fabReport.setOnClickListener {
            startActivity(Intent(this, ReportItemActivity::class.java))
        }
    }

    override fun onResume() { super.onResume(); viewModel.loadItems() }
}
