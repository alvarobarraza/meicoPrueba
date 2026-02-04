package com.example.pruebatecnica.ui.view

import android.graphics.Color
import android.provider.CalendarContract
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pruebatecnica.data.CoreBankRepositoryImpl
import com.example.pruebatecnica.data.PromoBankRepositoryImpl
import com.example.pruebatecnica.domain.useCase.GetCoreBankUseCase
import com.example.pruebatecnica.domain.useCase.GetPromoBankUseCase
import com.example.pruebatecnica.ui.vm.BankVm
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BankUiScreen(modifier: Modifier = Modifier) {

    val vm = BankVm(
        GetCoreBankUseCase(
            CoreBankRepositoryImpl()
        ),
        GetPromoBankUseCase(
            PromoBankRepositoryImpl()
        )
    )

    val uiState by vm.ui.collectAsState()

    LaunchedEffect(Unit) {
        delay(1000)
        vm.getCoreBank()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Prueba Tecnica")
                }
            )
        }
    ) { p ->

        Column(
            modifier
                .fillMaxSize()
                .padding(p)
                .padding(horizontal = 16.dp)
        ) {

            when {
                uiState.isLoadingCoreBank -> {
                    Text("Cargando...", color = androidx.compose.ui.graphics.Color(Color.BLACK))
                }

                uiState.error.isNotEmpty() -> {
                    Text(text = uiState.error)
                }

                uiState.coreBank != null -> {
                    Card {
                        Box(
                            Modifier
                                .padding(16.dp)
                        ) {
                            Column {
                                Text("Id Cuenta: ${uiState.coreBank!!.accountId}")
                                Spacer(modifier = Modifier.height(16.dp))
                                Row {
                                    Text("Monto: ${uiState.coreBank!!.amount}")
                                    Spacer(modifier = Modifier.weight(1f))
                                    Text("Status: ${uiState.coreBank!!.status}")
                                }
                            }
                        }
                    }
                }


            }


        }


    }


}