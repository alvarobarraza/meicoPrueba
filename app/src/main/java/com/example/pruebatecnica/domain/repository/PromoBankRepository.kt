package com.example.pruebatecnica.domain.repository

import com.example.pruebatecnica.domain.model.PromoBank

interface PromoBankRepository {
    fun getPromoBankData(): List<PromoBank>
}