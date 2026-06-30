package com.example.finalexam

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.finalexam.data.Note
import com.example.finalexam.databinding.ActivityAddNoteBinding

// ეს ეკრანი ემსახურება ახალი ჩანაწერის დამატებას
class AddNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNoteBinding
    private val viewModel: NoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.addRoot) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // უკან დასაბრუნებლად Toolbar-ზე ისარს ვამატებთ
        binding.addToolbar.setNavigationOnClickListener { finish() }

        binding.saveButton.setOnClickListener { saveNote() }
    }

    private fun saveNote() {
        val title = binding.titleInput.text.toString().trim()
        val content = binding.contentInput.text.toString().trim()

        // ვამოწმებთ ცარიელ ველებს
        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, R.string.empty_fields_error, Toast.LENGTH_SHORT).show()
            return
        }

        // ვქმნით ახალ ჩანაწერს და ვინახავთ ბაზაში ViewModel-ის გავლით
        val note = Note(title = title, content = content)
        viewModel.insert(note)

        Toast.makeText(this, R.string.note_saved, Toast.LENGTH_SHORT).show()
        finish() // ვხურავთ ეკრანს და ვბრუნდებით სიაში
    }
}
