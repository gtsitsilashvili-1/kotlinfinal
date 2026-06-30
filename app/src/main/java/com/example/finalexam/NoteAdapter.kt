package com.example.finalexam

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.finalexam.data.Note
import com.example.finalexam.databinding.ItemNoteBinding

// Adapter ავსებს RecyclerView-ს ჩანაწერებით.
// onDelete და onSpeak არის ფუნქციები, რომლებსაც MainActivity-დან ვაწვდით.
class NoteAdapter(
    private val onDelete: (Note) -> Unit,
    private val onSpeak: (Note) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    private var notes = listOf<Note>()

    // ViewHolder ინახავს ერთი მწკრივის View-ებს (ViewBinding-ით, ID-ით ხელით ძებნის გარეშე)
    inner class NoteViewHolder(val binding: ItemNoteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.binding.itemTitle.text = note.title
        holder.binding.itemContent.text = note.content

        holder.binding.deleteButton.setOnClickListener { onDelete(note) }
        holder.binding.speakButton.setOnClickListener { onSpeak(note) }
    }

    override fun getItemCount(): Int = notes.size

    // ახალი სიის მოსვლისას ვანახლებთ მონაცემებს
    fun setNotes(newNotes: List<Note>) {
        notes = newNotes
        notifyDataSetChanged()
    }
}
