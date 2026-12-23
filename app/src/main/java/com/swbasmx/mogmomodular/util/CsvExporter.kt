package com.swbasmx.mogmomodular.util

import android.content.Context
import android.net.Uri
import com.swbasmx.mogmomodular.data.Repository
import com.swbasmx.mogmomodular.model.Account
import kotlinx.coroutines.flow.first
import java.io.OutputStreamWriter

object CsvExporter {
    suspend fun export(context: Context, repository: Repository, uri: Uri) {
        val accounts = repository.accounts().first()
        context.contentResolver.openOutputStream(uri)?.use { os ->
            val w = OutputStreamWriter(os, Charsets.UTF_8)
            w.append("Cuenta,Tipo,SaldoInicial\n")
            accounts.forEach { a ->
                w.append("${a.name},${a.type},${a.initialAmountCents / 100.0}\n")
            }
            w.flush()
        }
    }
}