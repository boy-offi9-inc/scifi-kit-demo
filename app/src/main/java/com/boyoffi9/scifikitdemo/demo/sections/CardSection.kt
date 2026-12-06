package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boyoffi9.scifikit.compose.SciFiCard
import com.boyoffi9.scifikit.compose.SciFiTheme
import com.boyoffi9.scifikit.core.CardStyle
import com.boyoffi9.scifikitdemo.Dim
import com.boyoffi9.scifikitdemo.SectionLabel

@Composable
internal fun CardSection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionLabel("Sci-fi card")
        SciFiCard(
            modifier = Modifier.fillMaxWidth(),
            style = CardStyle.Panel.config.copy(march = 1f),
            accentColor = Color(0xFFFFC400),
        ) {
            Column(modifier = Modifier.padding(4.dp)) {
                BasicText(
                    "NEW UPDATE",
                    style = TextStyle(color = Color(0xFFFFC400), fontSize = 14.sp),
                )
                Dim(
                    "The panel style: cut corners, layered border, accent bands and marching hazard stripes. Put any composables inside.",
                    Modifier.padding(top = 6.dp),
                )
            }
        }
        SciFiCard(
            modifier = Modifier.fillMaxWidth(),
            style = CardStyle.Outline.config.copy(grid = 0.12f),
        ) {
            Column(modifier = Modifier.padding(4.dp)) {
                BasicText(
                    "OUTLINE // TARGET LOCKED",
                    style = TextStyle(color = Color(SciFiTheme.palette.accent), fontSize = 14.sp),
                )
                Dim(
                    "Thin frame with layered border, corner brackets, a target ring, arrows, dotted rows, a hazard footer and a faint grid.",
                    Modifier.padding(top = 6.dp),
                )
            }
        }
        SciFiCard(
            modifier = Modifier.fillMaxWidth(),
            style = CardStyle.Targeted.config,
            accentColor = Color(0xFFFF3B5C),
        ) {
            Column(modifier = Modifier.padding(4.dp)) {
                BasicText(
                    "TARGETED // TRACKING",
                    style = TextStyle(color = Color(0xFFFF3B5C), fontSize = 14.sp),
                )
                Dim(
                    "Flat-top frame with bracket corners, side ticks, a top hazard strip and a marching target ring. Built for hostile and lock-on states.",
                    Modifier.padding(top = 6.dp),
                )
            }
        }
        SciFiCard(
            modifier = Modifier.fillMaxWidth(),
            style = CardStyle.Terminal.config,
            accentColor = Color(0xFF3BFFA0),
        ) {
            Column(modifier = Modifier.padding(4.dp)) {
                BasicText(
                    "TERMINAL // LOG OUTPUT",
                    style = TextStyle(color = Color(0xFF3BFFA0), fontSize = 14.sp),
                )
                Dim(
                    "Sweep-cut corner, layered inner line, dot rows and edge arrows. A calmer console frame for feed and log content.",
                    Modifier.padding(top = 6.dp),
                )
            }
        }
        SciFiCard(modifier = Modifier.fillMaxWidth(), style = CardStyle.Plain.config) {
            Dim("PLAIN // QUIET CONTAINER", Modifier.padding(4.dp))
        }
    }
}
