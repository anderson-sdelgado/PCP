package br.com.usinasantafe.pcp.utils

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

fun dateToDelete(): Date {
    val c: Calendar = Calendar.getInstance()
    c.time = Date()
    c.add(Calendar.DATE, -3)
    return c.time
}

fun String.stringToDate(): Date {
    val formatter = SimpleDateFormat(
        "dd/MM/yyyy HH:mm:ss",
        Locale.getDefault()
    )

    return formatter.parse(this)
        ?: throw IllegalArgumentException("Invalid Date: $this")
}

fun Date.dateToString(): String {
    val formatter = SimpleDateFormat(
        "dd/MM/yyyy HH:mm",
        Locale.forLanguageTag("pt-BR")
    )

    return formatter.format(this)
        ?: throw IllegalArgumentException("Invalid Date: $this")
}