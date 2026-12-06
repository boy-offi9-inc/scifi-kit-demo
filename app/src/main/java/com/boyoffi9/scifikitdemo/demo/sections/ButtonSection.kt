package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.boyoffi9.scifikit.compose.NeonButton
import com.boyoffi9.scifikit.core.NeonStyle
import com.boyoffi9.scifikitdemo.DemoPanel
import com.boyoffi9.scifikitdemo.Dim
import com.boyoffi9.scifikitdemo.ModePicker
import com.boyoffi9.scifikitdemo.SectionLabel

@Composable
internal fun ButtonSection() {
    var style by remember { mutableStateOf(NeonStyle.Outline) }
    var taps by remember { mutableIntStateOf(0) }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionLabel("Neon buttons")
        DemoPanel {
            ModePicker(NeonStyle.entries, style) { style = it }
            NeonButton(
                text = "ENGAGE",
                onClick = { taps++ },
                modifier = Modifier.fillMaxWidth(),
                style = style.config,
            )
            NeonButton(
                text = "LOCKED",
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                enabled = false,
                style = style.config,
            )
            Dim("TAPS: $taps")
        }
    }
}
