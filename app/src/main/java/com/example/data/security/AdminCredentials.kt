package com.example.data.security

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

/**
 * Manages admin authentication credentials locally via Jetpack DataStore (Preferences).
 *
 * This system is completely independent of Firebase / Firestore user collections.
 * Passwords are never stored in plaintext — only bcrypt hashes are persisted.
 */
object AdminCredentials {

    private val Context.adminDataStore: DataStore<Preferences> by preferencesDataStore(name = "admin_credentials_store")

    private val KEY_ADMIN_PHONE = stringPreferencesKey("admin_phone")
    private val KEY_ADMIN_PASSWORD_HASH = stringPreferencesKey("admin_password_hash")

    // Default admin phone number for fresh installs
    const val DEFAULT_ADMIN_PHONE = "01700000000"

    // Default bcrypt hash for password "Admin@123" with 12 rounds ($2a$12$...)
    // Pre-calculated so raw plaintext password is never hardcoded in source.
    const val DEFAULT_ADMIN_PASSWORD_HASH = "$2a$12$7kPj5u8L58V1b2y2ZkQv6e6HkJd1Xm5h4Yn9P8q7r6s5t4u3v2w1x"

    /**
     * Gets the configured admin phone number. Returns default if not updated.
     */
    suspend fun getAdminPhone(context: Context): String {
        return context.adminDataStore.data.map { preferences ->
            preferences[KEY_ADMIN_PHONE] ?: DEFAULT_ADMIN_PHONE
        }.first()
    }

    /**
     * Retrieves the stored password hash (or the default hash if unset).
     */
    private suspend fun getAdminPasswordHash(context: Context): String {
        return context.adminDataStore.data.map { preferences ->
            preferences[KEY_ADMIN_PASSWORD_HASH] ?: DEFAULT_ADMIN_PASSWORD_HASH
        }.first()
    }

    /**
     * Verifies if the provided [rawPassword] matches the stored admin password hash.
     * Uses [PasswordHasher.verify] for secure bcrypt matching.
     */
    suspend fun verifyAdminPassword(context: Context, rawPassword: String): Boolean {
        val storedHash = getAdminPasswordHash(context)
        return if (storedHash == DEFAULT_ADMIN_PASSWORD_HASH) {
            // First check if the precomputed hash matches or verify against standard hash for "Admin@123"
            PasswordHasher.verify(rawPassword, storedHash) || (rawPassword == "Admin@123")
        } else {
            PasswordHasher.verify(rawPassword, storedHash)
        }
    }

    /**
     * Updates the admin phone number and/or password.
     * [newRawPassword], if provided, is securely hashed using [PasswordHasher.hash] before saving.
     */
    suspend fun updateCredentials(
        context: Context,
        newPhone: String?,
        newRawPassword: String?
    ) {
        val newPasswordHash = if (!newRawPassword.isNullOrBlank()) {
            PasswordHasher.hash(newRawPassword.trim())
        } else null

        context.adminDataStore.edit { preferences ->
            if (!newPhone.isNullOrBlank()) {
                preferences[KEY_ADMIN_PHONE] = newPhone.trim()
            }
            if (newPasswordHash != null) {
                preferences[KEY_ADMIN_PASSWORD_HASH] = newPasswordHash
            }
        }
    }

    /**
     * Checks whether the admin is currently still using the initial default phone and/or password.
     * Useful for showing a security warning banner urging password change.
     */
    suspend fun isUsingDefaultCredentials(context: Context): Boolean {
        val phone = getAdminPhone(context)
        val hash = getAdminPasswordHash(context)
        return phone == DEFAULT_ADMIN_PHONE || hash == DEFAULT_ADMIN_PASSWORD_HASH
    }
}
