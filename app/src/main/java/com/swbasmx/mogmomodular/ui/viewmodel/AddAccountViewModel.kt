package com.swbasmx.mogmomodular.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.swbasmx.mogmomodular.data.Repository
import com.swbasmx.mogmomodular.model.Account
import com.swbasmx.mogmomodular.model.AccountType
import kotlinx.coroutines.launch

class AddAccountViewModel(private val repository: Repository) : ViewModel() {
    fun save(name: String, type: AccountType, initialAmountCents: Long, onDone: () -> Unit) {
        if (name.isBlank()) return
        viewModelScope.launch {
            repository.addAccount(Account(name = name.trim(), type = type, initialAmountCents = initialAmountCents))
            onDone()
        }
    }

    companion object {
        fun factory(repository: Repository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return AddAccountViewModel(repository) as T
                }
            }
    }
}