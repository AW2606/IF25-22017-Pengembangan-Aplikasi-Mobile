package com.itera.pam.p9

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"

// PERCOBAAN Hands-on 1: fungsi `actual fun vibrate()` di bawah ini sempat
// dihapus lalu `:composeApp:compileKotlinDesktop` dijalankan. Hasilnya:
//
//   > Task :composeApp:compileKotlinDesktop FAILED
//   e: file:///.../composeApp/src/commonMain/kotlin/com/itera/pam/p9/Platform.kt:10:1 Expected vibrate has no actual declaration in module <composeApp> for JVM
//
// Penjelasan: compiler Kotlin Multiplatform memeriksa SETIAP target secara
// terpisah. `expect fun vibrate()` di commonMain adalah "janji" bahwa setiap
// target menyediakan `actual`-nya. Target desktop (JVM) gagal dikompilasi
// karena janji expect itu tidak ditepati di desktopMain, sedangkan target
// lain (Android, iOS) yang tetap punya `actual fun vibrate()` masih bisa
// dibangun. Setelah fungsi ini dikembalikan, build desktop lulus lagi.
actual fun vibrate() {
    println("Desktop tidak mendukung getar (vibrate) — no-op.")
}

actual fun hasCameraPermission(): Boolean = true // stub: model permission Desktop di luar cakupan hands-on ini
