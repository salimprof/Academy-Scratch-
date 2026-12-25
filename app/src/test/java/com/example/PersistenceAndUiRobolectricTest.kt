package com.example

import android.content.Context
import android.content.pm.PackageManager
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AcademyDatabase
import com.example.data.local.AcademyRepository
import com.example.data.local.MasteryStatus
import com.example.data.local.SettingsDataStore
import com.example.domain.curriculum.CurriculumRepository
import com.example.domain.engine.ProjectJsonSerializer
import com.example.domain.engine.StagePreset
import com.example.i18n.AppLanguage
import com.example.ui.navigation.NavRoutes
import com.example.ui.navigation.SamProApp
import com.example.ui.theme.SamProAcademyTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PersistenceAndUiRobolectricTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `app works completely offline with zero internet permission`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val info = context.packageManager.getPackageInfo(context.packageName, PackageManager.GET_PERMISSIONS)
        val perms = info.requestedPermissions?.toList().orEmpty()
        assertFalse("App must not require INTERNET permission", perms.contains(android.Manifest.permission.INTERNET))
    }

    @Test
    fun `progress and projects persist across database close and reopen and language switches`() {
        runBlocking {
            val context = ApplicationProvider.getApplicationContext<Context>()
            val dbName = "test_persist_academy.db"
            context.deleteDatabase(dbName)

            val db1 = Room.databaseBuilder(context, AcademyDatabase::class.java, dbName)
                .allowMainThreadQueries()
                .build()
            val settingsStore = SettingsDataStore(context)
            val repo1 = AcademyRepository(db1.academyDao(), settingsStore)

            repo1.setLanguage(AppLanguage.FR)
            repo1.recordLessonResult(
                lessonId = "u01_l1",
                unitId = "unit_01",
                passedQuiz = true,
                usedRemediation = false,
                completedYouDo = true,
                scorePercent = 100
            )
            val savedId = repo1.saveUserProject(
                id = null,
                title = "Robot Maze Saved",
                description = "Saved test",
                stagePreset = StagePreset.MAZE_BASIC,
                scripts = CurriculumRepository.projectTemplates.first().scripts
            )
            db1.close()

            // Reopen DB (simulating app restart)
            val db2 = Room.databaseBuilder(context, AcademyDatabase::class.java, dbName)
                .allowMainThreadQueries()
                .build()
            val repo2 = AcademyRepository(db2.academyDao(), SettingsDataStore(context))

            val loadedSettings = repo2.settings.first()
            assertEquals(AppLanguage.FR, loadedSettings.language)

            val loadedProgress = repo2.lessonProgress.first()
            val u01 = loadedProgress.firstOrNull { it.lessonId == "u01_l1" }
            assertNotNull(u01)
            assertEquals(MasteryStatus.MASTERED.name, u01!!.status)

            val loadedProject = repo2.getUserProject(savedId)
            assertNotNull(loadedProject)
            assertEquals("Robot Maze Saved", loadedProject!!.title)
            assertTrue(repo2.unlockedBadges.first().any { it.badgeId == "badge_creator" })

            db2.close()
            context.deleteDatabase(dbName)
        }
    }

    @Test
    fun `project json export and import round trip preserves blocks and rejects bad schema`() {
        val tpl = CurriculumRepository.projectTemplates.last()
        val json = ProjectJsonSerializer.exportToJson(
            title = tpl.title.en,
            description = tpl.description.en,
            stagePreset = tpl.stagePreset,
            scripts = tpl.scripts
        )
        val parsed = ProjectJsonSerializer.importFromJson(json)
        assertTrue(parsed.isSuccess)
        val payload = parsed.getOrThrow()
        assertEquals(tpl.title.en, payload.title)
        assertEquals(tpl.stagePreset, payload.stagePreset)
        assertEquals(tpl.scripts.size, payload.scripts.size)

        val bad = ProjectJsonSerializer.importFromJson("""{"schema":"wrong.v0"}""")
        assertFalse(bad.isSuccess)
    }

    @Test
    @Config(sdk = [36], qualifiers = "w360dp-h780dp")
    fun `phone layout switches languages and navigates welcome to journey and lab`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AcademyDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val repo = AcademyRepository(db.academyDao(), SettingsDataStore(context))

        composeRule.setContent {
            SamProAcademyTheme {
                SamProApp(repository = repo, startDestination = NavRoutes.ROUTE_WELCOME)
            }
        }
        composeRule.waitForIdle()

        // Switch language to English and back to Arabic
        composeRule.onNodeWithTag("lang_chip_en").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("welcome_start_button").assertIsDisplayed()

        composeRule.onNodeWithTag("lang_chip_ar").performClick()
        composeRule.waitForIdle()

        // Enter Journey Map
        composeRule.onNodeWithTag("welcome_start_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("unit_card_1").assertIsDisplayed()

        // Switch to Coding Lab tab
        composeRule.onNodeWithTag("nav_lab").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("lab_run_button").assertIsDisplayed()
        composeRule.onNodeWithTag("lab_tab_STAGE").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("stage_canvas").assertIsDisplayed()

        db.close()
    }

    @Test
    @Config(sdk = [36], qualifiers = "w840dp-h640dp")
    fun `tablet layout shows wide coding studio and navigation rail`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, AcademyDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val repo = AcademyRepository(db.academyDao(), SettingsDataStore(context))

        composeRule.setContent {
            SamProAcademyTheme {
                SamProApp(repository = repo, startDestination = NavRoutes.ROUTE_LAB)
            }
        }
        composeRule.waitForIdle()

        // On tablet (>=700dp), stage and run button and nav rail are visible together without tabs
        composeRule.onNodeWithTag("lab_run_button").assertIsDisplayed()
        composeRule.onNodeWithTag("stage_canvas").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_journey").assertIsDisplayed()

        db.close()
    }
}
