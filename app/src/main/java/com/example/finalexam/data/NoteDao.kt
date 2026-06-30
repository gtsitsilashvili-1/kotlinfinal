package com.example.finalexam.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

// DAO - აქ წერია ბაზასთან მუშაობის ფუნქციები (დამატება, წაშლა, წამოღება)
@Dao
interface NoteDao {

    @Insert
    suspend fun insert(note: Note)

    @Delete
    suspend fun delete(note: Note)

    @Query("DELETE FROM notes")
    suspend fun deleteAll()

    // LiveData-ს ვაბრუნებთ, რომ სია ავტომატურად განახლდეს ცვლილებისას
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes(): LiveData<List<Note>>
}
