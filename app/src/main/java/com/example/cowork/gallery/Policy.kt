package com.example.cowork.gallery

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Coworking door: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.80f
    const val LIVENESS = 0.50f
    const val COOLDOWN_SEC = 6
    const val MAX_FAILS = 4
    const val FRAME_GAP_MS = 600L
    const val NOUN = "member"
    const val ID_LABEL = "desk plan"

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
