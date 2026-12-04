package com.yourname.ktortest.presentation.screens.create.components

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.yourname.ktortest.ui.theme.EXTRA_LARGE_CORNER
import com.yourname.ktortest.ui.theme.EXTRA_SMALL_PADDING
import com.yourname.ktortest.ui.theme.SMALL_PADDING

@Composable
fun ImagePicker(
    accentColor: Color,
    onClick: () -> Unit,
    imageUri: Uri?
) {
    val shape = RoundedCornerShape(EXTRA_LARGE_CORNER)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .clip(shape)
            .background(Brush.verticalGradient(listOf(accentColor.copy(0.35f), accentColor.copy(0.1f))))
            .border(width = 1.dp, color = accentColor.copy(0.45f), shape = shape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (imageUri != null) {
            AsyncImage(
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop,
                model = imageUri,
                contentDescription = null
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(Color.Black.copy(0.45f))
                    .padding(vertical = SMALL_PADDING),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Tap to choose an image",
                    color = Color.White.copy(0.22f)
                )
            }
        } else {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Filled.AddAPhoto,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(42.dp)
                )

                Spacer(modifier = Modifier.height(EXTRA_SMALL_PADDING))

                Text(
                    text = "Pick language image",
                    color = accentColor,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(EXTRA_SMALL_PADDING))

                Text(
                    text = "Tap to choose an image",
                    color = Color.White
                )
            }
        }
    }
}