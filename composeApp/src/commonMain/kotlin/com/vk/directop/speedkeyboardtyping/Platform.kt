package com.vk.directop.speedkeyboardtyping

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform