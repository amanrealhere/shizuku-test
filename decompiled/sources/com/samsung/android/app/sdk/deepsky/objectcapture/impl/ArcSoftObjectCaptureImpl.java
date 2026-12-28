package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Looper;
import androidx.fragment.app.C0436e0;
import com.arcsoft.libobjectcapture.ArcObjectCaptureUtil;
import com.arcsoft.libobjectcapture.parameters.ARC_SD_OBJECT_BOX;
import com.arcsoft.libobjectcapture.parameters.SD_RESULT;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.MaskedObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectInfo;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureDrawHelperImpl;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkVideoObjectRemover;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import lu.InterfaceC6854c;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7339v;
import p008a7.C0153r;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\f\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J \u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J(\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\b\u0010'\u001a\u00020\u001eH\u0016J\b\u0010(\u001a\u00020\u001eH\u0016J\b\u0010)\u001a\u00020\u0011H\u0002J\f\u0010*\u001a\u00020#*\u00020+H\u0002J\f\u0010,\u001a\u00020\u0019*\u00020-H\u0002J\u0014\u0010.\u001a\u00020\r*\u00020-2\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0010\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000fH\u0002J\f\u00102\u001a\u00020\u001e*\u00020-H\u0002J\f\u00103\u001a\u00020\u0011*\u00020-H\u0002J\f\u00104\u001a\u00020\u0011*\u00020-H\u0002J\u0010\u00105\u001a\u0002062\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u00107\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00108\u001a\u00020!H\u0002J\u0018\u00109\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00108\u001a\u00020!H\u0002J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006?"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ArcSoftObjectCaptureImpl;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCapture;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "instance", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ArcObjectCaptureWrapper;", "getInstance", "()Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ArcObjectCaptureWrapper;", "instance$delegate", "Lkotlin/Lazy;", "capture", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "bitmap", "Landroid/graphics/Bitmap;", "init", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/MaskedObjectResult;", "x", "", "y", "removeVideoObject", "", "inputPath", "", "outputPath", "videoInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover$ObjectMask;", "mediaScan", "", "removeImageObject", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", "roi", "Landroid/graphics/Rect;", "imageInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover$ObjectMask;", "release", "isObjectCaptureSupported", "isObjectRemoveSupported", "checkThread", "toRect", "Lcom/arcsoft/libobjectcapture/parameters/ARC_SD_OBJECT_BOX;", "dump", "Lcom/arcsoft/libobjectcapture/parameters/SD_RESULT;", "toObjectResult", "failureBitmap", "recreateBitmap", TextConst.KEY_PARAM_SOURCE, "isEmpty", "check", "recycleObjectsBitmap", "getObjectCaptureDrawHelper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper;", "maskedBitmapByIntArray", "array", "extarctRectByIntArray", "error", "", Contract.MESSAGE, "", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ArcSoftObjectCaptureImpl implements ObjectCapture {
    private static final int SINGLE_OBJECT_SIZE = 1;
    private static final int SUCCESS_RETURN_ID = 0;
    private static final String TAG = "ArcSoftObjectCaptureImpl";
    private final Context context;

    /* JADX INFO: renamed from: instance$delegate, reason: from kotlin metadata */
    private final Lazy instance;
    private static final Companion Companion = new Companion(null);
    private static final Object CLASS_LOCK = new Object();
    private static final AtomicBoolean IS_INIT_STATE = new AtomicBoolean();

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/ArcSoftObjectCaptureImpl$Companion;", "", "<init>", "()V", "CLASS_LOCK", "Ljava/lang/Object;", "IS_INIT_STATE", "Ljava/util/concurrent/atomic/AtomicBoolean;", "TAG", "", "SUCCESS_RETURN_ID", "", "SINGLE_OBJECT_SIZE", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ArcSoftObjectCaptureImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.instance = AbstractC11248pe.m20529b(new C0153r(9, this));
    }

    private final void check(SD_RESULT sd_result) {
        if (isEmpty(sd_result)) {
            return;
        }
        if (sd_result.mSingleRect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (sd_result.mSingleBitmap == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (sd_result.solutionInfo == null) {
            throw new IllegalStateException("Required value was null.");
        }
    }

    private final void checkThread() {
        if (AbstractC6405j.m14274b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Should be called on worker thread");
        }
    }

    private final String dump(SD_RESULT sd_result) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SD_RESULT: " + sd_result.hashCode() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        sb2.append('\n');
        sb2.append(" mSalientNum: " + sd_result.mSalientNum);
        sb2.append('\n');
        if (!isEmpty(sd_result)) {
            ARC_SD_OBJECT_BOX mSingleRect = sd_result.mSingleRect;
            AbstractC6405j.m14277e(mSingleRect, "mSingleRect");
            sb2.append(" mSingleRect: " + toRect(mSingleRect));
            sb2.append('\n');
            Bitmap bitmap = sd_result.mSingleBitmap;
            Integer numValueOf = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
            Bitmap bitmap2 = sd_result.mSingleBitmap;
            sb2.append(" mSingleBitmap: " + numValueOf + "x" + (bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null));
            sb2.append('\n');
        }
        sb2.append(" errorCode: " + sd_result.errorCode);
        sb2.append('\n');
        sb2.append(" solutionInfo: " + sd_result.solutionInfo);
        sb2.append('\n');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    private final Void error(Object message) {
        throw new IllegalStateException(message.toString());
    }

    private final Rect extarctRectByIntArray(Bitmap bitmap, int[] array) {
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
                } else if (height > iFloorDiv) {
                    height = iFloorDiv;
                } else if (i11 < iFloorMod) {
                    i11 = iFloorMod;
                } else if (i12 < iFloorDiv) {
                    i12 = iFloorDiv;
                }
            }
        }
        Rect rect = new Rect();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("rect -> left: ", " top: ", " right: ", width, height);
        sbM8502s.append(i11);
        sbM8502s.append(" bottom: ");
        sbM8502s.append(i12);
        LibLogger.m5252i(TAG, sbM8502s.toString());
        rect.set(width, height, i11, i12);
        return rect;
    }

    private final ArcObjectCaptureWrapper getInstance() {
        return (ArcObjectCaptureWrapper) this.instance.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArcObjectCaptureWrapperImpl instance_delegate$lambda$2(ArcSoftObjectCaptureImpl arcSoftObjectCaptureImpl) {
        Object objM20541a;
        try {
            objM20541a = new ArcObjectCaptureWrapperImpl();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return (ArcObjectCaptureWrapperImpl) objM20541a;
        }
        String message = thM14262a.getMessage();
        if (message == null) {
            message = "";
        }
        arcSoftObjectCaptureImpl.error(message);
        throw new C0436e0(6);
    }

    private final boolean isEmpty(SD_RESULT sd_result) {
        return sd_result.mSalientNum < 1;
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
            if (array[i11] != 0) {
                iArr2[i11] = iArr[i11];
            } else {
                iArr2[i11] = 0;
            }
        }
        bitmapCreateBitmap.setPixels(iArr2, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    private final Bitmap recreateBitmap(Bitmap source) {
        Bitmap bitmap;
        Object objM20541a;
        int width = source.getWidth();
        int height = source.getHeight();
        LibLogger.m5252i(TAG, "recreateBitmap, width: " + width + ", height: " + height);
        try {
            int[] iArr = new int[width * height];
            bitmap = source;
            try {
                bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                objM20541a = Bitmap.createBitmap(iArr, width, height, Bitmap.Config.ARGB_8888);
            } catch (Throwable th2) {
                th = th2;
                objM20541a = AbstractC11267qe.m20541a(th);
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = source;
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5250e(TAG, "recreateBitmap, error: " + thM14262a.getMessage());
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Bitmap bitmap2 = (Bitmap) objM20541a;
        return bitmap2 == null ? bitmap : bitmap2;
    }

    private final void recycleObjectsBitmap(SD_RESULT sd_result) {
        Bitmap[] bitmapArr = sd_result.mObjectsBitmap;
        if (bitmapArr != null) {
            ArrayList arrayList = new ArrayList();
            for (Bitmap bitmap : bitmapArr) {
                if (!bitmap.isRecycled()) {
                    arrayList.add(bitmap);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
        }
    }

    private final ObjectResult toObjectResult(SD_RESULT sd_result, Bitmap bitmap) {
        check(sd_result);
        if (isEmpty(sd_result)) {
            ObjectInfo objectInfo = new ObjectInfo(bitmap, new Rect());
            ObjectInfo objectInfo2 = new ObjectInfo(bitmap, new Rect());
            int i11 = sd_result.errorCode;
            String str = sd_result.solutionInfo;
            return new ObjectResult(false, objectInfo, objectInfo2, C7339v.f30921a, i11, str == null ? "" : str);
        }
        Bitmap mSingleBitmap = sd_result.mSingleBitmap;
        AbstractC6405j.m14277e(mSingleBitmap, "mSingleBitmap");
        Bitmap bitmapRecreateBitmap = recreateBitmap(mSingleBitmap);
        ARC_SD_OBJECT_BOX mSingleRect = sd_result.mSingleRect;
        AbstractC6405j.m14277e(mSingleRect, "mSingleRect");
        ObjectInfo objectInfo3 = new ObjectInfo(bitmapRecreateBitmap, toRect(mSingleRect));
        ArrayList arrayList = new ArrayList();
        Bitmap[] bitmapArr = sd_result.mObjectsBitmap;
        if (bitmapArr == null || bitmapArr.length == 1) {
            arrayList.add(objectInfo3);
        } else {
            int length = bitmapArr.length;
            for (int i12 = 0; i12 < length; i12++) {
                Bitmap bitmap2 = sd_result.mObjectsBitmap[i12];
                AbstractC6405j.m14277e(bitmap2, "get(...)");
                Bitmap bitmapRecreateBitmap2 = recreateBitmap(bitmap2);
                ARC_SD_OBJECT_BOX arc_sd_object_box = sd_result.mObjectsRect[i12];
                AbstractC6405j.m14277e(arc_sd_object_box, "get(...)");
                arrayList.add(new ObjectInfo(bitmapRecreateBitmap2, toRect(arc_sd_object_box)));
            }
        }
        recycleObjectsBitmap(sd_result);
        int i13 = sd_result.errorCode;
        String str2 = sd_result.solutionInfo;
        return new ObjectResult(true, objectInfo3, objectInfo3, arrayList, i13, str2 == null ? "" : str2);
    }

    private final Rect toRect(ARC_SD_OBJECT_BOX arc_sd_object_box) {
        return new Rect((int) arc_sd_object_box.mLeftTopX, (int) arc_sd_object_box.mLeftTopY, (int) arc_sd_object_box.mRightBottomX, (int) arc_sd_object_box.mRightBottomY);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public ObjectResult capture(Bitmap bitmap) {
        Object objM20541a;
        AbstractC6405j.m14278f(bitmap, "bitmap");
        checkThread();
        if (!IS_INIT_STATE.get()) {
            throw new IllegalStateException("init api must be called first");
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        SD_RESULT sd_result = new SD_RESULT();
        sd_result.mSalientNum = 0;
        synchronized (CLASS_LOCK) {
            try {
                ArcObjectCaptureWrapper arcSoftObjectCaptureImpl = getInstance();
                AbstractC6405j.m14275c(bitmapCopy);
                arcSoftObjectCaptureImpl.capture(bitmapCopy, sd_result);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                LibLogger.m5251e(TAG, "capture", thM14262a);
            }
        }
        LibLogger.m5252i(TAG, "capture, outResult: " + dump(sd_result));
        return toObjectResult(sd_result, bitmap);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public ObjectCaptureDrawHelper getObjectCaptureDrawHelper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return new ObjectCaptureDrawHelperImpl(context);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public void init() {
        checkThread();
        synchronized (CLASS_LOCK) {
            AtomicBoolean atomicBoolean = IS_INIT_STATE;
            if (atomicBoolean.get()) {
                LibLogger.m5253w(TAG, "init, already init state");
                return;
            }
            int iInit = getInstance().init();
            if (iInit != 0) {
                throw new IllegalStateException(("Init failed, ret: " + iInit).toString());
            }
            atomicBoolean.set(true);
            LibLogger.m5252i(TAG, "init, version: " + getInstance().getVersion());
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public boolean isObjectCaptureSupported() {
        boolean zIsSupportObjectCapture = ArcObjectCaptureUtil.isSupportObjectCapture();
        LibLogger.m5253w(TAG, "isObjectCaptureSupported, isSupported: " + zIsSupportObjectCapture);
        return zIsSupportObjectCapture;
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
        LibLogger.m5252i(TAG, "release ArcSoftObjectCapture");
        synchronized (CLASS_LOCK) {
            if (IS_INIT_STATE.getAndSet(false)) {
                getInstance().release();
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public Bitmap removeImageObject(Bitmap bitmap, int[] mask, Rect roi) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(mask, "mask");
        AbstractC6405j.m14278f(roi, "roi");
        checkThread();
        if (!IS_INIT_STATE.get()) {
            throw new IllegalStateException("init api must be called first");
        }
        if (!VexFwkObjRemover.INSTANCE.isAvailable()) {
            LibLogger.m5252i(TAG, "VexFwkObjRemover is not available. Returning input bitmap.");
            return bitmap;
        }
        VexFwkObjRemover vexFwkObjRemover = new VexFwkObjRemover();
        vexFwkObjRemover.configure();
        try {
            Bitmap bitmap2 = vexFwkObjRemover.removeObject(bitmap, mask, roi).get();
            AbstractC12489ke.m21999a(vexFwkObjRemover, null);
            AbstractC6405j.m14275c(bitmap2);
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
        if (IS_INIT_STATE.get()) {
            VexFwkImageObjectRemover vexFwkImageObjectRemover = new VexFwkImageObjectRemover();
            VexFwkImageObjectRemover.configure$default(vexFwkImageObjectRemover, null, 1, null);
            try {
                VexFwkNodeResultCode vexFwkNodeResultCode = vexFwkImageObjectRemover.removeObject(inputPath, outputPath, imageInputMask, true).get();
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
        throw new IllegalStateException("init api must be called first");
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public MaskedObjectResult capture(Bitmap bitmap, float x2, float y6) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        checkThread();
        if (IS_INIT_STATE.get()) {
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
                Rect rectExtarctRectByIntArray = extarctRectByIntArray(bitmap, result.getSegmentationMask());
                Bitmap bitmapMaskedBitmapByIntArray = maskedBitmapByIntArray(bitmap, result.getSegmentationMask());
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapMaskedBitmapByIntArray, rectExtarctRectByIntArray.left, rectExtarctRectByIntArray.top, rectExtarctRectByIntArray.width(), rectExtarctRectByIntArray.height());
                AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                bitmapMaskedBitmapByIntArray.recycle();
                LibLogger.m5252i(TAG, "croppedBitmap -> width: " + bitmapCreateBitmap.getWidth() + " height: " + bitmapCreateBitmap.getHeight());
                LibLogger.m5252i(TAG, "maskSegmented (" + result.getSize() + " " + AbstractC7332o.m15727O(AbstractC7329l.m15682P(result.getSegmentationMask()), null, null, null, null, 63) + ")");
                return new MaskedObjectResult(true, bitmapCreateBitmap, result.getSegmentationMask(), rectExtarctRectByIntArray, 0, null, 48, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(vexFwkObjectExtractor, th2);
                    throw th3;
                }
            }
        }
        throw new IllegalStateException("init api must be called first");
    }
}
