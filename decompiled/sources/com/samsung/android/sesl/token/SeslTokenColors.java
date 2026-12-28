package com.samsung.android.sesl.token;

/* JADX INFO: loaded from: classes2.dex */
public final class SeslTokenColors {
    public static final SeslTokenColors INSTANCE = new SeslTokenColors();
    public static final SeslTokenColorScheme light = SeslTokenLightColorScheme.INSTANCE;
    public static final SeslTokenColorScheme dark = SeslTokenDarkColorScheme.INSTANCE;

    public final SeslTokenColorScheme forDarkTheme(boolean z9) {
        return z9 ? dark : light;
    }

    public final SeslTokenColorScheme getDark() {
        return dark;
    }

    public final SeslTokenColorScheme getLight() {
        return light;
    }
}
