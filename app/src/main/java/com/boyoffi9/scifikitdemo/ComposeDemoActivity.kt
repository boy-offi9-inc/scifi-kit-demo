package com.boyoffi9.scifikitdemo

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

/** Jetpack Compose demo. Same look as the Views demo, same painters underneath.
 *  The UI lives in demo/ — DemoRoot wires the pages, demo/sections holds each tab. */
class ComposeDemoActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val bars = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = bars, navigationBarStyle = bars)
        setContent { DemoRoot(onBack = { finish() }) }
    }
}
