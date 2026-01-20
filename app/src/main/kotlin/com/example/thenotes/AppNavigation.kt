package com.example.thenotes

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.thenotes.ui.screens.AddEditNoteScreen
import com.example.thenotes.ui.screens.NoteListScreen
import com.example.thenotes.viewmodel.NoteViewModel

sealed class Screen(val route: String) {
    object NoteList : Screen("note_list")
    object AddEditNote : Screen("add_edit_note/{noteId}") {
        fun createRoute(noteId: Int = 0) = "add_edit_note/$noteId"
    }
}

@Composable
fun NoteAppNavigation(viewModel: NoteViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.NoteList.route
    ) {
        composable(Screen.NoteList.route) {
            NoteListScreen(
                viewModel = viewModel,
                onNoteClick = { note ->
                    navController.navigate(Screen.AddEditNote.createRoute(note.id))
                },
                onAddClick = {
                    viewModel.clearCurrentNote()
                    navController.navigate(Screen.AddEditNote.createRoute(0))
                }
            )
        }

        composable(
            route = Screen.AddEditNote.route,
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
            AddEditNoteScreen(
                viewModel = viewModel,
                noteId = if (noteId > 0) noteId else null,
                onSave = {
                    navController.popBackStack()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
