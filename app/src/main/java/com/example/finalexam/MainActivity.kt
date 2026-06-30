package com.example.finalexam

import android.content.Intent
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finalexam.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // ViewBinding - ასე ვწვდებით View-ებს პირდაპირ, ID-ით ხელით ძებნის გარეშე
    private lateinit var binding: ActivityMainBinding

    // ViewModel - MVVM-ის "VM" ნაწილი
    private val viewModel: NoteViewModel by viewModels()

    private lateinit var adapter: NoteAdapter

    // Text-to-Speech - ახალი ფუნქციონალი (ჩანაწერის ხმით წაკითხვა)
    private var tts: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // edge-to-edge რეჟიმში padding-ს ვამატებთ, რომ კონტენტი status bar-ს არ შეერიოს
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // Toolbar-ს ვაყენებთ ActionBar-ად, რომ მენიუ გამოჩნდეს
        setSupportActionBar(binding.toolbar)

        setupRecyclerView()
        observeNotes()
        setupTextToSpeech()

        // + ღილაკზე დაჭერით ვხსნით ახალი ჩანაწერის ეკრანს
        binding.addButton.setOnClickListener {
            startActivity(Intent(this, AddNoteActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        adapter = NoteAdapter(
            onDelete = { note -> viewModel.delete(note) },
            onSpeak = { note -> speak(note.title + ". " + note.content) }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    // ვუსმენთ ბაზის ცვლილებებს. როცა ჩანაწერი დაემატება ან წაიშლება, სია თავად განახლდება.
    private fun observeNotes() {
        viewModel.allNotes.observe(this) { notes ->
            adapter.setNotes(notes)
            // ცარიელი სიის შემთხვევაში ვაჩვენებთ შესაბამის ტექსტს
            binding.emptyText.visibility = if (notes.isEmpty()) android.view.View.VISIBLE
            else android.view.View.GONE
        }
    }

    private fun setupTextToSpeech() {
        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.getDefault()
            }
        }
    }

    private fun speak(text: String) {
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    // მენიუს შექმნა (Toolbar-ის სამწერტილიანი მენიუ)
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // მენიუს ღილაკზე დაჭერის დამუშავება
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_delete_all -> {
                viewModel.deleteAll()
                true
            }
            R.id.menu_about -> {
                showAboutDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun showAboutDialog() {
        AlertDialog.Builder(this)
            .setTitle(R.string.about_title)
            .setMessage(R.string.about_message)
            .setPositiveButton(R.string.ok, null)
            .show()
    }

    // აპლიკაციის დახურვისას ვათავისუფლებთ TextToSpeech-ს
    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
