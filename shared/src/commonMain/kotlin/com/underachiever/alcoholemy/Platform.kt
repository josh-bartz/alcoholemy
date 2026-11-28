package com.underachiever.alcoholemy

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform