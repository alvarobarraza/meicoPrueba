package com.example.pruebatecnica.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebatecnica.domain.section.DashboardSection
import com.example.pruebatecnica.ui.state.BankUiState
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BankVm(
    sections: List<DashboardSection>
) : ViewModel() {

    private val ordered = sections.sortedBy { it.order }

    private val _ui = kotlinx.coroutines.flow.MutableStateFlow(
        BankUiState(
            orderedSectionKeys = ordered.map { it.key },
            sectionItems = ordered.associate { it.key to it.placeholders() }
        )
    )
    val ui = _ui.asStateFlow()

    fun load() {
        ordered.forEach { section ->
            viewModelScope.launch {
                val items = section.load()
                _ui.value = _ui.value.copy(
                    sectionItems = _ui.value.sectionItems.toMutableMap().apply {
                        put(section.key, items)
                    }
                )
            }

        }
    }

    fun refresh() {
        _ui.value = BankUiState(
            orderedSectionKeys = ordered.map { it.key },
            sectionItems = ordered.associate { it.key to it.placeholders() }
        )
        load()
    }

}