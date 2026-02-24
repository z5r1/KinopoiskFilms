package ru.fdev.kinopoiskfilms.data.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import ru.fdev.kinopoiskfilms.data.api.models.FilmDetailResponse
import ru.fdev.kinopoiskfilms.data.api.models.FilmsListResponse
import ru.fdev.kinopoiskfilms.data.api.models.FilmsSearchResponse

interface FilmsApi {
    @GET("api/v2.2/films")
    suspend fun getFilms(@Query("page") page: Int): FilmsListResponse

    @GET("api/v2.2/films/{id}")
    suspend fun getFilmDetails(@Path("id") id: Long): FilmDetailResponse

    @GET("api/v2.1/films/search-by-keyword")
    suspend fun searchFilmsByName(@Query("keyword") keyword: String, @Query("page") page: Int): FilmsSearchResponse
}
