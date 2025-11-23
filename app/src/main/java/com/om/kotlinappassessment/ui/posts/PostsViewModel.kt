package com.om.kotlinappassessment.ui.posts

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.om.kotlinappassessment.data.api.RetrofitProvider
import com.om.kotlinappassessment.data.local.AppDatabase
import com.om.kotlinappassessment.data.repository.PostsRepository
import com.om.kotlinappassessment.data.model.PostEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class PostsUiState(
    val isLoading: Boolean = false,
    val posts: List<PostEntity> = emptyList(),
    val error: String? = null,
    val offline: Boolean = false
)

class PostsViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).postDao()
    private val repo = PostsRepository(RetrofitProvider.postsApi, dao, application.applicationContext)

    private val _ui = MutableStateFlow(PostsUiState(isLoading = true))
    val ui: StateFlow<PostsUiState> = _ui

    init { loadPosts() }

    fun loadPosts() {
        viewModelScope.launch {
            _ui.value = _ui.value.copy(isLoading = true, error = null, offline = !repo.isNetworkAvailable())
            val res = repo.fetchAndCache()
            if (res.isSuccess) {
                _ui.value = _ui.value.copy(isLoading = false, posts = res.getOrThrow(), offline = !repo.isNetworkAvailable())
            } else {
                _ui.value = _ui.value.copy(isLoading = false, error = res.exceptionOrNull()?.localizedMessage ?: "Error")
            }
        }
    }

    fun refresh() { loadPosts() }
}
