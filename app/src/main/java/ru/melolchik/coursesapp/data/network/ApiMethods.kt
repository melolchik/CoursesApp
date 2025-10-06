package ru.melolchik.coursesapp.data.network

import retrofit2.http.GET
import ru.melolchik.coursesapp.data.model.ContentDto

interface ApiMethods {

    //u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download
    @GET("u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun loadCourseList() : ContentDto
}