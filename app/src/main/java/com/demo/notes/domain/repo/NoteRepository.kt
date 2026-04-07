package com.demo.notes.domain.repo

import com.demo.notes.data.room.NoteEntity
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    suspend fun insertNote(note: NoteEntity)

    suspend fun deleteNote(note: NoteEntity)

    suspend fun updateNote(note: NoteEntity)

    fun getAllNotes(): Flow<List<NoteEntity>>
    suspend fun getNoteById(id:Int): NoteEntity?

    fun searchNotes(query: String): Flow<List<NoteEntity>>
}