package com.samsung.android.livetranslation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Size;
import com.samsung.android.imagetranslation.LttEngineListener;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.livetranslation.common.Config;
import com.samsung.android.livetranslation.common.Dump;
import com.samsung.android.livetranslation.data.ImageBuffer;
import com.samsung.android.livetranslation.data.ProcessParam;
import com.samsung.android.livetranslation.task.LiveTranslationTask;
import com.samsung.android.livetranslation.task.LiveTranslationTaskManager;
import com.samsung.android.livetranslation.task.LiveTranslationTaskManagerController;
import com.samsung.android.livetranslation.text.KeyFrame;
import com.samsung.android.livetranslation.text.LiveTranslation;
import com.samsung.android.livetranslation.util.LTTLogger;
import com.samsung.android.livetranslation.util.LineBreakUtil;
import com.samsung.android.livetranslation.util.Util;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class LttEngine {
    public static final String JAR_VERSION = "4.6.0";
    private static final int MAX_RESOLUTION_SUPPORTED = 16000;
    private static final int MAX_UPSCALE_LENGTH = 1080;
    protected static final int ORIENTATION_ANGLE_DOWN = 270;
    protected static final int ORIENTATION_ANGLE_LEFT = 0;
    protected static final int ORIENTATION_ANGLE_RIGHT = 180;
    protected static final int ORIENTATION_ANGLE_UP = 90;
    private static final int RESIZE_THRESHOLD = 512;
    private static final String TAG = "LttEngine";
    private static LttEngine lttEngine = null;
    protected static volatile int mCurrSensorOrientationAngle = 90;
    private int imageHeight;
    private int imageWidth;
    private LttEngineListener lttEngineListener;
    private LttOcrResult lttOcrResult;
    private Context mAppContext;
    private String mDstLang;
    protected LiveTranslation mLiveTranslation;
    private String mSrcLang;
    private ImageBuffer nv21InputImage;
    private int originalImageHeight;
    private int originalImageWidth;
    private int resizedImageHeight;
    private int resizedImageWidth;
    private List<String> trlResult;
    protected int mCurrScreenOrientationAngle = 90;
    protected int mOriginScreenOrientation = -1;
    private final AtomicBoolean mIsEngineInitialized = new AtomicBoolean(false);
    private LiveTranslationTaskManagerController mLiveTranslationTaskManagerController = null;
    private float scaleFactor = 1.0f;
    private final LiveTranslation.OnTaskControllerListener mTaskControllerListener = new LiveTranslation.OnTaskControllerListener() { // from class: com.samsung.android.livetranslation.LttEngine.1
        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnTaskControllerListener
        public void cancelAllRequests() {
            LttEngine.this.mLiveTranslationTaskManagerController.release();
            LttEngine.this.mLiveTranslationTaskManagerController.init();
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnTaskControllerListener
        public int getManagerSize() {
            if (LttEngine.this.mLiveTranslationTaskManagerController != null) {
                return LttEngine.this.mLiveTranslationTaskManagerController.getManagerSize();
            }
            return 0;
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnTaskControllerListener
        public void requestNewTask(Context context, KeyFrame keyFrame, Rect rect, LiveTranslationTask.TASKTYPE tasktype, LiveTranslationTaskManager.LiveTranslationTaskManagerListener liveTranslationTaskManagerListener) {
            LTTLogger.m8428i(LttEngine.TAG, "requestNewTask: " + tasktype);
            if (LttEngine.this.mLiveTranslationTaskManagerController != null) {
                LttEngine.this.mLiveTranslationTaskManagerController.requestNewTask(context, keyFrame, rect, tasktype, liveTranslationTaskManagerListener, LttEngine.this.lttOcrResult);
            }
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnTaskControllerListener
        public void requestSuccessiveTRL(String str, String str2) {
            LTTLogger.m8428i(LttEngine.TAG, "requestTRLTask");
            if (LttEngine.this.mLiveTranslationTaskManagerController != null) {
                LttEngine.this.mLiveTranslationTaskManagerController.requestSuccessiveTRL(str, str2, LttEngine.this.trlResult);
            }
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnTaskControllerListener
        public void requestTask(int i11, String str, String str2, LiveTranslationTask.TASKTYPE tasktype) {
            if (LttEngine.this.mLiveTranslationTaskManagerController != null) {
                LttEngine.this.mLiveTranslationTaskManagerController.requestTask(i11, str, str2, tasktype);
            }
        }
    };
    private final LiveTranslation.OnEngineListener mEngineListener = new LiveTranslation.OnEngineListener() { // from class: com.samsung.android.livetranslation.LttEngine.2
        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnEngineListener
        public void checkEngineStability(boolean z9) {
            LTTLogger.m8426d(LttEngine.TAG, "checkEngineStability - stable: " + z9);
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnEngineListener
        public void finishProcess() {
            LTTLogger.m8428i(LttEngine.TAG, "Finish LTT process");
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnEngineListener
        public void onCaptureSuccess(LiveTranslation.RenderingScreen renderingScreen) throws Throwable {
            LTTLogger.m8428i(LttEngine.TAG, "onCaptureSuccess()");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(renderingScreen.getBytes(), 0, renderingScreen.getBytes().length);
            LTTLogger.m8426d(LttEngine.TAG, "onCaptureSuccess: " + bitmapDecodeByteArray.getWidth() + " " + bitmapDecodeByteArray.getHeight());
            if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_RENDERED_FRAME_ENABLED) {
                Dump.dumpBitmap(bitmapDecodeByteArray, "result_dump" + Util.getTimeInMilliSecond() + ".png", "Result");
            }
            LttEngine.this.lttEngineListener.onRenderSuccess(bitmapDecodeByteArray);
            LttEngine.this.release();
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnEngineListener
        public void onError(String str) {
            LTTLogger.m8426d(LttEngine.TAG, "onError: STATUS - " + str);
            LttEngine.this.lttEngineListener.onRenderFailure(str);
        }

        @Override // com.samsung.android.livetranslation.text.LiveTranslation.OnEngineListener
        public void startProcess() {
            LTTLogger.m8428i(LttEngine.TAG, "Start LTT process");
        }
    };

    private LttEngine(Context context) {
        this.mAppContext = context;
        LTTLogger.m8428i(TAG, "LttEngine: JAR_VERSION : 4.6.0");
    }

    private void createCoreEngine() {
        String str = TAG;
        LTTLogger.m8428i(str, "createCoreEngine: E");
        LTTLogger.m8426d(str, "createCoreEngine: ENGINE_STATE - " + isEngineInitialized());
        if (isEngineInitialized()) {
            this.mLiveTranslation.refreshSession();
            return;
        }
        if (this.mLiveTranslation != null) {
            LTTLogger.m8427e(str, "createCoreEngine: bad thing happens, FC prevention here");
            try {
                this.mLiveTranslation.release();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        LiveTranslation liveTranslation = new LiveTranslation(this.mAppContext, this.imageWidth, this.imageHeight, new Rect(0, 0, this.imageWidth, this.imageHeight), this.mSrcLang, this.mDstLang, this.mCurrScreenOrientationAngle, false, mCurrSensorOrientationAngle, this.originalImageWidth, this.originalImageHeight, this.scaleFactor);
        this.mLiveTranslation = liveTranslation;
        liveTranslation.setOnEngineListener(this.mEngineListener);
        this.mLiveTranslation.setOnTaskControllerListener(this.mTaskControllerListener);
        this.mLiveTranslationTaskManagerController = new LiveTranslationTaskManagerController(false);
        this.mIsEngineInitialized.set(true);
        String str2 = TAG;
        LTTLogger.m8428i(str2, "createCoreEngine: Engine created");
        LTTLogger.m8428i(str2, "createCoreEngine: X");
        LTTLogger.m8426d(str2, "createCoreEngine: processImageState - " + startLTT(this.nv21InputImage));
    }

    public static LttEngine createInstance(Context context) {
        LttEngine lttEngine2 = new LttEngine(context);
        lttEngine = lttEngine2;
        return lttEngine2;
    }

    private Size decideAndSetResizeParams(int i11, int i12) {
        int i13;
        if (i11 <= 512 && i12 <= 512) {
            if (i11 == i12) {
                this.resizedImageWidth = 1080;
                this.resizedImageHeight = 1080;
            } else if (i11 > i12) {
                this.resizedImageWidth = 1080;
                this.resizedImageHeight = (int) Math.ceil((((double) i12) / ((double) i11)) * 1080.0d);
            } else {
                this.resizedImageHeight = 1080;
                this.resizedImageWidth = (int) Math.ceil((((double) i11) / ((double) i12)) * 1080.0d);
            }
            LTTLogger.m8426d(TAG, "upscaleWidth=" + this.resizedImageWidth + ", upscaleHeight=" + this.resizedImageHeight);
            int i14 = this.resizedImageWidth;
            if (i14 != 0 && (i13 = this.resizedImageHeight) != 0) {
                i11 = i14;
                i12 = i13;
            }
        }
        int i15 = (i11 >> 2) << 2;
        if (i11 - i15 != 0 || i12 - ((i12 >> 2) << 2) != 0) {
            int i16 = (i12 >> 2) << 2;
            if (i15 < i11) {
                i15 += 4;
            }
            i11 = i15;
            if (i16 < i12) {
                i16 += 4;
            }
            i12 = i16;
            LTTLogger.m8426d(TAG, "After 4bit aligned : width=" + this.resizedImageWidth + ", height=" + this.resizedImageHeight);
        }
        return new Size(i11, i12);
    }

    private void setLttEngineListener(LttEngineListener lttEngineListener) throws Exception {
        this.lttEngineListener = lttEngineListener;
    }

    private void updateScaleFactor(int i11, int i12, int i13, int i14) {
        if (i12 >= i11) {
            this.scaleFactor = i12 / i14;
        } else {
            this.scaleFactor = i11 / i13;
        }
        LTTLogger.m8430v(TAG, "setImage: scale factor - " + this.scaleFactor);
    }

    public List<String> getResultsWithLineBreak(LttOcrResult lttOcrResult, LttOcrResult lttOcrResult2) {
        return new LineBreakUtil(lttOcrResult2).initResultWithSourceText(lttOcrResult.getBlockInfoList());
    }

    public boolean isEngineInitialized() {
        return this.mIsEngineInitialized.get();
    }

    public void processImage(Bitmap bitmap, LttOcrResult lttOcrResult, List<String> list, ProcessParam processParam, LttEngineListener lttEngineListener) {
        try {
            String str = TAG;
            LTTLogger.m8428i(str, "processImage: E");
            setImage(bitmap);
            setLttOcrResult(lttOcrResult);
            setTRLResult(list);
            LTTLogger.m8428i(str, "processImage: " + lttOcrResult.getBlockInfoList().size() + " " + list.size());
            if (lttOcrResult.getBlockInfoList().size() != list.size()) {
                lttEngineListener.onRenderFailure("No. of Blocks(" + lttOcrResult.getBlockInfoList().size() + ") and No. of translation results(" + list.size() + ") doesn't match");
                return;
            }
            if (lttOcrResult.getBlockInfoList().size() == 0) {
                lttEngineListener.onRenderFailure("provided no.of blocks(" + lttOcrResult.getBlockInfoList().size() + "). So there is nothing to render");
                return;
            }
            LTTLogger.m8426d(str, "processImage: " + processParam);
            if (processParam != null && processParam.getDestLanguage() != null) {
                if (processParam.getDestLanguage().toLowerCase().contains("zh")) {
                    setDstLang("zh");
                } else {
                    setDstLang(processParam.getDestLanguage());
                }
                LTTLogger.m8426d(str, "processImage: DestLanguage - " + processParam.getDestLanguage());
            }
            setLttEngineListener(lttEngineListener);
            LTTLogger.m8428i(str, "processImage:All Inputs received");
            if (Config.IS_USER_DEBUG) {
                Dump.initDump(this.mAppContext, bitmap);
            }
            if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_OCR_JSON_DUMP_ENABLED) {
                Dump.dumpStringToFile(Util.convertToJson(lttOcrResult), "Json_result_dump" + Util.getTimeInMilliSecond() + ".json", "Json_Result");
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                arrayList.add("Block " + i11 + ":" + list.get(i11));
            }
            if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_TRANSLATED_DUMP_ENABLED) {
                Dump.dumpStringToFile(arrayList.toString(), "Trl_result_dump" + Util.getTimeInMilliSecond() + ".txt", "Trl_Result");
            }
            createCoreEngine();
        } catch (Exception e2) {
            LTTLogger.m8427e(TAG, "processImage: " + e2.getMessage());
            lttEngineListener.onRenderFailure(e2.getMessage());
        }
    }

    public void release() {
        String str = TAG;
        LTTLogger.m8428i(str, "releaseCoreEngine");
        if (isEngineInitialized()) {
            this.mIsEngineInitialized.set(false);
            LiveTranslation liveTranslation = this.mLiveTranslation;
            if (liveTranslation != null) {
                liveTranslation.release();
                this.mLiveTranslation = null;
            } else {
                LTTLogger.m8427e(str, "stateMisMatched");
            }
        } else {
            LTTLogger.m8426d(str, "Release engine skipped because engine is not initialized");
        }
        if (this.mAppContext != null) {
            this.mAppContext = null;
            LTTLogger.m8426d(str, "release: Application Context released");
        }
        if (this.nv21InputImage != null) {
            this.nv21InputImage = null;
        }
        if (this.lttOcrResult != null) {
            this.lttOcrResult = null;
        }
        if (this.mLiveTranslationTaskManagerController != null) {
            this.mLiveTranslationTaskManagerController = null;
        }
        if (this.lttEngineListener != null) {
            this.lttEngineListener = null;
            LTTLogger.m8426d(str, "release: trlRenderListener released");
        }
    }

    public void setDstLang(String str) {
        LTTLogger.m8426d(TAG, "Destination Language: " + str);
        this.mDstLang = str;
    }

    public void setImage(Bitmap bitmap) throws Exception {
        String str = TAG;
        LTTLogger.m8430v(str, "setImage: E");
        if (bitmap == null) {
            throw new Exception("Invalid Image");
        }
        if (bitmap.getHeight() > 16000 || bitmap.getWidth() > 16000) {
            throw new Exception("Height : " + bitmap.getHeight() + " OR Width : " + bitmap.getWidth() + " is greater than supported resolution");
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        setOriginalImageSize(width, height);
        LTTLogger.m8430v(str, "setImage: Original height - " + height + " width - " + width);
        Size sizeDecideAndSetResizeParams = decideAndSetResizeParams(width, height);
        int width2 = sizeDecideAndSetResizeParams.getWidth();
        int height2 = sizeDecideAndSetResizeParams.getHeight();
        int i11 = this.originalImageWidth;
        if (width2 != i11 || height2 != this.originalImageHeight) {
            updateScaleFactor(this.originalImageHeight, i11, height2, width2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            bitmap = Bitmap.createScaledBitmap(bitmap, width2, height2, true);
            LTTLogger.m8426d(str, "upScaling time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
        if (Config.IS_USER_DEBUG) {
            Dump.setScaledImage(bitmap);
        }
        setImageSize(bitmap.getWidth(), bitmap.getHeight());
        byte[] bArrConvertBitmapToNV21 = Util.convertBitmapToNV21(bitmap);
        LTTLogger.m8430v(str, "setImage: After convertBitmapToNV21  height - " + height2 + " width - " + width2);
        this.nv21InputImage = new ImageBuffer(bArrConvertBitmapToNV21, bitmap.hashCode());
        LTTLogger.m8430v(str, "setImage: X");
    }

    public void setImageSize(int i11, int i12) {
        this.imageWidth = i11;
        this.imageHeight = i12;
    }

    public void setLttOcrResult(LttOcrResult lttOcrResult) throws Exception {
        LTTLogger.m8430v(TAG, "setLttOcrResult()");
        if (lttOcrResult == null) {
            throw new Exception("LttOcrResult Invalid");
        }
        this.lttOcrResult = lttOcrResult;
    }

    public void setOriginalImageSize(int i11, int i12) {
        this.originalImageWidth = i11;
        this.originalImageHeight = i12;
    }

    public void setSrcLang(String str) {
        this.mSrcLang = str;
    }

    public void setTRLResult(List<String> list) throws Exception {
        LTTLogger.m8430v(TAG, "setTRLResult()");
        if (list == null) {
            throw new Exception("Translation Result Invalid");
        }
        Iterator<String> it = list.iterator();
        do {
            if (!it.hasNext()) {
                LTTLogger.m8426d(TAG, "Translation Results are Empty");
                break;
            }
        } while (it.next().isEmpty());
        for (String str : list) {
            LTTLogger.m8426d(TAG, "setTRLResult: " + str);
        }
        this.trlResult = list;
    }

    public boolean startLTT(ImageBuffer imageBuffer) {
        String str = TAG;
        LTTLogger.m8426d(str, "startLTT: Engine State - " + isEngineInitialized());
        if (!isEngineInitialized()) {
            LTTLogger.m8428i(str, "startLTT : Engine not initialized, processImage failed");
            return false;
        }
        LTTLogger.m8428i(str, "startLTT : Start LTT process");
        this.mLiveTranslation.processImage(imageBuffer, this.mAppContext, this.scaleFactor, this.originalImageWidth, this.originalImageHeight);
        return true;
    }
}
