package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boyoffi9.scifikit.compose.GlitchText
import com.boyoffi9.scifikit.compose.HudFrame
import com.boyoffi9.scifikitdemo.Calm
import com.boyoffi9.scifikitdemo.Dim
import com.boyoffi9.scifikitdemo.SectionLabel

@Composable
internal fun HudSection() {
    Column(verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp)) {
        SectionLabel("HUD frames")
        HudFrame(modifier = Modifier.fillMaxWidth()) {
            Column {
                GlitchText(text = "SYSTEM ONLINE", fontSize = 22.sp, glitch = Calm)
                Dim("Default frame. Takes its colour from the theme.")
            }
        }
        HudFrame(
            modifier = Modifier.fillMaxWidth(),
            accentColor = Color(0xFFFF2D6F),
            chamfer = 22.dp,
        ) {
            Column {
                GlitchText(
                    text = "INTRUSION DETECTED",
                    fontSize = 22.sp,
                    splitColorA = Color(0xFF00E5FF),
                    splitColorB = Color(0xFFFFC400),
                    glitch = Calm,
                    intensity = 1.6f,
                )
                Dim("chamfer = 22.dp, accent #FF2D6F")
            }
        }
        HudFrame(
            modifier = Modifier.fillMaxWidth(),
            accentColor = Color(0xFFB388FF),
            sweep = false,
        ) {
            Column {
                GlitchText(text = "STATIC FRAME", fontSize = 22.sp, glitch = Calm)
                Dim("sweep = false")
            }
        }
        HudFrame(
            modifier = Modifier.fillMaxWidth(),
            accentColor = Color(0xFF7CFFB2),
            scanlines = false,
            sweep = false,
        ) {
            Column {
                GlitchText(text = "CLEAN FRAME", fontSize = 22.sp, glitch = Calm)
                Dim("scanlines = false")
            }
        }
    }
}
