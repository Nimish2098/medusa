package com.android.medusa.services

import android.content.Context
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import com.android.medusa.domain.action.ActionResult

class LocalActionHandler(
    private val context: Context
) {

    // Launch an installed Android application
    fun openApp(packageName: String): ActionResult {

        if (packageName.isBlank()) {
            return ActionResult.Failure("Package name is empty")
        }

        return try {
            val launchIntent =
                context.packageManager.getLaunchIntentForPackage(packageName)

            if (launchIntent == null) {
                ActionResult.Failure(
                    "Application not found: $packageName"
                )
            } else {
                launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(launchIntent)

                ActionResult.Success
            }

        } catch (e: Exception) {
            ActionResult.Failure(
                e.message ?: "Unable to launch application"
            )
        }
    }

    // Open a URL in an available application
    fun openUrl(url: String): ActionResult {

        if (url.isBlank()) {
            return ActionResult.Failure("URL is empty")
        }

        return try {
            val uri = Uri.parse(url)

            if (uri.scheme != "https" && uri.scheme != "http") {
                return ActionResult.Failure(
                    "Only HTTP and HTTPS URLs are supported"
                )
            }

            val intent = Intent(
                Intent.ACTION_VIEW,
                uri
            ).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            context.startActivity(intent)

            ActionResult.Success

        } catch (e: Exception) {
            ActionResult.Failure(
                e.message ?: "Unable to open URL"
            )
        }
    }

    // Play a sound stored in res/raw
    fun playSound(soundName: String): ActionResult {

        if (soundName.isBlank()) {
            return ActionResult.Failure("Sound name is empty")
        }

        return try {
            val resourceId = context.resources.getIdentifier(
                soundName,
                "raw",
                context.packageName
            )

            if (resourceId == 0) {
                return ActionResult.Failure(
                    "Sound resource not found: $soundName"
                )
            }

            val mediaPlayer = MediaPlayer.create(
                context,
                resourceId
            ) ?: return ActionResult.Failure(
                "Unable to create media player"
            )

            mediaPlayer.setOnCompletionListener { player ->
                player.release()
            }

            mediaPlayer.setOnErrorListener { player, _, _ ->
                player.release()
                true
            }

            mediaPlayer.start()

            ActionResult.Success

        } catch (e: Exception) {
            ActionResult.Failure(
                e.message ?: "Unable to play sound"
            )
        }
    }
}
