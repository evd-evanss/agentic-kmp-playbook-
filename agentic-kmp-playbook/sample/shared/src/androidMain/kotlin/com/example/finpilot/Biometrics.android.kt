package com.example.finpilot

actual fun platformBiometricAuthorizer(): BiometricAuthorizer = AndroidBiometricAuthorizer()

private class AndroidBiometricAuthorizer : BiometricAuthorizer {
    override suspend fun authorize(reason: String): AuthResult {
        // Adaptar androidx.biometric.BiometricPrompt em um app real.
        return AuthResult.Unavailable
    }
}
