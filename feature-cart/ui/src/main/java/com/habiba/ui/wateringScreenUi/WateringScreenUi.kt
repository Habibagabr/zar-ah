package com.habiba.ui.caringScreenUi

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.habiba.domain.model.CaringData
import com.habiba.ui.wateringScreenViewModel.CaringScreenEvents
import com.habiba.ui.wateringScreenViewModel.CaringScreenState

@Composable
fun WateringScreenUi(
    state: CaringScreenState,
    onEvent: (CaringScreenEvents) -> Unit,
) {

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            state.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            state.error != null -> {
                Text(
                    text = state.error ?: "Unexpected error",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            else -> {
                CaringList(caringItems = state.caringItems)
            }
        }
    }
}

@Composable
fun CaringList(caringItems: List<CaringData>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(caringItems) { item ->
            CaringItemCard(item)
        }
    }
}

@Composable
fun CaringItemCard(item: CaringData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Plant: ${item.plantName}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Care Date: ${item.wateringAmount}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Notes: ${item.fertFrequencyDays ?: "No notes"}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
