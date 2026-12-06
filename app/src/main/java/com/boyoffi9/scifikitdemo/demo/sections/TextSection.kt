package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boyoffi9.scifikit.compose.GlitchText
import com.boyoffi9.scifikit.core.DecodeMode
import com.boyoffi9.scifikit.core.GlitchMode
import com.boyoffi9.scifikit.core.TouchMode
import com.boyoffi9.scifikitdemo.Calm
import com.boyoffi9.scifikitdemo.DemoPanel
import com.boyoffi9.scifikitdemo.ModePicker
import com.boyoffi9.scifikitdemo.SectionLabel

@Composable
internal fun TextSection() {
    var replay by remember { mutableIntStateOf(0) }
    var decode by remember { mutableStateOf(DecodeMode.Classic) }
    var glitch by remember { mutableStateOf(GlitchMode.Standard) }
    var touch by remember { mutableStateOf(TouchMode.Burst) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionLabel("Glitch text")
        DemoPanel(Color(0xFFB388FF)) {
            ModePicker(DecodeMode.entries, decode) { decode = it }
            GlitchText(
                text = "ACCESS GRANTED // NODE 7F",
                fontSize = 20.sp,
                glitch = Calm,
                decode = decode.config,
                replayKey = replay,
            )
        }
        DemoPanel(Color(0xFFFFC400), Modifier.clickable { replay++ }) {
            GlitchText(text = "REPLAY DECODE >", fontSize = 18.sp, glitch = Calm)
        }
        DemoPanel(Color(0xFFFF2D6F)) {
            ModePicker(GlitchMode.entries, glitch) { glitch = it }
            GlitchText(text = "INTRUSION DETECTED", fontSize = 22.sp, glitch = glitch.config)
        }
        DemoPanel(Color(0xFF7CFFB2)) {
            ModePicker(TouchMode.entries, touch) { touch = it }
            GlitchText(text = "PRESS AND DRAG HERE", fontSize = 26.sp, glitch = Calm, touch = touch.config)
        }
    }
}
