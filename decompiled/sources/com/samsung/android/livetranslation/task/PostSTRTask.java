package com.samsung.android.livetranslation.task;

import android.content.Context;
import android.graphics.Point;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.livetranslation.common.Dump;
import com.samsung.android.livetranslation.text.KeyFrame;
import com.samsung.android.livetranslation.text.SceneText;
import com.samsung.android.livetranslation.util.LTTLogger;
import com.samsung.android.livetranslation.util.OcrDataToSceneTextConverter;
import com.samsung.android.livetranslation.util.SceneTextUtil;
import com.samsung.android.livetranslation.util.SceneTextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
class PostSTRTask extends LiveTranslationTask {
    private static final String TAG = "PostSTRTask";
    private final LiveTranslationTaskManager.LiveTranslationTaskManagerListener liveTranslationTaskManagerListener;
    private final LttOcrResult lttOcrResult;

    public PostSTRTask(KeyFrame keyFrame, LiveTranslationTask.TaskStatusListener taskStatusListener, Context context, LiveTranslationTaskManager.LiveTranslationTaskManagerListener liveTranslationTaskManagerListener, LttOcrResult lttOcrResult) {
        super(keyFrame, taskStatusListener);
        this.liveTranslationTaskManagerListener = liveTranslationTaskManagerListener;
        this.lttOcrResult = lttOcrResult;
    }

    private void changeCoordinateToPreview(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        String str = TAG;
        LTTLogger.m8426d(str, "changeCoordinateToPreview: E");
        SceneTextUtils.convertCoordiate(copyOnWriteArrayList, SceneTextUtil.generateRotationMatrix(this.mKeyFrame.getOriginalImageWidth(), this.mKeyFrame.getOriginalImageHeight(), this.mKeyFrame.getResizeRatio(), this.mKeyFrame.getRotation()), this.mKeyFrame.getRotation());
        LTTLogger.m8426d(str, "changeCoordinateToPreview: X");
    }

