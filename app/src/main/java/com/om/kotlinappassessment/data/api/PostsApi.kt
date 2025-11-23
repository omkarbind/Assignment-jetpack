package com.om.kotlinappassessment.data.api

import com.om.kotlinappassessment.data.model.PostDto
import retrofit2.http.GET
import retrofit2.http.Query

interface PostsApi {
    @GET("/posts")
    suspend fun getPosts(@Query("_page") page: Int = 1, @Query("_limit") limit: Int = 100): List<PostDto>
}
