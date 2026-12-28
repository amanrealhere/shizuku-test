package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollCaptureUtil {
    /* JADX INFO: renamed from: a */
    public static String m7447a(Context context, String str) {
        if (str != null) {
            boolean zM6478o = ImageUtils.m6478o(context);
            if (str.endsWith(".jpg") && zM6478o) {
                return ScrollCaptureUtils.m6617b(str, "png");
            }
            if (str.endsWith(".png") && !zM6478o) {
                return ScrollCaptureUtils.m6617b(str, "jpg");
            }
        }
        return str;
    }
}
