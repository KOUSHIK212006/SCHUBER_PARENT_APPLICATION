package com.schuber.parent.student

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.databinding.ActivityStudentListBinding
import com.schuber.parent.student.adapters.StudentAdapter
import com.schuber.parent.student.models.Student

class StudentListActivity : BaseActivity() {

    private lateinit var binding: ActivityStudentListBinding
    private val viewModel: StudentViewModel by viewModels()
    private lateinit var adapter: StudentAdapter

    private val addEditLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) viewModel.loadStudents()
    }

    override fun getLayoutResId() = R.layout.activity_student_list

    override fun initViews() {
        binding = ActivityStudentListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        adapter = StudentAdapter(
            onItemClick = { student -> openEditStudent(student) },
            onToggleActive = { student -> viewModel.toggleStudentActive(student.id) }
        )
        binding.rvStudents.adapter = adapter
    }

    override fun setupObservers() {
        viewModel.students.observe(this) { students ->
            adapter.submitList(students)
            if (students.isEmpty()) {
                binding.layoutEmpty.show()
                binding.rvStudents.hide()
            } else {
                binding.layoutEmpty.hide()
                binding.rvStudents.show()
            }
        }
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
    }

    override fun setupListeners() {
        binding.fabAddStudent.setOnClickListener {
            val intent = Intent(this, AddEditStudentActivity::class.java)
            intent.putExtra(Constants.EXTRA_IS_EDIT_MODE, false)
            addEditLauncher.launch(intent)
        }
    }

    private fun openEditStudent(student: Student) {
        val intent = Intent(this, AddEditStudentActivity::class.java)
        intent.putExtra(Constants.EXTRA_STUDENT, student)
        intent.putExtra(Constants.EXTRA_IS_EDIT_MODE, true)
        addEditLauncher.launch(intent)
    }
}
