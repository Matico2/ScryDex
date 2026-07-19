package br.com.scrydex

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform