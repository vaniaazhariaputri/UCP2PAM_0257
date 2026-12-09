package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.model.Hewan
import com.example.ternakku.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class KatalogState(
    val loading: Boolean = false,
    val list: List<Hewan> = emptyList(),
    val selected: Hewan? = null,
    val error: String? = null,
    val message: String? = null
)

class KatalogViewModel(private val repo: Repository) : ViewModel() {
    private val _state = MutableStateFlow(KatalogState())
    val state: StateFlow<KatalogState> = _state

    private var allData: List<Hewan> = emptyList()

    private fun run(block: suspend () -> Unit) = viewModelScope.launch {
        _state.value = _state.value.copy(loading = true, error = null, message = null)
        try {
            block()
        } catch (e: Exception) {
            _state.value = _state.value.copy(loading = false, error = parseError(e))
        }
    }

    fun load() = run {
        allData = repo.getHewan()
        _state.value = _state.value.copy(loading = false, list = allData)
    }

    fun search(q: String) {
        val key = q.trim()
        val filtered = if (key.isEmpty()) allData else allData.filter {
            it.nama.contains(key, ignoreCase = true) ||
                    it.jenis.contains(key, ignoreCase = true) ||
                    it.status.contains(key, ignoreCase = true)
        }
        _state.value = _state.value.copy(list = filtered)
    }

    fun loadDetail(id: Int) {
        _state.value = _state.value.copy(selected = allData.find { it.id == id })
    }

    fun clearSelected() { _state.value = _state.value.copy(selected = null) }

    fun save(id: Int?, h: Hewan, onDone: () -> Unit) = run {
        if (id == null) repo.createHewan(h) else repo.updateHewan(id, h)
        allData = repo.getHewan()
        _state.value = _state.value.copy(loading = false, list = allData, message = "Berhasil disimpan")
        onDone()
    }

    fun delete(id: Int) = run {
        repo.deleteHewan(id)
        allData = repo.getHewan()
        _state.value = _state.value.copy(loading = false, list = allData, message = "Data dihapus")
    }
}