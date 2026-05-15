package com.mindmatrix.rakshakavach.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "incidents")
data class Incident(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val taskName: String,
    val description: String,
    val timestamp: Long = System.currentTimeMillis()
)
