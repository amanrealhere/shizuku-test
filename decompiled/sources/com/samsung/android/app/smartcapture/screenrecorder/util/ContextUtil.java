package com.samsung.android.app.smartcapture.screenrecorder.util;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.screenrecorder.RecorderStatusManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class ContextUtil {
    /* JADX INFO: renamed from: a */
    public static Context m7172a(Context context, int i11) {
        Display displayM6353b = DexUtils.m6353b(context, RecorderStatusManager.f13877f.f13879b);
        if (displayM6353b != null) {
            context = context.createDisplayContext(displayM6353b);
        }
        return context.createWindowContext(i11, null);
    }

    /* JADX INFO: renamed from: b */
    public static Context m7173b(Context context) {
        for (Display display : ((DisplayManager) context.getSystemService("display")).getDisplays("com.samsung.android.hardware.display.category.BUILTIN")) {
            if (display.getDisplayId() == 1) {
                return context.createDisplayContext(display);
            }
        }
        return context;
    }
}
