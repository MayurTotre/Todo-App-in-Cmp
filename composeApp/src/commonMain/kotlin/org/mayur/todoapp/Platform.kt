package org.mayur.todoapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform