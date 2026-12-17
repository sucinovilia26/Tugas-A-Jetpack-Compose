package com.suciatinovilia.perpustakaanmini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.suciatinovilia.perpustakaanmini.data.remote.RemoteCatalogRepository

class OnlineCatalogViewModelFactory(
    private val repository: RemoteCatalogRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(OnlineCatalogViewModel::class.java))
        return OnlineCatalogViewModel(repository) as T
    }
}