    private boolean convertOcrResultAndSetToKeyFrame(LttOcrResult lttOcrResult, CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        LTTLogger.m8428i(TAG, "convertOcrResultAndSetToKeyFrame: E");
        if (!new OcrDataToSceneTextConverter().convert(lttOcrResult, copyOnWriteArrayList, this.mKeyFrame.getRotation())) {
            return false;
        }
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_OCR_DUMP_ENABLE) {
            Dump.drawOCR(copyOnWriteArrayList, false, "original");
        }
        for (LttOcrResult.BlockInfo blockInfo : lttOcrResult.getBlockInfoList()) {
            LTTLogger.m8426d(TAG, "Original block poly: " + Arrays.toString(blockInfo.getPoly()));
        }
        SceneTextUtils.use_text_rotation = true;
        SceneTextUtils.updateSceneTextRotation(copyOnWriteArrayList, this.mKeyFrame.getRotation());
        updateGoogleBlockIdx(copyOnWriteArrayList);
        SceneTextUtils.detectVerticalLine(copyOnWriteArrayList);
        changeCoordinateToPreview(copyOnWriteArrayList);
        SceneTextUtils.updatePadding(copyOnWriteArrayList, this.mKeyFrame.getHeight(), this.mKeyFrame.getWidth());
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_OCR_DUMP_ENABLE) {
            Dump.drawOCR(copyOnWriteArrayList, false, "upscaled");
        }
        if (Dump.IS_INIT_DUMP_SUCCESS && Dump.IS_OCR_DUMP_ENABLE && Dump.IS_PADDED_POLY_ENABLED) {
            Dump.drawOCR(copyOnWriteArrayList, true, "padded");
        }
        this.mKeyFrame.setSceneTexts(copyOnWriteArrayList);
        LTTLogger.m8428i(TAG, "convertOcrResultAndSetToKeyFrame: X");
        return true;
    }

    private void updateGoogleBlockIdx(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        LTTLogger.m8426d(TAG, "updateGoogleBlockIdx: E");
        int googleBlockIdx = copyOnWriteArrayList.get(0).getComponents().get(0).getGoogleBlockIdx();
        Iterator<SceneText> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            for (SceneText sceneText : it.next().getComponents()) {
                LTTLogger.m8426d(TAG, "Block Update(Before) :" + sceneText.getValue() + ArcCommonLog.TAG_COMMA + sceneText.getGoogleBlockIdx());
            }
        }
        Iterator<SceneText> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            googleBlockIdx = setBlockIdx(googleBlockIdx, it2.next());
            LTTLogger.m8426d(TAG, "SetBlockIdx = " + googleBlockIdx);
        }
        splitBlockIdxWithLang(copyOnWriteArrayList);
        Iterator<SceneText> it3 = copyOnWriteArrayList.iterator();
        while (it3.hasNext()) {
            for (SceneText sceneText2 : it3.next().getComponents()) {
                LTTLogger.m8426d(TAG, "Block Update(After) :" + sceneText2.getValue() + ArcCommonLog.TAG_COMMA + sceneText2.getGoogleBlockIdx());
            }
        }
        LTTLogger.m8426d(TAG, "updateGoogleBlockIdx: X");
    }

    public boolean checkDigitFrequencyLastWordForEachLine(SceneText sceneText) {
        Pattern patternCompile = Pattern.compile("\\d+");
        int i11 = 0;
        for (SceneText sceneText2 : sceneText.getComponents()) {
            if (sceneText2.getComponents() != null && patternCompile.matcher(sceneText2.getComponents().get(sceneText2.getComponentNum() - 1).getValue()).find()) {
                i11++;
            }
        }
        return i11 < 3;
    }

    public boolean checkWithAreaRatio(SceneText sceneText) {
        return getLineAreaInParagraph(sceneText) / getPolygonArea(sceneText.getPoly()) > 0.65d;
    }

    public boolean checkWithLineLength(SceneText sceneText) {
        Iterator<SceneText> it = sceneText.getComponents().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getComponentNum() <= 2) {
                i11++;
            }
        }
        return ((double) i11) <= ((double) sceneText.getComponentNum()) * 0.5d;
    }

    public boolean checkWithOrderedLines(SceneText sceneText) {
        Pattern patternCompile = Pattern.compile("^[\\dA-I]+\\.");
        Iterator<SceneText> it = sceneText.getComponents().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (patternCompile.matcher(it.next().getValue()).find()) {
                i11++;
            }
        }
        return i11 > 2;
    }

    public boolean checkWithSentencePunctuation(SceneText sceneText) {
        Matcher matcher = Pattern.compile("[^\\d\\.]\\.($|\\n| |^\\.)").matcher(sceneText.getValue());
        Iterator<SceneText> it = sceneText.getComponents().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getComponentNum() <= 4) {
                i11++;
            }
        }
        return matcher.find() && ((double) i11) < ((double) sceneText.getComponentNum()) * 0.5d;
    }

    public boolean enoughForSingleBlockIdx(SceneText sceneText) {
        boolean zCheckWithSentencePunctuation = checkWithSentencePunctuation(sceneText);
        boolean zCheckWithAreaRatio = checkWithAreaRatio(sceneText);
        boolean zCheckWithLineLength = checkWithLineLength(sceneText);
        boolean zCheckWithOrderedLines = checkWithOrderedLines(sceneText);
        boolean zCheckDigitFrequencyLastWordForEachLine = checkDigitFrequencyLastWordForEachLine(sceneText);
        LTTLogger.m8428i(TAG, "Check paragraph conditions : List(" + zCheckWithOrderedLines + "), Punctuation(" + zCheckWithSentencePunctuation + "), Area(" + zCheckWithAreaRatio + "), Words(" + zCheckWithLineLength + "), Digits(" + zCheckDigitFrequencyLastWordForEachLine + "), ");
        if (zCheckWithOrderedLines) {
            return false;
        }
        return zCheckDigitFrequencyLastWordForEachLine & ((zCheckWithAreaRatio & zCheckWithLineLength) | zCheckWithSentencePunctuation);
    }

    public double getLineAreaInParagraph(SceneText sceneText) {
        Iterator<SceneText> it = sceneText.getComponents().iterator();
        double polygonArea = 0.0d;
        while (it.hasNext()) {
            polygonArea += getPolygonArea(it.next().getPoly());
        }
        return polygonArea;
    }

    public double getPolygonArea(Point[] pointArr) {
        int i11;
        int i12;
        int i13;
        double d11 = 0.0d;
        for (int i14 = 0; i14 < pointArr.length; i14++) {
            if (i14 == 0) {
                i11 = pointArr[i14].x;
                i12 = pointArr[i14 + 1].y;
                i13 = pointArr[pointArr.length - 1].y;
            } else if (i14 == pointArr.length - 1) {
                i11 = pointArr[i14].x;
                i12 = pointArr[0].y;
                i13 = pointArr[i14 - 1].y;
            } else {
                i11 = pointArr[i14].x;
                i12 = pointArr[i14 + 1].y;
                i13 = pointArr[i14 - 1].y;
            }
            d11 += (double) ((i12 - i13) * i11);
        }
        return Math.abs(d11) * 0.5d;
    }

    public int setBlockIdx(int i11, SceneText sceneText) {
        Iterator<SceneText> it = sceneText.getComponents().iterator();
        while (it.hasNext()) {
            it.next().setGoogleBlockIdx(i11);
        }
        return i11 + 1;
    }

    public boolean splitBlockIdxWithLang(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        Iterator<SceneText> it = copyOnWriteArrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int googleBlockIdx = -1;
            String str = "";
            for (SceneText sceneText : it.next().getComponents()) {
                HashMap map = new HashMap();
                for (SceneText sceneText2 : sceneText.getComponents()) {
                    String str2 = sceneText2.getLanguages() != null ? sceneText2.getLanguages().get(0) : "";
                    Integer num = (Integer) map.get(str2);
                    if (num != null) {
                        map.put(str2, Integer.valueOf(num.intValue() + 1));
                    } else {
                        map.put(str2, 1);
                    }
                }
                Map.Entry entry = null;
                int iIntValue = 0;
                for (Map.Entry entry2 : map.entrySet()) {
                    if (entry == null || ((Integer) entry2.getValue()).compareTo((Integer) entry.getValue()) > 0) {
                        entry = entry2;
                    }
                    iIntValue += ((Integer) entry2.getValue()).intValue();
                }
                String str3 = (entry == null || ((double) (((float) ((Integer) entry.getValue()).intValue()) / ((float) iIntValue))) <= 0.5d) ? "" : (String) entry.getKey();
                if ("".equals(str) && !"".equals(str3)) {
                    googleBlockIdx = sceneText.getGoogleBlockIdx();
                    str = str3;
                }
                if ("".equals(str) || "".equals(str3) || str.equals(str3) || googleBlockIdx != sceneText.getGoogleBlockIdx()) {
                    sceneText.setGoogleBlockIdx(sceneText.getGoogleBlockIdx() + i11);
                } else {
                    i11++;
                    sceneText.setGoogleBlockIdx(sceneText.getGoogleBlockIdx() + i11);
                }
            }
        }
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.samsung.android.livetranslation.task.LiveTranslationTask, android.os.AsyncTask
    public Boolean doInBackground(Void... voidArr) {
        String str = TAG;
        LTTLogger.m8428i(str, "doInBackground()");
        if (convertOcrResultAndSetToKeyFrame(this.lttOcrResult, new CopyOnWriteArrayList<>())) {
            LTTLogger.m8428i(str, "PostSTR Success");
            return Boolean.TRUE;
        }
        LTTLogger.m8428i(str, "PostSTR Failed");
        return Boolean.FALSE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.samsung.android.livetranslation.task.LiveTranslationTask, android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        if (bool.booleanValue()) {
            this.mStatusListener.updateStatus(LiveTranslationTaskManager.STATUS.STR_COMPLETED);
            this.liveTranslationTaskManagerListener.onSTRFinish(true, this.mKeyFrame, this.lttOcrResult, LiveTranslationTask.ERRORTYPE.ERR_NO_ERROR);
        } else {
            this.mStatusListener.updateStatus(LiveTranslationTaskManager.STATUS.STR_FAIL);
            this.liveTranslationTaskManagerListener.onSTRFinish(false, this.mKeyFrame, null, LiveTranslationTask.ERRORTYPE.ERR_INVALID_PARSING_DATA);
        }
    }
}
