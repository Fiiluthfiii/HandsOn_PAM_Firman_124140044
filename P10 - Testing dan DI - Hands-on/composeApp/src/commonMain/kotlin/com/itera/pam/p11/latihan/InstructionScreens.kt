package com.itera.pam.p11.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Unit Test Dasar - Counter")
        Text("Buka file CounterTest.kt di source set commonTest.")
        Text("Jalankan test increment, decrement, dan reset.")
    }
}

@Composable
fun Handson2Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Test Double - Fake ClockProvider")
        Text("Buka file SessionLoggerTest.kt di source set commonTest.")
        Text("Gunakan TestTimeSource agar pengujian waktu deterministik.")
    }
}

@Composable
fun Handson3Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Koin DI Module")
        Text("Buka file KoinModuleTest.kt di source set commonTest.")
        Text("Pastikan semua dependency pada appModule dapat di-resolve.")
    }
}
