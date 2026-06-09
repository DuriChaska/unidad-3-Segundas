package com.example.unidad_3_23250326

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        // Mantiene el splash de Android visible mientras hace la transición
        splashScreen.setKeepOnScreenCondition { true }

        // Espera 2.5 segundos y abre MainActivity
        android.os.Handler(mainLooper).postDelayed({
            splashScreen.setKeepOnScreenCondition { false }
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 2500)
    }
}