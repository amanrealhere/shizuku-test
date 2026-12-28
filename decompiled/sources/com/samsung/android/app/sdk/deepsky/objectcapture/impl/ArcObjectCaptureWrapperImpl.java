package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import android.graphics.Bitmap;
import android.os.SemSystemProperties;
import com.arcsoft.libobjectcapture.ArcObjectCaptureJNI;
import com.arcsoft.libobjectcapture.parameters.SD_RESULT;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ArcObjectCaptureWrapperImpl;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ArcObjectCaptureWrapper;", "<init>", "()V", "instance", "Lcom/arcsoft/libobjectcapture/ArcObjectCaptureJNI;", "init", "", "getPlatformId", "capture", "", "bitmap", "Landroid/graphics/Bitmap;", "result", "Lcom/arcsoft/libobjectcapture/parameters/SD_RESULT;", "release", "getVersion", "", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ArcObjectCaptureWrapperImpl implements ArcObjectCaptureWrapper {
    private static final String AP_MEDIA_TEK = "mt";
    private static final String AP_QUALCOMM = "qcom";
    private static final String MODEL_A56 = "a56";
    private static final String MODEL_RAINBOW = "r0";
    private static final String MODEL_RAINBOW_PLUS = "g0";
    private static final String MODEL_RAINBOW_ULTRA = "b0";
    private static final String TAG = "ArcObjectCaptureWrapperImpl";
    private final ArcObjectCaptureJNI instance = new ArcObjectCaptureJNI();

    private final int getPlatformId() {
        Object objM20541a;
        int i11;
        String str = SemSystemProperties.get("ro.hardware");
        AbstractC6405j.m14277e(str, "get(...)");
        LibLogger.m5249d(TAG, "getPlatformId, current hardware name: ".concat(str));
        try {
            if (AbstractC12165o.m21672s(str, AP_QUALCOMM, false)) {
                LibLogger.m5249d(TAG, "getPlatformId, DEVICE = qcom");
                i11 = 1;
            } else if (AbstractC12165o.m21672s(str, AP_MEDIA_TEK, false)) {
                LibLogger.m5249d(TAG, "getPlatformId, DEVICE = mt");
                i11 = 3;
            } else {
                String str2 = SemSystemProperties.get("ro.product.device");
                AbstractC6405j.m14277e(str2, "get(...)");
                LibLogger.m5249d(TAG, "getPlatformId, current device name: ".concat(str2));
                if ((AbstractC12165o.m21672s(str2, MODEL_RAINBOW, false) | AbstractC12165o.m21672s(str2, MODEL_RAINBOW_PLUS, false)) || AbstractC12165o.m21672s(str2, MODEL_RAINBOW_ULTRA, false)) {
                    LibLogger.m5249d(TAG, "getPlatformId, DEVICE = S22 S.LSI");
                    i11 = 2;
                } else if (AbstractC12165o.m21672s(str2, MODEL_A56, false)) {
                    LibLogger.m5249d(TAG, "getPlatformId, DEVICE = A56 S.LSI");
                    i11 = 6;
                } else {
                    LibLogger.m5249d(TAG, "getPlatformId, DEVICE = S.LSI");
                    i11 = 4;
                }
            }
            objM20541a = Integer.valueOf(i11);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5250e(TAG, "getPlatformId, onFailure, " + thM14262a);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Integer num = (Integer) objM20541a;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.ArcObjectCaptureWrapper
    public void capture(Bitmap bitmap, SD_RESULT result) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(result, "result");
        LibLogger.m5252i(TAG, "capture, start");
        LibLogger.m5252i(TAG, "capture, done, ret: " + this.instance.OBJECT_CAPTURE_Process(bitmap, result) + ", mSalientNum: " + result.mSalientNum);
        try {
            LibLogger.m5252i(TAG, "capture, recycleObjectsBitmap, done");
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.ArcObjectCaptureWrapper
    public String getVersion() {
        String strOBJECT_CAPTURE_GetVersion = this.instance.OBJECT_CAPTURE_GetVersion();
        AbstractC6405j.m14277e(strOBJECT_CAPTURE_GetVersion, "OBJECT_CAPTURE_GetVersion(...)");
        return strOBJECT_CAPTURE_GetVersion;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.ArcObjectCaptureWrapper
    public int init() {
        LibLogger.m5252i(TAG, "init, start");
        int platformId = getPlatformId();
        LibLogger.m5252i(TAG, "init, platformId: " + platformId);
        int iOBJECT_CAPTURE_Init = this.instance.OBJECT_CAPTURE_Init(platformId);
        LibLogger.m5252i(TAG, "init, done, ret: " + iOBJECT_CAPTURE_Init);
        return iOBJECT_CAPTURE_Init;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.ArcObjectCaptureWrapper
    public int release() {
        LibLogger.m5252i(TAG, "release, start");
        int iOBJECT_CAPTURE_Uninit = this.instance.OBJECT_CAPTURE_Uninit();
        LibLogger.m5252i(TAG, "release, done, ret: " + iOBJECT_CAPTURE_Uninit);
        return iOBJECT_CAPTURE_Uninit;
    }
}
