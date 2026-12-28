package com.samsung.android.app.sdk.deepsky.objectcapture.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkVideoObjectRemover;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J \u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH'J*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H'J*\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0011\u001a\u00020\u0012H'J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001bH'J\b\u0010\u001d\u001a\u00020\u0012H&J\b\u0010\u001e\u001a\u00020\u0012H&J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H&¨\u0006#À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCapture;", "", "capture", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "bitmap", "Landroid/graphics/Bitmap;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/MaskedObjectResult;", "x", "", "y", "removeVideoObject", "", "inputPath", "", "outputPath", "videoInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover$ObjectMask;", "mediaScan", "", "removeImageObject", "imageInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover$ObjectMask;", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", "roi", "Landroid/graphics/Rect;", "init", "", "release", "isObjectCaptureSupported", "isObjectRemoveSupported", "getObjectCaptureDrawHelper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper;", "context", "Landroid/content/Context;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface ObjectCapture {

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ int removeImageObject$default(ObjectCapture objectCapture, String str, String str2, VexFwkImageObjectRemover.ObjectMask objectMask, boolean z9, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeImageObject");
        }
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        return objectCapture.removeImageObject(str, str2, objectMask, z9);
    }

    static /* synthetic */ int removeVideoObject$default(ObjectCapture objectCapture, String str, String str2, VexFwkVideoObjectRemover.ObjectMask objectMask, boolean z9, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeVideoObject");
        }
        if ((i11 & 8) != 0) {
            z9 = false;
        }
        return objectCapture.removeVideoObject(str, str2, objectMask, z9);
    }

    MaskedObjectResult capture(Bitmap bitmap, float x2, float y6);

    ObjectResult capture(Bitmap bitmap);

    ObjectCaptureDrawHelper getObjectCaptureDrawHelper(Context context);

    void init();

    boolean isObjectCaptureSupported();

    boolean isObjectRemoveSupported();

    void release();

    int removeImageObject(String inputPath, String outputPath, VexFwkImageObjectRemover.ObjectMask imageInputMask, boolean mediaScan);

    Bitmap removeImageObject(Bitmap bitmap, int[] mask, Rect roi);

    @InterfaceC6854c
    int removeVideoObject(String inputPath, String outputPath, VexFwkVideoObjectRemover.ObjectMask videoInputMask, boolean mediaScan);
}
