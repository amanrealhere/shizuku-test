package com.samsung.android.app.sdk.deepsky.textextraction.logger;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/logger/LogUtil;", "", "<init>", "()V", "logString", "", "Landroid/graphics/Bitmap;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LogUtil {
    public static final LogUtil INSTANCE = new LogUtil();

    private LogUtil() {
    }

    public final String logString(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "<this>");
        return AbstractC6317a.m14167k("bitmap=(", "x", ")", bitmap.getWidth(), bitmap.getHeight());
    }
}
