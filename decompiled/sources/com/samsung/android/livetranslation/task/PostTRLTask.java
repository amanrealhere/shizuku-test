package com.samsung.android.livetranslation.task;

import android.content.Context;
import com.samsung.android.livetranslation.text.KeyFrame;
import com.samsung.android.livetranslation.text.SceneText;
import com.samsung.android.livetranslation.util.LTTLogger;
import com.samsung.android.livetranslation.util.Util;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class PostTRLTask extends LiveTranslationTask {
    private final String TAG;
    private final WeakReference<Context> contextHolder;
    private final LiveTranslationTaskManager.LiveTranslationTaskManagerListener liveTranslationTaskManagerListener;
    private final List<String> translatedStr;

    public PostTRLTask(KeyFrame keyFrame, LiveTranslationTask.TaskStatusListener taskStatusListener, Context context, LiveTranslationTaskManager.LiveTranslationTaskManagerListener liveTranslationTaskManagerListener, List<String> list) {
        super(keyFrame, taskStatusListener);
        this.TAG = "PostTRLTask";
        this.contextHolder = new WeakReference<>(context);
        this.liveTranslationTaskManagerListener = liveTranslationTaskManagerListener;
        this.translatedStr = list;
    }

    private void detectAndClearSameTranslatedResult(KeyFrame keyFrame) {
        for (SceneText sceneText : keyFrame.getSceneTexts()) {
            LTTLogger.m8426d(this.TAG, "Paragraph type =" + sceneText.getTrlUnit());
            if (sceneText.isParagraphRendering()) {
                LTTLogger.m8426d(this.TAG, "Para Original =" + sceneText.getValue());
                LTTLogger.m8426d(this.TAG, "Para Translated =" + sceneText.getTrsValue());
                LTTLogger.m8426d(this.TAG, "Para Distributed =" + sceneText.getSplitTRSLines());
                if (Util.removeMoreThanOneSpaceBetweenWords(sceneText.getValue()).trim().equalsIgnoreCase(Util.removeMoreThanOneSpaceBetweenWords(sceneText.getTrsValue()).trim())) {
                    sceneText.getSplitTRSLines().clear();
                }
            } else {
                for (SceneText sceneText2 : sceneText.getComponents()) {
                    LTTLogger.m8426d(this.TAG, "Line Original =" + sceneText2.getValue());
                    LTTLogger.m8426d(this.TAG, "Line Translated =" + sceneText2.getTrsValue());
                    if (sceneText2.getTrsValue().isBlank()) {
                        LTTLogger.m8426d(this.TAG, "Empty mask rendering");
                        sceneText2.setTrsValue(" ");
                    } else if (Util.removeMoreThanOneSpaceBetweenWords(sceneText2.getValue()).trim().equalsIgnoreCase(Util.removeMoreThanOneSpaceBetweenWords(sceneText2.getTrsValue()).trim())) {
                        LTTLogger.m8426d(this.TAG, "Rendering skipped");
                        sceneText2.setTrsValue("");
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.samsung.android.livetranslation.task.LiveTranslationTask, android.os.AsyncTask
    public Boolean doInBackground(Void... voidArr) {
        LTTLogger.m8426d(this.TAG, "doInBackground:E" + this.translatedStr);
        TRLResultOrganizer organizer = new TRLResultManager(this.contextHolder.get(), this.mKeyFrame, this.translatedStr).getOrganizer();
        this.mKeyFrame.setTRLResultString(this.translatedStr);
        if (!organizer.setTRLResultToKeyFrame()) {
            return Boolean.FALSE;
        }
        SceneTextFormatter sceneTextFormatter = new SceneTextFormatter();
        SceneTextFormatter.setTextScaleX(false);
        detectAndClearSameTranslatedResult(this.mKeyFrame);
        sceneTextFormatter.doSceneTextFormatting(this.mKeyFrame);
        return Boolean.TRUE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.samsung.android.livetranslation.task.LiveTranslationTask, android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        if (bool.booleanValue()) {
            LTTLogger.m8428i(this.TAG, "onPostExecute: TRL completed");
            this.mStatusListener.updateStatus(LiveTranslationTaskManager.STATUS.TRL_COMPLETED);
            this.liveTranslationTaskManagerListener.onTRLFinish(true, this.mKeyFrame, LiveTranslationTask.ERRORTYPE.ERR_NO_ERROR);
        } else {
            LTTLogger.m8428i(this.TAG, "onPostExecute: TRL Failed");
            this.mStatusListener.updateStatus(LiveTranslationTaskManager.STATUS.TRL_FAIL);
            this.liveTranslationTaskManagerListener.onTRLFinish(false, this.mKeyFrame, LiveTranslationTask.ERRORTYPE.ERR_INVALID_PARSING_DATA);
        }
    }
}
