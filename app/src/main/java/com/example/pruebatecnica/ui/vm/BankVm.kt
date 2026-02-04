package com.example.pruebatecnica.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebatecnica.domain.useCase.GetCoreBankUseCase
import com.example.pruebatecnica.domain.useCase.GetPromoBankUseCase
import com.example.pruebatecnica.ui.state.BankUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BankVm(
    private val getCoreBankUseCase: GetCoreBankUseCase,
    private val getPromoBankUseCase: GetPromoBankUseCase
): ViewModel() {

    private val _ui = MutableStateFlow(BankUiState())
    val ui = _ui.asStateFlow()

    fun getCoreBank(){

        viewModelScope.launch {

            _ui.value = _ui.value.copy(isLoadingCoreBank = true, coreBank = null)

            try {
                val coreBank = getCoreBankUseCase() //llamo la data
                _ui.value = _ui.value.copy(isLoadingCoreBank = false, coreBank = coreBank)
            } catch (e: Exception) {
                _ui.value = _ui.value.copy(isLoadingCoreBank = false, error = e.message ?: "Error al traer los datos")
            } finally {
                _ui.value = _ui.value.copy(isLoadingCoreBank = false, error = "")
            }

        }

    }

    fun getPromoBank() {
        viewModelScope.launch {

            _ui.value = _ui.value.copy(isLoadingCoreBank = true, coreBank = null)

            try {
                val coreBank = getCoreBankUseCase() //llamo la data
                _ui.value = _ui.value.copy(isLoadingCoreBank = false, coreBank = coreBank)
            } catch (e: Exception) {
                _ui.value = _ui.value.copy(isLoadingCoreBank = false, error = e.message ?: "Error al traer los datos")
            } finally {
                _ui.value = _ui.value.copy(isLoadingCoreBank = false, error = "")
            }

        }
    }


}