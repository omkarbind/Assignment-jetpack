package com.om.kotlinappassessment.ui.posts

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState

@Composable
fun PostsScreen(navController: NavController, vm: PostsViewModel = viewModel()) {

    val state by vm.ui.collectAsState()

    val refreshState = rememberSwipeRefreshState(
        isRefreshing = state.isLoading
    )

    SwipeRefresh(
        state = refreshState,
        onRefresh = { vm.refresh() }
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {

            if (state.offline) {
                Text(
                    "You are offline. Showing cached data.",
                    modifier = Modifier.padding(8.dp),
                    color = MaterialTheme.colorScheme.error
                )
            }

            when {
                state.isLoading && state.posts.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                state.error != null -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("Error: ${state.error}")
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { vm.refresh() }) { Text("Retry") }
                    }
                }

                else -> {
                    LazyColumn {
                        items(state.posts) { post ->
                            PostItem(post)
                        }
                    }
                }
            }
        }
    }
}
