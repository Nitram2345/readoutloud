package de.readoutloud

import java.io.Serializable

data class Voice(
    // Unique id: the voices.json key, e.g. "de_DE-thorsten-medium". Also the file name on disk.
    // The bare speaker name is not unique: "thorsten" exists in three qualities and "mls" in
    // three languages, which made downloads overwrite each other and license links point to the
    // wrong MODEL_CARD.
    val name: String,
    val language: String,
    val quality: String,
    val sizeMb: Double,
    val onnxUrl: String,
    val sampleRate: Int,
    val isDownloaded: Boolean = false,
    val isSelected: Boolean = false,
    // Link to the voice's MODEL_CARD on HuggingFace, which states its license and what it was
    // finetuned from. Licenses differ per voice and some are non-commercial or research only, so
    // the picker links here rather than implying every voice is free to use. Null for the Android
    // system voice and for downloaded voices whose catalogue entry is no longer around.
    val modelCardUrl: String? = null
) {
    /** Speaker name for the UI: "de_DE-thorsten_emotional-medium" -> "Thorsten_emotional". */
    val displayName: String get() = displayNameOf(name)
}

/** Ids without the locale-speaker-quality shape (system voice, old downloads) pass through. */
fun displayNameOf(id: String): String {
    val parts = id.split("-")
    if (parts.size < 3) return id
    return parts.subList(1, parts.size - 1).joinToString("-").replaceFirstChar { it.titlecase() }
}

data class VoiceDownload(
    val voice: Voice,
    val progress: Float,
    val status: DownloadStatus,
    val destination: String
)

enum class DownloadStatus {
    Idle, Downloading, Completed, Failed, Cancelled
}
