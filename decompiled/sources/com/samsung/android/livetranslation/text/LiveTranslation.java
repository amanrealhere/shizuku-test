package com.samsung.android.livetranslation.text;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.livetranslation.LttEngine;
import com.samsung.android.livetranslation.common.Config;
import com.samsung.android.livetranslation.common.LttEngineProperty;
import com.samsung.android.livetranslation.data.ImageBuffer;
import com.samsung.android.livetranslation.task.LiveTranslationTask;
import com.samsung.android.livetranslation.task.LiveTranslationTaskManager;
import com.samsung.android.livetranslation.util.LTTLogger;
import com.samsung.android.livetranslation.util.Util;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class LiveTranslation {
    public static int NATIVE_API_VERSION = -1;
    private static String NATIVE_LIBRARY_VERSION = null;
    private static final int NEW_VERSION_SUCCESS = 100;
    private static final String TAG = "LiveTranslation";
    public static boolean isJarAndNativeCompatible;
    private static Handler lttRendererHandler;
    private static HandlerThread lttRendererHandlerThread;
    private static long mLatestFrameID;
    private static OnEngineListener mOnEngineListener;
    private static Handler uiHandler;
    private static Handler updateTextHandler;
    private static HandlerThread updateTextHandlerThread;
    private AtomicBoolean mInProgress;
    private OnTaskControllerListener mOnTaskControllerListener;
    private AtomicBoolean mPrevFreezeStatus;
    private int mPreviewHeight;
    private int mPreviewWidth;
    private Rect mROIinLandscapeAxis;
    private int mSTRCP;
    private int mScreenRotationAngle;
    private String mSrcLang;
    private AtomicBoolean mStability;
    private int mTRLCP;
    private String mTarLang;
    private AtomicBoolean mTrackingSuccessInCurFrame;
    private AtomicBoolean mTrackingSuccessInPrevFrame;
    private long startLTT_Time;
    private int versionAvailable;
    private KeyFrame.TRL_UNIT mTRLUnit = KeyFrame.TRL_UNIT.PARAGRAPH;
    private boolean mIsImageModeSelected = false;
    private LiveTranslationTaskManager.STATUS mStatus = LiveTranslationTaskManager.STATUS.STR_PREPARING;

    public class LiveTranslationTaskManagerListenerImpl implements LiveTranslationTaskManager.LiveTranslationTaskManagerListener {
        public /* synthetic */ LiveTranslationTaskManagerListenerImpl(LiveTranslation liveTranslation, int i11) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSTRFinish$0(KeyFrame keyFrame, int i11) {
            LiveTranslation.this.mStatus = LiveTranslationTaskManager.STATUS.STR_COMPLETED;
            LTTLogger.m8428i(LiveTranslation.TAG, "onSTRFinish: Status - " + LiveTranslation.this.mStatus);
            double dCurrentTimeMillis = (double) System.currentTimeMillis();
            LiveTranslation.this.updateTexts(keyFrame, true, true, i11);
            LTTLogger.m8426d(LiveTranslation.TAG, "onSTRFinish: Profiling - UpdateTexts(OCR) : " + (System.currentTimeMillis() - dCurrentTimeMillis) + "ms");
            LiveTranslation.this.mOnTaskControllerListener.requestSuccessiveTRL(LiveTranslation.this.mSrcLang, LiveTranslation.this.mTarLang);
            LiveTranslation.this.mStatus = LiveTranslationTaskManager.STATUS.TRL_WAITING;
            LTTLogger.m8428i(LiveTranslation.TAG, "onSTRFinish: Status - " + LiveTranslation.this.mStatus);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSTRFinish$1() {
            LiveTranslation.mOnEngineListener.onError(LiveTranslation.this.mStatus.toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSTRFinish$2(KeyFrame keyFrame, int i11) {
            LiveTranslation.this.mStatus = LiveTranslationTaskManager.STATUS.STR_FAIL;
            LTTLogger.m8428i(LiveTranslation.TAG, "onSTRFinish: Status - " + LiveTranslation.this.mStatus);
            LiveTranslation.this.updateTexts(keyFrame, true, false, i11);
            if (LiveTranslation.mOnEngineListener == null || !LiveTranslation.this.mInProgress.get()) {
                return;
            }
            LiveTranslation.this.mInProgress.set(false);
            LiveTranslation.uiHandler.post(new RunnableC2797d(0, this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTRLFinish$3(int i11, KeyFrame keyFrame) {
            LiveTranslation.this.mStatus = LiveTranslationTaskManager.STATUS.TRL_COMPLETED;
            LTTLogger.m8428i(LiveTranslation.TAG, "onTRLJobFinish(): Status - " + LiveTranslation.this.mStatus);
            if (i11 == 3004) {
                LiveTranslation._clearRenderingText();
            }
            LiveTranslation.this.updateTexts(keyFrame, false, true, i11);
            if (Config.IS_PROFILING_ENABLED) {
                LTTLogger.m8428i(LiveTranslation.TAG, "Profiling - LTT elapsed time: " + (System.currentTimeMillis() - LiveTranslation.this.startLTT_Time) + "ms");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTRLFinish$4(KeyFrame keyFrame, int i11) {
            LiveTranslation.this.mStatus = LiveTranslationTaskManager.STATUS.TRL_FAIL;
            LTTLogger.m8428i(LiveTranslation.TAG, "onTRLJobFinish(): Status - " + LiveTranslation.this.mStatus);
            LiveTranslation.this.updateTexts(keyFrame, false, false, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTRLFinish$5(int i11) {
            OnEngineListener onEngineListener = LiveTranslation.mOnEngineListener;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(LiveTranslation.this.mStatus.toString());
            sb2.append(" ");
            sb2.append(i11 == 3004 ? "Same Language detected" : "Invalid Parsing Data");
            onEngineListener.onError(sb2.toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTRLFinish$6(int i11) {
            if (LiveTranslation.mOnEngineListener == null || !LiveTranslation.this.mInProgress.get()) {
                return;
            }
            LiveTranslation.this.mInProgress.set(false);
            if (i11 != 3005) {
                LiveTranslation.uiHandler.post(new RunnableC2796c(this, i11, 1));
            } else {
                LiveTranslation.mOnEngineListener.finishProcess();
            }
        }

        private boolean needFurtherProcessForSTR(long j11) {
            if (LiveTranslation.this.isLiveTranslationValid() && LiveTranslation.this.isLastestKeyFrameResponse(j11)) {
                return true;
            }
            LTTLogger.m8428i(LiveTranslation.TAG, "needFurtherProcessForSTR() : false, LATEST_FRAME_ID(" + LiveTranslation.mLatestFrameID + ") vs KeyFrame.mFrameId(" + j11 + ")");
            return false;
        }

        @Override // com.samsung.android.livetranslation.task.LiveTranslationTaskManager.LiveTranslationTaskManagerListener
        public void onSTRFinish(boolean z9, KeyFrame keyFrame, LttOcrResult lttOcrResult, int i11) {
            LiveTranslation.this.mStatus = LiveTranslationTaskManager.STATUS.STR_ARRIVED;
            LTTLogger.m8428i(LiveTranslation.TAG, "onSTRFinish: Status - " + LiveTranslation.this.mStatus);
            if (needFurtherProcessForSTR(keyFrame.getFrameId())) {
                LTTLogger.m8426d(LiveTranslation.TAG, "onSTRFinish() success:" + z9);
                if (z9) {
                    LiveTranslation.updateTextHandler.post(new RunnableC2795b(this, keyFrame, i11, 2));
                } else {
                    LiveTranslation.updateTextHandler.post(new RunnableC2795b(this, keyFrame, i11, 3));
                }
            }
        }

        @Override // com.samsung.android.livetranslation.task.LiveTranslationTaskManager.LiveTranslationTaskManagerListener
        public void onTRLFinish(boolean z9, KeyFrame keyFrame, int i11) {
            LiveTranslation.this.mStatus = LiveTranslationTaskManager.STATUS.TRL_ARRIVED;
            LTTLogger.m8428i(LiveTranslation.TAG, "onTRLFinish : E (" + z9 + ") errortype : (" + i11 + ")");
            String str = LiveTranslation.TAG;
            StringBuilder sb2 = new StringBuilder("onTRLFinish: Status - ");
            sb2.append(LiveTranslation.this.mStatus);
            LTTLogger.m8428i(str, sb2.toString());
            if (LiveTranslation.this.needFurtherProcessForTRL(keyFrame.getFrameId(), keyFrame.getSrcLang(), keyFrame.getTarLang())) {
                if (z9) {
                    LiveTranslation.updateTextHandler.post(new RunnableC2795b(i11, keyFrame, this));
                } else {
                    LiveTranslation.updateTextHandler.post(new RunnableC2795b(this, keyFrame, i11, 1));
                }
                LiveTranslation.updateTextHandler.post(new RunnableC2796c(this, i11, 0));
            }
        }

        private LiveTranslationTaskManagerListenerImpl() {
        }
    }

    public interface OnEngineListener {
        void checkEngineStability(boolean z9);

        void finishProcess();

        void onCaptureSuccess(RenderingScreen renderingScreen);

        void onError(String str);

        void startProcess();
    }

    public interface OnTaskControllerListener {
        void cancelAllRequests();

        int getManagerSize();

        void requestNewTask(Context context, KeyFrame keyFrame, Rect rect, LiveTranslationTask.TASKTYPE tasktype, LiveTranslationTaskManager.LiveTranslationTaskManagerListener liveTranslationTaskManagerListener);

        void requestSuccessiveTRL(String str, String str2);

        void requestTask(int i11, String str, String str2, LiveTranslationTask.TASKTYPE tasktype);
    }

    public static final class RenderingScreen {
        private final byte[] bytes;
        private final boolean isTranslationRendered;

        public RenderingScreen(byte[] bArr, boolean z9) {
            this.bytes = bArr;
            this.isTranslationRendered = z9;
        }

        public byte[] getBytes() {
            return this.bytes;
        }

        public boolean isTranslationRendered() {
            return this.isTranslationRendered;
        }
    }

    static {
        try {
            LTTLogger.m8426d("LiveTranslation", "Load library: LttEngine.camera.samsung");
            System.loadLibrary("LttEngine.camera.samsung");
        } catch (Throwable th2) {
            LTTLogger.m8428i(TAG, "Failed to load library: " + th2.getMessage());
            th2.printStackTrace();
        }
    }

    public LiveTranslation(Context context, int i11, int i12, Rect rect, String str, String str2, int i13, boolean z9, int i14, int i15, int i16, float f11) {
        String str3 = TAG;
        StringBuilder sb2 = new StringBuilder("LiveTranslation() : context=");
        sb2.append(context);
        sb2.append(", previewWidth=");
        sb2.append(i11);
        sb2.append(", previewHeight=");
        sb2.append(i12);
        sb2.append(", roi=");
        sb2.append(rect.flattenToString());
        sb2.append(", srcLang=");
        AbstractC0073a.m146B(sb2, str, ", tarLang=", str2, ", surfaceRotationAngle=");
        sb2.append(i13);
        sb2.append(", isSystemAutoRotatePreferenceEnabled=");
        sb2.append(z9);
        sb2.append(", DeviceOrientation=");
        sb2.append(i14);
        LTTLogger.m8428i(str3, sb2.toString());
        this.mPreviewWidth = i11;
        this.mPreviewHeight = i12;
        this.mSrcLang = str;
        this.mTarLang = str2;
        this.mROIinLandscapeAxis = rect;
        this.mScreenRotationAngle = i13;
        this.mTrackingSuccessInCurFrame = new AtomicBoolean(false);
        this.mTrackingSuccessInPrevFrame = new AtomicBoolean(false);
        this.mStability = new AtomicBoolean(false);
        this.mInProgress = new AtomicBoolean(false);
        this.mPrevFreezeStatus = new AtomicBoolean(false);
        HandlerThread handlerThread = new HandlerThread("LttRendererThread");
        lttRendererHandlerThread = handlerThread;
        handlerThread.start();
        lttRendererHandler = new Handler(lttRendererHandlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("updateTextThread");
        updateTextHandlerThread = handlerThread2;
        handlerThread2.start();
        updateTextHandler = new Handler(updateTextHandlerThread.getLooper());
        uiHandler = new Handler(Looper.getMainLooper());
        int i17 = this.mPreviewWidth;
        int i18 = this.mPreviewHeight;
        Rect rect2 = this.mROIinLandscapeAxis;
        int i19 = rect2.left;
        int i21 = rect2.top;
        int i_initialize = _initialize(i17, i18, i19, i21, rect2.right - i19, rect2.bottom - i21);
        this.versionAvailable = i_initialize;
        if (i_initialize == 100) {
            NATIVE_LIBRARY_VERSION = _getNativeParameter(1);
            NATIVE_API_VERSION = Integer.parseInt(_getNativeParameter(2));
            LTTLogger.m8428i(str3, "Native Version - " + NATIVE_LIBRARY_VERSION);
            LTTLogger.m8428i(str3, "ApiVersion - " + NATIVE_API_VERSION);
            LTTLogger.m8428i(str3, "Client " + context.getPackageName());
            int i22 = (context.getPackageName().contains("aiselect") || context.getPackageName().contains("smartcapture")) ? 0 : 1;
            int[] deviceResolution = Util.getDeviceResolution(context);
            LttEngineProperty lttEngineProperty = new LttEngineProperty(3, Integer.valueOf(deviceResolution[0]));
            LttEngineProperty lttEngineProperty2 = new LttEngineProperty(4, Integer.valueOf(deviceResolution[1]));
            LttEngineProperty lttEngineProperty3 = new LttEngineProperty(5, Integer.valueOf(i15));
            LttEngineProperty lttEngineProperty4 = new LttEngineProperty(6, Integer.valueOf(i16));
            LttEngineProperty lttEngineProperty5 = new LttEngineProperty(7, Integer.valueOf((int) (100.0f * f11)));
            LttEngineProperty lttEngineProperty6 = new LttEngineProperty(8, Integer.valueOf(i22));
            if (_setNativeParameter(lttEngineProperty) != 1) {
                LTTLogger.m8428i(str3, "Failed to set device width");
            }
            if (_setNativeParameter(lttEngineProperty2) != 1) {
                LTTLogger.m8428i(str3, "Failed to set device height");
            }
            if (_setNativeParameter(lttEngineProperty3) != 1) {
                LTTLogger.m8428i(str3, "Failed to set image width");
            }
            if (_setNativeParameter(lttEngineProperty4) != 1) {
                LTTLogger.m8428i(str3, "Failed to set image height");
            }
            if (_setNativeParameter(lttEngineProperty5) != 1) {
                LTTLogger.m8428i(str3, "Failed to set resize scale factor");
            }
            if (_setNativeParameter(lttEngineProperty6) != 1) {
                LTTLogger.m8428i(str3, "Failed to set mser");
            }
        }
        isJarAndNativeCompatible = Util.isJarAndNativeVersionCompatible(LttEngine.JAR_VERSION, NATIVE_LIBRARY_VERSION);
        LTTLogger.m8428i(str3, "Version Matches : " + isJarAndNativeCompatible);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native int _clearRenderingText();

    private static native String _getNativeParameter(int i11);

    private static native RenderingScreen _getRenderingScreenInJPG();

    private static native int _initOpenGL(int i11, int i12);

    private static native int _initialize(int i11, int i12, int i13, int i14, int i15, int i16);

    private static native int _processImage(byte[] bArr);

    private static native int _refreshSession();

    private static native int _release();

    /* JADX INFO: Access modifiers changed from: private */
    public static native int _renderingText(boolean z9);

    public static void _requestRenderCallback() {
        LTTLogger.m8428i(TAG, "requestRenderCallback");
        lttRendererHandler.post(new Runnable() { // from class: com.samsung.android.livetranslation.text.LiveTranslation.1
            @Override // java.lang.Runnable
            public void run() {
                LTTLogger.m8428i(LiveTranslation.TAG, "OpenGL Thread Id: " + LiveTranslation.lttRendererHandlerThread.getThreadId());
                LiveTranslation._renderingText(true);
            }
        });
    }

    private static native int _setNativeParameter(LttEngineProperty lttEngineProperty);

    private static native int _updateTexts(KeyFrame keyFrame, boolean z9, boolean z11);

    public static void callback(int i11, int i12, int i13, int i14, boolean z9) {
    }

    private boolean doesTrackingStartToFail() {
        return this.mTrackingSuccessInPrevFrame.get() && !this.mTrackingSuccessInCurFrame.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean isLastestKeyFrameResponse(long j11) {
        LTTLogger.m8428i(TAG, "isLastestFrameResponse : mLatestFrameID=" + mLatestFrameID + ", inFrameID=" + j11);
        return mLatestFrameID <= j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLiveTranslationValid() {
        OnTaskControllerListener onTaskControllerListener = this.mOnTaskControllerListener;
        return onTaskControllerListener != null && onTaskControllerListener.getManagerSize() >= 1;
    }

    private boolean isSTRRequestingSignal(int i11) {
        return i11 == 2 || i11 == 3;
    }

    private boolean isSameLang(String str, String str2) {
        return str != null && str.equals(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$_captureRequestCallback$0(RenderingScreen renderingScreen) {
        mOnEngineListener.onCaptureSuccess(renderingScreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$_captureRequestCallback$1() {
        mOnEngineListener.onError("Failed due to timeout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean needFurtherProcessForTRL(long j11, String str, String str2) {
        if (isLiveTranslationValid() && isLastestKeyFrameResponse(j11) && (this.mIsImageModeSelected || this.mTrackingSuccessInCurFrame.get())) {
            return true;
        }
        String str3 = TAG;
        StringBuilder sbM8501r = AbstractC2834b.m8501r("needFurtherProcessForTRL() : false, KeyFrame.mSrcLang(", str, "), CurrentSrcLang(");
        AbstractC0073a.m146B(sbM8501r, this.mSrcLang, "), KeyFrame.mTarLang(", str2, "), CurrentTarLang(");
        sbM8501r.append(this.mTarLang);
        sbM8501r.append("), LATEST_FRAME_ID(");
        sbM8501r.append(mLatestFrameID);
        sbM8501r.append(") vs KeyFrame.mFrameId(");
        sbM8501r.append(j11);
        sbM8501r.append(") + CURRENT_TRACKING_STATUS(");
        sbM8501r.append(this.mTrackingSuccessInCurFrame.get());
        sbM8501r.append(")");
        LTTLogger.m8428i(str3, sbM8501r.toString());
        return false;
    }

    private KeyFrame prepareKeyFrame(byte[] bArr, Context context, float f11, int i11, int i12, int i13) {
        KeyFrame keyFrame = new KeyFrame();
        keyFrame.setSTRCP(this.mSTRCP);
        keyFrame.setTRLCP(this.mTRLCP);
        keyFrame.setTRLUnit(this.mTRLUnit);
        keyFrame.setRotation(i13);
        keyFrame.setFrameId(mLatestFrameID);
        keyFrame.setOriginalImageWidth(i11);
        keyFrame.setOriginalImageHeight(i12);
        if (bArr != null) {
            keyFrame.setBufferWithCopy(bArr, 0, (int) (((double) (this.mPreviewWidth * this.mPreviewHeight)) * 1.5d));
        }
        keyFrame.setDpScaleFactor(Util.getDpToPxFactor(context));
        keyFrame.setFrameFormat(KeyFrame.FrameFormat.NV21);
        keyFrame.setWidth(this.mPreviewWidth);
        keyFrame.setHeight(this.mPreviewHeight);
        keyFrame.setResizeRatio(f11);
        synchronized (this) {
            keyFrame.setSrcLang(this.mSrcLang);
            keyFrame.setTarLang(this.mTarLang);
        }
        return keyFrame;
    }

    private void releaseBitmaps(KeyFrame keyFrame) {
        Iterator<SceneText> it = keyFrame.getSceneTexts().iterator();
        while (it.hasNext()) {
            releaseTrsMaskBitmap(it.next());
        }
    }

    private void releaseResources(KeyFrame keyFrame) {
        releaseBitmaps(keyFrame);
    }

    private void releaseTrsMaskBitmap(SceneText sceneText) {
        if (sceneText.getComponents() != null) {
            Iterator<SceneText> it = sceneText.getComponents().iterator();
            while (it.hasNext()) {
                releaseTrsMaskBitmap(it.next());
            }
        }
        if (sceneText.getTrsTextMask() != null) {
            sceneText.setTrsTextMask(null);
        }
    }

    private void updateEngine(boolean z9) {
        if (this.mStatus != LiveTranslationTaskManager.STATUS.TRL_COMPLETED && z9 && !this.mPrevFreezeStatus.get()) {
            LTTLogger.m8428i(TAG, "refresh Session is called for tab freeze before text rendering");
            _refreshSession();
            this.mOnTaskControllerListener.cancelAllRequests();
            if (mOnEngineListener != null && this.mInProgress.get()) {
                this.mInProgress.set(false);
            }
            this.mStatus = LiveTranslationTaskManager.STATUS.STR_PREPARING;
        }
        if (this.mStability.get() && doesTrackingStartToFail()) {
            this.mStability.set(false);
            if (mOnEngineListener != null && this.mInProgress.get()) {
                this.mInProgress.set(false);
            }
        }
        OnEngineListener onEngineListener = mOnEngineListener;
        if (onEngineListener != null) {
            onEngineListener.checkEngineStability(this.mStability.get());
        }
        this.mTrackingSuccessInPrevFrame.set(this.mTrackingSuccessInCurFrame.get());
        this.mPrevFreezeStatus.set(z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTexts(KeyFrame keyFrame, boolean z9, boolean z11, int i11) {
        if (isLastestKeyFrameResponse(keyFrame.getFrameId())) {
            _updateTexts(keyFrame, z9, z11);
            if (!z9 && z11 && !isSameLang(keyFrame.getTRLReqSrcLang(), keyFrame.getTarLang()) && i11 != 3004) {
                LTTLogger.m8428i(TAG, "updateTexts: Translation result updated");
            }
        } else {
            LTTLogger.m8428i(TAG, "Not call _updateTexts() : mLastestFrmaID=" + mLatestFrameID + ", KeyFrameID=" + keyFrame.getFrameId());
        }
        if (z9 || !z11) {
            return;
        }
        releaseResources(keyFrame);
    }

    public void _captureRequestCallback() {
        LTTLogger.m8428i(TAG, "captureRequestCallback");
        RenderingScreen renderingScreen = getRenderingScreen();
        if (renderingScreen != null) {
            uiHandler.post(new RunnableC2797d(1, renderingScreen));
        } else {
            uiHandler.post(new RunnableC2794a(0));
        }
    }

    public RenderingScreen getRenderingScreen() {
        LTTLogger.m8428i(TAG, "getRenderingScreen");
        return _getRenderingScreenInJPG();
    }

    public synchronized void processImage(ImageBuffer imageBuffer, Context context, float f11, int i11, int i12) {
        try {
            String str = TAG;
            StringBuilder sb2 = new StringBuilder("processImage() : E (imageBuffer.getmImageBuffer()=");
            sb2.append(imageBuffer.getImageBuffer() == null ? "null" : Integer.valueOf(imageBuffer.getImageBuffer().length));
            sb2.append(")");
            LTTLogger.m8428i(str, sb2.toString());
            this.mIsImageModeSelected = true;
            int i_processImage = _processImage(imageBuffer.getImageBuffer());
            LTTLogger.m8426d(str, "processImage: STR_signal - " + i_processImage);
            int i13 = 0;
            if (isSTRRequestingSignal(i_processImage)) {
                LTTLogger.m8428i(str, "Frame is ready to process");
                this.mStability.set(true);
                mLatestFrameID = 1L;
                KeyFrame keyFramePrepareKeyFrame = prepareKeyFrame(imageBuffer.getImageBuffer(), context, f11, i11, i12, 0);
                keyFramePrepareKeyFrame.setBaseImageHash(imageBuffer.getBaseImageHash());
                if (Config.IS_PROFILING_ENABLED) {
                    this.startLTT_Time = System.currentTimeMillis();
                }
                LTTLogger.m8428i(str, "processImage: STATUS - " + this.mStatus);
                this.mOnTaskControllerListener.requestNewTask(context, keyFramePrepareKeyFrame, this.mROIinLandscapeAxis, LiveTranslationTask.TASKTYPE.POST_STR, new LiveTranslationTaskManagerListenerImpl(this, i13));
                this.mStatus = LiveTranslationTaskManager.STATUS.STR_WAITING;
                LTTLogger.m8428i(str, "processImage: Status - " + this.mStatus);
                if (!this.mInProgress.get() && mOnEngineListener != null) {
                    this.mInProgress.set(true);
                    mOnEngineListener.startProcess();
                }
            }
            updateEngine(false);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void refreshSession() {
        String str = TAG;
        LTTLogger.m8426d(str, "refreshSession-E");
        _refreshSession();
        LTTLogger.m8426d(str, "refreshSession-X");
    }

    public synchronized void release() {
        try {
            String str = TAG;
            LTTLogger.m8428i(str, "release()");
            Handler handler = lttRendererHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                lttRendererHandler = null;
            }
            Handler handler2 = updateTextHandler;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
                updateTextHandler = null;
            }
            Handler handler3 = uiHandler;
            if (handler3 != null) {
                handler3.removeCallbacksAndMessages(null);
                uiHandler = null;
            }
            if (lttRendererHandlerThread.isAlive()) {
                lttRendererHandlerThread.quitSafely();
                lttRendererHandlerThread = null;
                LTTLogger.m8428i(str, "lttRendererHandlerThread released");
            }
            if (updateTextHandlerThread.isAlive()) {
                updateTextHandlerThread.quitSafely();
                try {
                    updateTextHandlerThread.join();
                    updateTextHandlerThread = null;
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                LTTLogger.m8428i(TAG, "updateTextHandlerThread released");
            }
            mOnEngineListener = null;
            _release();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setOnEngineListener(OnEngineListener onEngineListener) {
        LTTLogger.m8428i(TAG, "setOnEngineListener: " + Objects.toString(onEngineListener, "null"));
        mOnEngineListener = onEngineListener;
    }

    public void setOnTaskControllerListener(OnTaskControllerListener onTaskControllerListener) {
        LTTLogger.m8426d(TAG, "setOnTaskControllerListener : " + Objects.toString(onTaskControllerListener, "null"));
        this.mOnTaskControllerListener = onTaskControllerListener;
    }
}
