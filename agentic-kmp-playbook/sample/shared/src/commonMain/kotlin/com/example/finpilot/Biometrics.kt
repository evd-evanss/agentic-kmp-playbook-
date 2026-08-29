package com.example.finpilot

interface BiometricAuthorizer { suspend fun authorize(reason: String): AuthResult }
sealed interface AuthResult {
    data object Approved: AuthResult
    data object Rejected: AuthResult
    data object Cancelled: AuthResult
    data object Unavailable: AuthResult
}
expect fun platformBiometricAuthorizer(): BiometricAuthorizer
