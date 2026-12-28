package com.samsung.android.imagetranslation.inpainting;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.aicraft.support.C2068b;
import com.samsung.android.imagetranslation.TaskListener;
import com.samsung.android.imagetranslation.common.Dump;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.imagetranslation.data.LttEngineException;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.vexfwk.param.VexFwkObjectRemoverMode;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjRemover;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public class InpainterHelper {
    public static final int INITIALIZATION_SUCCESS = 1;
    public static final int PROCESSING_SUCCESS = 2;
    private static final String TAG = "InpainterHelper";
    private static InpainterHelper m_inpainterHelper;
    private CountDownLatch latch;
    VexFwkObjRemover vexFwkObjRemover;
    private TaskListener m_taskListener = null;
    private int m_requestId = -1;

    public enum MaskLevel {
        BLOCK,
        LINE,
        WORD,
        CHAR;

        public int getMaskValue() {
            return ordinal();
        }
    }

    private InpainterHelper() {
    }

    public static synchronized InpainterHelper createInstance() {
        try {
            if (m_inpainterHelper == null) {
                m_inpainterHelper = new InpainterHelper();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m_inpainterHelper;
    }

    private Rect getBoundingRect(ArrayList<Point> arrayList, int i11, int i12) {
        int i13 = EnumC1814f0.EDITION_MAX_VALUE;
        int i14 = Integer.MIN_VALUE;
        int i15 = Integer.MIN_VALUE;
        int i16 = Integer.MAX_VALUE;
        for (Point point : arrayList) {
            if (point.x < 0) {
                point.x = 0;
            }
            if (point.x > i11) {
                point.x = i11;
            }
            if (point.y < 0) {
                point.y = 0;
            }
            if (point.y > i12) {
                point.y = i12;
            }
            int i17 = point.x;
            if (i17 < i13) {
                i13 = i17;
            }
            if (i17 > i14) {
                i14 = i17;
            }
            int i18 = point.y;
            if (i18 < i16) {
                i16 = i18;
            }
            if (i18 > i15) {
                i15 = i18;
            }
        }
        return new Rect(i13, i16, i14, i15);
    }

    private MaskLevel getInpaintingMaskLevel() {
        if (!Dump.IS_INIT_DUMP_SUCCESS) {
            return MaskLevel.LINE;
        }
        String str = Dump.INPAINTING_MASK_LEVEL;
        str.getClass();
        switch (str) {
            case "B":
                return MaskLevel.BLOCK;
            case "C":
                return MaskLevel.CHAR;
            case "W":
                return MaskLevel.WORD;
            default:
                return MaskLevel.LINE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getInpaintedFrame$0(InpainterParam inpainterParam, Bitmap bitmap, Throwable th2) {
        String str = TAG;
        LTTLogger.m8357i(str, "getInpaintedFrame: Inpainted image received for req id = " + inpainterParam.getRequestId());
        if (th2 != null) {
            LTTLogger.m8355e(str, "getInpaintedBitmap: req id = " + inpainterParam.getRequestId() + " Exception = " + th2.getMessage());
            this.latch.countDown();
            this.m_taskListener.onFailure(this.m_requestId, LttEngineErrors.ERROR_INPAINTING_PROCESSING_FAILED);
        }
        if (bitmap == null) {
            LTTLogger.m8357i(str, "getInpaintedBitmap: Failed to generate inpainted image for req id = " + inpainterParam.getRequestId());
            this.latch.countDown();
            this.m_taskListener.onFailure(this.m_requestId, LttEngineErrors.ERROR_INPAINTING_PROCESSING_FAILED);
            return;
        }
        InpainterResult inpainterResult = new InpainterResult();
        inpainterResult.setInpaintedBitmap(bitmap);
        LTTLogger.m8354d(str, "Inpainted Bitmap Height and Width : " + bitmap.getHeight() + " " + bitmap.getWidth());
        if (Dump.IS_INPAINTED_FRAME_ENABLED) {
            Dump.dumpBitmap(bitmap, "inpainted_image" + System.currentTimeMillis() + ".png", "InpaintedImage");
        }
        this.latch.countDown();
        this.m_taskListener.onInpaintingSuccess(this.m_requestId, inpainterResult);
    }

    private static void releaseInpainterHelper() {
        m_inpainterHelper = null;
    }

    public int getInpaintedFrame(InpainterParam inpainterParam) throws LttEngineException {
        LTTLogger.m8354d(TAG, "getInpaintedFrame : E");
        this.m_requestId = inpainterParam.getRequestId();
        Bitmap inputImage = inpainterParam.getInputImage();
        ArrayList arrayList = new ArrayList();
        Iterator<LttOcrResult.BlockInfo> it = inpainterParam.getLttOcrResult().getBlockInfoList().iterator();
        while (it.hasNext()) {
            Collections.addAll(arrayList, it.next().getPoly());
        }
        try {
            int width = inputImage.getWidth();
            int height = inputImage.getHeight();
            int i11 = width * height;
            inputImage.getPixels(new int[i11], 0, width, 0, 0, width, height);
            if (i11 != inpainterParam.getInputMask().length) {
                LTTLogger.m8355e(TAG, "image and mask dimension is different");
                throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_IMG_DIM_MISMATCH, "image and mask dimension is different");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                this.latch = new CountDownLatch(1);
                if (this.vexFwkObjRemover == null) {
                    throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_VEX_MANAGER_NULL, "VEX - Manager not initialized properly");
                }
                Rect rect = new Rect(0, 0, width, height);
                String str = TAG;
                LTTLogger.m8357i(str, "getInpaintedFrame: Inpainting requested for req id = " + inpainterParam.getRequestId());
                this.vexFwkObjRemover.removeObject(inputImage, inpainterParam.getInputMask(), rect).whenComplete((BiConsumer<? super Bitmap, ? super Throwable>) new C2068b(2, this, inpainterParam));
                this.latch.await();
                LTTLogger.m8358p(str, "Inpainting Processing Time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                LTTLogger.m8354d(str, "getInpaintedFrame : X");
                return 2;
            } catch (Exception e2) {
                LTTLogger.m8355e(TAG, "exception: " + e2.getMessage());
                throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_PROCESSING_FAILED, "Inpainting processing failed");
            }
        } catch (Exception e11) {
            LTTLogger.m8355e(TAG, "input image decode failed");
            throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_IMG_DECODING_FAILED, e11.getMessage());
        }
    }

    public int initializeInpainter(InpainterInitParam inpainterInitParam) throws LttEngineException {
        this.m_taskListener = inpainterInitParam.get_taskListener();
        try {
            if (!VexFwkObjRemover.isAvailable()) {
                throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_NOT_SUPPORTED, "VexFwk not supported on device !!");
            }
            VexFwkObjRemover vexFwkObjRemover = new VexFwkObjRemover();
            this.vexFwkObjRemover = vexFwkObjRemover;
            vexFwkObjRemover.configure(VexFwkObjectRemoverMode.LOW_QUALITY);
            LTTLogger.m8354d(TAG, "VEX - configured");
            return 1;
        } catch (Exception e2) {
            LTTLogger.m8355e(TAG, "exception: " + e2.getMessage());
            throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_INITIALIZATION_FAILED, "VEX - initialization failed");
        }
    }

    public void releaseInpainter() {
        VexFwkObjRemover vexFwkObjRemover = this.vexFwkObjRemover;
        if (vexFwkObjRemover != null) {
            vexFwkObjRemover.close();
            this.vexFwkObjRemover = null;
        }
        CountDownLatch countDownLatch = this.latch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.latch = null;
        }
        releaseInpainterHelper();
        LTTLogger.m8357i(TAG, "releaseInpainter: Inpainter service released");
    }
}
