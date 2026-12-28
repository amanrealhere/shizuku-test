package com.samsung.android.app.smartcapture.aiassist.rewind;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.IWindowManager;
import com.samsung.android.app.smartcapture.baseutil.reflections.ServiceManager;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageProvider;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RewindImageProvider {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f12182a;

    public RewindImageProvider() {
        Logger.f13199a.getClass();
        this.f12182a = Logger.Companion.m6513b("RewindImageProvider");
    }

    /* JADX INFO: renamed from: a */
    public final List m6023a(Context context) {
        List<Bitmap> list;
        float f11;
        Display displayM6725j = CaptureUtils.m6725j(context);
        Rect rect = new Rect(DeviceUtils.m6336r(context));
        try {
            if (DeviceUtils.m6323k0(context)) {
                rect.set(CaptureUtils.m6721f(context, rect));
            }
            try {
                Object objM6572a = IWindowManager.Stub.m6575a(ServiceManager.m6595a()).m6572a("getAssistScreenshotBitmapForRewind", new Class[0], new Object[0]);
                list = objM6572a instanceof List ? (List) objM6572a : null;
            } catch (Exception e2) {
                Log.e("CaptureUtils", "semSetProcessForeground : e = " + e2);
            }
        } catch (Exception e11) {
            com.samsung.android.app.smartcapture.baseutil.log.Log.m6502b("CaptureUtils", "captureFullScreenForRewind : failed to access screenshot API : " + e11);
            com.samsung.android.app.smartcapture.baseutil.log.Log.m6502b("CaptureUtils", e11.toString());
        }
        if (list == null) {
            com.samsung.android.app.smartcapture.baseutil.log.Log.m6502b("CaptureUtils", "captureFullScreenForRewind : Could not capture the screen! screenBitmap == null, rotation=" + displayM6725j.getRotation());
            list = null;
        } else {
            com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("CaptureUtils", "captureFullScreenForRewind : finished successfully");
        }
        LoggerBase loggerBase = this.f12182a;
        if (list == null || list.isEmpty()) {
            loggerBase.mo6511c("Rewind Rotation change FAILED : empty list", new Object[0]);
            return null;
        }
        if (Rune.f13020O0) {
            Display display = context.getDisplay();
            AbstractC6405j.m14277e(display, "getDisplay(...)");
            Bitmap bitmap = (Bitmap) list.get(0);
            loggerBase.mo6511c(AbstractC0073a.m156h(display.getWidth(), display.getHeight(), ", h=", AbstractC2834b.m8502s("Rewind Rotation image w=", ", h=", ", display w=", bitmap.getWidth(), bitmap.getHeight())), new Object[0]);
            if ((display.getWidth() <= display.getHeight() || bitmap.getWidth() <= bitmap.getHeight()) && (display.getHeight() <= display.getWidth() || bitmap.getHeight() <= bitmap.getWidth())) {
                ArrayList arrayList = new ArrayList();
                for (Bitmap bitmap2 : list) {
                    try {
                        int iM6316h = DeviceUtils.m6316h(context);
                        if (iM6316h != 0) {
                            f11 = 0.0f;
                            if (iM6316h != 1) {
                                if (iM6316h == 8) {
                                    f11 = 90.0f;
                                } else if (iM6316h == 9) {
                                    f11 = 180.0f;
                                }
                            }
                        } else {
                            f11 = 270.0f;
                        }
                        Matrix matrix = new Matrix();
                        matrix.postRotate(f11);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), matrix, true);
                        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                        arrayList.add(bitmapCreateBitmap);
                        if (!bitmapCreateBitmap.equals(bitmap2)) {
                            bitmap2.recycle();
                        }
                    } catch (Exception unused) {
                        loggerBase.mo6511c("Rewind Rotation change FAILED : exception while rotating", new Object[0]);
                        return null;
                    }
                }
                return arrayList;
            }
        }
        loggerBase.mo6511c("Rewind Rotation change FAILED : not required", new Object[0]);
        return list;
    }
}
