package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Support
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.local.MasteryStatus
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyBlueContainer
import com.example.ui.theme.AcademySurfaceVariant
import com.example.ui.theme.AcademyTextSecondary
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.WarningAmber
import com.example.ui.theme.WarningAmberContainer

@Composable
fun AcademyArtwork(
    @DrawableRes drawableRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(drawableRes)
    } else {
        null
    }
    AsyncImage(
        model = drawableRes,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        modifier = modifier,
        contentScale = contentScale
    )
}

@Composable
fun LanguageSelectorRow(
    selected: AppLanguage,
    onSelect: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppLanguage.entries.forEach { lang ->
            val isSelected = lang == selected
            FilterChip(
                selected = isSelected,
                onClick = { onSelect(lang) },
                label = { Text(lang.nativeLabel, style = MaterialTheme.typography.labelLarge) },
                modifier = Modifier.testTag("lang_chip_${lang.code}"),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = AcademyBlue,
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}

@Composable
fun MasteryBadgePill(
    status: MasteryStatus,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val (bg, fg, icon, label) = when (status) {
        MasteryStatus.MASTERED -> Quad(SuccessGreenContainer, SuccessGreen, Icons.Filled.CheckCircle, AppStrings.masteredLabel.get(language))
        MasteryStatus.NEEDS_SUPPORT -> Quad(WarningAmberContainer, WarningAmber, Icons.Filled.Support, AppStrings.needsSupportLabel.get(language))
        MasteryStatus.IN_PROGRESS -> Quad(AcademyBlueContainer, AcademyBlue, Icons.Filled.HourglassTop, AppStrings.inProgressLabel.get(language))
        MasteryStatus.NOT_STARTED -> Quad(AcademySurfaceVariant, AcademyTextSecondary, Icons.Filled.RadioButtonUnchecked, AppStrings.notStartedLabel.get(language))
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = bg,
        border = BorderStroke(1.dp, fg.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = fg, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(4.dp))
            Text(label, color = fg, style = MaterialTheme.typography.labelMedium)
        }
    }
}

private data class Quad<A, B, C, D>(val a: A, val b: B, val c: C, val d: D)
