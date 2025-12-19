package com.example.simplenotes

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.room.Room
import com.example.simplenotes.data.NoteDatabase
import com.example.simplenotes.ui.edit.AddEditNoteScreen
import com.example.simplenotes.ui.notes.NotesListScreen
import com.example.simplenotes.viewmodel.NoteViewModel

object Destinations {
    const val NOTES_LIST_ROUTE = "notes_list"
    const val ADD_EDIT_NOTE_ROUTE = "add_edit_note"
    const val NOTE_ID_KEY = "noteId"
}

@Composable
fun AppNav() {
    val context = LocalContext.current
    val db = remember {
        Room.databaseBuilder(
            context,
            NoteDatabase::class.java,
            "notes_db"
        ).build()
    }
    val noteDao = db.noteDao()
    val noteViewModel: NoteViewModel = viewModel(factory = NoteViewModelFactory(noteDao))

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Destinations.NOTES_LIST_ROUTE) {
        composable(Destinations.NOTES_LIST_ROUTE) {
            NotesListScreen(
                onNavigateToAddEdit = { noteId ->
                    navController.navigate("${Destinations.ADD_EDIT_NOTE_ROUTE}/${noteId ?: 0}")
                },
                viewModel = noteViewModel
            )
        }
        composable(
            route = "${Destinations.ADD_EDIT_NOTE_ROUTE}/{${Destinations.NOTE_ID_KEY}}",
            arguments = listOf(navArgument(Destinations.NOTE_ID_KEY) { type = NavType.IntType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt(Destinations.NOTE_ID_KEY)
            AddEditNoteScreen(
                noteId = if (noteId == 0) null else noteId,
                onBack = { navController.popBackStack() },
                viewModel = noteViewModel
            )
        }
    }
}
