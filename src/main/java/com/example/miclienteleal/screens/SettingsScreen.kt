package com.example.miclienteleal.screens

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Animation
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Contrast
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miclienteleal.changeAppLanguage
import com.example.miclienteleal.destinations
import com.example.miclienteleal.R
import com.example.miclienteleal.ui.theme.ThemeMode

@Preview (showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(

    currentTheme: ThemeMode = ThemeMode.SYSTEM,
    onThemeChange: (ThemeMode) -> Unit = {},
    onNavigate: (String) -> Unit = {}
) {
    var showThemeDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }

    val activeTag = AppCompatDelegate.getApplicationLocales().toLanguageTags().lowercase()
    var selectedLanguage by remember(activeTag) {
        mutableStateOf (if (activeTag.startsWith("en")) "en" else "es"
        )
    }
    val currentLanguage = if (selectedLanguage.startsWith("en")) "English" else "Español"

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ){

        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            //Configuración de perfil
            Text(
                text = stringResource(R.string.sect_profile),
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
                Column {
                    AndroidInfoTile(
                        icon = Icons.Default.Person,
                        title = stringResource(R.string.your_info),
                        value = stringResource(R.string.info_yourInfo),
                        onClick = {
                            onNavigate(destinations.MODIFY_PROFILE)
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            //Configuración de apariencia
            Text(
                text = stringResource(R.string.sect_appeareance),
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
                Column {
                    AndroidInfoTile(
                        icon = Icons.Default.Brush,
                        title = stringResource(R.string.change_theme),
                        value = when (currentTheme) {
                            ThemeMode.LIGHT -> stringResource(R.string.theme_light)
                            ThemeMode.SUNSET -> stringResource(R.string.theme_day)
                            ThemeMode.DARK -> stringResource(R.string.theme_night)
                            ThemeMode.SYSTEM -> stringResource(R.string.theme_system1)
                            ThemeMode.DYNAMIC -> stringResource(R.string.theme_system2)
                        },
                        onClick = { showThemeDialog = true }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )

                    AndroidInfoTile(
                        icon = Icons.Default.Translate,
                        title = stringResource(R.string.change_language),
                        value = stringResource(R.string.info_language),
                        onClick = { showLanguageDialog = true }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )

                    AndroidInfoTile(
                        icon = Icons.Default.Animation,
                        title = stringResource(R.string.movement),
                        value = stringResource(R.string.info_movement),
                        onClick = { }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )

                    AndroidInfoTile(
                        icon = Icons.Default.Star,
                        title = stringResource(R.string.star_seal),
                        value = stringResource(R.string.info_seal),
                        onClick = { }
                    )
                }
            }

            if (showThemeDialog) {
                ThemeSelectionDialog(
                    currentTheme = currentTheme,
                    onThemeSelected = { newTheme ->
                        onThemeChange(newTheme)
                        showThemeDialog = false
                    },
                    onDismissRequest = { showThemeDialog = false }
                )
            }
            if (showLanguageDialog){
                AlertDialog(
                    onDismissRequest = { showLanguageDialog = false },
                    title = { Text(stringResource(R.string.select_language)) },
                    text = {
                        Column {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedLanguage = "es"
                                        changeAppLanguage("es")
                                        showLanguageDialog = false
                                    }
                                    .padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                RadioButton(
                                    selected = selectedLanguage == "es",
                                    onClick = {
                                        selectedLanguage = "es"
                                        changeAppLanguage("es")
                                        showLanguageDialog = false
                                    }
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(stringResource(R.string.lang_sp))
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedLanguage = "en"
                                        changeAppLanguage("en")
                                        showLanguageDialog = false
                                    }
                                    .padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                RadioButton(
                                    selected = selectedLanguage=="en",
                                    onClick = {
                                        selectedLanguage ="en"
                                        changeAppLanguage("en")
                                        showLanguageDialog = false
                                    }
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(stringResource(R.string.lang_en))
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showLanguageDialog = false}) {
                            Text("Cancelar")
                        }
                    }
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            //Configuración de Notificaciones
            Text(
                text = stringResource(R.string.sect_sounds),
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
                Column {
                    AndroidInfoTile(
                        icon = Icons.Default.Notifications,
                        title = stringResource(R.string.notifications),
                        value = stringResource(R.string.info_noti),
                        onClick = { }
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            //Configuración de accesibilidad
            Text(
                text = stringResource(R.string.sect_accesibility),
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
                Column {
                    AndroidInfoTile(
                        icon = Icons.Default.Contrast,
                        title = stringResource(R.string.contrast),
                        value = stringResource(R.string.info_contrast),
                        onClick = { }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )

                    AndroidInfoTile(
                        icon = Icons.Default.ZoomIn,
                        title = stringResource(R.string.zoom),
                        value = stringResource(R.string.info_zoom),
                        onClick = { }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )

                    AndroidInfoTile(
                        icon = Icons.Default.RemoveRedEye,
                        title = stringResource(R.string.daltonism),
                        value = stringResource(R.string.info_daltonism),
                        onClick = { }
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            //Configuración adicional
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
                Column {
                    AndroidInfoTile(
                        icon = Icons.Default.Info,
                        title = stringResource(R.string.more_info),
                        value = stringResource(R.string.info_more_info),
                        onClick = {
                            onNavigate(destinations.ABOUT)
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ThemeSelectionDialog(
    currentTheme: ThemeMode = ThemeMode.SYSTEM,
    onThemeSelected: (ThemeMode) -> Unit = {},
    onDismissRequest: () -> Unit
) {
    var tempTheme by remember { mutableStateOf(currentTheme) }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = {
            Text(
                text = stringResource(R.string.select_theme) + ":",
                style = MaterialTheme.typography.titleLarge)
        },
        text = {
            Column{
                ThemeOptionRow(
                    text = stringResource(R.string.theme_light),
                    selected = tempTheme == ThemeMode.LIGHT,
                    onClick = { tempTheme = ThemeMode.LIGHT }
                )
                ThemeOptionRow(
                    text = stringResource(R.string.theme_day),
                    selected = tempTheme == ThemeMode.SUNSET,
                    onClick = { tempTheme = ThemeMode.SUNSET }
                )
                ThemeOptionRow(
                    text = stringResource(R.string.theme_night),
                    selected = tempTheme == ThemeMode.DARK,
                    onClick = { tempTheme = ThemeMode.DARK }
                )
                ThemeOptionRow(
                    text = stringResource(R.string.theme_system1),
                    selected = tempTheme == ThemeMode.SYSTEM,
                    onClick = { tempTheme = ThemeMode.SYSTEM }
                )
                ThemeOptionRow(
                    text = stringResource(R.string.theme_system2),
                    selected = tempTheme == ThemeMode.DYNAMIC,
                    onClick = { tempTheme = ThemeMode.DYNAMIC }
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onThemeSelected(tempTheme)
                    onDismissRequest()
                }
            ) {
                Text(stringResource(R.string.btn_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text(stringResource(R.string.btn_cancel1))
            }
        }
    )
}

@Composable
private fun ThemeOptionRow(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}