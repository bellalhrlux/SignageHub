package com.neoscoder.signora.sync.domain

import com.neoscoder.signora.core.network.dto.ContentVersionDto

data class SyncDiff(
    /** Content ids that are new or whose version changed — need a full refetch + re-download. */
    val toFetch: Set<String>,
    /** Content ids present locally but no longer in the remote manifest — "remove obsolete content". */
    val toPrune: Set<String>,
)

/**
 * Pure comparison between local content versions and the remote manifest —
 * the spec's "compare local versions" step, kept separate from I/O so it's
 * directly unit-testable.
 */
fun computeSyncDiff(localVersions: Map<String, Int>, remoteManifest: List<ContentVersionDto>): SyncDiff {
    val remoteIds = remoteManifest.mapTo(mutableSetOf()) { it.contentId }
    val toFetch = remoteManifest
        .filter { localVersions[it.contentId] != it.version }
        .mapTo(mutableSetOf()) { it.contentId }
    val toPrune = localVersions.keys - remoteIds
    return SyncDiff(toFetch, toPrune)
}
