package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.ui.components.AcademyArtwork
import com.example.ui.components.LanguageSelectorRow
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyOutline
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademyTurquoise
import com.example.ui.theme.AcademyTurquoiseContainer
import com.example.ui.theme.AcademyOnTurquoiseContainer

@Composable
fun WelcomeScreen(
    language: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onStartJourney: () -> Unit,
    onOpenLab: () -> Unit,
    onOpenParentSpace: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFEEF3FF), Color(0xFFF6F8FF), Color(0xFFF2EEFF))
                )
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Language selector right on welcome screen
            LanguageSelectorRow(
                selected = language,
                onSelect = onSelectLanguage
            )

            // Hero banner with floating mascot avatar
            Box(modifier = Modifier.fillMaxWidth()) {
                AcademyArtwork(
                    drawableRes = R.drawable.img_welcome_hero_1798198884975,
                    contentDescription = "SamPro Scratch Academy studio illustration",
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(26.dp))
                )
                Surface(
                    shape = CircleShape,
                    border = BorderStroke(3.dp, Color.White),
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                        .size(70.dp)
                ) {
                    AcademyArtwork(
                        drawableRes = R.drawable.img_robot_avatar_1798198882501,
                        contentDescription = "SamBot Mascot",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            // Offline & Child-Safe Badge
            Surface(
                shape = RoundedCornerShape(50),
                color = AcademyTurquoiseContainer
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Shield, contentDescription = null, tint = AcademyOnTurquoiseContainer, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = AppStrings.offlineReadyBadge.get(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = AcademyOnTurquoiseContainer
                    )
                }
            }

            Text(
                text = AppStrings.appTitle.get(language),
                style = MaterialTheme.typography.headlineMedium,
                color = AcademyBlue,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = AppStrings.welcomeBack.get(language),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = AppStrings.welcomeSubtitle.get(language),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Primary CTAs
            Button(
                onClick = onStartJourney,
                colors = ButtonDefaults.buttonColors(containerColor = AcademyBlue),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("welcome_start_button")
            ) {
                Icon(Icons.Filled.Explore, contentDescription = null)
                Spacer(Modifier.width(10.dp))
                Text(AppStrings.startJourney.get(language), style = MaterialTheme.typography.titleMedium)
            }

            OutlinedButton(
                onClick = onOpenLab,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.5.dp, AcademyPurple),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("welcome_lab_button")
            ) {
                Icon(Icons.Filled.Code, contentDescription = null, tint = AcademyPurple)
                Spacer(Modifier.width(10.dp))
                Text(AppStrings.openLab.get(language), color = AcademyPurple, style = MaterialTheme.typography.titleMedium)
            }

            // Creator & Independent Product Notice Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, AcademyOutline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = AppStrings.creatorCredit.get(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = AcademyBlue,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = AppStrings.independentNotice.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            TextButton(
                onClick = onOpenParentSpace,
                modifier = Modifier.testTag("welcome_parent_button")
            ) {
                Icon(Icons.Filled.SupervisorAccount, contentDescription = null, tint = AcademyTurquoise)
                Spacer(Modifier.width(6.dp))
                Text(AppStrings.parentSpaceTitle.get(language), color = AcademyTurquoise)
            }
        }
    }
}
