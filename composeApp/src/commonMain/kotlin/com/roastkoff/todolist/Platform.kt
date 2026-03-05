package com.roastkoff.todolist

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform