package com.example.roompersistencelibrary_3101

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private val listStudent: ArrayList<Student>,
    private val onDeleteClick: (Student) -> Unit,
    private val onEditClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvNim: TextView = itemView.findViewById(R.id.tvNim)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = listStudent[position]
        holder.tvNama.text = student.nama
        holder.tvNim.text = student.nim

        holder.btnDelete.setOnClickListener {
            onDeleteClick(student)
        }

        holder.itemView.setOnClickListener {
            onEditClick(student)
        }
    }

    override fun getItemCount() = listStudent.size

    fun setData(newList: List<Student>) {
        listStudent.clear()
        listStudent.addAll(newList)
        notifyDataSetChanged()
    }
}
