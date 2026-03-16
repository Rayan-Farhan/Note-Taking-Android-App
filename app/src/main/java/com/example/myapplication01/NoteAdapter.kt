package com.example.myapplication01

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication01.databinding.ItemNoteBinding

class NoteAdapter(private val notes: MutableList<String>) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    // This class "holds" the view for one single row
    class NoteViewHolder(val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        holder.binding.tvNoteText.text = notes[position]
    }

    override fun getItemCount(): Int = notes.size
}