package com.sherov.pz8.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sherov.pz8.ui.theme.Pz8Theme
import kotlinx.coroutines.delay
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")
private val dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.forLanguageTag("ru"))

/** Время в виде 09:05:07: по два знака на часы, минуты и секунды. */
fun formatTime(dateTime: LocalDateTime): String = dateTime.format(timeFormatter)

/** Дата в виде «9 декабря 2026»: месяц словом, год из четырёх цифр. */
fun formatDate(dateTime: LocalDateTime): String = dateTime.format(dateFormatter)

@Composable
fun ClockScreen() {
    var now by remember { mutableStateOf(LocalDateTime.now()) }

    // Раз в секунду берём новое время; ждём ровно до начала следующей секунды, чтобы не было пропусков
    LaunchedEffect(Unit) {
        while (true) {
            now = LocalDateTime.now()
            delay(1000 - System.currentTimeMillis() % 1000)
        }
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            InfoCard(title = "Текущее время", value = formatTime(now), isClock = true)
            InfoCard(title = "Сегодня", value = formatDate(now), isClock = false)
        }
    }
}

/** Карточка с подписью и значением: одна для часов, вторая для даты. */
@Composable
private fun InfoCard(title: String, value: String, isClock: Boolean) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = value,
                style = if (isClock) MaterialTheme.typography.displayLarge
                else MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ClockScreenPreview() {
    Pz8Theme { ClockScreen() }
}
