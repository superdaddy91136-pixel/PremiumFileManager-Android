package com.aurora.filemanager.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.aurora.filemanager.ui.theme.AuroraRadius
import com.aurora.filemanager.ui.theme.AuroraTheme
import com.aurora.filemanager.util.AppIconCategory
import com.aurora.filemanager.util.AppIconPreset

/**
 * Glass bottom sheet allowing the user to pick a custom launcher icon preset.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppIconPickerBottomSheet(
    activePreset: AppIconPreset,
    onSelectPreset: (AppIconPreset) -> Unit,
    onDismiss: () -> Unit
) {
    val colors = AuroraTheme.colors
    val groupedPresets = remember {
        AppIconCategory.entries.mapNotNull { category ->
            val list = AppIconPreset.entries.filter { it.category == category }
            if (list.isEmpty()) null else category to list
        }
    }

    GlassModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.82f)
                .padding(horizontal = 20.dp)
        ) {
            Text(
                text = "Custom App Icon",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.textPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Choose how Files appears on your home screen and app drawer. Your launcher may take a moment to refresh.",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary
            )

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = colors.glassBorder)

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(top = 14.dp, bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                groupedPresets.forEach { (category, presets) ->
                    item(
                        key = "icon_cat_${category.name}",
                        span = { GridItemSpan(maxLineSpan) }
                    ) {
                        Text(
                            text = category.title.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.accentSecondary,
                            modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                        )
                    }

                    items(
                        items = presets,
                        key = { it.id }
                    ) { preset ->
                        val isSelected = preset == activePreset
                        AppIconOptionTile(
                            preset = preset,
                            selected = isSelected,
                            onClick = { onSelectPreset(preset) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppIconOptionTile(
    preset: AppIconPreset,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = AuroraTheme.colors
    val tileShape = AuroraRadius.Medium

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .clip(tileShape)
            .background(if (selected) colors.glassSelected else colors.glassSurface)
            .border(
                width = if (selected) 1.5.dp else 1.dp,
                color = if (selected) colors.accentSecondary else colors.glassBorder,
                shape = tileShape
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 12.dp)
    ) {
        Box(contentAlignment = Alignment.TopEnd) {
            AppIconPreviewBadge(
                preset = preset,
                size = 64.dp
            )

            if (selected) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(colors.accentSecondary)
                        .border(1.5.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Check,
                        contentDescription = "Selected",
                        tint = Color.White,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = preset.displayName,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) colors.accentSecondary else colors.textPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Renders the exact AdaptiveIconDrawable (or mipmap fallback) cropped into a launcher-style squircle.
 */
@Composable
fun AppIconPreviewBadge(
    preset: AppIconPreset,
    size: Dp,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val drawable = remember(preset.mipmapRes, context) {
        ContextCompat.getDrawable(context, preset.mipmapRes)
    }
    val squircleShape = RoundedCornerShape((size.value * 0.25f).dp)

    Box(
        modifier = modifier
            .size(size)
            .shadow(elevation = 4.dp, shape = squircleShape, clip = false)
            .clip(squircleShape)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val bleed = (this.size.width * 0.18f).toInt()
            drawable?.setBounds(
                -bleed,
                -bleed,
                this.size.width.toInt() + bleed,
                this.size.height.toInt() + bleed
            )
            drawable?.draw(drawContext.canvas.nativeCanvas)
        }
    }
}
