package com.samsung.android.app.smartcapture.baseutil.setting;

import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class SmartCaptureConstants {

    /* JADX INFO: renamed from: a */
    public static final List f13409a;

    /* JADX INFO: renamed from: b */
    public static final String f13410b;

    /* JADX INFO: renamed from: c */
    public static final Uri f13411c;

    static {
        String str = Rune.f13062g0 ? "AISelect_" : "SmartSelect_";
        f13409a = List.of("AISelect_", "SmartSelect_");
        f13410b = str.concat("%s_%s");
        f13411c = Uri.parse("content://com.samsung.app.honeyspace.edge.settings.EdgeSettingProvider/handler_transparency");
    }
}
