package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File
import java.util.Properties

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Database disimpan di BERKAS (bukan in-memory), jadi data tetap ada
        // setelah aplikasi ditutup lalu dibuka lagi.
        // Konstruktor yang menerima `schema` otomatis membuat tabel hanya sekali
        // (memakai PRAGMA user_version), jadi tidak perlu Schema.create() manual.
        val file = File(System.getProperty("user.home"), ".p7-catatan.db")
        return JdbcSqliteDriver(
            url = "jdbc:sqlite:${file.absolutePath}",
            properties = Properties(),
            schema = AppDatabase.Schema
        )
    }
}
