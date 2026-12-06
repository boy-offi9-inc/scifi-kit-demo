package com.boyoffi9.scifikitdemo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.boyoffi9.scifikit.compose.HudFrame
import com.boyoffi9.scifikit.compose.SciFiTheme
import com.boyoffi9.scifikit.core.GlitchMode

/** Calm glitch preset used across the demo. */
internal val Calm = GlitchMode.OnTouch.config

internal val LiveColors = listOf(
    Color(0xFF00E5FF),
    Color(0xFFFF2D6F),
    Color(0xFFFFC400),
    Color(0xFF7CFFB2),
    Color(0xFFB388FF),
)

@Composable
internal fun SectionLabel(text: String) {
    BasicText(
        text = text.uppercase(),
        style = TextStyle(
            color = Color(SciFiTheme.palette.dim),
            fontSize = 11.sp,
            letterSpacing = 2.sp,
        ),
    )
}

/** One demo panel: static HUD frame with a spaced content column. */
@Composable
internal fun DemoPanel(
    accentColor: Color = Color(0xFF00E5FF),
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    HudFrame(modifier = modifier.fillMaxWidth(), accentColor = accentColor, sweep = false) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp), content = content)
    }
}

@Composable
internal fun <T : Enum<T>> ModePicker(entries: List<T>, selected: T, onSelect: (T) -> Unit) {
    var open by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { open = !open }
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            PickerText(selected.label())
            PickerText(if (open) "^" else "v")
        }
        if (open) {
            entries.forEach { entry ->
                PickerText(
                    text = entry.label(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF0B1218))
                        .clickable {
                            onSelect(entry)
                            open = false
                        }
                        .padding(14.dp),
                )
            }
        }
    }
}

internal fun Enum<*>.label() = name.replace(Regex("(?<=[a-z])(?=[A-Z])"), " ").uppercase()

@Composable
internal fun PickerText(text: String, modifier: Modifier = Modifier) {
    BasicText(
        text = text,
        modifier = modifier,
        style = TextStyle(color = Color(SciFiTheme.palette.text), fontSize = 15.sp),
    )
}

@Composable
internal fun Dim(text: String, modifier: Modifier = Modifier) {
    BasicText(
        text = text,
        modifier = modifier,
        style = TextStyle(color = Color(SciFiTheme.palette.dim), fontSize = 13.sp),
    )
}
