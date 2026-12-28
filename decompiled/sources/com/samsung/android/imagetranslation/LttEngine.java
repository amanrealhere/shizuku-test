package com.samsung.android.imagetranslation;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import com.samsung.android.imagetranslation.common.Config;
import com.samsung.android.imagetranslation.common.Dump;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.imagetranslation.data.LttEngineException;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.imagetranslation.data.MaskResponse;
import com.samsung.android.imagetranslation.data.Session;
import com.samsung.android.imagetranslation.inpainting.InpainterHelper;
import com.samsung.android.imagetranslation.inpainting.InpainterInitParam;
import com.samsung.android.imagetranslation.inpainting.InpainterParam;
import com.samsung.android.imagetranslation.inpainting.InpainterResult;
import com.samsung.android.imagetranslation.jni.KeyFrameParam;
import com.samsung.android.imagetranslation.jni.LttNativeHelper;
import com.samsung.android.imagetranslation.task.PostHybridMaskGenerationTask;
import com.samsung.android.imagetranslation.task.PostInpaintingTask;
import com.samsung.android.imagetranslation.task.PostRenderTask;
import com.samsung.android.imagetranslation.util.Util;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class LttEngine {
    private static final String INPAINTER_SERVICE = "Inpainter";
    public static final String JAR_VERSION = "5.4.0.1";
    private static final String MASK_GENERATION_SERVICE = "Mask";
    private static final String RENDERER_SERVICE = "Renderer";
    private static final String TAG = "LttEngine";
    protected InpainterHelper inpainterHelper;
    protected ExecutorService inpainterService;
    protected boolean isInpainterHelperInitialized;
    protected boolean isLttEngineInitialized;
    protected boolean isMaskHelperInitialized;
    protected boolean isRenderEngineInitialized;
    protected LttEngineListener lttEngineListener;
    protected LttNativeHelper lttNativeHelper;
    Handler mainHandler;
    protected ExecutorService maskGenerationService;
    protected ExecutorService rendererService;
    protected Session session;
    TaskListener taskListener = new C27421();

    /* JADX INFO: renamed from: com.samsung.android.imagetranslation.LttEngine$1 */
    public class C27421 implements TaskListener {
        public C27421() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$1(int i11, int i12) {
            LttEngine.this.lttEngineListener.onFailure(i11, LttEngineErrors.mapToClientErrorType(i12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onInpaintingSuccess$2(int i11, InpainterResult inpainterResult) {
            LttEngine.this.lttEngineListener.onInPaintingSuccess(i11, inpainterResult);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMaskAvailable$3(int i11, MaskResponse maskResponse) {
            LttEngine.this.lttEngineListener.onMaskAvailable(i11, maskResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRenderSuccess$0(int i11, Bitmap bitmap) {
            LttEngine.this.lttEngineListener.onRenderSuccess(i11, bitmap);
        }

        @Override // com.samsung.android.imagetranslation.TaskListener
        public void onFailure(final int i11, final int i12) {
            if (LttEngineErrors.mapToClientErrorType(i12) == -200) {
                LTTLogger.m8360w(LttEngine.TAG, "onFailure soft error : request id " + i11 + " code " + i12);
            } else {
                LTTLogger.m8355e(LttEngine.TAG, "onFailure: request id " + i11 + " code " + i12);
            }
            LttEngine lttEngine = LttEngine.this;
            Handler handler = lttEngine.mainHandler;
            if (handler != null && lttEngine.lttEngineListener != null) {
                handler.post(new Runnable() { // from class: com.samsung.android.imagetranslation.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17833a.lambda$onFailure$1(i11, i12);
                    }
                });
                return;
            }
            LTTLogger.m8360w(LttEngine.TAG, "mainHandler : " + LttEngine.this.mainHandler + " lttEngineListener" + LttEngine.this.lttEngineListener);
        }

        @Override // com.samsung.android.imagetranslation.TaskListener
        public void onInpaintingSuccess(int i11, InpainterResult inpainterResult) {
            LTTLogger.m8357i(LttEngine.TAG, "onInpaintingSuccess reqId : " + i11);
            LttEngine lttEngine = LttEngine.this;
            lttEngine.printRequestStatus(lttEngine.inpainterService, LttEngine.INPAINTER_SERVICE);
            LttEngine lttEngine2 = LttEngine.this;
            Handler handler = lttEngine2.mainHandler;
            if (handler != null && lttEngine2.lttEngineListener != null) {
                handler.post(new RunnableC2745b(this, i11, inpainterResult, 1));
                return;
            }
            LTTLogger.m8360w(LttEngine.TAG, "mainHandler : " + LttEngine.this.mainHandler + " lttEngineListener" + LttEngine.this.lttEngineListener);
        }

        @Override // com.samsung.android.imagetranslation.TaskListener
        public void onMaskAvailable(int i11, MaskResponse maskResponse) {
            LTTLogger.m8357i(LttEngine.TAG, "onMaskAvailable reqId : " + i11);
            LttEngine lttEngine = LttEngine.this;
            lttEngine.printRequestStatus(lttEngine.maskGenerationService, LttEngine.MASK_GENERATION_SERVICE);
            LttEngine lttEngine2 = LttEngine.this;
            Handler handler = lttEngine2.mainHandler;
            if (handler != null && lttEngine2.lttEngineListener != null) {
                handler.post(new RunnableC2745b(this, i11, maskResponse, 2));
                return;
            }
            LTTLogger.m8360w(LttEngine.TAG, "mainHandler : " + LttEngine.this.mainHandler + " lttEngineListener" + LttEngine.this.lttEngineListener);
        }

        @Override // com.samsung.android.imagetranslation.TaskListener
        public void onRenderSuccess(int i11, Bitmap bitmap) {
            LTTLogger.m8357i(LttEngine.TAG, "onRenderSuccess : request id " + i11);
            LttEngine lttEngine = LttEngine.this;
            lttEngine.printRequestStatus(lttEngine.rendererService, LttEngine.RENDERER_SERVICE);
            if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_RENDERED_FRAME_ENABLED) {
                Dump.dumpBitmap(bitmap, "result_dump" + System.currentTimeMillis() + ".png", "Result");
            }
            LttEngine lttEngine2 = LttEngine.this;
            Handler handler = lttEngine2.mainHandler;
            if (handler != null && lttEngine2.lttEngineListener != null) {
                handler.post(new RunnableC2745b(this, i11, bitmap, 0));
                return;
            }
            LTTLogger.m8360w(LttEngine.TAG, "mainHandler : " + LttEngine.this.mainHandler + " lttEngineListener" + LttEngine.this.lttEngineListener);
        }
    }

    private Size decideAndSetResizeParams(int i11, int i12) {
        int iCeil;
        if (i11 <= 512 && i12 <= 512) {
            int iCeil2 = Config.MAX_UPSCALE_LENGTH;
            if (i11 == i12) {
                iCeil = 1080;
            } else if (i11 > i12) {
                iCeil = (int) Math.ceil((((double) i12) / ((double) i11)) * 1080.0d);
            } else {
                iCeil = 1080;
                iCeil2 = (int) Math.ceil((((double) i11) / ((double) i12)) * 1080.0d);
            }
            LTTLogger.m8354d(TAG, "upscaleWidth=" + iCeil2 + ", upscaleHeight=" + iCeil);
            if (iCeil2 != 0 && iCeil != 0) {
                i11 = iCeil2;
                i12 = iCeil;
            }
        }
        int i13 = (i11 >> 2) << 2;
        if (i11 - i13 != 0 || i12 - ((i12 >> 2) << 2) != 0) {
            int i14 = (i12 >> 2) << 2;
            if (i13 < i11) {
                i13 += 4;
            }
            i11 = i13;
            if (i14 < i12) {
                i14 += 4;
            }
            i12 = i14;
            LTTLogger.m8354d(TAG, "After 4bit aligned : width=" + i11 + ", height=" + i12);
        }
        return new Size(i11, i12);
    }

    private float updateScaleFactor(int i11, int i12, int i13, int i14) {
        float f11;
        float f12;
        if (i11 >= i12) {
            f11 = i11;
            f12 = i14;
        } else {
            f11 = i12;
            f12 = i13;
        }
        float f13 = f11 / f12;
        LTTLogger.m8359v(TAG, "setImage: scale factor - " + f13);
        return f13;
    }

    public void inPaintImage(InpainterParam inpainterParam) {
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.DISABLE_INPAINTING) {
            LTTLogger.m8357i(TAG, "Inpainting feature disabled");
            this.taskListener.onFailure(inpainterParam.getRequestId(), LttEngineErrors.ERROR_INPAINTING_NOT_SUPPORTED);
        } else {
            inpainterParam.setContext(this.session.getContext());
            this.inpainterService.submit(new PostInpaintingTask(this.inpainterHelper, this.lttNativeHelper, inpainterParam, this.taskListener));
            printRequestStatus(this.inpainterService, INPAINTER_SERVICE);
        }
    }

    public int initialize(Session session) {
        String str = TAG;
        LTTLogger.m8357i(str, "LttEngine: JAR_VERSION : 5.4.0.1");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            setSession(session);
            this.mainHandler = new Handler(Looper.getMainLooper());
            if (!this.isRenderEngineInitialized) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                LttNativeHelper lttNativeHelper = new LttNativeHelper();
                this.lttNativeHelper = lttNativeHelper;
                lttNativeHelper.initialize();
                this.isRenderEngineInitialized = true;
                this.rendererService = Executors.newFixedThreadPool(1);
                LTTLogger.m8357i(str, "Renderer module initialized");
                LTTLogger.m8358p(str, "Renderer module initialized in : " + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms");
            }
            if (!this.isInpainterHelperInitialized && session.isInpainterModuleEnabled()) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                InpainterHelper inpainterHelperCreateInstance = InpainterHelper.createInstance();
                this.inpainterHelper = inpainterHelperCreateInstance;
                inpainterHelperCreateInstance.initializeInpainter(new InpainterInitParam(session.getContext(), this.taskListener));
                this.inpainterService = Executors.newFixedThreadPool(1);
                this.isInpainterHelperInitialized = true;
                LTTLogger.m8357i(str, "Inpainter module initialized");
                LTTLogger.m8358p(str, "Inpainter module initialized in : " + (System.currentTimeMillis() - jCurrentTimeMillis3) + "ms");
            }
            if (!session.isInpainterModuleEnabled()) {
                this.maskGenerationService = Executors.newFixedThreadPool(1);
                this.isMaskHelperInitialized = true;
            }
            this.isLttEngineInitialized = true;
            LTTLogger.m8357i(str, "Engine initialized");
            LTTLogger.m8358p(str, "Engine initialized in : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            Dump.initDump(session.getContext());
            return 1;
        } catch (LttEngineException e2) {
            LTTLogger.m8355e(TAG, "Initialize API Exception: error code " + e2.getErrorCode() + ", exception - " + e2.getMessage());
            if (this.isRenderEngineInitialized) {
                return (!this.isInpainterHelperInitialized || LttEngineErrors.mapToClientErrorType(e2.getErrorCode()) == -200) ? LttEngineErrors.ERROR_INPAINTING_INITIALIZATION_FAILED : e2.getErrorCode();
            }
            return -400;
        }
    }

    public void postMaskTask(InpainterParam inpainterParam) {
        inpainterParam.setContext(this.session.getContext());
        this.maskGenerationService.submit(new PostHybridMaskGenerationTask(this.lttNativeHelper, inpainterParam, this.taskListener));
        printRequestStatus(this.maskGenerationService, MASK_GENERATION_SERVICE);
    }

    public void postRenderTask(KeyFrameParam keyFrameParam) {
        PostRenderTask postRenderTask = new PostRenderTask(keyFrameParam, this.lttNativeHelper, this.taskListener);
        LTTLogger.m8354d(TAG, "New request posted into queue - request id " + keyFrameParam.getRequestId());
        this.rendererService.submit(postRenderTask);
        printRequestStatus(this.rendererService, RENDERER_SERVICE);
    }

    public void preProcessOnInputImage(Bitmap bitmap, InpainterParam inpainterParam) throws LttEngineException {
        String str = TAG;
        LTTLogger.m8359v(str, "preProcessOnInputImage_Inpainter: E");
        long jCurrentTimeMillis = System.currentTimeMillis();
        inpainterParam.setOriginalImageSize(new Size(bitmap.getWidth(), bitmap.getHeight()));
        inpainterParam.setInputImage(bitmap);
        LTTLogger.m8359v(str, "preProcessOnInputImage_Inpainter: Original width - " + bitmap.getWidth() + " height - " + bitmap.getHeight());
        Size sizeDecideAndSetResizeParams = decideAndSetResizeParams(bitmap.getWidth(), bitmap.getHeight());
        inpainterParam.setResizedImageSize(sizeDecideAndSetResizeParams);
        int width = sizeDecideAndSetResizeParams.getWidth();
        int height = sizeDecideAndSetResizeParams.getHeight();
        if (width != bitmap.getWidth() || height != bitmap.getHeight()) {
            inpainterParam.setResizeRatio(updateScaleFactor(bitmap.getWidth(), bitmap.getHeight(), height, width));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            bitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
            LTTLogger.m8358p(str, "preProcessOnInputImage_Inpainter: upScaling time: " + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms");
        }
        inpainterParam.setInputImage(bitmap);
        LTTLogger.m8354d(str, "preProcessOnInputImage_Inpainter: Input width - " + bitmap.getWidth() + " height - " + bitmap.getHeight());
        StringBuilder sb2 = new StringBuilder("preProcessOnInputImage_Inpainter: Total time taken : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms");
        LTTLogger.m8358p(str, sb2.toString());
        LTTLogger.m8359v(str, "preProcessOnInputImage_Inpainter: X");
    }

    public void printRequestStatus(ExecutorService executorService, String str) {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        String str2 = TAG;
        StringBuilder sbM8501r = AbstractC2834b.m8501r("service: ", str, ", total request received: ");
        sbM8501r.append(threadPoolExecutor.getTaskCount());
        sbM8501r.append(", active count: ");
        sbM8501r.append(threadPoolExecutor.getActiveCount());
        sbM8501r.append(", queue size: ");
        sbM8501r.append(threadPoolExecutor.getQueue().size());
        LTTLogger.m8354d(str2, sbM8501r.toString());
    }

    public void release() {
        String str = TAG;
        LTTLogger.m8357i(str, "Release - E");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.session != null) {
            this.session = null;
            LTTLogger.m8354d(str, "release: session released");
        }
        if (this.mainHandler != null) {
            this.mainHandler = null;
            LTTLogger.m8354d(str, "release: mainHandler released");
        }
        if (this.lttEngineListener != null) {
            this.lttEngineListener = null;
            LTTLogger.m8354d(str, "release: lttEngineListener callback released");
        }
        InpainterHelper inpainterHelper = this.inpainterHelper;
        if (inpainterHelper != null) {
            inpainterHelper.releaseInpainter();
            this.inpainterHelper = null;
            LTTLogger.m8354d(str, "release: inpainterHelper helper released");
        }
        LttNativeHelper lttNativeHelper = this.lttNativeHelper;
        if (lttNativeHelper != null) {
            lttNativeHelper.release();
            this.lttNativeHelper = null;
            LTTLogger.m8354d(str, "release: native helper released");
        }
        ExecutorService executorService = this.rendererService;
        if (executorService != null) {
            executorService.shutdownNow();
            this.rendererService = null;
            LTTLogger.m8354d(str, "release: renderer service released");
        }
        ExecutorService executorService2 = this.inpainterService;
        if (executorService2 != null) {
            executorService2.shutdownNow();
            this.inpainterService = null;
            LTTLogger.m8354d(str, "release: inpainter service released");
        }
        ExecutorService executorService3 = this.maskGenerationService;
        if (executorService3 != null) {
            executorService3.shutdownNow();
            this.maskGenerationService = null;
            LTTLogger.m8354d(str, "release: maskGenerationService service released");
        }
        this.isRenderEngineInitialized = false;
        this.isInpainterHelperInitialized = false;
        this.isMaskHelperInitialized = false;
        this.isLttEngineInitialized = false;
        LTTLogger.m8358p(str, "Engine release in : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        LTTLogger.m8357i(str, "Release - X");
    }

    public void setDstLang(String str, KeyFrameParam keyFrameParam) {
        if (str == null) {
            LTTLogger.m8354d(TAG, "setDstLang: DestLanguage not provided");
            return;
        }
        if (str.toLowerCase().contains("zh")) {
            keyFrameParam.setDestLanguage("zh");
        } else {
            keyFrameParam.setDestLanguage(str);
        }
        LTTLogger.m8354d(TAG, "setDstLang: DestLanguage - " + keyFrameParam.getDestLanguage());
    }

    public void setImageFormat(String str, KeyFrameParam keyFrameParam) {
        if (str == null) {
            keyFrameParam.setImageFormat("");
            LTTLogger.m8354d(TAG, "setImageFormat: ImageFormat not provided");
            return;
        }
        keyFrameParam.setImageFormat(str);
        LTTLogger.m8354d(TAG, "setImageFormat: ImageFormat - " + keyFrameParam.getImageFormat());
    }

    public void setSession(Session session) throws LttEngineException {
        if (session == null) {
            throw new LttEngineException(-1, "session is null");
        }
        this.lttEngineListener = session.getLttEngineListener();
        if (session.getLttEngineListener() == null) {
            throw new LttEngineException(-2, "callback is null");
        }
        if (session.getContext() == null) {
            throw new LttEngineException(-3, "context is null");
        }
        this.session = session;
    }

    public void validateInpainterImage(Bitmap bitmap) throws LttEngineException {
        if (bitmap == null) {
            throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_INPUT_IMAGE_NULL, "Invalid input image");
        }
    }

    public void validateInpainterOCR(LttOcrResult lttOcrResult) throws LttEngineException {
        if (lttOcrResult == null) {
            throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_OCR_NULL, "lttOcrResult invalid");
        }
        if (lttOcrResult.getBlockInfoList().isEmpty()) {
            throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_OCR_BLOCK_EMPTY, "No.of blocks(" + lttOcrResult.getBlockInfoList().size() + "). So there is nothing to inpaint");
        }
        if (Dump.IS_OCR_JSON_DUMP_ENABLED) {
            Dump.dumpFile(Util.convertToJson(lttOcrResult), "inpainter_ocr_" + System.currentTimeMillis() + ".json", "InpainterOCR");
        }
    }

    public void validateInpaintingNeeded(InpainterParam inpainterParam) throws LttEngineException {
        if (Math.ceil(((double) Math.max(inpainterParam.getInputImage().getHeight(), inpainterParam.getInputImage().getWidth())) / ((double) Math.min(inpainterParam.getInputImage().getHeight(), inpainterParam.getInputImage().getWidth()))) >= 7.0d) {
            throw new LttEngineException(LttEngineErrors.ERROR_INPAINTING_RESOLUTION_NOT_SUPPORTED, "Aspect Ratio for image is >= 7.0");
        }
    }

    public void validateInputImage(Bitmap bitmap) throws LttEngineException {
        if (bitmap == null) {
            throw new LttEngineException(-7, "Invalid input image");
        }
        if (bitmap.getHeight() > 16000 || bitmap.getWidth() > 16000) {
            throw new LttEngineException(-8, "Height : " + bitmap.getHeight() + " OR Width : " + bitmap.getWidth() + " is greater than supported resolution");
        }
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_ORIGINAL_IMAGE_DUMP) {
            Dump.dumpBitmap(bitmap, "original_image_" + System.currentTimeMillis(), "OriginalImage");
        }
    }

    public void validateMaskInputImage(Bitmap bitmap) throws LttEngineException {
        if (bitmap == null) {
            throw new LttEngineException(-7, "Invalid input image");
        }
        if (bitmap.getHeight() > 16000 || bitmap.getWidth() > 16000) {
            throw new LttEngineException(-8, "Height : " + bitmap.getHeight() + " OR Width : " + bitmap.getWidth() + " is greater than supported resolution");
        }
        if (Math.ceil(((double) Math.max(bitmap.getHeight(), bitmap.getWidth())) / ((double) Math.min(bitmap.getHeight(), bitmap.getWidth()))) >= 7.0d) {
            throw new LttEngineException(-8, "Aspect Ratio for image is >= 7.0");
        }
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_ORIGINAL_IMAGE_DUMP) {
            Dump.dumpBitmap(bitmap, "mask_request_input_image_" + System.currentTimeMillis(), "MaskRequest");
        }
    }

    public void validateOCRAndTranslation(LttOcrResult lttOcrResult, List<String> list) throws LttEngineException {
        if (lttOcrResult == null) {
            throw new LttEngineException(-9, "lttOcrResult invalid");
        }
        if (lttOcrResult.getBlockInfoList().isEmpty()) {
            throw new LttEngineException(-10, "No.of blocks(" + lttOcrResult.getBlockInfoList().size() + "). So there is nothing to render");
        }
        if (list == null) {
            throw new LttEngineException(-11, "Translation Result Invalid");
        }
        if (list.isEmpty()) {
            throw new LttEngineException(-12, "No.of translation(" + list.size() + "). So there is nothing to render");
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().isEmpty()) {
                if (lttOcrResult.getBlockInfoList().size() != list.size()) {
                    throw new LttEngineException(-14, "No. of Blocks(" + lttOcrResult.getBlockInfoList().size() + ") and No. of translation results(" + list.size() + ") doesn't match");
                }
                LTTLogger.m8357i(TAG, "validateBlockAndTranslation: Block size - " + lttOcrResult.getBlockInfoList().size() + ", Translation size - " + list.size());
                if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_OCR_JSON_DUMP_ENABLED) {
                    Dump.dumpFile(Util.convertToJson(lttOcrResult), "Json_result_dump" + System.currentTimeMillis() + ".json", "Json_Result");
                }
                if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_TRANSLATED_DUMP_ENABLED) {
                    Dump.dumpStringListToJsonFile(list, "Trl_result_dump" + System.currentTimeMillis() + ".json", "Trl_Result");
                    return;
                }
                return;
            }
        }
        throw new LttEngineException(-13, "Translation is empty for all the lines");
    }

    public void preProcessOnInputImage(Bitmap bitmap, KeyFrameParam keyFrameParam) throws LttEngineException {
        String str = TAG;
        LTTLogger.m8359v(str, "preProcessOnInputImage: E");
        keyFrameParam.setOriginalImageSize(new Size(bitmap.getWidth(), bitmap.getHeight()));
        keyFrameParam.setInputImage(bitmap);
        LTTLogger.m8359v(str, "preProcessOnInputImage: Original width - " + bitmap.getWidth() + " height - " + bitmap.getHeight());
        Size sizeDecideAndSetResizeParams = decideAndSetResizeParams(bitmap.getWidth(), bitmap.getHeight());
        keyFrameParam.setResizedImageSize(sizeDecideAndSetResizeParams);
        int width = sizeDecideAndSetResizeParams.getWidth();
        int height = sizeDecideAndSetResizeParams.getHeight();
        if (width != bitmap.getWidth() || height != bitmap.getHeight()) {
            keyFrameParam.setResizeRatio(updateScaleFactor(bitmap.getWidth(), bitmap.getHeight(), height, width));
            long jCurrentTimeMillis = System.currentTimeMillis();
            bitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
            LTTLogger.m8358p(str, "preProcessOnInputImage: upScaling time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
        keyFrameParam.setInputImage(bitmap);
        LTTLogger.m8354d(str, "preProcessOnInputImage: Input width - " + bitmap.getWidth() + " height - " + bitmap.getHeight());
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_ORIGINAL_UPSCALED_IMAGE_DUMP) {
            Dump.dumpBitmap(bitmap, "input_image_" + System.currentTimeMillis(), "InputImage");
        }
        LTTLogger.m8359v(str, "preProcessOnInputImage: X");
    }
}
