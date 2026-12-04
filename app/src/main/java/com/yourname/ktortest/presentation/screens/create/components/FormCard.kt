package com.yourname.ktortest.presentation.screens.create.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.yourname.ktortest.ui.theme.LARGE_CORNER
import com.yourname.ktortest.ui.theme.MEDIUM_PADDING
import com.yourname.ktortest.ui.theme.SMALL_MEDIUM_PADDING

@Composable
fun FormCard(
    cardColor: Color,
    content: @Composable () -> Unit
) {
    Surface(
        color = cardColor,
        shape = RoundedCornerShape(LARGE_CORNER),
        tonalElevation = 1.dp,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(MEDIUM_PADDING),
            verticalArrangement = Arrangement.spacedBy(SMALL_MEDIUM_PADDING),
            content = { content() }
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
}