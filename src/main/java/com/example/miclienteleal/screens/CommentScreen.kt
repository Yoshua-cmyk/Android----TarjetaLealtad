package com.example.miclienteleal.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Comment
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miclienteleal.R
import com.example.miclienteleal.ui.theme.ThemeMode
import java.net.URL

@Preview(showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackScreen(
    currentTheme: ThemeMode = ThemeMode.SYSTEM,
    onThemeChange: (ThemeMode) -> Unit = {}
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        val scrollState = rememberScrollState()
        val haptic = LocalHapticFeedback.current

        // Option translation text
        val opSelect = stringResource(R.string.op_select)
        val opGen = stringResource(R.string.op_opgen)
        val opSuggest = stringResource(R.string.op_opsuggest)
        val opProb = stringResource(R.string.op_opprob)

        // Functionalities
        var usrFeedback by remember { mutableStateOf("") }
        var selectedOptionText by remember { mutableStateOf(opSelect) }
        var expanded by remember { mutableStateOf(false) }

        // Character feedback counter
        val maxChars = 500
        val remainingChars = (maxChars-usrFeedback.length).coerceAtLeast(0)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.weight(1f)
                ) {
                    // --- Envío de comentarios desde la app
                    Text(
                        text = stringResource(R.string.btn_feedback),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                    )

                    
                    OutlinedTextField(
                        value = usrFeedback,
                        onValueChange = { newText ->
                            if (newText.length<= maxChars){
                                usrFeedback = newText
                                haptic.performHapticFeedback((HapticFeedbackType.LongPress))
                            }
                        },
                        label = { Text(stringResource(R.string.fd_write)+"...") },
                        shape = RoundedCornerShape(12.dp),
                        leadingIcon = {
                            Icon(Icons.Default.Comment, contentDescription = null)
                        },
                        singleLine = false,
                        minLines = 1,
                        maxLines = 5,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            capitalization = KeyboardCapitalization.Sentences
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(
                            text = "$remainingChars rest.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Spacer(modifier = Modifier.height(15.dp))
                    Text(
                        text = stringResource(R.string.fd_option),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                    )
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = it },
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        OutlinedTextField(
                            value = selectedOptionText,
                            onValueChange = {},
                            readOnly = true,
                            shape = RoundedCornerShape(12.dp),
                            leadingIcon = {

                                val selectedIcon = when (selectedOptionText) {
                                    opSelect -> Icons.Default.Checklist
                                    opGen -> Icons.Default.Dashboard
                                    opSuggest -> Icons.Default.Lightbulb
                                    opProb -> Icons.Default.BugReport
                                    else -> Icons.Default.Checklist
                                }

                                Icon(selectedIcon, contentDescription = null)
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            modifier = Modifier
                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text(opSelect) },
                                onClick = {
                                    expanded = false
                                    selectedOptionText = opSelect
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.Checklist, contentDescription = null)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(opGen) },
                                onClick = {
                                    expanded = false
                                    selectedOptionText = opGen
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.Dashboard, contentDescription = null)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(opSuggest) },
                                onClick = {
                                    expanded = false
                                    selectedOptionText = opSuggest
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.Lightbulb, contentDescription = null)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text(opProb) },
                                onClick = {
                                    expanded = false
                                    selectedOptionText = opProb
                                },
                                leadingIcon = {
                                    Icon(Icons.Default.BugReport, contentDescription = null)
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    val isFormatValid =
                        usrFeedback.isNotBlank() &&
                                selectedOptionText.isNotBlank() &&
                                selectedOptionText != "Selecciona una opción..."

                    Button(
                        onClick = {},
                        enabled = isFormatValid,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )

                    ) {
                        Text(
                            text = stringResource(R.string.btn_feedback),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Spacer(modifier = Modifier.height(50.dp))

                    //--Envío de comentarios desde la tienda
                    Text(
                        text = stringResource(R.string.sect_more),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                    )
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        )
                    ) {
                        AndroidInfoTile(
                            icon = Icons.Default.LocalMall,
                            title = stringResource(R.string.fd_openstore),
                            value = stringResource(R.string.fd_infostore),
                            onClick = { }
                        )

                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                        )

                        //Abrir donativo
                        fun openWeb(context: Context, url: String) {
                            try {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(context, "Error al abrir el enlace", Toast.LENGTH_SHORT).show()
                            }
                        }
                        val context = LocalContext.current

                        AndroidInfoTile(
                            icon = Icons.Default.Payments,
                            title = stringResource(R.string.fd_openlink),
                            value = stringResource(R.string.fd_infolink),
                            onClick = {
                                openWeb(context = context,"https://linktr.ee/ayogurth_dev")
                            }
                        )
                    }
                }
            }
        }
    }
}
