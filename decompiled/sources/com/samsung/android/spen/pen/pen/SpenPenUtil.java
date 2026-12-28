package com.samsung.android.spen.pen.pen;

import android.content.Context;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/pen/SpenPenUtil;", "", "<init>", "()V", "convertSizeLevelToDpSize", "", "context", "Landroid/content/Context;", "penName", "", "sizeLevel", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPenUtil {
    public static final SpenPenUtil INSTANCE = new SpenPenUtil();

    private SpenPenUtil() {
    }

    public static final float convertSizeLevelToDpSize(Context context, String penName, int sizeLevel) throws IOException {
        AbstractC6405j.m14278f(context, "context");
        SpenPenManager spenPenManager = new SpenPenManager(context);
        try {
            float fConvertSizeLevelToDpSize = spenPenManager.convertSizeLevelToDpSize(context, penName, sizeLevel);
            spenPenManager.close();
            return fConvertSizeLevelToDpSize;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(spenPenManager, th2);
                throw th3;
            }
        }
    }
}
