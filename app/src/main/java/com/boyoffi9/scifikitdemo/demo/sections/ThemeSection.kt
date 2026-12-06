package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boyoffi9.scifikit.compose.GlitchText
import com.boyoffi9.scifikit.compose.HoloRadar
import com.boyoffi9.scifikit.compose.HudFrame
import com.boyoffi9.scifikitdemo.Calm
import com.boyoffi9.scifikitdemo.DemoPalette
import com.boyoffi9.scifikitdemo.Dim
import com.boyoffi9.scifikitdemo.ModePicker
import com.boyoffi9.scifikitdemo.SectionLabel

@Composable
internal fun ThemeSection(selected: DemoPalette, onSelect: (DemoPalette) -> Unit) {
    HudFrame(modifier = Modifier.fillMaxWidth(), sweep = false) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SectionLabel("Theme overlays")
            ModePicker(DemoPalette.entries, selected, onSelect)
            GlitchText(text = "THEMED // FOLLOWS THE PALETTE", fontSize = 18.sp, glitch = Calm)
            HoloRadar(size = 140.dp)
            Dim("Every colour here comes from the theme.")
        }
    }
}
