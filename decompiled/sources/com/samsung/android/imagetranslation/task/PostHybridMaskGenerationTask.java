package com.samsung.android.imagetranslation.task;

import com.samsung.android.imagetranslation.TaskListener;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.data.LttEngineException;
import com.samsung.android.imagetranslation.data.MaskResponse;
import com.samsung.android.imagetranslation.inpainting.InpainterParam;
import com.samsung.android.imagetranslation.jni.LttNativeHelper;

/* JADX INFO: loaded from: classes.dex */
public class PostHybridMaskGenerationTask implements Runnable {
    private static final String TAG = "com.samsung.android.imagetranslation.task.PostHybridMaskGenerationTask";
    private InpainterParam inpainterParam;
    private LttNativeHelper lttNativeHelper;
    private TaskListener taskListener;

    public PostHybridMaskGenerationTask(LttNativeHelper lttNativeHelper, InpainterParam inpainterParam, TaskListener taskListener) {
        this.lttNativeHelper = lttNativeHelper;
        this.inpainterParam = inpainterParam;
        this.taskListener = taskListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        LTTLogger.m8354d(TAG, "Get Mask Task execution started - request id " + this.inpainterParam.getRequestId());
        try {
            int[] maskForInpainting = this.lttNativeHelper.getMaskForInpainting(this.inpainterParam);
            if (maskForInpainting != null) {
                MaskResponse maskResponse = new MaskResponse();
                maskResponse.setRequestId(this.inpainterParam.getRequestId());
                maskResponse.setMaskData(maskForInpainting);
                maskResponse.setMaskSize(this.inpainterParam.getResizedImageSize());
                this.taskListener.onMaskAvailable(this.inpainterParam.getRequestId(), maskResponse);
            }
        } catch (LttEngineException e2) {
            LTTLogger.m8355e(TAG, "Executor task exception: error code " + e2.getErrorCode() + ", exception - " + e2.getMessage());
            this.taskListener.onFailure(this.inpainterParam.getRequestId(), e2.getErrorCode());
        }
    }
}
