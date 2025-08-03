package ph.com.sheen.mainapplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform