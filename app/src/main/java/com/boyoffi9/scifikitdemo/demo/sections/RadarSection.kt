package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.boyoffi9.scifikit.compose.HoloRadar
import com.boyoffi9.scifikit.core.RadarMode
import com.boyoffi9.scifikitdemo.DemoPanel
import com.boyoffi9.scifikitdemo.ModePicker
import com.boyoffi9.scifikitdemo.SectionLabel

@Composable
internal fun RadarSection() {
    var radar by remember { mutableStateOf(RadarMode.Classic) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionLabel("Holo radar")
        DemoPanel {
            ModePicker(RadarMode.entries, radar) { radar = it }
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                HoloRadar(size = 180.dp, accentColor = Color(0xFF00E5FF), radar = radar.config)
            }
        }
    }
}
