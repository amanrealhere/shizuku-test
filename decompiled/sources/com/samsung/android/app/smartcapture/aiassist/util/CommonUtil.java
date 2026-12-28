package com.samsung.android.app.smartcapture.aiassist.util;

import af.C0254l;
import android.app.SemStatusBarManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/CommonUtil;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CommonUtil {

    /* JADX INFO: renamed from: a */
    public static final CommonUtil f12429a = new CommonUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12430b;

    static {
        Logger.f13199a.getClass();
        f12430b = Logger.Companion.m6513b("CommonUtil");
    }

    private CommonUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6080a(RectF rectF, RectF rect) {
        AbstractC6405j.m14278f(rectF, "<this>");
        AbstractC6405j.m14278f(rect, "rect");
        rectF.left = Math.min(rectF.left, rect.left);
        rectF.top = Math.min(rectF.top, rect.top);
        rectF.right = Math.max(rectF.right, rect.right);
        rectF.bottom = Math.max(rectF.bottom, rect.bottom);
    }

    /* JADX INFO: renamed from: b */
    public static Uri m6081b(int i11) {
        Uri uri = Uri.parse("android.resource://com.samsung.android.app.smartcapture/" + i11);
        AbstractC6405j.m14277e(uri, "parse(...)");
        return uri;
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m6082c(Bitmap screenshot, RectF boundaryRect) {
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        if (boundaryRect.isEmpty()) {
            return Bitmap.createBitmap(screenshot);
        }
        float f11 = boundaryRect.left;
        if (f11 >= 0.0f && boundaryRect.top >= 0.0f && boundaryRect.width() + f11 <= screenshot.getWidth()) {
            if (boundaryRect.height() + boundaryRect.top <= screenshot.getHeight()) {
                return Bitmap.createBitmap(screenshot, (int) boundaryRect.left, (int) boundaryRect.top, (int) boundaryRect.width(), (int) boundaryRect.height());
            }
        }
        int width = screenshot.getWidth();
        int height = screenshot.getHeight();
        LoggerBase loggerBase = f12430b;
        loggerBase.mo6510b("Invalid rect::" + boundaryRect + ArcCommonLog.TAG_COMMA + width + ArcCommonLog.TAG_COMMA + height, new Object[0]);
        Rect rect = new Rect(AbstractC10177l0.m19436b(boundaryRect));
        rect.sort();
        int i11 = rect.left;
        if (i11 < 0) {
            i11 = 0;
        }
        rect.left = i11;
        int i12 = rect.top;
        if (i12 < 0) {
            i12 = 0;
        }
        rect.top = i12;
        int i13 = rect.right;
        int width2 = screenshot.getWidth();
        if (i13 > width2) {
            i13 = width2;
        }
        rect.right = i13;
        int i14 = rect.bottom;
        int height2 = screenshot.getHeight();
        if (i14 > height2) {
            i14 = height2;
        }
        rect.bottom = i14;
        int iWidth = rect.width();
        int iHeight = rect.height();
        loggerBase.mo6509a("modify rect size : " + rect + ArcCommonLog.TAG_COMMA + screenshot.getWidth() + ArcCommonLog.TAG_COMMA + screenshot.getHeight(), new Object[0]);
        return Bitmap.createBitmap(screenshot, rect.left, rect.top, iWidth, iHeight);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6083d(String entityType) {
        AbstractC6405j.m14278f(entityType, "entityType");
        Rune.f13043a.getClass();
        return Rune.m6398q() && EntityType.INSTANCE.toEntityType(entityType) != EntityType.UNIT;
    }

    /* JADX INFO: renamed from: e */
    public static void m6084e(Context context) {
        Object systemService = context.getSystemService("sem_statusbar");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.SemStatusBarManager");
        SemStatusBarManager semStatusBarManager = (SemStatusBarManager) systemService;
        semStatusBarManager.disable(0);
        semStatusBarManager.disable2(0);
    }

    /* JADX INFO: renamed from: f */
    public static String m6085f(Context context, Bitmap bitmap, ImageFileManager.PrepareListener prepareListener, boolean z9, SmartClipDataExtractor.WebData webData, C2paProvenance c2paProvenance) {
        String packageName;
        AbstractC6405j.m14278f(context, "context");
        ComponentName componentNameM6278C = DeviceUtils.m6278C(context);
        if (componentNameM6278C == null || (packageName = componentNameM6278C.getPackageName()) == null) {
            packageName = "";
        }
        String strM6402d = FileUtils.m6402d(context, SmartCaptureConstants.f13410b, System.currentTimeMillis(), DeviceUtils.m6281F(context, packageName), (ImageUtils.m6478o(context) || z9) ? "png" : "jpg");
        ImageFileManager imageFileManager = new ImageFileManager();
        FileSaveTask fileSaveTask = new FileSaveTask(strM6402d, bitmap, webData);
        fileSaveTask.f13133f = c2paProvenance;
        imageFileManager.f13143a.add(0, fileSaveTask);
        imageFileManager.m6463a(context, new C0254l(25, prepareListener));
        AbstractC6405j.m14275c(strM6402d);
        return strM6402d;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m6086g(CommonUtil commonUtil, Context context, Bitmap bitmap, ImageFileManager.PrepareListener prepareListener) {
        C2paProvenance c2paProvenance = C2paProvenance.AI_SELECT;
        commonUtil.getClass();
        m6085f(context, bitmap, prepareListener, false, null, c2paProvenance);
    }
}
