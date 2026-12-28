package com.samsung.android.aidrawing.imagen.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/utils/BitmapSaveUtil;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BitmapSaveUtil {

    /* JADX INFO: renamed from: a */
    public static final BitmapSaveUtil f9316a = new BitmapSaveUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f9317b;

    static {
        Logger.f8663a.getClass();
        f9317b = Logger.Companion.m4849a("BitmapSaveUtil");
    }

    private BitmapSaveUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static String m4981a(boolean z9, String[] strArr) {
        String strM19442h = String.format("sketch_to_image_%s", Arrays.copyOf(new Object[]{z9 ? new SimpleDateFormat("yyyyMMdd:HHmmss").format(new Date(System.currentTimeMillis())) : new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(System.currentTimeMillis()))}, 1));
        for (String str : strArr) {
            strM19442h = AbstractC10177l0.m19442h(strM19442h, "_", str);
        }
        return strM19442h;
    }

    /* JADX INFO: renamed from: b */
    public static void m4982b(Context context, Bitmap bitmap, String fileName, String str, boolean z9) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(fileName, "fileName");
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new BitmapSaveUtil$saveBitmap$1(context, bitmap, fileName, str, z9, null), 3);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m4983c(BitmapSaveUtil bitmapSaveUtil, Context context, Bitmap bitmap, String str, String str2, int i11) {
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        bitmapSaveUtil.getClass();
        m4982b(context, bitmap, str, str2, false);
    }
}
