package com.openclassrooms.notes

import com.openclassrooms.notes.data.repository.NotesRepository
import com.openclassrooms.notes.data.service.NotesApiService
import com.openclassrooms.notes.model.Note
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class NotesRepositoryUnitTest {

    private val fakeApi = object : NotesApiService {
        override fun addNote(note: Note) {
            TODO("Not yet implemented")
        }

        override fun getAllNotes(): List<Note> {
            return listOf(
                Note("Titre1", "Texte1"),
                Note("Titre2", "Texte2"),
                Note("Titre3", "Texte3")
            )
        }

    }

    val repository = NotesRepository(fakeApi)


    /**
     * Test de l'emission de flow du repository
     *
     * critère d'acceptation:
     * - La taille de la liste de notes est égale à 10
     */
    @Test
    fun testFlowNote (): Unit = runTest {
        val emissions = repository.notes.first()
        assertEquals(3,emissions.size)
        assertEquals("Titre1",emissions[0].title)
        assertEquals("Texte1",emissions[0].body)

    }
}