package com.samsung.android.livetranslation.task;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.livetranslation.text.KeyFrame;
import com.samsung.android.livetranslation.util.LTTLogger;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LiveTranslationTaskManagerController {
    private static final String TAG = "LiveTranslationTaskManagerController";
    private boolean mIsPreviewMode;
    private String mLaunchModeName;
    private ArrayList<LiveTranslationTaskManager> mLiveTranslationTaskManagers;

    public LiveTranslationTaskManagerController(boolean z9) {
        this.mIsPreviewMode = z9;
        init();
    }

    public int getManagerSize() {
        return this.mLiveTranslationTaskManagers.size();
    }

    public void init() {
        this.mLiveTranslationTaskManagers = new ArrayList<>();
    }

    public synchronized void release() {
        try {
            LTTLogger.m8426d(TAG, "release()");
            if (this.mLiveTranslationTaskManagers != null) {
                for (int i11 = 0; i11 < this.mLiveTranslationTaskManagers.size(); i11++) {
                    this.mLiveTranslationTaskManagers.get(i11).cancel();
                }
                this.mLiveTranslationTaskManagers.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void requestNewTask(Context context, KeyFrame keyFrame, Rect rect, LiveTranslationTask.TASKTYPE tasktype, LiveTranslationTaskManager.LiveTranslationTaskManagerListener liveTranslationTaskManagerListener, LttOcrResult lttOcrResult) {
        this.mLiveTranslationTaskManagers.add(new LiveTranslationTaskManager(context, keyFrame, rect, liveTranslationTaskManagerListener, this.mLaunchModeName, this.mIsPreviewMode));
        ((LiveTranslationTaskManager) AbstractC2834b.m8491h(1, this.mLiveTranslationTaskManagers)).requestTask(keyFrame.getSrcLang(), keyFrame.getTarLang(), tasktype, lttOcrResult);
    }

    public synchronized void requestSuccessiveTRL(String str, String str2, List<String> list) {
        for (int size = this.mLiveTranslationTaskManagers.size() - 1; size >= 0; size--) {
            LiveTranslationTaskManager liveTranslationTaskManager = this.mLiveTranslationTaskManagers.get(size);
            LTTLogger.m8426d(TAG, "onSTRFinish : idx=" + size + "Status=" + liveTranslationTaskManager.getStatus());
            if (liveTranslationTaskManager.getStatus() == LiveTranslationTaskManager.STATUS.STR_COMPLETED) {
                liveTranslationTaskManager.requestTaskPostTRL(str, str2, list);
                break;
            }
        }
    }

    public void requestTask(int i11, String str, String str2, LiveTranslationTask.TASKTYPE tasktype) {
        this.mLiveTranslationTaskManagers.get(i11).requestTask(str, str2, tasktype, null);
    }
}
