package com.habiba.data.di

import android.util.Log
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.habiba.data.dataSource.remote.service.ApiConstants
import com.habiba.data.dataSource.remote.service.PlantRemoteService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides @Singleton
    fun provideGson(): Gson = GsonBuilder().create()

    @Provides @Singleton
    fun provideRequestLogger(): Interceptor = Interceptor { chain ->
        val req = chain.request()
        Log.d("NETworkurl", "➡️ ${req.method} ${req.url}")
        chain.proceed(req)
    }

    @Provides @Singleton
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor =
        HttpLoggingInterceptor { msg -> Log.d("NETworkbody", msg) }
            .apply { level = HttpLoggingInterceptor.Level.BODY }

    @Provides @Singleton
    fun provideOkHttpClient(
        requestLogger: Interceptor,
        httpLogging: HttpLoggingInterceptor
    ): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(requestLogger)
            .addInterceptor(httpLogging)
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true)
            .build()

    @Provides
    @Singleton
    fun provideRetrofit(
        gson: Gson,
        okHttpClient: OkHttpClient
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

    @Provides
    @Singleton
    fun providePlantRemoteService(retrofit: Retrofit): PlantRemoteService =
        retrofit.create(PlantRemoteService::class.java)
}
