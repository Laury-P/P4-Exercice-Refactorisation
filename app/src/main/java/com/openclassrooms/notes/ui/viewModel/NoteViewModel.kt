package com.openclassrooms.notes.ui.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope


import com.openclassrooms.notes.data.repository.NotesRepository
import com.openclassrooms.notes.model.Note


class NoteViewModel (private val notesRepository: NotesRepository): ViewModel() {

    val notes: LiveData<List<Note>> = notesRepository.notes.asLiveData(viewModelScope.coroutineContext)

}