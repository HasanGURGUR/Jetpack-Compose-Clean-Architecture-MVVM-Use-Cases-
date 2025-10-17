package com.hasangurgur.jetpackcompose.di

import com.hasangurgur.jetpackcompose.common.Constants
import com.hasangurgur.jetpackcompose.data.remote.CoinPaprikaApi
import com.hasangurgur.jetpackcompose.data.repository.CoinRepositoryImpl
import com.hasangurgur.jetpackcompose.domain.repository.CoinRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePaprikaApi() : CoinPaprikaApi {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CoinPaprikaApi::class.java)
    }


    @Provides
    @Singleton
    fun providesCoinRepository(api :CoinPaprikaApi) : CoinRepository{
        return CoinRepositoryImpl(api)
    }
}