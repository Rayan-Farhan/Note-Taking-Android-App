package com.example.myapplication01

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication01.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // ViewBinding lets us access IDs from XML without findViewById
    private lateinit var binding: ActivityMainBinding
    private lateinit var noteAdapter: NoteAdapter
    private val noteList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup the RecyclerView
        noteAdapter = NoteAdapter(noteList)
        binding.rvNotes.adapter = noteAdapter
        binding.rvNotes.layoutManager = LinearLayoutManager(this)

        // 2. Setup the Button Click
        binding.btnAdd.setOnClickListener {
            val text = binding.etNote.text.toString()
            if (text.isNotEmpty()) {
                noteList.add(text) // Add to data list
                noteAdapter.notifyItemInserted(noteList.size - 1) // Tell adapter to refresh
                binding.etNote.text.clear() // Clear the input field
            }
        }

        // 3. Setup the Clear Button Click
        binding.btnClear.setOnClickListener {
            // 1. Clear all items from our data list
            noteList.clear()

            // 2. Tell the adapter the whole data set has changed so it clears the UI
            noteAdapter.notifyDataSetChanged()
        }
    }
}