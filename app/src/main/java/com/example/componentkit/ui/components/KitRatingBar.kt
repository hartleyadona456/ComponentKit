package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.theme.AppTheme

@Composable
fun KitRatingBar(
    rating: Int,
    onRatingChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    maxRating: Int = 5
) {
    Row(modifier = modifier) {
        repeat(maxRating) { index ->
            val starNumber = index + 1
            val filled = starNumber <= rating
            IconButton(onClick = { onRatingChange(starNumber) }) {
                Icon(
                    imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarOutline,
                    contentDescription = "Rate $starNumber stars",
                    tint = if (filled) MaterialTheme.colorScheme.tertiary
                    else MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitRatingBarEmptyPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitRatingBar(rating = 0, onRatingChange = {}, modifier = Modifier.padding(16.dp))
        }
    }
}

@ThemePreviews
@Composable
private fun KitRatingBarThreePreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitRatingBar(rating = 3, onRatingChange = {}, modifier = Modifier.padding(16.dp))
        }
    }
}