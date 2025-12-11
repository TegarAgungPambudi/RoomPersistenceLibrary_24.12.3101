package com.example.roompersistencelibrary_3101

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var studentAdapter: StudentAdapter

    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var btnSave: Button
    private lateinit var recyclerView: RecyclerView

    private var studentToUpdate: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        btnSave = findViewById(R.id.btnSave)
        recyclerView = findViewById(R.id.recyclerView)

        db = AppDatabase.getDatabase(this)

        setupRecyclerView()

        loadData()

        btnSave.setOnClickListener {
            val nama = etNama.text.toString()
            val nim = etNim.text.toString()

            if (nama.isEmpty() || nim.isEmpty()) {
                Toast.makeText(this, "Nama dan NIM tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                if (studentToUpdate == null) {

                    val newStudent = Student(nama = nama, nim = nim)
                    db.studentDao().insertStudent(newStudent)
                    Toast.makeText(this@MainActivity, "Data Tersimpan", Toast.LENGTH_SHORT).show()
                } else {

                    val updatedStudent = Student(
                        id = studentToUpdate!!.id,
                        nama = nama,
                        nim = nim
                    )
                    db.studentDao().updateStudent(updatedStudent)
                    Toast.makeText(this@MainActivity, "Data Diupdate", Toast.LENGTH_SHORT).show()

                    studentToUpdate = null
                    btnSave.text = "Simpan"
                }

                etNama.text.clear()
                etNim.text.clear()
                loadData()
            }
        }
    }

    private fun setupRecyclerView() {
        studentAdapter = StudentAdapter(
            arrayListOf(),
            onDeleteClick = { student ->
                lifecycleScope.launch {
                    db.studentDao().deleteStudent(student)
                    loadData()
                    Toast.makeText(this@MainActivity, "Data Dihapus", Toast.LENGTH_SHORT).show()
                }
            },
            onEditClick = { student ->
                studentToUpdate = student
                etNama.setText(student.nama)
                etNim.setText(student.nim)
                btnSave.text = "Update"
            }
        )

        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = studentAdapter
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            val students = db.studentDao().getAllStudents()
            studentAdapter.setData(students)
        }
    }
}
