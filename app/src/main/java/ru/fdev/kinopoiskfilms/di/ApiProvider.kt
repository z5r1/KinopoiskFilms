package ru.fdev.kinopoiskfilms.di

import android.content.Context
import com.chuckerteam.chucker.api.ChuckerCollector
import com.chuckerteam.chucker.api.ChuckerInterceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.fdev.kinopoiskfilms.data.api.FilmsApi

class ApiProvider(applicationContext: Context) {
    companion object {
        private const val BASE_URL = "https://kinopoiskapiunofficial.tech/"
        private const val API_KEY = "e30ffed0-76ab-4dd6-b41f-4c9da2b2735b"
    }

    private val chuckerInterceptor = ChuckerInterceptor.Builder(applicationContext)
        .collector(ChuckerCollector(applicationContext))
        .maxContentLength(250_000L)
        .alwaysReadResponseBody(true)
        .createShortcut(true)
        .build()

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("X-API-KEY", API_KEY)
                .build()
            chain.proceed(request)
        }
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .addInterceptor(chuckerInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val filmsApi: FilmsApi by lazy {
        retrofit.create(FilmsApi::class.java)
    }
}