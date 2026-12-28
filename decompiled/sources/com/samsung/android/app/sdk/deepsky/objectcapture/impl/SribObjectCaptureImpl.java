package com.samsung.android.app.sdk.deepsky.objectcapture.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Looper;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.MaskedObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectInfo;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureDrawHelperImpl;
import com.samsung.android.ocr.AbstractC2834b;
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
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7339v;
import p008a7.C0153r;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;
import srib.vizinsight.dvs.UNF_Image_Clipper_Interface;
import srib.vizinsight.dvs.UNF_Object_RoI_Info;
import srib.vizinsight.dvs.UNF_Object_Segment_Info;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\f\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J \u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J(\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\b\u0010'\u001a\u00020\u001eH\u0016J\b\u0010(\u001a\u00020\u001eH\u0016J\b\u0010)\u001a\u00020\u0011H\u0002J\f\u0010*\u001a\u00020#*\u00020+H\u0002J\f\u0010,\u001a\u00020\u0019*\u00020-H\u0002J\u0014\u0010.\u001a\u00020\r*\u00020-2\u0006\u0010/\u001a\u00020\u000fH\u0002J,\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020#012\u0006\u0010/\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u00102\u001a\u00020#H\u0002J\f\u00103\u001a\u00020\u001e*\u00020-H\u0002J\f\u00104\u001a\u00020\u0011*\u00020-H\u0002J\f\u00105\u001a\u00020\u0011*\u00020-H\u0002J\u0010\u00106\u001a\u0002072\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u00108\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00109\u001a\u00020!H\u0002J\u0018\u0010:\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00109\u001a\u00020!H\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006@"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/SribObjectCaptureImpl;", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCapture;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "instance", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/SribCaptureWrapper;", "getInstance", "()Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/SribCaptureWrapper;", "instance$delegate", "Lkotlin/Lazy;", "capture", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "bitmap", "Landroid/graphics/Bitmap;", "init", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/MaskedObjectResult;", "x", "", "y", "removeVideoObject", "", "inputPath", "", "outputPath", "videoInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkVideoObjectRemover$ObjectMask;", "mediaScan", "", "removeImageObject", ImageConst.PARAM_MODE_WALLPAPER_MASK, "", "roi", "Landroid/graphics/Rect;", "imageInputMask", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkImageObjectRemover$ObjectMask;", "release", "isObjectCaptureSupported", "isObjectRemoveSupported", "checkThread", "toRect", "Lsrib/vizinsight/dvs/UNF_Object_RoI_Info;", "dump", "Lsrib/vizinsight/dvs/UNF_Object_Segment_Info;", "toObjectResult", "inputImage", "recreateBitmap", "Lkotlin/Pair;", com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst.KEY_RECT, "isEmpty", "check", "recycleObjectsBitmap", "getObjectCaptureDrawHelper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectCaptureDrawHelper;", "maskedBitmapByIntArray", "array", "extractRectByIntArray", "error", "", Contract.MESSAGE, "", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SribObjectCaptureImpl implements ObjectCapture {
    private static final int SINGLE_OBJECT_SIZE = 1;
    private static final int SUCCESS_RETURN_ID = 0;
    private static final String TAG = "SribObjectCaptureImpl";
    private final Context context;

    /* JADX INFO: renamed from: instance$delegate, reason: from kotlin metadata */
    private final Lazy instance;
    private static final Companion Companion = new Companion(null);
    private static final Object CLASS_LOCK = new Object();
    private static final AtomicBoolean IS_INIT_STATE = new AtomicBoolean();

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/impl/SribObjectCaptureImpl$Companion;", "", "<init>", "()V", "CLASS_LOCK", "Ljava/lang/Object;", "IS_INIT_STATE", "Ljava/util/concurrent/atomic/AtomicBoolean;", "TAG", "", "SUCCESS_RETURN_ID", "", "SINGLE_OBJECT_SIZE", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SribObjectCaptureImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.instance = AbstractC11248pe.m20529b(new C0153r(10, this));
    }

    private final void check(UNF_Object_Segment_Info uNF_Object_Segment_Info) {
        if (isEmpty(uNF_Object_Segment_Info)) {
            return;
        }
        if (uNF_Object_Segment_Info.mSingleRect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (uNF_Object_Segment_Info.mSingleBitmap == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (uNF_Object_Segment_Info.solutionInfo == null) {
            throw new IllegalStateException("Required value was null.");
        }
    }

    private final void checkThread() {
        if (AbstractC6405j.m14274b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("Should be called on worker thread");
        }
    }

    private final String dump(UNF_Object_Segment_Info uNF_Object_Segment_Info) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UNF_Object_Segment_RESULT: " + uNF_Object_Segment_Info.hashCode() + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
        sb2.append('\n');
        sb2.append(" mSalientNum: " + uNF_Object_Segment_Info.mSalientNum);
        sb2.append('\n');
        if (!isEmpty(uNF_Object_Segment_Info)) {
            UNF_Object_RoI_Info mSingleRect = uNF_Object_Segment_Info.mSingleRect;
            AbstractC6405j.m14277e(mSingleRect, "mSingleRect");
            sb2.append(" mSingleRect: " + toRect(mSingleRect));
            sb2.append('\n');
            Bitmap bitmap = uNF_Object_Segment_Info.mSingleBitmap;
            Integer numValueOf = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
            Bitmap bitmap2 = uNF_Object_Segment_Info.mSingleBitmap;
            sb2.append(" mSingleBitmap: " + numValueOf + "x" + (bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null));
            sb2.append('\n');
        }
        sb2.append(" errorCode: " + uNF_Object_Segment_Info.errorCode);
        sb2.append('\n');
        sb2.append(" solutionInfo: " + uNF_Object_Segment_Info.solutionInfo);
        sb2.append('\n');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    private final Void error(Object message) {
        throw new IllegalStateException(message.toString());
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

    private final SribCaptureWrapper getInstance() {
        return (SribCaptureWrapper) this.instance.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SribCaptureWrapperImpl instance_delegate$lambda$2(SribObjectCaptureImpl sribObjectCaptureImpl) {
        Object objM20541a;
        try {
            objM20541a = new SribCaptureWrapperImpl();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return (SribCaptureWrapperImpl) objM20541a;
        }
        String message = thM14262a.getMessage();
        if (message == null) {
            message = "";
        }
        sribObjectCaptureImpl.error(message);
        throw new C0436e0(6);
    }

    private final boolean isEmpty(UNF_Object_Segment_Info uNF_Object_Segment_Info) {
        return uNF_Object_Segment_Info.mSalientNum < 1;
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

    private final Pair recreateBitmap(Bitmap inputImage, Bitmap mask, Rect rect) {
        if (mask.getDensity() != this.context.getResources().getDisplayMetrics().densityDpi) {
            mask.setDensity(this.context.getResources().getDisplayMetrics().densityDpi);
        }
        if (inputImage.getDensity() != this.context.getResources().getDisplayMetrics().densityDpi) {
            inputImage.setDensity(this.context.getResources().getDisplayMetrics().densityDpi);
        }
        int width = mask.getWidth();
        int height = mask.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        bitmapCreateBitmap.setDensity(mask.getDensity());
        Bitmap.Config config2 = inputImage.getConfig();
        if (config2 != null) {
            config = config2;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(inputImage.copy(config, true), rect.left, rect.top, rect.width(), rect.height());
        bitmapCreateBitmap2.setDensity(inputImage.getDensity());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(mask, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, paint);
        bitmapCreateBitmap2.recycle();
        return new Pair(bitmapCreateBitmap, rect);
    }

    private final void recycleObjectsBitmap(UNF_Object_Segment_Info uNF_Object_Segment_Info) {
        Bitmap[] bitmapArr = uNF_Object_Segment_Info.mObjectsBitmap;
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

    private final ObjectResult toObjectResult(UNF_Object_Segment_Info uNF_Object_Segment_Info, Bitmap bitmap) {
        check(uNF_Object_Segment_Info);
        if (isEmpty(uNF_Object_Segment_Info)) {
            ObjectInfo objectInfo = new ObjectInfo(bitmap, new Rect());
            ObjectInfo objectInfo2 = new ObjectInfo(bitmap, new Rect());
            int i11 = uNF_Object_Segment_Info.errorCode;
            String str = uNF_Object_Segment_Info.solutionInfo;
            return new ObjectResult(false, objectInfo, objectInfo2, C7339v.f30921a, i11, str == null ? "" : str);
        }
        Bitmap mSingleBitmap = uNF_Object_Segment_Info.mSingleBitmap;
        AbstractC6405j.m14277e(mSingleBitmap, "mSingleBitmap");
        UNF_Object_RoI_Info mSingleRect = uNF_Object_Segment_Info.mSingleRect;
        AbstractC6405j.m14277e(mSingleRect, "mSingleRect");
        Pair pairRecreateBitmap = recreateBitmap(bitmap, mSingleBitmap, toRect(mSingleRect));
        ObjectInfo objectInfo3 = new ObjectInfo((Bitmap) pairRecreateBitmap.f28131a, (Rect) pairRecreateBitmap.f28132b);
        ArrayList arrayList = new ArrayList();
        if (uNF_Object_Segment_Info.mSalientNum == 1) {
            arrayList.add(objectInfo3);
        } else {
            int length = uNF_Object_Segment_Info.mObjectsBitmap.length;
            for (int i12 = 0; i12 < length; i12++) {
                Bitmap bitmap2 = uNF_Object_Segment_Info.mObjectsBitmap[i12];
                AbstractC6405j.m14277e(bitmap2, "get(...)");
                UNF_Object_RoI_Info uNF_Object_RoI_Info = uNF_Object_Segment_Info.mObjectsRect[i12];
                AbstractC6405j.m14277e(uNF_Object_RoI_Info, "get(...)");
                Pair pairRecreateBitmap2 = recreateBitmap(bitmap, bitmap2, toRect(uNF_Object_RoI_Info));
                arrayList.add(new ObjectInfo((Bitmap) pairRecreateBitmap2.f28131a, (Rect) pairRecreateBitmap2.f28132b));
            }
        }
        recycleObjectsBitmap(uNF_Object_Segment_Info);
        int i13 = uNF_Object_Segment_Info.errorCode;
        String str2 = uNF_Object_Segment_Info.solutionInfo;
        return new ObjectResult(true, objectInfo3, objectInfo3, arrayList, i13, str2 == null ? "" : str2);
    }

    private final Rect toRect(UNF_Object_RoI_Info uNF_Object_RoI_Info) {
        return new Rect((int) uNF_Object_RoI_Info.f39111x1, (int) uNF_Object_RoI_Info.f39113y1, (int) uNF_Object_RoI_Info.f39112x2, (int) uNF_Object_RoI_Info.f39114y2);
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCapture
    public ObjectResult capture(Bitmap bitmap) {
        Object objM20541a;
        AbstractC6405j.m14278f(bitmap, "bitmap");
        checkThread();
        if (!IS_INIT_STATE.get()) {
            throw new IllegalStateException("init api must be called first");
        }
        UNF_Object_Segment_Info uNF_Object_Segment_Info = new UNF_Object_Segment_Info();
        uNF_Object_Segment_Info.mSalientNum = 0;
        synchronized (CLASS_LOCK) {
            try {
                getInstance().capture(bitmap, uNF_Object_Segment_Info);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                LibLogger.m5251e(TAG, "capture", thM14262a);
            }
        }
        LibLogger.m5252i(TAG, "capture, outResult: " + dump(uNF_Object_Segment_Info));
        return toObjectResult(uNF_Object_Segment_Info, bitmap);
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
        boolean zIs_Support_Unified_Image_Clipper = UNF_Image_Clipper_Interface.getInstance().Is_Support_Unified_Image_Clipper();
        LibLogger.m5253w(TAG, "isObjectCaptureSupported, isSupported: " + zIs_Support_Unified_Image_Clipper);
        return zIs_Support_Unified_Image_Clipper;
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
        LibLogger.m5252i(TAG, "release SribObjectCapture");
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
        throw new IllegalStateException("init api must be called first");
    }
}
