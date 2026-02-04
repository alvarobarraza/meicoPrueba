package com.example.pruebatecnica.ui.state

import com.example.pruebatecnica.domain.model.CoreBank
import com.example.pruebatecnica.domain.model.PromoBank

data class BankUiState (
    val isLoadingCoreBank: Boolean = false,
    val coreBank: CoreBank? = null,
    val error: String = "",

    val isLoadingPromoBank: Boolean = false,
    val promoBank: List<PromoBank>? = null,
    val errorPromoBank: String = ""

)