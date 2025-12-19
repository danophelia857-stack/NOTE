package com.example.simplenotes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.simplenotes.data.Note
import com.example.simplenotes.data.NoteDao
import com.example.simplenotes.data.NoteDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NoteUiState(
    val notes: List<Note> = emptyList(),
    val currentNote: Note? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class NoteViewModel(private val noteDao: NoteDao) : ViewModel() {

    private val _uiState = MutableStateFlow(NoteUiState(isLoading = true))
    val uiState: StateFlow<NoteUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            noteDao.getAllNotes().collect { notes ->
                _uiState.update { it.copy(notes = notes, isLoading = false) }
            }
        }
    }

    fun getNote(id: Int) {
        viewModelScope.launch {
            val note = noteDao.getNoteById(id)
            _uiState.update { it.copy(currentNote = note) }
        }
    }

    fun saveNote(note: Note) {
        viewModelScope.launch {
            noteDao.insertNote(note)
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            noteDao.deleteNote(note)
        }
    }

    fun clearCurrentNote() {
        _uiState.update { it.copy(currentNote = null) }
    }
}
