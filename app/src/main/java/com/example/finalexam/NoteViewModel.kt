package com.example.finalexam

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.finalexam.data.Note
import com.example.finalexam.data.NoteDatabase
import com.example.finalexam.data.NoteRepository
import kotlinx.coroutines.launch

// ViewModel ინახავს მონაცემებს და ლოგიკას.
// ის აკავშირებს UI-ს (Activity) ბაზასთან (Repository).
class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository
    val allNotes: LiveData<List<Note>>

    init {
        val dao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(dao)
        allNotes = repository.allNotes
    }

    // viewModelScope-ში ვუშვებთ კოროუტინს, რომ ბაზასთან მუშაობა ფონურ ნაკადზე მოხდეს
    fun insert(note: Note) = viewModelScope.launch {
        repository.insert(note)
    }

    fun delete(note: Note) = viewModelScope.launch {
        repository.delete(note)
    }

    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }
}
