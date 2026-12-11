package com.osint.toolkit.data

import android.content.Context
import com.google.gson.Gson
import com.osint.toolkit.model.FlatTool
import com.osint.toolkit.model.OsintNode

class OsintRepository(private val context: Context) {
    private val gson = Gson()

    @Volatile
    private var root: OsintNode? = null

    @Volatile
    private var flatIndex: List<FlatTool> = emptyList()

    @Synchronized
    fun getRoot(): OsintNode {
        root?.let { return it }
        val loaded = context.assets.open("arf.json").bufferedReader().use { reader ->
            gson.fromJson(reader, OsintNode::class.java)
        }
        flatIndex = buildIndex(loaded, emptyList())
        root = loaded
        return loaded
    }

    fun getAllTools(): List<FlatTool> {
        if (flatIndex.isEmpty()) getRoot()
        return flatIndex
    }

    fun search(query: String): List<FlatTool> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        return getAllTools().filter { t ->
            t.node.name.lowercase().contains(q) ||
                (t.node.description?.lowercase()?.contains(q) == true) ||
                t.path.any { it.lowercase().contains(q) } ||
                (t.node.url?.lowercase()?.contains(q) == true)
        }.take(200)
    }

    fun findByPath(path: List<String>): OsintNode? {
        var current: OsintNode = getRoot()
        val segments = if (path.firstOrNull() == current.name) path.drop(1) else path
        for (segment in segments) {
            val next = current.children.firstOrNull { it.name == segment } ?: return null
            current = next
        }
        return current
    }

    private fun buildIndex(node: OsintNode, path: List<String>): List<FlatTool> {
        if (node.isUrl) return listOf(FlatTool(node, path))
        val result = mutableListOf<FlatTool>()
        for (child in node.children) {
            result.addAll(buildIndex(child, path + node.name))
        }
        return result
    }
}
