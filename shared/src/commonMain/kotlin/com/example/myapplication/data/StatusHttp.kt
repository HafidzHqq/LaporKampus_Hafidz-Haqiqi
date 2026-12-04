package com.example.myapplication.data

fun artiStatus(kode: Int): String = when (kode / 100) {
    2 -> "berhasil"
    3 -> "dialihkan"
    4 -> "permintaan kita keliru"
    5 -> "server bermasalah"
    else -> "lainnya"
}
