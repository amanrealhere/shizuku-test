package com.samsung.android.app.smartcapture.baseutil.setting;

import android.content.Context;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Settings$System;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class SmartCaptureSettingsUtils {
    /* JADX INFO: renamed from: a */
    public static int m6695a(Context context, int i11, String str) {
        HashMap map = DeviceUtils.f12964a;
        int iM6672a = SepWrapper.UserHandle.m6672a();
        return ((iM6672a < 150 || iM6672a > 160) && !DeviceUtils.m6315g0(context)) ? Settings.System.getInt(context.getContentResolver(), str, i11) : SepWrapper$Settings$System.m6665a(context.getContentResolver(), str, i11);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6696b() {
        return SepWrapper$Build$VERSION.m6645a() > 140000;
    }
}
