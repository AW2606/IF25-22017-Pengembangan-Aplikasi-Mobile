package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver

// expect/actual: deklarasi di sini (commonMain). Implementasi:
// - androidMain -> AndroidSqliteDriver (butuh Context)
// - iosMain     -> NativeSqliteDriver
// - desktopMain -> JdbcSqliteDriver (berkas ~/.p7-catatan.db, schema otomatis)
expect class DatabaseDriverFactory {
    fun createDriver(): SqlDriver
}
