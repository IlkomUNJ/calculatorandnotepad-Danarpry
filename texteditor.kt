package com.example.miapigos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.UUID

@Composable
fun TextEditorApp(
    initialNote: Note? = null,
    onBack: () -> Unit = {},
    onSave: (Note) -> Unit
) {
    var title by remember { mutableStateOf(initialNote?.title ?: "") }
    var textState by remember { mutableStateOf(TextFieldValue(initialNote?.content ?: "")) }

    var isBold by remember { mutableStateOf(false) }
    var isItalic by remember { mutableStateOf(false) }
    var fontSize by remember { mutableStateOf(18.sp) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        AppNavbar(title = "Text Editor", onBack = onBack)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Judul") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        BasicTextField(
            value = textState,
            onValueChange = { newValue ->
                textState = newValue
            },
            textStyle = LocalTextStyle.current.copy(
                fontSize = fontSize,
                fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
                fontStyle = if (isItalic) FontStyle.Italic else FontStyle.Normal
            ),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(8.dp)
        )

        Divider()

        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { isBold = !isBold },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isBold) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Text("B", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { isItalic = !isItalic },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isItalic) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Text("I", fontStyle = FontStyle.Italic)
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = {
                    if (fontSize.value > 8f) fontSize = (fontSize.value - 2f).sp
                }) {
                    Text("A-")
                }

                Button(onClick = {
                    if (fontSize.value < 72f) fontSize = (fontSize.value + 2f).sp
                }) {
                    Text("A+")
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val newNote = Note(
                    id = initialNote?.id ?: UUID.randomUUID().toString(),
                    title = title,
                    content = textState.text,
                    timestamp = System.currentTimeMillis()
                )
                onSave(newNote)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan")
        }
    }
}