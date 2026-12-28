package com.samsung.android.aidrawing.common.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.reflctions.RefSemWallpaperColors;
import com.samsung.android.aidrawing.common.reflctions.RefSemWallpaperColorsItem;
import com.samsung.android.view.SemWindowManager;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/DisplayUtils;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DisplayUtils {

    /* JADX INFO: renamed from: a */
    public static final DisplayUtils f8715a = new DisplayUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f8716b;

    /* JADX INFO: renamed from: c */
    public static final String f8717c;

    /* JADX INFO: renamed from: d */
    public static final String f8718d;

    /* JADX INFO: renamed from: e */
    public static final String f8719e;

    /* JADX INFO: renamed from: f */
    public static final String f8720f;

    /* JADX INFO: renamed from: g */
    public static String f8721g;

    static {
        Logger.f8663a.getClass();
        f8716b = Logger.Companion.m4849a("DisplayUtils");
        f8717c = "mWindowingMode";
        f8718d = "multi-window";
        f8719e = "freeform";
        f8720f = "fullscreen";
        f8721g = "fullscreen";
    }

    private DisplayUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00db  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104 A[Catch: all -> 0x010c, TRY_LEAVE, TryCatch #2 {, blocks: (B:32:0x0100, B:34:0x0104), top: B:44:0x0100 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static int m4889a(DrawingActivity drawingActivity) throws IOException {
        Bitmap bitmapScreenshot;
        Bitmap bitmapCopy;
        Object objInvoke;
        RefSemWallpaperColors refSemWallpaperColors;
        Object objM4857c;
        RefSemWallpaperColorsItem refSemWallpaperColorsItem;
        Object systemService = drawingActivity.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetricsM4891c = m4891c(drawingActivity);
        Rect rect = new Rect(0, 0, displayMetricsM4891c.widthPixels, displayMetricsM4891c.heightPixels);
        int displayId = defaultDisplay.getDisplayId();
        LoggerBase loggerBase = f8716b;
        try {
            bitmapScreenshot = SemWindowManager.getInstance().screenshot(displayId, 2440, false, rect, (int) (rect.width() * 1.0f), (int) (rect.height() * 1.0f), false);
        } catch (Exception e2) {
            loggerBase.m4852c(AbstractC10177l0.m19440f(e2, "captureScreen : failed to access screenshot API : "), new Object[0]);
            bitmapScreenshot = null;
        }
        if (bitmapScreenshot == null) {
            loggerBase.m4852c("captureScreen : Could not capture the screen!", new Object[0]);
            bitmapCopy = null;
        } else {
            bitmapCopy = bitmapScreenshot.copy(Bitmap.Config.ARGB_8888, true);
        }
        if (bitmapCopy != null) {
            Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
            RefSemWallpaperColors.f8672d.getClass();
            RefSemWallpaperColors refSemWallpaperColors2 = RefSemWallpaperColors.f8673e;
            if (refSemWallpaperColors2 == null) {
                refSemWallpaperColors2 = new RefSemWallpaperColors();
                RefSemWallpaperColors.f8673e = refSemWallpaperColors2;
            }
            Class[] clsArr = {Context.class, Bitmap.class, Rect[].class, Boolean.TYPE};
            Object[] objArr = {drawingActivity, bitmapCopy, new Rect[]{rect2}, Boolean.TRUE};
            Method methodM4858d = refSemWallpaperColors2.m4858d("fromBitmap", clsArr);
            if (methodM4858d == null) {
                Log.d("android.app.SemWallpaperColors", "Cannot invoke there's no method reflection : ".concat("fromBitmap"));
            } else {
                try {
                    objInvoke = methodM4858d.invoke(null, objArr);
                } catch (IllegalAccessException e11) {
                    Log.e("android.app.SemWallpaperColors", " IllegalAccessException encountered invoking fromBitmap" + e11);
                    objInvoke = null;
                } catch (InvocationTargetException e12) {
                    Log.e("android.app.SemWallpaperColors", " InvocationTargetException encountered invoking fromBitmap" + e12);
                    objInvoke = null;
                }
                if (objInvoke != null) {
                    RefSemWallpaperColors.f8672d.getClass();
                    refSemWallpaperColors = RefSemWallpaperColors.f8673e;
                    if (refSemWallpaperColors == null) {
                        refSemWallpaperColors = new RefSemWallpaperColors();
                        RefSemWallpaperColors.f8673e = refSemWallpaperColors;
                    }
                    objM4857c = refSemWallpaperColors.m4857c(objInvoke, "get", new Class[]{Rect.class}, rect2);
                    if (objM4857c != null) {
                        synchronized (RefSemWallpaperColorsItem.f8674d) {
                            refSemWallpaperColorsItem = RefSemWallpaperColorsItem.f8675e;
                            if (refSemWallpaperColorsItem == null) {
                                refSemWallpaperColorsItem = new RefSemWallpaperColorsItem();
                                RefSemWallpaperColorsItem.f8675e = refSemWallpaperColorsItem;
                            }
                        }
                        Object objM4857c2 = refSemWallpaperColorsItem.m4857c(objM4857c, "getFontColor", null, new Object[0]);
                        AbstractC6405j.m14276d(objM4857c2, "null cannot be cast to non-null type kotlin.Int");
                        return ((Integer) objM4857c2).intValue();
                    }
                }
            }
            objInvoke = null;
            if (objInvoke != null) {
                RefSemWallpaperColors.f8672d.getClass();
                refSemWallpaperColors = RefSemWallpaperColors.f8673e;
                if (refSemWallpaperColors == null) {
                    refSemWallpaperColors = new RefSemWallpaperColors();
                    RefSemWallpaperColors.f8673e = refSemWallpaperColors;
                }
                objM4857c = refSemWallpaperColors.m4857c(objInvoke, "get", new Class[]{Rect.class}, rect2);
                if (objM4857c != null) {
                    synchronized (RefSemWallpaperColorsItem.f8674d) {
                        refSemWallpaperColorsItem = RefSemWallpaperColorsItem.f8675e;
                        if (refSemWallpaperColorsItem == null) {
                            refSemWallpaperColorsItem = new RefSemWallpaperColorsItem();
                            RefSemWallpaperColorsItem.f8675e = refSemWallpaperColorsItem;
                        }
                        Object objM4857c3 = refSemWallpaperColorsItem.m4857c(objM4857c, "getFontColor", null, new Object[0]);
                        AbstractC6405j.m14276d(objM4857c3, "null cannot be cast to non-null type kotlin.Int");
                        return ((Integer) objM4857c3).intValue();
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m4890b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return m4891c(context).heightPixels;
    }

    /* JADX INFO: renamed from: c */
    public static DisplayMetrics m4891c(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: renamed from: d */
    public static int m4892d(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return m4891c(context).widthPixels;
    }

    /* JADX INFO: renamed from: e */
    public static int m4893e(Context context) {
        AbstractC6405j.m14278f(context, "context");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4894f(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        if (((WindowManager) systemService).getDefaultDisplay().getRotation() == 0) {
            return true;
        }
        Object systemService2 = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        return ((WindowManager) systemService2).getDefaultDisplay().getRotation() == 2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m4895g() {
        return m4896h() | AbstractC6405j.m14274b(f8721g, f8719e);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m4896h() {
        return AbstractC6405j.m14274b(f8721g, f8718d);
    }

    /* JADX INFO: renamed from: i */
    public static void m4897i(String str) {
        String str2;
        List listM21661P = AbstractC12165o.m21661P(str, new String[]{" "}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM21661P.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str2 = f8717c;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (AbstractC12165o.m21672s((String) next, str2, false)) {
                arrayList.add(next);
            }
        }
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List listM21661P2 = AbstractC12165o.m21661P((String) it2.next(), new String[]{"="}, 6);
            linkedHashMap.put((String) listM21661P2.get(0), ((String) listM21661P2.get(1)).toString());
        }
        String str3 = (String) linkedHashMap.get(str2);
        if (str3 == null) {
            str3 = f8720f;
        }
        f8721g = str3;
    }
}
