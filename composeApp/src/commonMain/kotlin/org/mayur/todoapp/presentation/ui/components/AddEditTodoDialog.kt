package org.mayur.todoapp.presentation.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.mayur.todoapp.domain.model.Todo

@Composable
@Preview
fun Preview(){
    AddEditTodoDialog(
        todo = Todo(
            id = "1",
            title = "Sample Todo",
            isCompleted = false,
            description = " ",
            createdAt = 123
        ),
        onDismiss = {},
        onSave = { _, _ -> }
    )
}

@Composable
fun AddEditTodoDialog(
    todo: Todo?,
    onDismiss: () -> Unit,
    onSave: (title: String, description: String) -> Unit
){
    var title by remember { mutableStateOf(todo?.title ?: "") }
    var description by remember { mutableStateOf(todo?.description ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = if (todo == null) "Add Todo" else "Edit Todo") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = {title = it},
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )
            }
        },

        confirmButton = {
            TextButton(
                onClick = {
                    if(title.isNotBlank()){
                        onSave(title, description)
                    }
                }
            ){
                Text("Save")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }

    )
}