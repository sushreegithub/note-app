package com.demo.notes.data.repo

import com.demo.notes.data.room.NoteDao
import com.demo.notes.data.room.NoteEntity
import com.demo.notes.domain.repo.NoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(
    private val dao: NoteDao
) : NoteRepository {

    override suspend fun insertNote(note: NoteEntity) {
        dao.insertNote(note)
    }

    override suspend fun deleteNote(note: NoteEntity) {
        dao.deleteNote(note)
    }

    override suspend fun updateNote(note: NoteEntity) {
        dao.updateNote(note)
    }

    override fun getAllNotes(): Flow<List<NoteEntity>> {
        return dao.getAllNotes()
    }

    override suspend fun getNoteById(id:Int):NoteEntity? {
        return dao.getNoteById(id)
    }

    override fun searchNotes(query: String): Flow<List<NoteEntity>> {
        return dao.searchNotes(query = query)
    }
}