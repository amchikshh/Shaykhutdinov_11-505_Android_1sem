package com.example.android_1sem

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private const val SORT_ALPHABETICAL = "alphabetical"
private const val SORT_ID = "id"
private const val SORT_DATE = "date"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen() {
    val games = remember { GamesRepository().games }
    val context = LocalContext.current
    val preferencesManager = remember { PreferencesManager(context) }
    var sortType by remember { mutableStateOf(preferencesManager.getSortType()) }
    var showSortSheet by remember { mutableStateOf(false) }

    val sortedGames = when (sortType) {
        SORT_ID -> games.sortedBy { it.id }
        SORT_DATE -> games.sortedByDescending { it.date }
        else -> games.sortedBy { it.title.lowercase() }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Text(
                text = "Мои игры",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(20.dp)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showSortSheet = true },
            ) { Text("Сортировка") }
        }
    ) { paddingValues ->
        key(sortType) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
                    bottom = 88.dp
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(
                    items = sortedGames,
                    key = { game -> game.id }
                ) { game ->
                    GameItem(game)
                }
            }
        }
    }

    if (showSortSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSortSheet = false }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Сортировка",
                    style = MaterialTheme.typography.titleLarge
                )

                SortOption(
                    title = "По алфавиту",
                    selected = sortType == SORT_ALPHABETICAL,
                    onClick = {
                        sortType = SORT_ALPHABETICAL
                        preferencesManager.saveSortType(sortType)
                        showSortSheet = false
                    }
                )

                SortOption(
                    title = "По ID",
                    selected = sortType == SORT_ID,
                    onClick = {
                        sortType = SORT_ID
                        preferencesManager.saveSortType(sortType)
                        showSortSheet = false
                    }
                )

                SortOption(
                    title = "По дате (сначала новые)",
                    selected = sortType == SORT_DATE,
                    onClick = {
                        sortType = SORT_DATE
                        preferencesManager.saveSortType(sortType)
                        showSortSheet = false
                    }
                )
            }
        }
    }
}

@Composable
private fun SortOption(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = if (selected) "Выбрано $title" else title,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
private fun GameItem(game: Game) {
    val date = LocalDate.ofEpochDay(game.date)
        .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = game.title,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "ID: ${game.id}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Дата выхода: $date",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}