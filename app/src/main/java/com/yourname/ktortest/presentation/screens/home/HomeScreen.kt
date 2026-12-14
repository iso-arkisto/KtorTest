package com.yourname.ktortest.presentation.screens.home

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.paging.compose.collectAsLazyPagingItems
import com.yourname.ktortest.navigation.Screen
import com.yourname.ktortest.ui.theme.applyDefaultSystemBars

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    navController: NavHostController
) {
    val languages = viewModel.getAllLanguages().collectAsLazyPagingItems()
    val activity = LocalActivity.current
    val darkTheme = isSystemInDarkTheme()

    DisposableEffect(darkTheme) {
        if(activity != null) {
            applyDefaultSystemBars(
                activity = activity,
                darkTheme = darkTheme
            )
        }

        onDispose { }
    }

    Scaffold(
        modifier = Modifier.systemBarsPadding(),
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.Create.route) }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Create"
                )
            }
        },
        topBar = {
            HomeTopBar(
                onSearchClicked = { navController.navigate(Screen.Search.route) }
            )
        },
        content = { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues)) {
                ListContent(
                    languages = languages,
                    navController = navController
                )
            }
        }
    )
}