package com.example.finalexam.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// ეს არის ერთი ჩანაწერი ბაზაში (ცხრილის ერთი მწკრივი)
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String
)
