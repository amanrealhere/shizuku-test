package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import af.C0244b;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Looper;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.MaskedObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectInfo;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureDrawHelperImpl;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.vexfwk.imageclipper.VexFwkImageClipperResultCode;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.imgclipper.VexFwkImageClipper;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkVideoObjectRemover;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J \u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\tH\u0017J \u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J(\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016J\b\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0014\u0010)\u001a\u00020\u0005*\u00020*2\u0006\u0010+\u001a\u00020\u0007H\u0002J\u0014\u0010,\u001a\u00020-*\u00020.2\u0006\u0010+\u001a\u00020\u0007H\u0002J\u0018\u0010/\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u001dH\u0002J\u0018\u00101\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u001dH\u0002J\b\u00102\u001a\u00020\u000eH\u0002¨\u00064"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/VexObjectCaptureImpl;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCapture;", "<init>", "()V", "capture", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "bitmap", "Landroid/graphics/Bitmap;", "shouldDiscard", "", "result", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult;", "shouldRetry", "init", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/MaskedObjectResult;", "x", "", "y", "removeVideoObject", "", "inputPath", "", "outputPath", "videoInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover$ObjectMask;", "mediaScan", "removeImageObject", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", "roi", "Landroid/graphics/Rect;", "imageInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover$ObjectMask;", "release", "isObjectCaptureSupported", "isObjectRemoveSupported", "getObjectCaptureDrawHelper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper;", "context", "Landroid/content/Context;", "toObjectResult", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipResult$Success;", TextConst.KEY_PARAM_SOURCE, "toObjectInfo", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper$ClipBitmap;", "maskedBitmapByIntArray", "array", "extractRectByIntArray", "checkThread", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VexObjectCaptureImpl implements ObjectCapture {
    private static final String SOLUTION_INFO = "vex";
    private static final String TAG = "VexObjectCaptureImpl";
    private static final Companion Companion = new Companion(null);
    private static final long IDLE_TIMEOUT_MS = 30000;
    private static final ReusableSession<VexFwkImageClipper> clipperSession = new ReusableSession<>(IDLE_TIMEOUT_MS, new C0244b(6));

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/VexObjectCaptureImpl$Companion;", "", "<init>", "()V", "TAG", "", "SOLUTION_INFO", "IDLE_TIMEOUT_MS", "", "clipperSession", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ReusableSession;", "Lcom/samsung/android/vexfwk/sdk/imgclipper/VexFwkImageClipper;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkImageClipper.ClipResult capture$lambda$0(Bitmap bitmap, VexFwkImageClipper it) {
        AbstractC6405j.m14278f(it, "it");
        return it.objectCapture(bitmap).get();
    }

    private final void checkThread() {
        if (AbstractC6405j.m14274b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Should be called on worker thread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkImageClipper clipperSession$lambda$15() throws Throwable {
        Object objM20541a;
        VexFwkImageClipper vexFwkImageClipper = new VexFwkImageClipper();
        try {
            objM20541a = vexFwkImageClipper.configure();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return (VexFwkImageClipper) objM20541a;
        }
        vexFwkImageClipper.close();
        throw thM14262a;
    }

    private final Rect extractRectByIntArray(Bitmap bitmap, int[] array) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int length = array.length;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < length; i13++) {
            if (array[i13] != 0) {
                int iFloorMod = Math.floorMod(i13, bitmap.getWidth());
                int iFloorDiv = Math.floorDiv(i13, bitmap.getWidth());
                if (width > iFloorMod) {
                    width = iFloorMod;
                }
                if (height > iFloorDiv) {
                    height = iFloorDiv;
                }
                if (i11 < iFloorMod) {
                    i11 = iFloorMod;
                }
                if (i12 < iFloorDiv) {
                    i12 = iFloorDiv;
                }
            }
        }
        Rect rect = new Rect(width, height, i11, i12);
        int i14 = rect.left;
        int i15 = rect.top;
        int i16 = rect.right;
        int i17 = rect.bottom;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("rect -> left: ", " top: ", " right: ", i14, i15);
        sbM8502s.append(i16);
        sbM8502s.append(" bottom: ");
        sbM8502s.append(i17);
        LibLogger.m5252i(TAG, sbM8502s.toString());
        return rect;
    }

    private final Bitmap maskedBitmapByIntArray(Bitmap bitmap, int[] array) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        int[] iArr2 = new int[array.length];
        int length = array.length;
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = array[i11] != 0 ? iArr[i11] : 0;
        }
        bitmapCreateBitmap.setPixels(iArr2, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldDiscard(VexFwkImageClipper.ClipResult result) {
        if (!(result instanceof VexFwkImageClipper.ClipResult.Error)) {
            return false;
        }
        VexFwkImageClipper.ClipResult.Error error = (VexFwkImageClipper.ClipResult.Error) result;
        return (error.getResultCode() == VexFwkImageClipperResultCode.ERR_NO_OBJECT || error.getResultCode() == VexFwkImageClipperResultCode.ERR_UNSUPPORTED) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldRetry(VexFwkImageClipper.ClipResult result) {
        return (result instanceof VexFwkImageClipper.ClipResult.Error) && ((VexFwkImageClipper.ClipResult.Error) result).getResultCode() == VexFwkImageClipperResultCode.ERR_BAD_STATE;
    }

    private final ObjectInfo toObjectInfo(VexFwkImageClipper.ClipBitmap clipBitmap, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap;
        Rect rect = new Rect(clipBitmap.getRoi());
        rect.intersect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (clipBitmap.getBitmap().getWidth() == rect.width() && clipBitmap.getBitmap().getHeight() == rect.height()) {
            bitmapCreateBitmap = clipBitmap.getBitmap();
        } else {
            int width = clipBitmap.getBitmap().getWidth();
            int height = clipBitmap.getBitmap().getHeight();
            int iWidth = rect.width();
            int iHeight = rect.height();
            StringBuilder sbM8502s = AbstractC2834b.m8502s("normalize ClipBitmap size=", "x", ", roi=", width, height);
            sbM8502s.append(iWidth);
            sbM8502s.append("x");
            sbM8502s.append(iHeight);
            LibLogger.m5253w(TAG, sbM8502s.toString());
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
            AbstractC6405j.m14275c(bitmapCreateBitmap);
        }
        return new ObjectInfo(bitmapCreateBitmap, rect);
    }

    private final ObjectResult toObjectResult(VexFwkImageClipper.ClipResult.Success success, Bitmap bitmap) {
        List listM15779i;
        ObjectInfo objectInfo = toObjectInfo(success.getSingleBitmap(), bitmap);
        if (success.getObjectsBitmap().size() == 1 && AbstractC6405j.m14274b(success.getObjectsBitmap().get(0).getRoi(), success.getSingleBitmap().getRoi()) && success.getObjectsBitmap().get(0).getBitmap().sameAs(success.getSingleBitmap().getBitmap())) {
            LibLogger.m5252i(TAG, "objects: single reused");
            listM15779i = AbstractC7333p.m15779i(objectInfo);
        } else {
            List<VexFwkImageClipper.ClipBitmap> objectsBitmap = success.getObjectsBitmap();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(objectsBitmap, 10));
            Iterator<T> it = objectsBitmap.iterator();
            while (it.hasNext()) {
                arrayList.add(toObjectInfo((VexFwkImageClipper.ClipBitmap) it.next(), bitmap));
            }
            listM15779i = arrayList.isEmpty() ? AbstractC7333p.m15779i(objectInfo) : arrayList;
        }
        return new ObjectResult(true, objectInfo, objectInfo, listM15779i, 0, SOLUTION_INFO, 16, null);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public ObjectResult capture(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        checkThread();
        boolean zIsAvailable = VexFwkImageClipper.INSTANCE.isAvailable();
        C7339v c7339v = C7339v.f30921a;
        if (!zIsAvailable) {
            LibLogger.m5252i(TAG, "VexFwkImageClipper is not available. Returning dummy result.");
            return new ObjectResult(false, new ObjectInfo(bitmap, new Rect()), new ObjectInfo(bitmap, new Rect()), c7339v, 0, null, 48, null);
        }
        VexFwkImageClipper.ClipResult clipResult = (VexFwkImageClipper.ClipResult) clipperSession.use(new VexObjectCaptureImpl$capture$result$1(this), new VexObjectCaptureImpl$capture$result$2(this), new C2143c(bitmap, 0));
        LibLogger.m5252i(TAG, "capture, result: " + clipResult);
        if (clipResult instanceof VexFwkImageClipper.ClipResult.Success) {
            return toObjectResult((VexFwkImageClipper.ClipResult.Success) clipResult, bitmap);
        }
        if (!(clipResult instanceof VexFwkImageClipper.ClipResult.Error)) {
            throw new C0436e0(7);
        }
        VexFwkImageClipper.ClipResult.Error error = (VexFwkImageClipper.ClipResult.Error) clipResult;
        return new ObjectResult(false, new ObjectInfo(bitmap, new Rect()), new ObjectInfo(bitmap, new Rect()), c7339v, error.getResultCode().getValue(), error.getResultCode().name());
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public ObjectCaptureDrawHelper getObjectCaptureDrawHelper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return new ObjectCaptureDrawHelperImpl(context);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public void init() {
        checkThread();
        LibLogger.m5252i(TAG, "init");
        clipperSession.retain(this);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public boolean isObjectCaptureSupported() {
        boolean zIsAvailable = VexFwkImageClipper.INSTANCE.isAvailable();
        LibLogger.m5253w(TAG, "isObjectCaptureSupported, isSupported: " + zIsAvailable);
        return zIsAvailable;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public boolean isObjectRemoveSupported() {
        boolean z9 = VexFwkObjectExtractor.INSTANCE.isAvailable() && VexFwkImageObjectRemover.INSTANCE.isAvailable();
        LibLogger.m5253w(TAG, "isObjectRemoveSupported, isSupported: " + z9);
        return z9;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public void release() {
        checkThread();
        LibLogger.m5252i(TAG, "release");
        clipperSession.release(this);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public Bitmap removeImageObject(Bitmap bitmap, int[] mask, Rect roi) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(mask, "mask");
        AbstractC6405j.m14278f(roi, "roi");
        checkThread();
        if (!VexFwkObjRemover.INSTANCE.isAvailable()) {
            LibLogger.m5252i(TAG, "VexFwkObjRemover is not available. Returning input bitmap.");
            return bitmap;
        }
        VexFwkObjRemover vexFwkObjRemover = new VexFwkObjRemover();
        vexFwkObjRemover.configure();
        try {
            Bitmap bitmap2 = vexFwkObjRemover.removeObject(bitmap, mask, roi).get();
            AbstractC12489ke.m21999a(vexFwkObjRemover, null);
            AbstractC6405j.m14277e(bitmap2, "use(...)");
            return bitmap2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(vexFwkObjRemover, th2);
                throw th3;
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    @InterfaceC6854c
    public int removeVideoObject(String inputPath, String outputPath, VexFwkVideoObjectRemover.ObjectMask videoInputMask, boolean mediaScan) {
        AbstractC6405j.m14278f(inputPath, "inputPath");
        AbstractC6405j.m14278f(outputPath, "outputPath");
        AbstractC6405j.m14278f(videoInputMask, "videoInputMask");
        return -1;
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public int removeImageObject(String inputPath, String outputPath, VexFwkImageObjectRemover.ObjectMask imageInputMask, boolean mediaScan) {
        AbstractC6405j.m14278f(inputPath, "inputPath");
        AbstractC6405j.m14278f(outputPath, "outputPath");
        AbstractC6405j.m14278f(imageInputMask, "imageInputMask");
        checkThread();
        VexFwkImageObjectRemover vexFwkImageObjectRemover = new VexFwkImageObjectRemover();
        VexFwkImageObjectRemover.configure$default(vexFwkImageObjectRemover, null, 1, null);
        try {
            VexFwkNodeResultCode vexFwkNodeResultCode = vexFwkImageObjectRemover.removeObject(inputPath, outputPath, imageInputMask, mediaScan).get();
            AbstractC12489ke.m21999a(vexFwkImageObjectRemover, null);
            return vexFwkNodeResultCode.getValue();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(vexFwkImageObjectRemover, th2);
                throw th3;
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public MaskedObjectResult capture(Bitmap bitmap, float x2, float y6) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        checkThread();
        if (!VexFwkObjectExtractor.INSTANCE.isAvailable()) {
            LibLogger.m5252i(TAG, "VexFwkAILasso is not available. Returning dummy result.");
            return new MaskedObjectResult(false, null, null, null, 0, null, 48, null);
        }
        LibLogger.m5252i(TAG, "segmentObject start");
        VexFwkObjectExtractor vexFwkObjectExtractor = new VexFwkObjectExtractor();
        vexFwkObjectExtractor.configure();
        try {
            VexFwkObjectExtractor.Result result = vexFwkObjectExtractor.extractObject(bitmap, x2, y6).get();
            AbstractC12489ke.m21999a(vexFwkObjectExtractor, null);
            Rect rectExtractRectByIntArray = extractRectByIntArray(bitmap, result.getSegmentationMask());
            Bitmap bitmapMaskedBitmapByIntArray = maskedBitmapByIntArray(bitmap, result.getSegmentationMask());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapMaskedBitmapByIntArray, rectExtractRectByIntArray.left, rectExtractRectByIntArray.top, rectExtractRectByIntArray.width(), rectExtractRectByIntArray.height());
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            bitmapMaskedBitmapByIntArray.recycle();
            LibLogger.m5252i(TAG, "croppedBitmap -> width: " + bitmapCreateBitmap.getWidth() + " height: " + bitmapCreateBitmap.getHeight());
            LibLogger.m5252i(TAG, "maskSegmented (" + result.getSize() + " " + AbstractC7332o.m15727O(AbstractC7329l.m15682P(result.getSegmentationMask()), null, null, null, null, 63) + ")");
            return new MaskedObjectResult(true, bitmapCreateBitmap, result.getSegmentationMask(), rectExtractRectByIntArray, 0, null, 48, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(vexFwkObjectExtractor, th2);
                throw th3;
            }
        }
    }
}
