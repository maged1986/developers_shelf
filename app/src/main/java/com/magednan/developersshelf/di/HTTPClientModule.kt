package com.magednan.developersshelf.di

import com.magednan.developersshelf.data.remote.api.PostsAPI
import com.magednan.developersshelf.data.remote.api.PostsAPIImpl
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.headers
import io.ktor.client.utils.EmptyContent.headers
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import org.orbitmvi.orbit.compose.BuildConfig

val HTTPClient= module {
    single {
        HttpClient(Android) {
            install(DefaultRequest) {
                url("https://dev.to/api/")
                headers {
                    append(HttpHeaders.Accept, "application/json")
                    append(HttpHeaders.UserAgent, "DevShelf/1.0 (Android)")
                }
            }
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                    }
                )
            }
            install(HttpTimeout) {
                socketTimeoutMillis = 30_000
                requestTimeoutMillis = 30_000
                connectTimeoutMillis = 15_000
            }
            if (BuildConfig.DEBUG) {
                install(Logging) {
                    logger = Logger.ANDROID
                    level = LogLevel.ALL
                    filter { request -> request.url.host == "dev.to" }
                    sanitizeHeader { header -> header == HttpHeaders.Authorization }
                }
            }
        }
    }

    single<PostsAPI>{
        PostsAPIImpl(get())
    }
}