package com.example.githubexplorer

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform