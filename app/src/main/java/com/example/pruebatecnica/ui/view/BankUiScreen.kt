package com.example.pruebatecnica.ui.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pruebatecnica.ui.render.RendererRegistry
import com.example.pruebatecnica.ui.vm.BankVm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BankUiScreen(
    vm: BankVm,
    registry: RendererRegistry
) {
    val ui by vm.ui.collectAsState()

    LaunchedEffect(Unit) { vm.load() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Prueba Técnica") },
                actions = {
                    IconButton(
                        onClick = { vm.refresh() }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = "Refrescar"
                        )
                    }
                }
            )
        }
    ) { p ->
        Column(
            Modifier
                .padding(p)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            val statusText = when {
                ui.isAllLoaded -> "UI Completa"
                ui.isPartial -> "Cargando... (${ui.loadedSections}/${ui.totalSections}) • Ui Parcial"
                else -> "Cargando..."
            }
            Text(statusText)
            Spacer(Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(ui.feed, key = { it.id }) { item ->
                    registry.RenderItem(item)
                }
            }
        }
    }
}