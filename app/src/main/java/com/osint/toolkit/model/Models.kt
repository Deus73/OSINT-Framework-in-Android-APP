package com.osint.toolkit.model

import com.google.gson.annotations.SerializedName

data class OsintNode(
    val name: String = "",
    val type: String = "", // "folder" or "url"
    val url: String? = null,
    val description: String? = null,
    val status: String? = null,
    val pricing: String? = null,
    val bestFor: String? = null,
    val input: String? = null,
    val output: String? = null,
    val opsec: String? = null,
    val opsecNote: String? = null,
    val localInstall: Boolean = false,
    val googleDork: Boolean = false,
    val registration: Boolean = false,
    val editUrl: Boolean = false,
    val api: Boolean = false,
    val invitationOnly: Boolean = false,
    val deprecated: Boolean = false,
    val children: List<OsintNode> = emptyList()
) {
    val isFolder: Boolean get() = type == "folder"
    val isUrl: Boolean get() = type == "url"

    fun toolCount(): Int {
        if (isUrl) return 1
        return children.sumOf { it.toolCount() }
    }

    fun flags(): List<String> {
        val f = mutableListOf<String>()
        if (localInstall) f.add("T")
        if (googleDork) f.add("D")
        if (registration) f.add("R")
        if (editUrl) f.add("M")
        if (api) f.add("API")
        if (invitationOnly) f.add("Invite")
        if (deprecated) f.add("Deprecated")
        return f
    }
}

data class FlatTool(
    val node: OsintNode,
    val path: List<String> // category path
)
