package com.osint.toolkit.ui

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.osint.toolkit.data.OsintRepository
import com.osint.toolkit.model.FlatTool
import com.osint.toolkit.model.OsintNode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class OsintViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = OsintRepository(app.applicationContext)
    private val prefs = app.getSharedPreferences("osint_prefs", Context.MODE_PRIVATE)

    var root by mutableStateOf<OsintNode?>(null)
        private set
    var loading by mutableStateOf(true)
        private set
    var error by mutableStateOf<String?>(null)
        private set

    var searchQuery by mutableStateOf("")
        private set
    var searchResults by mutableStateOf<List<FlatTool>>(emptyList())
        private set

    var favorites by mutableStateOf<Set<String>>(loadFavorites())
        private set

    init {
        viewModelScope.launch {
            try {
                val r = withContext(Dispatchers.IO) { repo.getRoot() }
                root = r
            } catch (e: Exception) {
                error = e.message ?: "Kon framework niet laden"
            } finally {
                loading = false
            }
        }
    }

    private var searchJobVersion = 0L

    fun onSearchQueryChange(q: String) {
        searchQuery = q
        val trimmed = q.trim()
        if (trimmed.length < 2) {
            searchJobVersion++
            searchResults = emptyList()
            return
        }
        val version = ++searchJobVersion
        viewModelScope.launch {
            val results = withContext(Dispatchers.Default) { repo.search(trimmed) }
            if (version == searchJobVersion) {
                searchResults = results
            }
        }
    }

    fun getNodeByPath(path: List<String>): OsintNode? = try {
        repo.findByPath(path)
    } catch (_: Exception) {
        null
    }

    fun isFavorite(url: String): Boolean = favorites.contains(url)

    fun toggleFavorite(url: String) {
        val next = favorites.toMutableSet()
        if (!next.add(url)) next.remove(url)
        favorites = next
        prefs.edit().putStringSet("favorites", next).apply()
    }

    fun favoriteTools(): List<FlatTool> {
        val favs = favorites
        if (favs.isEmpty()) return emptyList()
        return try {
            repo.getAllTools().filter { it.node.url != null && favs.contains(it.node.url) }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun loadFavorites(): Set<String> {
        return prefs.getStringSet("favorites", emptySet())?.toSet() ?: emptySet()
    }
}
