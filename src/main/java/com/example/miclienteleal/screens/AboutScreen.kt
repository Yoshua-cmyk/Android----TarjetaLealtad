package com.example.miclienteleal.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.miclienteleal.R
import com.example.miclienteleal.ui.theme.ThemeMode
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.math.roundToInt

@Preview(showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    currentTheme: ThemeMode = ThemeMode.SYSTEM,
    onThemeChange: (ThemeMode) -> Unit = {},
    onNormalClick: () -> Unit,
    onUnlockEaster: () -> Unit,
    modifier: Modifier = Modifier
){
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ){
        val scrollState = rememberScrollState()
        val haptic = LocalHapticFeedback.current

        var isPressed by remember { mutableStateOf(false) }
        var armedByHold  by remember { mutableStateOf(false) }
        var pressStartTime  by remember { mutableStateOf(0L) }
        var dragOffsetX  by remember { mutableFloatStateOf(0f) }
        var unlockedInGesture  by remember { mutableStateOf(false) }

        LaunchedEffect(isPressed) {
            if (!isPressed) {
                armedByHold = false
                dragOffsetX = 0f
                unlockedInGesture = false
                return@LaunchedEffect
            }

            delay(3_000L)
            if (isPressed && !unlockedInGesture) {
                armedByHold = true
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            }

            delay(2_000L)
            if (isPressed && !unlockedInGesture) {
                armedByHold = false
            }
        }

        val containerColor by animateColorAsState(
            targetValue = if (armedByHold){
                MaterialTheme.colorScheme.tertiaryContainer
            } else {
                MaterialTheme.colorScheme.primaryContainer
            },
            animationSpec = tween(durationMillis = 250),
            label = "secret_button_color"
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center
            ){}
            Text(
                text = "App Name Here",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(R.string.tx_version) + ": " + "1.0 | 2026",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.inverseSurface
            )
            Box(
                modifier = modifier
                    .offset() { IntOffset(dragOffsetX.roundToInt(), 0) }
                    .pointerInput(Unit) {
                        awaitPointerEventScope {
                            while (true) {
                                val down = awaitPointerEvent().changes.firstOrNull { it.pressed }
                                if (down != null && !isPressed) {
                                    isPressed = true
                                    pressStartTime = System.currentTimeMillis()
                                    unlockedInGesture = false
                                }

                                val event = awaitPointerEvent()
                                val current = event.changes.firstOrNull()

                                if (isPressed && current != null && current.pressed) {
                                    val deltaX = current.position.x - current.previousPosition.x
                                    dragOffsetX = (dragOffsetX + deltaX).coerceIn(-96f, 96f)

                                    val elapsed = System.currentTimeMillis() - pressStartTime
                                    val slidEnough = abs(dragOffsetX) >= 56f

                                    if (armedByHold && elapsed < 5_000L && slidEnough && !unlockedInGesture) {
                                        unlockedInGesture = true
                                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                        onUnlockEaster()
                                    }
                                } else if (isPressed) {
                                    val elapsed = System.currentTimeMillis() - pressStartTime
                                    val wasTap = elapsed < 400L && abs(dragOffsetX) < 16f
                                    isPressed = false
                                    if (wasTap && !unlockedInGesture) {
                                        onNormalClick()
                                    }
                                }
                            }
                        }
                    }
            )
            {
                OutlinedButton(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = containerColor,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                ) {
                    Text(stringResource(R.string.btn_getupdates))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Column {
                    AndroidInfoTile(
                        icon = Icons.Default.LibraryBooks,
                        title = "Legal",
                        value = stringResource(R.string.info_legal),
                        onClick = { }
                    )
                }
            }
        }
    }
}