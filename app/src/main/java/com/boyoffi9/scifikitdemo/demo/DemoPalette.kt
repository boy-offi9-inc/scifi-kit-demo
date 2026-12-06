package com.boyoffi9.scifikitdemo

import com.boyoffi9.scifikit.core.SciFiPalette

/** Theme overlays offered by the THEME page. */
internal enum class DemoPalette(val palette: SciFiPalette) {
    Cyan(SciFiPalette()),
    Amber(
        SciFiPalette(
            accent = 0xFFFFC400.toInt(),
            secondary = 0xFFFF5A1F.toInt(),
            text = 0xFFFFF1CC.toInt(),
            dim = 0xFFC9A24A.toInt(),
            background = 0xFF0A0700.toInt(),
            glow = 1.3f,
        ),
    ),
    Phosphor(
        SciFiPalette(
            accent = 0xFF7CFFB2.toInt(),
            secondary = 0xFFC8FF4D.toInt(),
            text = 0xFFD9FFE8.toInt(),
            dim = 0xFF5FA37A.toInt(),
            background = 0xFF03100A.toInt(),
            glow = 1.1f,
        ),
    ),
    Magenta(
        SciFiPalette(
            accent = 0xFFFF2D6F.toInt(),
            secondary = 0xFF00E5FF.toInt(),
            text = 0xFFFFE3EE.toInt(),
            dim = 0xFFC27A94.toInt(),
            background = 0xFF0E0510.toInt(),
            glow = 1.2f,
        ),
    ),
    Mono(
        SciFiPalette(
            accent = 0xFFE0E0E0.toInt(),
            secondary = 0xFF8A8A8A.toInt(),
            text = 0xFFFFFFFF.toInt(),
            dim = 0xFF888888.toInt(),
            background = 0xFF000000.toInt(),
            glow = 0f,
        ),
    ),
}
