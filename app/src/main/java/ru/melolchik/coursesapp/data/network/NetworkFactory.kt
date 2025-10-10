package ru.melolchik.coursesapp.data.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.melolchik.coursesapp.di.ApplicationScope
import javax.inject.Inject


@ApplicationScope
object NetworkFactory {

    private const val BASE_URL = "https://drive.usercontent.google.com"

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient.build())
        .build()

    val apiMethods : ApiMethods = retrofit.create(ApiMethods::class.java)
}