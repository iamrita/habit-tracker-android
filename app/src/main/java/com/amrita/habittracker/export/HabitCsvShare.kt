package com.amrita.habittracker.export

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.amrita.habittracker.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.time.LocalDate
import java.time.format.DateTimeFormatter

object HabitCsvShare {

    suspend fun share(context: Context, csv: String) {
        val uri = withContext(Dispatchers.IO) {
            val exports = File(context.cacheDir, "exports").apply { mkdirs() }
            val stamp = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
            val file = File(exports, "habits_export_$stamp.csv")
            file.writeText(csv)
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file,
            )
        }
        withContext(Dispatchers.Main) {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/csv"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.export_csv_subject))
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(
                Intent.createChooser(send, context.getString(R.string.export_csv_chooser_title)),
            )
        }
    }
}
