package com.example.test_task.applicationList.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.test_task.applicationList.R
import com.example.test_task.core.ui.ApplicationCard
import com.example.test_task.core.ui.ScreenHeader

@Composable
fun ApplicationListScreen(component: ApplicationListComponent) {
    val state by component.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF5F3FF),
                        Color(0xFFEDE9FE),
                        Color(0xFFE9D5FF)
                    )
                )
            )
    ) {
        ScreenHeader(stringResource(R.string.my_apps))
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val applicationList = state.applicationList
            applicationList?.let {
                items(applicationList) { app ->
                    ApplicationCard(
                        name = app.name,
                        packageName = app.packageName,
                        category = app.category,
                        version = app.version,
                        icon = app.icon,
                        onClick = { component.onClickApplication(app) }
                    )
                }
            }
        }
    }
}