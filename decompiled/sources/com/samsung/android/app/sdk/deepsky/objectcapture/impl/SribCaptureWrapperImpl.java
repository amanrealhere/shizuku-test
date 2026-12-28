package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import srib.vizinsight.dvs.UNF_Image_Clipper_Interface;
import srib.vizinsight.dvs.UNF_Object_Segment_Info;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/SribCaptureWrapperImpl;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/SribCaptureWrapper;", "<init>", "()V", "instance", "Lsrib/vizinsight/dvs/UNF_Image_Clipper_Interface;", "kotlin.jvm.PlatformType", "init", "", "capture", "", "bitmap", "Landroid/graphics/Bitmap;", "result", "Lsrib/vizinsight/dvs/UNF_Object_Segment_Info;", "release", "getVersion", "", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SribCaptureWrapperImpl implements SribCaptureWrapper {
    public static final String SUPPORTED_MODEL_B7Q7 = "unifiedclipper";
    private static final String TAG = "SribCaptureWrapperImpl";
    private final UNF_Image_Clipper_Interface instance = UNF_Image_Clipper_Interface.getInstance();

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.SribCaptureWrapper
    public void capture(Bitmap bitmap, UNF_Object_Segment_Info result) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(result, "result");
        LibLogger.m5252i(TAG, "capture, start");
        LibLogger.m5252i(TAG, "capture, done, ret: " + this.instance.Unified_Image_Clipper_Execute(bitmap, result) + ", mSalientNum: " + result.mSalientNum);
        try {
            LibLogger.m5252i(TAG, "capture, recycleObjectsBitmap, done");
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.SribCaptureWrapper
    public String getVersion() {
        String strUnified_Image_Clipper_Get_Version = this.instance.Unified_Image_Clipper_Get_Version();
        AbstractC6405j.m14277e(strUnified_Image_Clipper_Get_Version, "Unified_Image_Clipper_Get_Version(...)");
        return strUnified_Image_Clipper_Get_Version;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.SribCaptureWrapper
    public int init() {
        LibLogger.m5252i(TAG, "init, start");
        int iUnified_Image_Clipper_Init = this.instance.Unified_Image_Clipper_Init();
        LibLogger.m5252i(TAG, "init, done, ret: " + iUnified_Image_Clipper_Init);
        return iUnified_Image_Clipper_Init;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.impl.SribCaptureWrapper
    public int release() {
        LibLogger.m5252i(TAG, "release, start");
        int iUnified_Image_Clipper_DeInit = this.instance.Unified_Image_Clipper_DeInit();
        LibLogger.m5252i(TAG, "release, done, ret: " + iUnified_Image_Clipper_DeInit);
        return iUnified_Image_Clipper_DeInit;
    }
}
