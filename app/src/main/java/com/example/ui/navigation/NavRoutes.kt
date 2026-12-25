package com.example.ui.navigation

object NavRoutes {
    const val ROUTE_WELCOME = "welcome"
    const val ROUTE_JOURNEY = "journey"
    const val ROUTE_LESSON = "lesson/{lessonId}"
    const val ROUTE_LAB = "lab"
    const val ROUTE_CHALLENGES = "challenges"
    const val ROUTE_PROJECTS = "projects"
    const val ROUTE_PROGRESS = "progress"
    const val ROUTE_SETTINGS = "settings"
    const val ROUTE_PARENT = "parent"

    fun lessonRoute(lessonId: String): String = "lesson/$lessonId"
}
