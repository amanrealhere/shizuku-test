package com.samsung.android.app.smartcapture.baseutil.captureplugin;

import android.graphics.Color;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import mu.AbstractC7313b0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/captureplugin/CapturePluginConstants;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapturePluginConstants {

    /* JADX INFO: renamed from: a */
    public static final CapturePluginConstants f12883a = new CapturePluginConstants();

    /* JADX INFO: renamed from: b */
    public static final HashMap f12884b = AbstractC7313b0.m15638e(new Pair("disableSmartCropSnap", new Pair("Boolean", "false")), new Pair("addDeleteButton", new Pair("Boolean", "false")), new Pair("screenRecorderDoNotDisturb", new Pair("Boolean", "false")), new Pair("chromakeyEnabled", new Pair("Boolean", "false")), new Pair("chromakeyBackgroundAutoDetectionEnabled", new Pair("Boolean", "false")), new Pair("chromakeyBackgroundManualDetectionColor", new Pair("Int", String.valueOf(Color.argb(ScoverState.TYPE_NFC_SMART_COVER, 0, 177, 64)))), new Pair("chromakeySensitivity", new Pair("Int", "50")), new Pair("selfieVideoSetDouble", new Pair("Boolean", "false")), new Pair("primarySwitch", new Pair("Boolean", "true")));

    private CapturePluginConstants() {
    }
}
