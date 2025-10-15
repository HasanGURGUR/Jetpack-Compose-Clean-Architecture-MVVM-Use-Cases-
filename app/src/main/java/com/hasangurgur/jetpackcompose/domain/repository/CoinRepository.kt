package com.hasangurgur.jetpackcompose.domain.repository

import com.hasangurgur.jetpackcompose.data.remote.dto.CoinDetailDto
import com.hasangurgur.jetpackcompose.data.remote.dto.CoinDto

interface CoinRepository {

    suspend fun  getCoins() : List<CoinDto>

    suspend fun getCoinnById(coinId : String) : CoinDetailDto
}