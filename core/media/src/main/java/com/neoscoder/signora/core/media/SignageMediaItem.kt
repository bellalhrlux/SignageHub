package com.neoscoder.signora.core.media

/**
 * Media3-ready playable item. Deliberately its own type (not the domain
 * Content/MediaFile models) so this module stays domain-agnostic — mapping
 * from domain models to this happens in the feature layer.
 */
data class SignageMediaItem(
    val id: String,
    val uri: String,
    val isImage: Boolean,
    val imageDurationMillis: Long?,
)
