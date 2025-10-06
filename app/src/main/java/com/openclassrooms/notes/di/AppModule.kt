package com.openclassrooms.notes.di

import com.openclassrooms.notes.data.repository.NotesRepository
import com.openclassrooms.notes.data.service.LocalNotesApiService
import com.openclassrooms.notes.data.service.NotesApiService
import com.openclassrooms.notes.ui.viewModel.NoteViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single <NotesApiService> { LocalNotesApiService() }
    single { NotesRepository(get()) }
    viewModel  { NoteViewModel(get()) }
}