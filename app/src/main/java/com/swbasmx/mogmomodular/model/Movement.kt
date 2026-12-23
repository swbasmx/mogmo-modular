package com.swbasmx.mogmomodular.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "movements",
    foreignKeys = [ForeignKey(
        entity = Account::class,
        parentColumns = ["id"],
        childColumns = ["accountId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("accountId")]
)
data class Movement(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val accountId: Long,
    val concept: String,
    val amountCents: Long,
    val date: Long = System.currentTimeMillis(),
    val note: String? = null
)