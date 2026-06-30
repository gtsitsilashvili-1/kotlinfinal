package com.example.finalexam.data

import androidx.lifecycle.LiveData

// Repository არის შუამავალი ViewModel-სა და ბაზას (DAO) შორis.
// ViewModel-მა არ უნდა იცოდეს საიდან მოდის მონაცემები, ამიტომ ვიყენებთ Repository-ს.
class NoteRepository(private val noteDao: NoteDao) {

    val allNotes: LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insert(note: Note) {
        noteDao.insert(note)
    }

    suspend fun delete(note: Note) {
        noteDao.delete(note)
    }

    suspend fun deleteAll() {
        noteDao.deleteAll()
    }
}
