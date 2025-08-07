package com.example.foodwastagetracker5.utils


import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun formatExpiryDate(timestamp: Long): String {
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
    return Instant.ofEpochMilli(timestamp)
        .atZone(ZoneId.systemDefault())
        .toLocalDate()
        .format(formatter)
}
