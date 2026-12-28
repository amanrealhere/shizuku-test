package com.samsung.android.app.smartcapture.screenwriter.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenwriter/utils/ScreenWriterUtils;", "", "<init>", "()V", "screenwriter_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenWriterUtils {

    /* JADX INFO: renamed from: a */
    public static final ScreenWriterUtils f15653a = new ScreenWriterUtils();

    /* JADX INFO: renamed from: b */
    public static final String f15654b = "ScreenWriterUtils";

    private ScreenWriterUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m7586a() {
        String str = f15654b;
        try {
            f15653a.getClass();
            Object obj = WindowManager.LayoutParams.class.getField("TYPE_SCREENSHOT_EFFECT").get(null);
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) obj).intValue();
        } catch (IllegalAccessException e2) {
            Log.m6502b(str, e2.toString());
            return 2005;
        } catch (NoSuchFieldException e11) {
            Log.m6502b(str, e11.toString());
            return 2005;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7587b(Context context, int i11, int i12, String str) {
        AbstractC6405j.m14278f(context, "context");
        f15653a.getClass();
        PackageManager packageManager = context.getPackageManager();
        String str2 = f15654b;
        if (packageManager == null || SepWrapper.PackageManager.m6660a(packageManager) < 2) {
            Log.m6504d(str2, "Spen feature is disabled, so do not support finger gesture.");
            return false;
        }
        if (i12 != 2) {
            return !m7588c(i11, str);
        }
        Log.m6504d(str2, "Do not support finger gesture if screenwrite is started from smart select edge.");
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7588c(int i11, String str) {
        return (i11 != 1 || str == null || AbstractC12165o.m21672s(str, "cache", false)) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m7589d(String str) {
        if (str == null) {
            Log.m6504d(f15654b, "isGifFile() path is null");
            return false;
        }
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        if (AbstractC12172v.m21686g(lowerCase, ".gif", false)) {
            return true;
        }
        Locale locale2 = Locale.getDefault();
        AbstractC6405j.m14277e(locale2, "getDefault(...)");
        String lowerCase2 = str.toLowerCase(locale2);
        AbstractC6405j.m14277e(lowerCase2, "toLowerCase(...)");
        return AbstractC12172v.m21686g(lowerCase2, ".agif", false);
    }

    /* JADX INFO: renamed from: e */
    public static final RectF m7590e(RectF rectF, PointF pointF, float f11) {
        if (pointF == null) {
            pointF = new PointF(0.0f, 0.0f);
        }
        float f12 = rectF.left;
        f15653a.getClass();
        float f13 = pointF.x;
        float f14 = rectF.top * f11;
        float f15 = pointF.y;
        return new RectF((f12 * f11) + f13, f14 + f15, (rectF.right * f11) + f13, (rectF.bottom * f11) + f15);
    }
}
