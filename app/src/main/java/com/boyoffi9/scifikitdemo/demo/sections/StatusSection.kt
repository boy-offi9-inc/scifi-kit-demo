package com.boyoffi9.scifikitdemo.demo.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.boyoffi9.scifikit.compose.NeonAlert
import com.boyoffi9.scifikit.compose.NeonBadge
import com.boyoffi9.scifikit.compose.NeonGauge
import com.boyoffi9.scifikit.compose.NeonProgress
import com.boyoffi9.scifikit.core.NeonAlertPainter.Severity
import com.boyoffi9.scifikit.core.NeonBadgePainter.State
import com.boyoffi9.scifikit.core.NeonGaugePainter.DialStyle
import com.boyoffi9.scifikit.core.NeonGaugePainter.Readout
import com.boyoffi9.scifikit.core.NeonProgressPainter.FillStyle
import com.boyoffi9.scifikitdemo.PickerText
import com.boyoffi9.scifikitdemo.SectionLabel
import com.boyoffi9.scifikitdemo.DemoPanel
import kotlinx.coroutines.delay

@Composable
internal fun StatusSection() {
    var load by remember { mutableFloatStateOf(0.842f) }
    // Real live progress: a simulated feed that wanders instead of static bars.
    var live by remember { mutableFloatStateOf(0.1f) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(60)
            live = (live + 0.008f + (live * 0.02f)) % 1.05f
            if (live > 1f) live = 0f
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionLabel("Neon progress")
        DemoPanel {
            NeonProgress(label = "TELEMETRY FEED", progress = live)
            NeonProgress(label = "SYS. CORE LOAD", progress = load)
            NeonProgress(label = "MEM. ALLOCATION", progress = 0.699f)
            NeonProgress(label = "NET UPLINK", progress = 0.918f)
            NeonProgress(label = "HULL INTEGRITY", progress = 0.78f, showPercent = false)
            NeonProgress(label = "PORT BULKHEAD PRESSURE VESSEL INTEGRITY STATUS", progress = 0.55f)
            NeonProgress(label = "REACTOR OUTPUT", progress = 0.46f, style = FillStyle.Cells)
            NeonProgress(label = "COOLANT TRANSFER", progress = 0.62f, style = FillStyle.Hatch)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(0.2f, 0.55f, 0.842f, 0.95f).forEach { p ->
                    PickerText(
                        text = "${(p * 100).toInt()}%",
                        modifier = Modifier
                            .background(Color(0xFF0B1218))
                            .clickable { load = p }
                            .padding(10.dp),
                    )
                }
            }
        }

        SectionLabel("Neon gauges")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            NeonGauge(progress = 0.72f, modifier = Modifier.size(120.dp), readout = Readout.Percent)
            NeonGauge(
                progress = 130f / 180f,
                value = 130f,
                unit = "KM/H",
                readout = Readout.Value,
                sweepDegrees = 300f,
                ticks = 10,
                modifier = Modifier.size(140.dp),
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            NeonGauge(progress = live, modifier = Modifier.size(120.dp), style = DialStyle.Ring, unit = "%")
            NeonGauge(progress = live, modifier = Modifier.size(120.dp), style = DialStyle.Burst, unit = "PWR")
        }

        SectionLabel("Neon badges")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NeonBadge(text = "BETA", state = State.Normal, filled = true)
            NeonBadge(text = "NEW", state = State.Success, filled = true)
            NeonBadge(text = "PREMIUM", state = State.Warning, filled = true)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NeonBadge(text = "ONLINE", state = State.Success, showDot = true)
            NeonBadge(text = "OFFLINE", state = State.Muted, showDot = true)
            NeonBadge(text = "DANGER", state = State.Danger, filled = true)
        }

        SectionLabel("Neon alerts")
        NeonAlert(text = "SCAN COMPLETE — NO HOSTILES DETECTED", severity = Severity.Success, showChevrons = true)
        NeonAlert(text = "SIGNAL STABLE", severity = Severity.Info, showChevrons = true)
        NeonAlert(text = "CORE TEMPERATURE HIGH", severity = Severity.Warning, hazard = 0.22f)
        NeonAlert(text = "REACTOR OVERLOAD IMMINENT", severity = Severity.Danger, hazard = 0.3f)
    }
}
