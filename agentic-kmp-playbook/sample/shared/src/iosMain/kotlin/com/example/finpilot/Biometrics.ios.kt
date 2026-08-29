package com.example.finpilot

actual fun platformBiometricAuthorizer(): BiometricAuthorizer = IosBiometricAuthorizer()

private class IosBiometricAuthorizer : BiometricAuthorizer {
    override suspend fun authorize(reason: String): AuthResult {
        // Adaptar LocalAuthentication/LAContext em um app real.
        return AuthResult.Unavailable
    }
}
