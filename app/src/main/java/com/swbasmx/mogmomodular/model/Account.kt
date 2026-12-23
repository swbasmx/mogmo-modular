package com.swbasmx.mogmomodular.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class Account(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val type: AccountType,
    val initialAmountCents: Long = 0,
    val icon: String = "AccountBalance",
    val createdAt: Long = System.currentTimeMillis()
)

enum class AccountType { DEBT, INVESTMENT, SAVING }