package com.om.kotlinappassessment.data.repository

import android.content.Context
import com.om.kotlinappassessment.data.api.PostsApi
import com.om.kotlinappassessment.data.local.PostDao
import com.om.kotlinappassessment.data.model.PostEntity
import com.om.kotlinappassessment.data.model.toEntity
import com.om.kotlinappassessment.util.NetworkUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PostsRepository(private val api: PostsApi, private val dao: PostDao, private val ctx: Context) {
    suspend fun fetchAndCache(): Result<List<PostEntity>> = withContext(Dispatchers.IO) {
        return@withContext try {
            val dtos = api.getPosts()
            val entities = dtos.map { it.toEntity() }
            dao.insertAll(entities)
            Result.success(entities)
        } catch (e: Exception) {
            val cached = dao.getAll()
            if (cached.isNotEmpty()) Result.success(cached) else Result.failure(e)
        }
    }

    fun isNetworkAvailable() = NetworkUtil.isNetworkAvailable(ctx)
}
