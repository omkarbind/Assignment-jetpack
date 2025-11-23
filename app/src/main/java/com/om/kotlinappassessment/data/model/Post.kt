package com.om.kotlinappassessment.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey val id: Int,
    val userId: Int,
    val title: String,
    val body: String
)

data class PostDto(val userId: Int, val id: Int, val title: String, val body: String)
fun PostDto.toEntity() = PostEntity(id = id, userId = userId, title = title, body = body)
