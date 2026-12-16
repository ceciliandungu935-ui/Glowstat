package com.beauty.glowstat.screens.auth

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.beauty.glowstat.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

suspend fun signInWithGoogle(context: Context) {

    // 1. Create Credential Manager
    val credentialManager = CredentialManager.create(context)

    // 2. Configure Google sign-in
    val googleIdOption = GetGoogleIdOption.Builder()
        .setServerClientId(
            context.getString(R.string.default_web_client_id)
        )
        .setFilterByAuthorizedAccounts(false)
        .setAutoSelectEnabled(false)
        .build()

    // 3. Create the credential request
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()

    // 4. Display Google's account selection interface
    val result = credentialManager.getCredential(
        context = context,
        request = request
    )

    // 5. Retrieve the selected Google credential
    val credential = result.credential

    if (
        credential is CustomCredential &&
        credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
    ) {

        // 6. Extract Google ID token
        val googleIdToken =
            GoogleIdTokenCredential.createFrom(
                credential.data
            ).idToken

        // 7. Convert Google token into Firebase credential
        val firebaseCredential =
            GoogleAuthProvider.getCredential(
                googleIdToken,
                null
            )

        // 8. Authenticate with Firebase
        FirebaseAuth.getInstance()
            .signInWithCredential(firebaseCredential)
            .await()

    } else {
        throw IllegalStateException(
            "Invalid Google credential"
        )
    }
}
