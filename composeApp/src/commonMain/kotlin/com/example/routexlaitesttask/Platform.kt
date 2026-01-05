package com.example.routexlaitesttask

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform