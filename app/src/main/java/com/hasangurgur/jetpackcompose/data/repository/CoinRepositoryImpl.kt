package com.hasangurgur.jetpackcompose.data.repository

import com.hasangurgur.jetpackcompose.data.remote.CoinPaprikaApi
import com.hasangurgur.jetpackcompose.data.remote.dto.CoinDetailDto
import com.hasangurgur.jetpackcompose.data.remote.dto.CoinDto
import com.hasangurgur.jetpackcompose.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: CoinPaprikaApi
) : CoinRepository {
    override suspend fun getCoins(): List<CoinDto> {
        return api.getCoins()
    }

    override suspend fun getCoinnById(coinId: String): CoinDetailDto {
        return api.getCoinById(coinId)
    }
}