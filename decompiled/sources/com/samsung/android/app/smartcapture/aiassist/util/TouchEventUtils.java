package com.samsung.android.app.smartcapture.aiassist.util;

import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12171u;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/TouchEventUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TouchEventUtils {

    /* JADX INFO: renamed from: a */
    public static final TouchEventUtils f12474a = new TouchEventUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12475b;

    static {
        Logger.f13199a.getClass();
        f12475b = Logger.Companion.m6513b("TouchEventUtils");
    }

    private TouchEventUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6107a(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        Float fValueOf = null;
        try {
            String string = ReflectionUtils.m6593b(event, null, "getPalm", new Object[0]).toString();
            AbstractC6405j.m14278f(string, "<this>");
            try {
                if (AbstractC12171u.m21684e(string)) {
                    fValueOf = Float.valueOf(Float.parseFloat(string));
                }
            } catch (NumberFormatException unused) {
            }
        } catch (Exception e2) {
            f12475b.mo6510b("checking palm operation has exception, reason = " + e2.getCause() + ", stackTrace = " + e2.getStackTrace(), new Object[0]);
        }
        return fValueOf != null && fValueOf.floatValue() > 0.0f;
    }
}
