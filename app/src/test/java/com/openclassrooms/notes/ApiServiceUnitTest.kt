package com.openclassrooms.notes

import com.openclassrooms.notes.data.service.LocalNotesApiService
import com.openclassrooms.notes.model.Note
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ApiServiceUnitTest {

    private val apiService = LocalNotesApiService()

    /**
     * Test de getAllNote de Api service
     *
     * Scenario :
     * Recupération des notes de l'api local
     *
     * Critères d'acceptation:
     * - La méthode retourne une liste de notes
     * - La taille de la liste de notes est égale à 10
     */
    @Test
    fun testGetAllNotes() {
        val notes = apiService.getAllNotes()
        assert(notes.size == 10)
    }

    /**
     * Test de addNote de Api service
     *
     * Scenario :
     * Ajout d'une note à l'api local
     *
     * Critères d'acceptation:
     * - La taille de la liste de notes de l'api est augmenter de 1
     * - La note ajoutée dans l'api est la meme que celle ajouté dans la méthode
     */
    @Test
    fun testAddCorrectNote() {
        //TODO

    }
}