package com.openclassrooms.notes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.openclassrooms.notes.data.repository.NotesRepository
import com.openclassrooms.notes.databinding.ActivityMainBinding
import com.openclassrooms.notes.ui.NoteItemDecoration
import com.openclassrooms.notes.ui.viewModel.NoteViewModel
import com.openclassrooms.notes.ui.NotesAdapter
import com.openclassrooms.notes.ui.viewModel.NoteViewModelFactory
import androidx.activity.viewModels

/**
 * The main activity for the app.
 */
class MainActivity : AppCompatActivity() {

    /**
     * The binding for the main layout.
     */
    private lateinit var binding: ActivityMainBinding

    private val repository: NotesRepository by lazy { NotesRepository() }
    private val viewModel: NoteViewModel by viewModels {
        NoteViewModelFactory(repository)
    }

    private val notesAdapter = NotesAdapter(emptyList())


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initRecyclerView()
        initFABButton()
        collectNotes()
    }

    /**
     * Observe note from the viewModel and updates the adapter.
     */
    fun collectNotes() {
        viewModel.notes.observe(this){ notes ->
            notesAdapter.updateNotes(notes)}
    }



    /**
     * Initializes the FAB button.
     */
    private fun initFABButton() {
        binding.btnAdd.setOnClickListener {
            MaterialAlertDialogBuilder(this).apply {
                setTitle(R.string.coming_soon)
                setMessage(R.string.not_available_yet)
                setPositiveButton(android.R.string.ok, null)
            }.show()
        }
    }

    /**
     * Initializes the RecyclerView.
     */
    private fun initRecyclerView() {
        with(binding.recycler) {
            addItemDecoration(
                NoteItemDecoration(
                    resources.getDimensionPixelSize(R.dimen.default_margin),
                    resources.getInteger(R.integer.span_count)
                )
            )

            adapter = notesAdapter
        }

    }

}
