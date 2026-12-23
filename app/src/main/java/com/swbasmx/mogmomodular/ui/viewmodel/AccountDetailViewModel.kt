package com.swbasmx.mogmomodular.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.swbasmx.mogmomodular.data.Repository
import com.swbasmx.mogmomodular.model.Account
import com.swbasmx.mogmomodular.model.Movement
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AccountDetailViewModel(
    private val repository: Repository,
    val accountId: Long
) : ViewModel() {
    val account: StateFlow<Account?> =
        repository.account(accountId).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val movements: StateFlow<List<Movement>> =
        repository.movements(accountId).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalCents: StateFlow<Long> = combine(account, movements) { acc, movs ->
        (acc?.initialAmountCents ?: 0L) + movs.sumOf { it.amountCents }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    fun addMovement(concept: String, amountCents: Long) {
        viewModelScope.launch {
            repository.addMovement(
                Movement(accountId = accountId, concept = concept, amountCents = amountCents)
            )
        }
    }

    companion object {
        fun factory(repository: Repository, accountId: Long): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return AccountDetailViewModel(repository, accountId) as T
                }
            }
    }
}