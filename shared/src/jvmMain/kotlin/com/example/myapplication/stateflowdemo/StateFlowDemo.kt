package com.example.myapplication.stateflowdemo

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("=== Urutan asli: '', 'AC', 'AC', 'AC mati' ===")
    val state1 = MutableStateFlow("")
    val ui1 = launch { state1.collect { println("UI menggambar: '$it'") } }
    delay(100); state1.value = "AC"
    delay(100); state1.value = "AC"      // sama -> tidak dipancarkan ulang
    delay(100); state1.value = "AC mati"
    delay(100); ui1.cancel()

    println("\n=== Urutan diganti: '', 'AC', 'AC mati', 'AC' ===")
    val state2 = MutableStateFlow("")
    val ui2 = launch { state2.collect { println("UI menggambar: '$it'") } }
    delay(100); state2.value = "AC"
    delay(100); state2.value = "AC mati"
    delay(100); state2.value = "AC"      // berbeda dari sebelumnya -> dipancarkan lagi
    delay(100); ui2.cancel()
}
