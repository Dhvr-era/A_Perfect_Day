package com.example.thenotes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.thenotes.viewmodel.NoteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    viewModel: NoteViewModel,
    noteId: Int?,
    onSave: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var points by remember { mutableStateOf("10") }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val isEditing = noteId != null && noteId > 0

    // Load existing note if editing
    LaunchedEffect(noteId) {
        if (isEditing) {
            viewModel.loadNote(noteId!!)
        } else {
            viewModel.clearCurrentNote()
        }
    }

    val currentNote by viewModel.currentNote.collectAsState()

    // Update fields when note loads
    LaunchedEffect(currentNote) {
        currentNote?.let {
            title = it.title
            content = it.content
            points = it.points.toString()
        }
    }

    // Delete confirmation dialog
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(stringResource(com.example.thenotes.R.string.confirm_delete_title)) },
            text = { Text(stringResource(com.example.thenotes.R.string.confirm_delete_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        currentNote?.let { viewModel.deleteNote(it) }
                        showDeleteDialog = false
                        onSave()
                    }
                ) {
                    Text(
                        text = stringResource(com.example.thenotes.R.string.delete),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text(stringResource(com.example.thenotes.R.string.cancel))
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        if (isEditing) stringResource(com.example.thenotes.R.string.edit_task) 
                        else stringResource(com.example.thenotes.R.string.new_task)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(com.example.thenotes.R.string.back)
                        )
                    }
                },
                actions = {
                    if (isEditing) {
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = stringResource(com.example.thenotes.R.string.delete_task),
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Title input
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text(stringResource(com.example.thenotes.R.string.title_hint)) },
                placeholder = { Text(stringResource(com.example.thenotes.R.string.title_hint)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Points input
            OutlinedTextField(
                value = points,
                onValueChange = { newValue ->
                    // Only allow digits
                    if (newValue.isEmpty() || newValue.all { it.isDigit() }) {
                        points = newValue
                    }
                },
                label = { Text(stringResource(com.example.thenotes.R.string.total_points)) },
                placeholder = { Text("10") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                supportingText = {
                    Text(stringResource(com.example.thenotes.R.string.points_support))
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Content input (optional notes)
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text(stringResource(com.example.thenotes.R.string.note_hint)) },
                placeholder = { Text(stringResource(com.example.thenotes.R.string.note_hint)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Save button
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        val pointsValue = points.toIntOrNull() ?: 10
                        viewModel.saveNote(title.trim(), content.trim(), pointsValue)
                        onSave()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = if (isEditing) stringResource(com.example.thenotes.R.string.update_task)
                    else stringResource(com.example.thenotes.R.string.save_task),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
