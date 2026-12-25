package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.data.local.AcademyDatabase
import com.example.data.local.AcademyRepository
import com.example.data.local.SettingsDataStore
import com.example.ui.navigation.SamProApp
import com.example.ui.theme.SamProAcademyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = AcademyDatabase.getInstance(applicationContext)
        val settingsStore = SettingsDataStore(applicationContext)
        val repository = AcademyRepository(database.academyDao(), settingsStore)
        setContent {
            SamProAcademyTheme {
                SamProApp(repository = repository)
            }
        }
    }
}
