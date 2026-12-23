package com.swbasmx.mogmomodular.core.money

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

object Money {
    fun parseToCents(text: String): Long? {
        val bd = text.trim().toBigDecimalOrNull() ?: return null
        return bd.multiply(BigDecimal(100)).toLong()
    }

    fun formatCents(cents: Long): String =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-MX")).format(cents / 100.0)
}