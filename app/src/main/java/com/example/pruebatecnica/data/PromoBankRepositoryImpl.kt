package com.example.pruebatecnica.data

import com.example.pruebatecnica.domain.model.PromoBank
import com.example.pruebatecnica.domain.repository.PromoBankRepository

class PromoBankRepositoryImpl(): PromoBankRepository {
    override fun getPromoBankData(): List<PromoBank> {
        return listOf(
            PromoBank("1", "https://definicion.com/wp-content/uploads/2022/09/imagen.jpg", "/details"),
            PromoBank("2", "https://marketing4ecommerce.co/wp-content/uploads/2019/09/imagen-vectorial-compressor.jpg", "/details"),
        )
    }
}