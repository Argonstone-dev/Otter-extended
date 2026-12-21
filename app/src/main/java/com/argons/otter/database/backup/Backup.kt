package com.argons.otter.database.backup

import com.argons.otter.database.objects.CommandTemplate
import com.argons.otter.database.objects.DownloadedVideoInfo
import com.argons.otter.database.objects.OptionShortcut
import kotlinx.serialization.Serializable

@Serializable
data class Backup(
    val templates: List<CommandTemplate>? = null,
    val shortcuts: List<OptionShortcut>? = null,
    val downloadHistory: List<DownloadedVideoInfo>? = null,
)
