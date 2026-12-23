package com.swbasmx.mogmomodular.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.swbasmx.mogmomodular.data.Repository
import com.swbasmx.mogmomodular.model.Account
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: Repository) : ViewModel() {
    val accounts: StateFlow<List<Account>> =
        repository.accounts().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun movementSum(accountId: Long) = repository.movementSum(accountId)

    companion object {
        fun factory(repository: Repository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return HomeViewModel(repository) as T
                }
            }
    }
}