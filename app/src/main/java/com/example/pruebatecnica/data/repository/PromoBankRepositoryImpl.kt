package com.example.pruebatecnica.data.repository

import com.example.pruebatecnica.data.model.PromoBankDto
import com.example.pruebatecnica.domain.repository.PromoBankRepository
import kotlinx.coroutines.delay
import java.io.IOException
import kotlin.random.Random

class PromoBankRepositoryImpl(): PromoBankRepository {
    override suspend fun getPromoBankData(): List<PromoBankDto> {
        delay(1400)

        val roll = Random.nextInt(100)
        if (roll < 35) throw IOException("HTTP 500")
        if (roll in 35..45) throw IOException("Timeout")

        return listOf(
            PromoBankDto("1", "https://co.tiendasishop.com/cdn/shop/files/iPhone-14-promo-julio-2-mobile.webp?v=1719949315&width=750", "/details"),
            PromoBankDto("2", "https://www.clevercel.co/cdn/shop/files/BANNER_PROMO_A05_HOME_CLEVERSALE_MOBILE.webp?v=1769780500&width=3000", "/details"),
            PromoBankDto("3", "https://macstore.com.pa/cdn/shop/files/BANNERS_SV_iPhone_15_Mobile.png?v=1770234286&width=750", "/details"),
        )
    }
}