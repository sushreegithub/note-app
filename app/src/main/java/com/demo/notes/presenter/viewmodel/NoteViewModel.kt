package com.demo.notes.presenter.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.notes.data.room.NoteEntity
import com.demo.notes.domain.repo.NoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor(
    private val repository: NoteRepository
) : ViewModel() {
    val notesList = repository.getAllNotes()
    private val _searchQuery = MutableStateFlow("")
    val searchNotes = _searchQuery
        .flatMapLatest { query ->
            if (query.isEmpty()) {
                repository.getAllNotes()
            } else {
                repository.searchNotes(query)
            }
        }

    fun addNote(note: NoteEntity) {
        viewModelScope.launch {
            repository.insertNote(note)
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }

    fun updateNote(note: NoteEntity) {
        viewModelScope.launch {
            repository.updateNote(note)
        }
    }

    fun getNoteById(id: Int) {
        viewModelScope.launch {
            repository.getNoteById(id)
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

//    fun searchNotes(query: String): Flow<List<NoteEntity>> {
//        return repository.searchNotes(query)
//    }
}