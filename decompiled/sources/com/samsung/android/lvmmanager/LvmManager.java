package com.samsung.android.lvmmanager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.protobuf.EnumC1814f0;
import com.samsung.advmmutils.BitmapUtils;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource;
import com.samsung.android.lvmmanager.p065ai.runnable.RequestRunnable;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.ImageToPromptRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.SketchGuidedEditingRequestContent;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.LvmUtils;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.android.lvmmanager.utils.filters.HumanFaceFilter;
import com.samsung.android.lvmmanager.utils.filters.PostHumanFaceFilter;
import com.samsung.android.lvmmanager.utils.filters.PreHumanFaceFilter;
import com.samsung.android.lvmmanager.utils.logger.LogLvmToServerTime;
import com.samsung.android.lvmmanager.utils.logger.LogPostProcDuration;
import com.samsung.android.lvmmanager.utils.logger.LogServerLog;
import com.samsung.android.lvmmanager.utils.logger.LogSubmissionTime;
import com.samsung.android.lvmmanager.utils.logger.LogTotalDuration;
import com.samsung.android.lvmmanager.utils.logger.Logger;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.objectremovallib.ObjectRemovalManager;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import p004a3.AbstractC0073a;
import p015ak.RunnableC0272g;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class LvmManager {
    private static final String LIB_VERSION = "1.0.45";
    public static final int OBJECT_REMOVAL_MASK_EXPAND_RADIUS = 3;
    private static final String TAG = "LvmManager";
    private static final String THREAD_NAME = "LvmManagerThread";
    private Handler mBgHandler;
    private HandlerThread mBgHandlerThread;
    private boolean mIsHandlerPost;
    private ObjectRemovalManager mObjectRemovalManager;
    ConcurrentLinkedQueue<RequestRunnable> mRequestRunnables = new ConcurrentLinkedQueue<>();
    private final int boundary = 15;
    private final int margin = 60;
    private final int INTEGER_MAX = EnumC1814f0.EDITION_MAX_VALUE;
    private final int INTEGER_MIN = Integer.MIN_VALUE;

    public class BitmapAndRect {
        Bitmap bitmap;
        Rect rect;

        public BitmapAndRect() {
        }
    }

    public enum POST_HUMAN_FACE_FILTER_MODE {
        UPDATE_FLAGS_AND_NONE_STOP,
        UPDATE_FLAGS_AND_STOPPABLE
    }

    public LvmManager() {
        LogFilter.m8460i(TAG, "@ctor, lvm manager v1.0.45");
    }

    private void checkThread() {
        if (this.mBgHandlerThread != null) {
            LogFilter.m8460i(TAG, "LvmManager - BgThread is already initialized. id = " + this.mBgHandlerThread.getThreadId());
            return;
        }
        HandlerThread handlerThread = new HandlerThread(THREAD_NAME);
        this.mBgHandlerThread = handlerThread;
        handlerThread.start();
        this.mBgHandler = new Handler(this.mBgHandlerThread.getLooper());
        this.mIsHandlerPost = false;
        LogFilter.m8460i(TAG, "LvmManager - init Start mBgHandlerThread id = " + this.mBgHandlerThread.getThreadId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void convert128ToWhite(EditImageRequestContent content, EditImageRequestContent originalContent) {
        int[] iArrConvertBitmapToIntArray = Utils.convertBitmapToIntArray(content.maskImage);
        for (int i11 = 0; i11 < content.maskImage.getHeight() * content.maskImage.getWidth(); i11++) {
            int iRed = Color.red(iArrConvertBitmapToIntArray[i11]);
            if (iRed >= 64 && iRed < 192) {
                iArrConvertBitmapToIntArray[i11] = -1;
            }
        }
        Utils.safeRecycle(content.maskImage, originalContent.maskImage);
        content.maskImage = Bitmap.createBitmap(iArrConvertBitmapToIntArray, content.maskImage.getWidth(), content.maskImage.getHeight(), Bitmap.Config.ARGB_8888);
    }

    private void doInPaintingPreProcessing(Bitmap inputImage, Bitmap mask) {
        int height = inputImage.getHeight();
        int width = inputImage.getWidth();
        int[] iArrConvertBitmapToIntArray = Utils.convertBitmapToIntArray(inputImage);
        int[] iArrConvertBitmapToIntArray2 = Utils.convertBitmapToIntArray(mask);
        Rect rect = new Rect(0, 0, width, height);
        for (int i11 = 0; i11 < width * height; i11++) {
            if (((iArrConvertBitmapToIntArray2[i11] >> 16) & ScoverState.TYPE_NFC_SMART_COVER) == 0) {
                iArrConvertBitmapToIntArray2[i11] = 0;
            }
        }
        try {
            this.mObjectRemovalManager.doObjectRemovalWithLoad(iArrConvertBitmapToIntArray, iArrConvertBitmapToIntArray2, width, height, rect);
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private Bitmap getBitmapFromResult(AIDelegate.ResponseResult result, int imageIndex) {
        AIDelegate.RESPONSE_IMAGE_TYPE response_image_type = result.responseImageType;
        if (response_image_type == AIDelegate.RESPONSE_IMAGE_TYPE.BASE64) {
            String[] strArr = result.base64Images;
            if (strArr == null) {
                LogFilter.m8459e(TAG, "@getBitmapFromResult, b64 images are null");
                return null;
            }
            String str = strArr[imageIndex];
            if (!StringUtil.isNullOrEmpty(str)) {
                return Utils.decodeBase64(str);
            }
            LogFilter.m8459e(TAG, "@getBitmapFromResult, b64 image is null");
            return null;
        }
        if (response_image_type == AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED) {
            byte[][] bArr = result.bytesImages;
            if (bArr == null) {
                LogFilter.m8459e(TAG, "@getBitmapFromResult, bytes images are null");
                return null;
            }
            byte[] bArr2 = bArr[imageIndex];
            if (bArr2 != null) {
                return BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
            }
            LogFilter.m8459e(TAG, "@getBitmapFromResult, bytes image is null");
            return null;
        }
        if (response_image_type != AIDelegate.RESPONSE_IMAGE_TYPE.BITMAP) {
            LogFilter.m8459e(TAG, "@getBitmapFromResult, not supported response type " + result.responseImageType);
            return null;
        }
        Bitmap[] bitmapArr = result.bitmapImages;
        if (bitmapArr == null) {
            LogFilter.m8459e(TAG, "@getBitmapFromResult, bitmap images are null");
            return null;
        }
        Bitmap bitmap = bitmapArr[imageIndex];
        if (bitmap != null) {
            return bitmap;
        }
        LogFilter.m8459e(TAG, "@getBitmapFromResult, bitmap image is null");
        return null;
    }

    private int getFaceFilterFlagsLength(AIDelegate.ResponseResult result) {
        AIDelegate.RESPONSE_IMAGE_TYPE response_image_type = result.responseImageType;
        if (response_image_type == AIDelegate.RESPONSE_IMAGE_TYPE.BASE64) {
            String[] strArr = result.base64Images;
            if (strArr != null) {
                return strArr.length;
            }
            LogFilter.m8459e(TAG, "@getFaceFilterFlagsLength, b64 images are null");
            return 0;
        }
        if (response_image_type == AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED) {
            byte[][] bArr = result.bytesImages;
            if (bArr != null) {
                return bArr.length;
            }
            LogFilter.m8459e(TAG, "@getFaceFilterFlagsLength, bytes images are null");
            return 0;
        }
        if (response_image_type != AIDelegate.RESPONSE_IMAGE_TYPE.BITMAP) {
            LogFilter.m8459e(TAG, "@getFaceFilterFlagsLength, not supported response type " + result.responseImageType);
            return 0;
        }
        Bitmap[] bitmapArr = result.bitmapImages;
        if (bitmapArr != null) {
            return bitmapArr.length;
        }
        LogFilter.m8459e(TAG, "@getFaceFilterFlagsLength, bitmap images are null");
        return 0;
    }

    private int getrandom(int div) {
        return (int) (Math.random() * ((double) (div + 1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isHumanFaceFiltered(Bitmap base, Bitmap mask, HumanFaceFilter humanFaceFilter) {
        LogFilter.m8460i(TAG, "@isHumanFaceFiltered, use filter. human face filter. pre : " + (humanFaceFilter instanceof PreHumanFaceFilter));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (base.getWidth() != mask.getWidth() || base.getHeight() != mask.getHeight()) {
            LogFilter.m8460i(TAG, "@isHumanFaceFiltered, mask and base size is not equaled");
            return false;
        }
        boolean zIsNormal = humanFaceFilter.isNormal(base, mask);
        LogFilter.m8460i(TAG, "@isHumanFaceFiltered, human face filter time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (zIsNormal) {
            LogFilter.m8460i(TAG, "@isHumanFaceFiltered, an anomaly is not detected");
            return false;
        }
        LogFilter.m8460i(TAG, "@isHumanFaceFiltered, an anomaly is detected");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isHumanFaceFilteredPostProcessing(AIDelegate.ResponseResult result, EditImageRequestContent requestContent, POST_HUMAN_FACE_FILTER_MODE mode) {
        if (result == null) {
            LogFilter.m8459e(TAG, "@isHumanFaceFilteredPostProcessing, ResponseResult is null. pass this filter");
            return false;
        }
        int faceFilterFlagsLength = getFaceFilterFlagsLength(result);
        if (faceFilterFlagsLength == 0) {
            LogFilter.m8459e(TAG, "@isHumanFaceFilteredPostProcessing, src len is zero");
            return false;
        }
        result.isFaceFiltered = new boolean[faceFilterFlagsLength];
        for (int i11 = 0; i11 < faceFilterFlagsLength; i11++) {
            Bitmap bitmapFromResult = getBitmapFromResult(result, i11);
            result.isFaceFiltered[i11] = isHumanFaceFiltered(bitmapFromResult, requestContent.maskImage, new PostHumanFaceFilter());
            if (result.responseImageType != AIDelegate.RESPONSE_IMAGE_TYPE.BITMAP) {
                Utils.safeRecycle(bitmapFromResult);
            }
            if (result.isFaceFiltered[i11]) {
                LogFilter.m8461w(TAG, "@isHumanFaceFilteredPostProcessing, filtered " + i11);
                if (mode == POST_HUMAN_FACE_FILTER_MODE.UPDATE_FLAGS_AND_STOPPABLE) {
                    LogFilter.m8460i(TAG, "@isHumanFaceFilteredPostProcessing, return true");
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0() {
        if (this.mObjectRemovalManager != null) {
            LogFilter.m8460i(TAG, "release mObjectRemovalModel");
            this.mObjectRemovalManager.releaseLib();
            this.mObjectRemovalManager = null;
        }
        if (this.mBgHandlerThread != null) {
            LogFilter.m8460i(TAG, "releaseLib End mBgHandlerThread id = " + this.mBgHandlerThread.getId());
            this.mBgHandlerThread.quit();
            this.mBgHandler = null;
        }
    }

    private Bitmap makeAnchorMask(int[] originMask, int width, int height, Rect rect) {
        int i11;
        int i12;
        Rect rect2;
        if (rect == null) {
            return null;
        }
        int[] iArr = (int[]) originMask.clone();
        int i13 = getrandom(10) - 5;
        for (int i14 = getrandom(15); i14 < height; i14 += 90 + i13) {
            int i15 = getrandom(15);
            while (i15 < width) {
                if (i14 < rect.top || i14 > rect.bottom || i15 > rect.right || i15 < rect.left) {
                    i11 = width;
                    i12 = height;
                    rect2 = rect;
                } else {
                    i11 = width;
                    i12 = height;
                    rect2 = rect;
                    makeBox(iArr, i11, i12, i14 + getrandom(30), i15 + getrandom(30), rect2);
                    i13 = getrandom(10) - 5;
                }
                i15 += 90 + i13;
                width = i11;
                height = i12;
                rect = rect2;
            }
        }
        int i16 = width;
        int i17 = height;
        for (int i18 = 0; i18 < i16 * i17; i18++) {
            int iRed = Color.red(iArr[i18]);
            if (iRed >= 64 && iRed < 192) {
                iArr[i18] = -1;
            }
        }
        return Bitmap.createBitmap(iArr, i16, i17, Bitmap.Config.ARGB_8888);
    }

    private void makeBox(int[] arr, int width, int height, int y6, int x2, Rect rect) {
        int i11;
        for (int i12 = 0; i12 < 30 && (i11 = y6 + i12) < rect.bottom && i11 < height; i12++) {
            for (int i13 = 0; i13 < 30; i13++) {
                int i14 = x2 + i13;
                if (i14 >= rect.right || i14 >= width) {
                    break;
                }
                int i15 = (i11 * width) + i14;
                int iRed = Color.red(arr[i15]);
                if (iRed < 64 || iRed >= 192) {
                    arr[i15] = 0;
                }
            }
        }
    }

    private BitmapAndRect makeSquareMask(EditImageRequestContent content, EditImageRequestContent originalContent) {
        Utils.convertBitmapToIntArray(content.maskImage);
        int width = content.maskImage.getWidth();
        int height = content.maskImage.getHeight();
        int i11 = width;
        int i12 = height;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < width; i15++) {
            for (int i16 = 0; i16 < height; i16++) {
                if (content.maskImage.getPixel(i15, i16) == -1) {
                    if (i15 < i11) {
                        i11 = i15;
                    }
                    if (i15 > i13) {
                        i13 = i15;
                    }
                    if (i16 < i12) {
                        i12 = i16;
                    }
                    if (i16 > i14) {
                        i14 = i16;
                    }
                }
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(content.maskImage, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(i11, i12, i13, i14, paint);
        BitmapAndRect bitmapAndRect = new BitmapAndRect();
        bitmapAndRect.bitmap = bitmapCreateBitmap;
        bitmapAndRect.rect = new Rect(i11, i12, i13, i14);
        return bitmapAndRect;
    }

    private void printBitmapConfig(Bitmap bitmap, String tag) {
        if (bitmap == null) {
            LogFilter.m8461w(TAG, Log.TAG_SEPARATOR + tag + ", bitmap is null");
            return;
        }
        if (bitmap.isRecycled()) {
            LogFilter.m8461w(TAG, Log.TAG_SEPARATOR + tag + ", bitmap is recycled");
            return;
        }
        Locale locale = Locale.US;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int height2 = bitmap.getHeight() * bitmap.getWidth();
        StringBuilder sbM171w = AbstractC0073a.m171w(Log.TAG_SEPARATOR, width, tag, ", w * h = tot,  ", " * ");
        sbM171w.append(height);
        sbM171w.append(" = ");
        sbM171w.append(height2);
        LogFilter.m8460i(TAG, sbM171w.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void printElapsedTime(long connectorRequestMs, long runnableMs, long requestEditImageMs) {
        LogFilter.m8460i(TAG, "End postProcessing");
        LogFilter.m8460i(TAG, "edit image response time : " + (System.currentTimeMillis() - connectorRequestMs));
        LogFilter.m8460i(TAG, "edit image runnable time : " + (System.currentTimeMillis() - runnableMs));
        LogFilter.m8460i(TAG, "edit image total time : " + (System.currentTimeMillis() - requestEditImageMs));
    }

    private void printFilterConfigs(EditImageRequestContent requestContent) {
        LogFilter.m8460i(TAG, "@checkFilterConfigs, hum pre " + requestContent.useHumanFilterPreProcessing);
        LogFilter.m8460i(TAG, "@checkFilterConfigs, hum post " + requestContent.useHumanFilterPostProcessing);
        LogFilter.m8460i(TAG, "@checkFilterConfigs, obj " + requestContent.useObjectRemoval);
        LogFilter.m8460i(TAG, "@checkFilterConfigs, mirr " + requestContent.useMirrorPadding);
        LogFilter.m8460i(TAG, "@checkFilterConfigs, anchor " + requestContent.useAnchorMask);
    }

    private void printImgConfig(EditImageRequestContent requestContent) {
        LogFilter.m8460i(TAG, "@printImgConfig.Edit");
        printBitmapConfig(requestContent.baseImage, "printImgConfig.baseImage");
        printBitmapConfig(requestContent.maskImage, "printImgConfig.maskImage");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void recycleMutualContent(EditImageRequestContent mutableContent, EditImageRequestContent originContent) {
        LogFilter.m8460i(TAG, "@onResponse: try to recycle mutableContent.baseImage");
        Utils.safeRecycle(mutableContent.baseImage, originContent.baseImage);
        LogFilter.m8460i(TAG, "@onResponse: is originContent.baseImage recycled? " + originContent.baseImage.isRecycled());
        LogFilter.m8460i(TAG, "@onResponse: try to recycle mutableContent.maskImage");
        Utils.safeRecycle(mutableContent.maskImage, originContent.maskImage);
        LogFilter.m8460i(TAG, "@onResponse: is originContent.maskImage recycled? " + originContent.maskImage.isRecycled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runAnchorMask(EditImageRequestContent originContent, EditImageRequestContent mutableContent) {
        LogFilter.m8460i(TAG, "use filter. anchor mask");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int height = mutableContent.maskImage.getHeight();
        int width = mutableContent.maskImage.getWidth();
        int[] iArrConvertBitmapToIntArray = Utils.convertBitmapToIntArray(mutableContent.maskImage);
        LogFilter.m8460i(TAG, "@run: create mask ms " + (System.currentTimeMillis() - jCurrentTimeMillis2));
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        for (int i11 = 0; i11 < width * height; i11++) {
            if (((iArrConvertBitmapToIntArray[i11] >> 16) & ScoverState.TYPE_NFC_SMART_COVER) == 0) {
                iArrConvertBitmapToIntArray[i11] = 0;
            }
        }
        LogFilter.m8460i(TAG, "@run: convert mask ms " + (System.currentTimeMillis() - jCurrentTimeMillis3));
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        Bitmap bitmapMakeAnchorMask = makeAnchorMask(iArrConvertBitmapToIntArray, width, height, mutableContent.innerRect);
        LogFilter.m8460i(TAG, "@run: make anchor mask ms " + (System.currentTimeMillis() - jCurrentTimeMillis4));
        if (bitmapMakeAnchorMask == null) {
            LogFilter.m8459e(TAG, "error. anchor mask bitmap is null. using input mask bitmap");
        } else {
            LogFilter.m8460i(TAG, "@run: try to recycle mutableContent.maskImage (replace with anchored mask)");
            Utils.safeRecycle(mutableContent.maskImage, originContent.maskImage);
            LogFilter.m8460i(TAG, "@run: is originContent.maskImage recycled? " + originContent.maskImage.isRecycled());
            mutableContent.maskImage = bitmapMakeAnchorMask;
        }
        LogFilter.m8460i(TAG, "anchor mask filter time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private synchronized void runInBackground(final Runnable r5) {
        HandlerThread handlerThread;
        try {
            if (this.mBgHandler == null || (handlerThread = this.mBgHandlerThread) == null) {
                LogFilter.m8460i(TAG, "mBgHandler == null , mBgHandlerThread == null");
            } else {
                if (handlerThread.getState() != Thread.State.RUNNABLE) {
                    HandlerThread handlerThread2 = new HandlerThread(THREAD_NAME);
                    this.mBgHandlerThread = handlerThread2;
                    handlerThread2.start();
                    this.mBgHandler = new Handler(this.mBgHandlerThread.getLooper());
                    LogFilter.m8460i(TAG, "make new handler thread " + this.mBgHandlerThread.getThreadId());
                }
                boolean zPost = this.mBgHandler.post(r5);
                this.mIsHandlerPost = zPost;
                if (zPost) {
                    LogFilter.m8460i(TAG, "mBgHandler.post success");
                } else {
                    LogFilter.m8460i(TAG, "mBgHandler.post fail");
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runMirrorPadding(EditImageRequestContent mutableContent, final EditImageRequestContent originContent) {
        if (mutableContent.baseImageRect == null) {
            LogFilter.m8459e(TAG, "@mirror, rect is null");
            return;
        }
        LogFilter.m8460i(TAG, "@runMirrorPadding, use filter. mirror");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmap = mutableContent.baseImage;
        mutableContent.baseImage = LvmUtils.mirrorFill(bitmap, mutableContent.innerRect);
        LogFilter.m8460i(TAG, "@runMirrorPadding: try to recycle temp");
        Utils.safeRecycle(bitmap, originContent.baseImage);
        LogFilter.m8460i(TAG, "@runMirrorPadding: is originContent.baseImage recycled? " + originContent.baseImage.isRecycled());
        LogFilter.m8460i(TAG, "End doOutPainting");
        LogFilter.m8460i(TAG, "mirror filter time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateResultBufferToUnfilteredOnly(AIDelegate.ResponseResult result, int noneFaceFilteredCnt) {
        Bitmap[] bitmapArr;
        AIDelegate.RESPONSE_IMAGE_TYPE response_image_type = result.responseImageType;
        int i11 = 0;
        if (response_image_type == AIDelegate.RESPONSE_IMAGE_TYPE.BASE64) {
            String[] strArr = result.base64Images;
            if (strArr == null) {
                return;
            }
            result.base64Images = new String[noneFaceFilteredCnt];
            int i12 = 0;
            while (i11 < strArr.length) {
                if (result.isFaceFiltered[i11]) {
                    LogFilter.m8460i(TAG, "@onResponse, skip, face filtered at " + i11);
                } else {
                    String[] strArr2 = result.base64Images;
                    if (i12 >= strArr2.length) {
                        return;
                    }
                    strArr2[i12] = strArr[i11];
                    i12++;
                }
                i11++;
            }
            return;
        }
        if (response_image_type == AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED) {
            byte[][] bArr = result.bytesImages;
            if (bArr == null) {
                return;
            }
            result.bytesImages = new byte[noneFaceFilteredCnt][];
            int i13 = 0;
            while (i11 < bArr.length) {
                if (result.isFaceFiltered[i11]) {
                    LogFilter.m8460i(TAG, "result is face filtered " + i11);
                } else {
                    byte[][] bArr2 = result.bytesImages;
                    if (i13 >= bArr2.length) {
                        return;
                    }
                    bArr2[i13] = bArr[i11];
                    i13++;
                }
                i11++;
            }
            return;
        }
        if (response_image_type != AIDelegate.RESPONSE_IMAGE_TYPE.BITMAP || (bitmapArr = result.bitmapImages) == null) {
            return;
        }
        result.bitmapImages = new Bitmap[noneFaceFilteredCnt];
        int i14 = 0;
        while (i11 < bitmapArr.length) {
            if (result.isFaceFiltered[i11]) {
                LogFilter.m8460i(TAG, "result is face filtered " + i11);
                Utils.safeRecycle(bitmapArr[i11]);
            } else {
                Bitmap[] bitmapArr2 = result.bitmapImages;
                if (i14 >= bitmapArr2.length) {
                    return;
                }
                bitmapArr2[i14] = bitmapArr[i11];
                i14++;
            }
            i11++;
        }
    }

    public void cancelAll() {
        if (this.mBgHandler == null || !this.mBgHandlerThread.isAlive()) {
            LogFilter.m8460i(TAG, "@cancelAll cancel reject");
            return;
        }
        for (RequestRunnable requestRunnable : this.mRequestRunnables) {
            LogFilter.m8460i(TAG, "@cancel " + requestRunnable);
            this.mBgHandler.removeCallbacks(requestRunnable);
            requestRunnable.cancel();
        }
        this.mRequestRunnables.clear();
    }

    public Bitmap ganFill(Context context, Bitmap input, Bitmap mask, Rect innerRect) {
        int[] iArrConvertBitmapToIntArray;
        try {
            if (this.mObjectRemovalManager == null) {
                LogFilter.m8460i(TAG, "create object removal manager");
                this.mObjectRemovalManager = new ObjectRemovalManager(context);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!this.mObjectRemovalManager.loadModel()) {
                LogFilter.m8460i(TAG, "object removal is not loaded. using input base image");
                return input;
            }
            LogFilter.m8460i(TAG, "object removal is loaded");
            Rect rect = innerRect != null ? innerRect : new Rect(0, 0, input.getWidth(), input.getHeight());
            Bitmap bitmapCopy = mask.copy(mask.getConfig(), true);
            Bitmap zeroOutsideRect = Utils.setZeroOutsideRect(bitmapCopy, rect);
            LogFilter.m8460i(TAG, "@run: try to recycle maskCpy");
            Utils.safeRecycle(bitmapCopy, mask);
            LogFilter.m8460i(TAG, "@run: is originContent.maskImage recycled? " + mask.isRecycled());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int height = input.getHeight();
            int width = input.getWidth();
            int[] iArrConvertBitmapToIntArray2 = Utils.convertBitmapToIntArray(input);
            if (zeroOutsideRect == null || zeroOutsideRect.isRecycled()) {
                iArrConvertBitmapToIntArray = Utils.convertBitmapToIntArray(mask);
            } else {
                iArrConvertBitmapToIntArray = Utils.convertBitmapToIntArray(zeroOutsideRect);
                LogFilter.m8460i(TAG, "@run: try to recycle innerMask");
                Utils.safeRecycle(zeroOutsideRect, mask);
                LogFilter.m8460i(TAG, "@run: is originContent.maskImage recycled? " + mask.isRecycled());
            }
            LogFilter.m8460i(TAG, "@run: create mask ms " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            Rect rect2 = new Rect(0, 0, width, height);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            for (int i11 = 0; i11 < width * height; i11++) {
                if (((iArrConvertBitmapToIntArray[i11] >> 16) & ScoverState.TYPE_NFC_SMART_COVER) == 0) {
                    iArrConvertBitmapToIntArray[i11] = 0;
                }
            }
            LogFilter.m8460i(TAG, "@run: convert mask ms " + (System.currentTimeMillis() - jCurrentTimeMillis3));
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            int[] iArrDoExpansionOrErosionEx = BitmapUtils.doExpansionOrErosionEx(iArrConvertBitmapToIntArray, 3, -1, width, height);
            LogFilter.m8460i(TAG, "@run: expand mask ms " + (System.currentTimeMillis() - jCurrentTimeMillis4));
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            Bitmap bitmapDoObjectRemovalSync = this.mObjectRemovalManager.doObjectRemovalSync(iArrConvertBitmapToIntArray2, iArrDoExpansionOrErosionEx, width, height, rect2);
            LogFilter.m8460i(TAG, "@run: removal ms " + (System.currentTimeMillis() - jCurrentTimeMillis5));
            LogFilter.m8460i(TAG, "object removal load proc time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (bitmapDoObjectRemovalSync != null) {
                return bitmapDoObjectRemovalSync;
            }
            LogFilter.m8459e(TAG, "error. obj removed bitmap is null. using input bitmap");
            return input;
        } catch (Exception e2) {
            e2.printStackTrace();
            LogFilter.m8459e(TAG, "ObjectRemovalManager exception occur. return the input bitmap");
            return input;
        }
    }

    public void loadGanModel(Context context) {
        try {
            if (this.mObjectRemovalManager == null) {
                LogFilter.m8460i(TAG, "create object removal manager");
                this.mObjectRemovalManager = new ObjectRemovalManager(context);
            }
            this.mObjectRemovalManager.loadModel();
        } catch (Exception e2) {
            LogFilter.m8459e(TAG, "model load failed. " + e2.getMessage());
        }
    }

    public void printLastLog(long postProcMs, long logId, long connectorRequestMs) {
        LogServerLog logServerLog;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Logger.getInstance().put(logId, new LogPostProcDuration().setParams(Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis - postProcMs)));
        Logger.getInstance().put(logId, new LogTotalDuration().setParams(Long.valueOf(jCurrentTimeMillis - connectorRequestMs)));
        Logger.Log log = Logger.getInstance().getLog(logId);
        if (log != null && (logServerLog = (LogServerLog) log.getLogItem("LogServerLog")) != null) {
            log.remove(logServerLog);
            logServerLog.setVisibility(true);
            log.put(logServerLog);
        }
        try {
            Logger.getInstance().print(logId, true);
        } catch (Exception e2) {
            LogFilter.m8459e(TAG, e2.getMessage());
        }
    }

    public void release() {
        cancelAll();
        checkThread();
        runInBackground(new RunnableC0272g(8, this));
    }

    public void requestEditImage(final Context context, final EditImageRequestContent requestContent, final ConnectorSource connectorSource, final AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@requestEditImage, 1.0.45");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Logger.getInstance().put(jCurrentTimeMillis, new LogSubmissionTime().setParams(Long.valueOf(jCurrentTimeMillis)));
        printFilterConfigs(requestContent);
        printImgConfig(requestContent);
        cancelAll();
        RequestRunnable requestRunnable = new RequestRunnable(connectorSource) { // from class: com.samsung.android.lvmmanager.LvmManager.1
            @Override // java.lang.Runnable
            public void run() {
                C28131 c28131;
                try {
                    LogFilter.m8460i(LvmManager.TAG, "@requestEditImage, using sync obj removal");
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    final EditImageRequestContent editImageRequestContent = requestContent;
                    final EditImageRequestContent editImageRequestContent2 = (EditImageRequestContent) editImageRequestContent.mo22723clone();
                    editImageRequestContent2.logId = jCurrentTimeMillis;
                    if (editImageRequestContent2.useObjectRemoval) {
                        Bitmap bitmapGanFill = LvmManager.this.ganFill(context, editImageRequestContent2.baseImage, editImageRequestContent2.maskImage, editImageRequestContent2.baseImageRect);
                        LogFilter.m8460i(LvmManager.TAG, "@requestEditImage,  try to recycle mutableContent.baseImage (replace with removed bitmap)");
                        Utils.safeRecycle(editImageRequestContent2.baseImage, editImageRequestContent.baseImage);
                        LogFilter.m8460i(LvmManager.TAG, "@requestEditImage,  is originContent.baseImage recycled? " + editImageRequestContent.baseImage.isRecycled());
                        editImageRequestContent2.baseImage = bitmapGanFill;
                        StringBuilder sb2 = new StringBuilder("@requestEditImage,  is mutableContent.baseImage equals from originContent.baseImage? ");
                        sb2.append(editImageRequestContent2.baseImage == editImageRequestContent.baseImage);
                        LogFilter.m8460i(LvmManager.TAG, sb2.toString());
                    }
                    if (editImageRequestContent2.useHumanFilterPreProcessing && LvmManager.this.isHumanFaceFiltered(editImageRequestContent2.baseImage, editImageRequestContent2.maskImage, new PreHumanFaceFilter())) {
                        Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_HUMAN_FACE, "filtered human face", "");
                        return;
                    }
                    if (editImageRequestContent2.useMirrorPadding) {
                        LvmManager.this.runMirrorPadding(editImageRequestContent2, editImageRequestContent);
                    }
                    if (editImageRequestContent2.useAnchorMask) {
                        LvmManager.this.runAnchorMask(editImageRequestContent, editImageRequestContent2);
                    }
                    if (editImageRequestContent2.useConvert128ToWhite) {
                        LvmManager.this.convert128ToWhite(editImageRequestContent2, editImageRequestContent);
                    }
                    LogFilter.m8460i(LvmManager.TAG, "@requestEditImage, Routed via LvmManager");
                    final long jCurrentTimeMillis3 = System.currentTimeMillis();
                    Logger.getInstance().put(jCurrentTimeMillis, new LogLvmToServerTime().setParams(Long.valueOf(jCurrentTimeMillis3), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2)));
                    c28131 = this;
                    try {
                        connectorSource.request(context, AIDelegate.REQ_TYPE.REQ_TYPE_EDIT_IMG, editImageRequestContent2, new AIDelegate.Callback() { // from class: com.samsung.android.lvmmanager.LvmManager.1.1
                            @Override // com.samsung.android.lvmmanager.ai.AIDelegate.Callback
                            public void onResponse(AIDelegate.Callback.RESULT_CODE resultCode, AIDelegate.ResponseResult result) {
                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                if (result == null) {
                                    LogFilter.m8461w(LvmManager.TAG, "@onResponse, result is null");
                                }
                                if (result != null && !result.isError && editImageRequestContent2.useHumanFilterPostProcessing) {
                                    if (LvmManager.this.isHumanFaceFilteredPostProcessing(result, editImageRequestContent, POST_HUMAN_FACE_FILTER_MODE.UPDATE_FLAGS_AND_NONE_STOP)) {
                                        LvmManager.recycleMutualContent(editImageRequestContent2, editImageRequestContent);
                                        C28131 c28132 = C28131.this;
                                        LvmManager.this.printElapsedTime(jCurrentTimeMillis3, jCurrentTimeMillis2, jCurrentTimeMillis);
                                        C28131 c28133 = C28131.this;
                                        LvmManager.this.printLastLog(jCurrentTimeMillis4, jCurrentTimeMillis, jCurrentTimeMillis3);
                                        Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_HUMAN_FACE, "filtered human face", "");
                                        return;
                                    }
                                    if (result.isFaceFiltered != null) {
                                        int i11 = 0;
                                        int i12 = 0;
                                        while (true) {
                                            boolean[] zArr = result.isFaceFiltered;
                                            if (i11 >= zArr.length) {
                                                break;
                                            }
                                            if (!zArr[i11]) {
                                                i12++;
                                            }
                                            i11++;
                                        }
                                        LogFilter.m8460i(LvmManager.TAG, "@onResponse, none face filtered " + i12);
                                        if (i12 == 0) {
                                            LvmManager.recycleMutualContent(editImageRequestContent2, editImageRequestContent);
                                            C28131 c28134 = C28131.this;
                                            LvmManager.this.printElapsedTime(jCurrentTimeMillis3, jCurrentTimeMillis2, jCurrentTimeMillis);
                                            C28131 c28135 = C28131.this;
                                            LvmManager.this.printLastLog(jCurrentTimeMillis4, jCurrentTimeMillis, jCurrentTimeMillis3);
                                            Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_HUMAN_FACE, "filtered human face", "");
                                            return;
                                        }
                                        LvmManager.this.updateResultBufferToUnfilteredOnly(result, i12);
                                    }
                                }
                                LvmManager.recycleMutualContent(editImageRequestContent2, editImageRequestContent);
                                C28131 c28136 = C28131.this;
                                LvmManager.this.printElapsedTime(jCurrentTimeMillis3, jCurrentTimeMillis2, jCurrentTimeMillis);
                                C28131 c28137 = C28131.this;
                                LvmManager.this.printLastLog(jCurrentTimeMillis4, jCurrentTimeMillis, jCurrentTimeMillis3);
                                if (resultCode == AIDelegate.Callback.RESULT_CODE.CANCEL || resultCode == AIDelegate.Callback.RESULT_CODE.TIMEOUT) {
                                    return;
                                }
                                callback.onResponse(resultCode, result);
                            }
                        });
                    } catch (Exception e2) {
                        e = e2;
                        Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_UNKNOWN, AbstractC8471a.m17565z(e, new StringBuilder("request runnable exception, ")), "");
                    }
                } catch (Exception e11) {
                    e = e11;
                    c28131 = this;
                }
            }
        };
        LogFilter.m8460i(TAG, "@requestEditImage, runnable added " + requestRunnable);
        this.mRequestRunnables.add(requestRunnable);
        checkThread();
        runInBackground(requestRunnable);
    }

    public void requestSketchGuidedEditing(final Context context, final SketchGuidedEditingRequestContent requestContent, final ConnectorSource connectorSource, final AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@requestAIDrawing 1.0.45");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Logger.getInstance().put(jCurrentTimeMillis, new LogSubmissionTime().setParams(Long.valueOf(jCurrentTimeMillis)));
        printFilterConfigs(requestContent);
        printImgConfig(requestContent);
        cancelAll();
        RequestRunnable requestRunnable = new RequestRunnable(connectorSource) { // from class: com.samsung.android.lvmmanager.LvmManager.2
            @Override // java.lang.Runnable
            public void run() {
                C28142 c28142;
                try {
                    LogFilter.m8460i(LvmManager.TAG, "@requestAIDrawing, using sync obj removal");
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    final SketchGuidedEditingRequestContent sketchGuidedEditingRequestContent = requestContent;
                    final SketchGuidedEditingRequestContent sketchGuidedEditingRequestContent2 = (SketchGuidedEditingRequestContent) sketchGuidedEditingRequestContent.mo22723clone();
                    sketchGuidedEditingRequestContent2.logId = jCurrentTimeMillis;
                    if (sketchGuidedEditingRequestContent2.useObjectRemoval) {
                        Bitmap bitmapGanFill = LvmManager.this.ganFill(context, sketchGuidedEditingRequestContent2.baseImage, sketchGuidedEditingRequestContent2.maskImage, sketchGuidedEditingRequestContent2.baseImageRect);
                        LogFilter.m8460i(LvmManager.TAG, "@requestAIDrawing, try to recycle mutableContent.baseImage (replace with removed bitmap)");
                        Utils.safeRecycle(sketchGuidedEditingRequestContent2.baseImage, sketchGuidedEditingRequestContent.baseImage);
                        LogFilter.m8460i(LvmManager.TAG, "@requestAIDrawing, is originContent.baseImage recycled? " + sketchGuidedEditingRequestContent.baseImage.isRecycled());
                        sketchGuidedEditingRequestContent2.baseImage = bitmapGanFill;
                        StringBuilder sb2 = new StringBuilder("@requestAIDrawing, is mutableContent.baseImage equals from originContent.baseImage? ");
                        sb2.append(sketchGuidedEditingRequestContent2.baseImage == sketchGuidedEditingRequestContent.baseImage);
                        LogFilter.m8460i(LvmManager.TAG, sb2.toString());
                    }
                    if (sketchGuidedEditingRequestContent2.useHumanFilterPreProcessing && LvmManager.this.isHumanFaceFiltered(sketchGuidedEditingRequestContent2.baseImage, sketchGuidedEditingRequestContent2.maskImage, new PreHumanFaceFilter())) {
                        Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_HUMAN_FACE, "filtered human face", "");
                        return;
                    }
                    if (sketchGuidedEditingRequestContent2.useMirrorPadding) {
                        LvmManager.this.runMirrorPadding(sketchGuidedEditingRequestContent2, sketchGuidedEditingRequestContent);
                    }
                    if (sketchGuidedEditingRequestContent2.useAnchorMask) {
                        LvmManager.this.runAnchorMask(sketchGuidedEditingRequestContent, sketchGuidedEditingRequestContent2);
                    }
                    if (sketchGuidedEditingRequestContent2.useConvert128ToWhite) {
                        LvmManager.this.convert128ToWhite(sketchGuidedEditingRequestContent2, sketchGuidedEditingRequestContent);
                    }
                    LogFilter.m8460i(LvmManager.TAG, "@requestAIDrawing, Routed via LvmManager");
                    final long jCurrentTimeMillis3 = System.currentTimeMillis();
                    Logger.getInstance().put(jCurrentTimeMillis, new LogLvmToServerTime().setParams(Long.valueOf(jCurrentTimeMillis3), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2)));
                    c28142 = this;
                    try {
                        connectorSource.request(context, AIDelegate.REQ_TYPE.REQ_TYPE_AI_DRAWING, sketchGuidedEditingRequestContent2, new AIDelegate.Callback() { // from class: com.samsung.android.lvmmanager.LvmManager.2.1
                            @Override // com.samsung.android.lvmmanager.ai.AIDelegate.Callback
                            public void onResponse(AIDelegate.Callback.RESULT_CODE resultCode, AIDelegate.ResponseResult result) {
                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                if (result == null) {
                                    LogFilter.m8461w(LvmManager.TAG, "@onResponse, result is null");
                                }
                                if (result != null && !result.isError && sketchGuidedEditingRequestContent2.useHumanFilterPostProcessing) {
                                    if (LvmManager.this.isHumanFaceFilteredPostProcessing(result, sketchGuidedEditingRequestContent, POST_HUMAN_FACE_FILTER_MODE.UPDATE_FLAGS_AND_NONE_STOP)) {
                                        LvmManager.recycleMutualContent(sketchGuidedEditingRequestContent2, sketchGuidedEditingRequestContent);
                                        C28142 c28143 = C28142.this;
                                        LvmManager.this.printElapsedTime(jCurrentTimeMillis3, jCurrentTimeMillis2, jCurrentTimeMillis);
                                        C28142 c28144 = C28142.this;
                                        LvmManager.this.printLastLog(jCurrentTimeMillis4, jCurrentTimeMillis, jCurrentTimeMillis3);
                                        Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_HUMAN_FACE, "filtered human face", "");
                                        return;
                                    }
                                    if (result.isFaceFiltered != null) {
                                        int i11 = 0;
                                        int i12 = 0;
                                        while (true) {
                                            boolean[] zArr = result.isFaceFiltered;
                                            if (i11 >= zArr.length) {
                                                break;
                                            }
                                            if (!zArr[i11]) {
                                                i12++;
                                            }
                                            i11++;
                                        }
                                        LogFilter.m8460i(LvmManager.TAG, "@onResponse, none face filtered " + i12);
                                        if (i12 == 0) {
                                            LvmManager.recycleMutualContent(sketchGuidedEditingRequestContent2, sketchGuidedEditingRequestContent);
                                            C28142 c28145 = C28142.this;
                                            LvmManager.this.printElapsedTime(jCurrentTimeMillis3, jCurrentTimeMillis2, jCurrentTimeMillis);
                                            C28142 c28146 = C28142.this;
                                            LvmManager.this.printLastLog(jCurrentTimeMillis4, jCurrentTimeMillis, jCurrentTimeMillis3);
                                            Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_HUMAN_FACE, "filtered human face", "");
                                            return;
                                        }
                                        LvmManager.this.updateResultBufferToUnfilteredOnly(result, i12);
                                    }
                                }
                                LvmManager.recycleMutualContent(sketchGuidedEditingRequestContent2, sketchGuidedEditingRequestContent);
                                C28142 c28147 = C28142.this;
                                LvmManager.this.printElapsedTime(jCurrentTimeMillis3, jCurrentTimeMillis2, jCurrentTimeMillis);
                                C28142 c28148 = C28142.this;
                                LvmManager.this.printLastLog(jCurrentTimeMillis4, jCurrentTimeMillis, jCurrentTimeMillis3);
                                if (resultCode == AIDelegate.Callback.RESULT_CODE.CANCEL || resultCode == AIDelegate.Callback.RESULT_CODE.TIMEOUT) {
                                    return;
                                }
                                callback.onResponse(resultCode, result);
                            }
                        });
                    } catch (Exception e2) {
                        e = e2;
                        Utils.sendErrorCallback(LvmManager.TAG, callback, AIDelegate.ERROR_TYPE.ERROR_UNKNOWN, AbstractC8471a.m17565z(e, new StringBuilder("request runnable exception, ")), "");
                    }
                } catch (Exception e11) {
                    e = e11;
                    c28142 = this;
                }
            }
        };
        LogFilter.m8460i(TAG, "@requestAIDrawing, runnable added " + requestRunnable);
        this.mRequestRunnables.add(requestRunnable);
        checkThread();
        runInBackground(requestRunnable);
    }

    private void printImgConfig(SketchGuidedEditingRequestContent requestContent) {
        LogFilter.m8460i(TAG, "@printImgConfig.Sketch");
        printBitmapConfig(requestContent.baseImage, "printImgConfig.baseImage");
        printBitmapConfig(requestContent.maskImage, "printImgConfig.maskImage");
        ImageToPromptRequestContent imageToPromptRequestContent = requestContent.getImageToPromptRequestContent();
        if (imageToPromptRequestContent != null) {
            ArrayList<Bitmap> arrayList = imageToPromptRequestContent.inputImages;
            if (arrayList == null) {
                LogFilter.m8461w(TAG, "@printImgConfig.Sketch, sketch bitmap list is null");
                return;
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                printBitmapConfig(arrayList.get(i11), AbstractC8471a.m17545f(i11, "printImgConfig.sketchImage"));
            }
        }
    }
}
