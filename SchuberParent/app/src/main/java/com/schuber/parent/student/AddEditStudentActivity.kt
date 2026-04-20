package com.schuber.parent.student

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityAddEditStudentBinding
import com.schuber.parent.student.models.Student

class AddEditStudentActivity : BaseActivity() {

    private lateinit var binding: ActivityAddEditStudentBinding
    private val viewModel: StudentViewModel by viewModels()
    private var editStudent: Student? = null
    private var isEditMode = false
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            selectedImageUri = it
            binding.ivStudentPhoto.setImageURI(it)
        }
    }

    override fun getLayoutResId() = R.layout.activity_add_edit_student

    override fun initViews() {
        binding = ActivityAddEditStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        isEditMode = intent.getBooleanExtra(Constants.EXTRA_IS_EDIT_MODE, false)
        editStudent = intent.getParcelableExtra(Constants.EXTRA_STUDENT)

        binding.toolbar.title = if (isEditMode) "Edit Student" else "Add Student"
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Pre-fill if edit mode
        editStudent?.let { s ->
            binding.etName.setText(s.name)
            binding.etAge.setText(s.age.toString())
            binding.etSchool.setText(s.school)
            binding.etClassSection.setText(s.classSection)
            binding.etRoute.setText(s.routeName)
            binding.switchActive.isChecked = s.isActive
        }
        // Route is read-only
        binding.etRoute.isEnabled = false
        binding.etRoute.setText(Student.MOCK_ROUTE_NAME)

        // Delete button visibility
        if (isEditMode) binding.btnDelete.show() else binding.btnDelete.hide()
    }

    override fun setupObservers() {
        viewModel.saveSuccess.observe(this) { success ->
            if (success) {
                toast("Student saved successfully")
                setResult(RESULT_OK)
                finish()
            }
        }
        viewModel.deleteSuccess.observe(this) { success ->
            if (success) {
                toast("Student removed")
                setResult(RESULT_OK)
                finish()
            }
        }
        viewModel.isLoading.observe(this) { loading ->
            binding.btnSave.isEnabled = !loading
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
    }

    override fun setupListeners() {
        binding.ivStudentPhoto.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }
        binding.btnSave.setOnClickListener { saveStudent() }
        binding.btnDelete.setOnClickListener { deleteStudent() }
    }

    private fun saveStudent() {
        val name = binding.etName.text?.toString()?.trim() ?: ""
        val ageStr = binding.etAge.text?.toString()?.trim() ?: ""
        val school = binding.etSchool.text?.toString()?.trim() ?: ""
        val classSection = binding.etClassSection.text?.toString()?.trim() ?: ""

        if (name.isEmpty()) { binding.tilName.error = "Name required"; return }
        if (ageStr.isEmpty()) { binding.tilAge.error = "Age required"; return }
        if (school.isEmpty()) { binding.tilSchool.error = "School required"; return }

        binding.tilName.error = null
        binding.tilAge.error = null
        binding.tilSchool.error = null

        val student = Student(
            id = editStudent?.id ?: "",
            parentId = sessionManager.parentId ?: "",
            name = name,
            age = ageStr.toIntOrNull() ?: 0,
            school = school,
            classSection = classSection,
            profilePhotoUrl = selectedImageUri?.toString() ?: editStudent?.profilePhotoUrl,
            routeName = Student.MOCK_ROUTE_NAME,
            driverName = Student.MOCK_DRIVER_NAME,
            vehicleNumber = Student.MOCK_VEHICLE_NUMBER,
            isActive = binding.switchActive.isChecked
        )
        viewModel.saveStudent(student)
    }

    private fun deleteStudent() {
        val id = editStudent?.id ?: return
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Remove Student")
            .setMessage("Are you sure you want to remove ${editStudent?.name}?")
            .setPositiveButton("Remove") { _, _ -> viewModel.deleteStudent(id) }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
