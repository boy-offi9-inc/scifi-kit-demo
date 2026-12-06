package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.boyoffi9.scifikit.compose.SparklineHud
import com.boyoffi9.scifikit.core.SparklineHudPainter
import com.boyoffi9.scifikitdemo.DemoPanel
import com.boyoffi9.scifikitdemo.SectionLabel
import kotlinx.coroutines.delay

@Composable
internal fun SparklineSection() {
    // live sliding telemetry: a wave plus noise, pushed every 120 ms
    val samples = remember { FloatArray(48) { i -> 0.5f + 0.3f * kotlin.math.sin(i / 6f) } }
    var tick by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        var i = 0
        while (true) {
            delay(180)
            i++
            samples.copyInto(samples, 0, 1)
            samples[samples.size - 1] =
                0.5f + 0.3f * kotlin.math.sin(i / 6f) + 0.08f * kotlin.math.sin(i / 1.7f)
            tick++
        }
    }

    // snapshot on every tick so the panels recompose — mutating the array in
    // place is invisible to Compose (identity-based equality)
    val data = remember(tick) { samples.copyOf() }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionLabel("Sparkline HUD")
        DemoPanel {
            SparklineHud(
                data = data,
                label = "CPU LOAD",
                unit = "%",
                minValue = 0f,
                maxValue = 1f,
                warning = 0.85f,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        DemoPanel {
            SparklineHud(
                data = data,
                label = "NET I/O",
                unit = "MB/s",
                style = SparklineHudPainter.Style.Bars,
                minValue = 0f,
                maxValue = 1f,
                gridRows = 2,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        DemoPanel {
            SparklineHud(
                data = data,
                label = "TEMP",
                unit = "\u00b0C",
                style = SparklineHudPainter.Style.Line,
                minValue = 0f,
                maxValue = 1f,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
