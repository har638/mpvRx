/*
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package app.gyrolet.mpvrx.utils.device

import app.gyrolet.mpvrx.BuildConfig

/**
 * Gate for the `lite` product flavor: a battery-first build for low-RAM Android 10 devices
 * (3 GB RAM, PowerVR-class GPUs). Lite forces the expensive surface area off at runtime —
 * backdrop blur/glass, spatial animation, video thumbnails, shader/HDR/ambient pipelines,
 * fast-seek decoding and the unused Music/Jellyfin/Profile tabs — regardless of stored
 * preferences, so an upgrade over a standard install cannot silently re-enable them.
 * Everything else (Wyzie subtitle search, folder prev/next, direct https playback, PiP,
 * background audio, cast, resume) stays available. See LITE_BUILD.md.
 */
object LiteMode {
  val isEnabled: Boolean
    get() = BuildConfig.IS_LITE_BUILD
}
