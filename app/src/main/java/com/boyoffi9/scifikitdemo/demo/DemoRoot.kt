package com.boyoffi9.scifikitdemo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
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
import com.boyoffi9.scifikit.compose.GlitchText
import com.boyoffi9.scifikit.compose.SciFiTheme
import com.boyoffi9.scifikitdemo.demo.sections.ButtonSection
import com.boyoffi9.scifikitdemo.demo.sections.CardSection
import com.boyoffi9.scifikitdemo.demo.sections.HudSection
import com.boyoffi9.scifikitdemo.demo.sections.LiveConfig
import com.boyoffi9.scifikitdemo.demo.sections.RadarSection
import com.boyoffi9.scifikitdemo.demo.sections.SparklineSection
import com.boyoffi9.scifikitdemo.demo.sections.StatusSection
import com.boyoffi9.scifikitdemo.demo.sections.TextSection
import com.boyoffi9.scifikitdemo.demo.sections.ThemeSection

@Composable
internal fun DemoRoot(onBack: () -> Unit) {
    var selected by remember { mutableStateOf(DemoPalette.Cyan) }
    var page by remember { mutableStateOf(DemoPage.Hud) }

    SciFiTheme(palette = selected.palette) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(SciFiTheme.palette.background))
                .safeDrawingPadding(),
        ) {
            HeroHeader()
            Tabs(page, onSelect = { page = it }, onBack = onBack)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                when (page) {
                    DemoPage.Hud -> HudSection()
                    DemoPage.Text -> TextSection()
                    DemoPage.Radar -> RadarSection()
                    DemoPage.Graph -> SparklineSection()
                    DemoPage.Button -> ButtonSection()
                    DemoPage.Card -> CardSection()
                    DemoPage.Status -> StatusSection()
                    DemoPage.Theme -> ThemeSection(selected) { selected = it }
                    DemoPage.Live -> LiveConfig()
                    DemoPage.All -> {
                        HudSection()
                        TextSection()
                        RadarSection()
                        SparklineSection()
                        ButtonSection()
                        CardSection()
                        StatusSection()
                        ThemeSection(selected) { selected = it }
                        LiveConfig()
                    }
                }
            }
        }
    }
}

/** Hero header: glitch title, subtitle and a version chip. */
@Composable
private fun HeroHeader() {
    Column(modifier = Modifier.fillMaxWidth()) {
        GlitchText(
            text = "SCIFIKIT // COMPOSE",
            modifier = Modifier.padding(start = 20.dp, top = 24.dp),
            fontSize = 26.sp,
            glitch = Calm,
        )
        Dim(
            "Neon HUD components for Views and Compose — one painter, two UIs",
            Modifier.padding(start = 20.dp, top = 4.dp, end = 20.dp),
        )
        Row(
            modifier = Modifier.padding(start = 20.dp, top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Chip("v0.17.1")
            Chip("9 components", accent = false)
        }
        Box(
            modifier = Modifier
                .padding(start = 20.dp, top = 14.dp, end = 20.dp)
                .fillMaxWidth()
                .height(1.dp)
                .background(Color(SciFiTheme.palette.dim).copy(alpha = 0.25f)),
        )
    }
}

@Composable
private fun Chip(text: String, accent: Boolean = true) {
    val palette = SciFiTheme.palette
    BasicText(
        text = text.uppercase(),
        modifier = Modifier
            .background(Color(if (accent) palette.accent else palette.dim).copy(alpha = 0.16f))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        style = TextStyle(
            color = Color(if (accent) palette.accent else palette.dim),
            fontSize = 11.sp,
            letterSpacing = 1.2.sp,
        ),
    )
}

@Composable
private fun Tabs(selected: DemoPage, onSelect: (DemoPage) -> Unit, onBack: () -> Unit) {
    val palette = SciFiTheme.palette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp),
    ) {
        TabText("< VIEWS", false, Color(palette.dim), onBack)
        DemoPage.entries.forEach { entry ->
            TabText(entry.title, entry == selected, Color(if (entry == selected) palette.accent else palette.dim)) {
                onSelect(entry)
            }
        }
    }
}

@Composable
private fun TabText(text: String, selected: Boolean, color: Color, onClick: () -> Unit) {
    Column(modifier = Modifier.clickable(onClick = onClick)) {
        BasicText(
            text = text,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 8.dp),
            style = TextStyle(color = color, fontSize = 14.sp, letterSpacing = 1.4.sp),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(if (selected) Color(SciFiTheme.palette.accent) else Color.Transparent),
        )
    }
}
