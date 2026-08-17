package com.example.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.Laptop
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.MovieFilter
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Plumbing
import androidx.compose.material.icons.filled.School
import androidx.compose.ui.graphics.vector.ImageVector

object CategoryIconHelper {
    fun getIcon(iconName: String): ImageVector {
        return when (iconName) {
            "Bolt" -> Icons.Default.Bolt
            "Plumbing" -> Icons.Default.Plumbing
            "Computer" -> Icons.Default.Computer
            "Laptop" -> Icons.Default.Laptop
            "AcUnit" -> Icons.Default.AcUnit
            "HomeRepairService" -> Icons.Default.HomeRepairService
            "DesignServices" -> Icons.Default.DesignServices
            "School" -> Icons.Default.School
            "Brush" -> Icons.Default.Brush
            "FormatPaint" -> Icons.Default.FormatPaint
            "LocalShipping" -> Icons.Default.LocalShipping
            "Palette" -> Icons.Default.Palette
            "Article" -> Icons.Default.Article
            "Code" -> Icons.Default.Code
            "Campaign" -> Icons.Default.Campaign
            "MovieFilter" -> Icons.Default.MovieFilter
            else -> Icons.Default.Build
        }
    }
}
