package com.schuber.parent.lostfound

import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityReportItemBinding

class ReportItemActivity : BaseActivity() {

    private lateinit var binding: ActivityReportItemBinding
    private val viewModel: LostFoundViewModel by viewModels()

    override fun getLayoutResId() = R.layout.activity_lost_found  // reuse layout placeholder

    override fun initViews() {
        binding = ActivityReportItemBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    override fun setupObservers() {
        viewModel.isLoading.observe(this) { loading ->
            binding.btnSubmit.isEnabled = !loading
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
        viewModel.reportSuccess.observe(this) { success ->
            if (success) {
                toast("Item reported successfully")
                finish()
            }
        }
    }

    override fun setupListeners() {
        binding.btnSubmit.setOnClickListener {
            val name = binding.etItemName.text?.toString()?.trim() ?: ""
            val desc = binding.etDescription.text?.toString()?.trim() ?: ""
            if (name.isEmpty()) { binding.tilItemName.error = "Item name required"; return@setOnClickListener }
            binding.tilItemName.error = null
            viewModel.reportItem(name, desc, "Arjun")
        }
        binding.ivAddPhoto.setOnClickListener { toast("Photo picker coming soon") }
    }
}
