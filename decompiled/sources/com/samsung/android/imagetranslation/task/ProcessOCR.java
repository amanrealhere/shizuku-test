package com.samsung.android.imagetranslation.task;

import android.graphics.Point;
import com.samsung.android.imagetranslation.common.Dump;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.imagetranslation.jni.KeyFrameParam;
import com.samsung.android.imagetranslation.jni.SceneText;
import com.samsung.android.imagetranslation.util.OcrDataToSceneTextConverter;
import com.samsung.android.imagetranslation.util.SceneTextUtil;
import com.samsung.android.imagetranslation.util.SceneTextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class ProcessOCR {
    private static final String TAG = "ProcessOCR";
    private KeyFrameParam keyFrameParam;

    public ProcessOCR(KeyFrameParam keyFrameParam) {
        this.keyFrameParam = keyFrameParam;
    }

    private void changeCoordinateToPreview(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        String str = TAG;
        LTTLogger.m8354d(str, "changeCoordinateToPreview: E");
        SceneTextUtils.convertCoordiate(copyOnWriteArrayList, SceneTextUtil.generateRotationMatrix(this.keyFrameParam.getInputImage().getWidth(), this.keyFrameParam.getInputImage().getHeight(), this.keyFrameParam.getResizeRatio(), this.keyFrameParam.getDeviceRotation()), this.keyFrameParam.getDeviceRotation());
        LTTLogger.m8354d(str, "changeCoordinateToPreview: X");
    }

    private void updateBlockIdx(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        LTTLogger.m8354d(TAG, "updateBlockIdx: E");
        int googleBlockIdx = copyOnWriteArrayList.get(0).getComponents().get(0).getGoogleBlockIdx();
        Iterator<SceneText> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            googleBlockIdx = setBlockIdx(googleBlockIdx, it.next());
            LTTLogger.m8354d(TAG, "SetBlockIdx = " + googleBlockIdx);
        }
        splitBlockIdxWithLang(copyOnWriteArrayList);
        LTTLogger.m8354d(TAG, "updateBlockIdx: X");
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
        LTTLogger.m8357i(TAG, "Check paragraph conditions : List(" + zCheckWithOrderedLines + "), Punctuation(" + zCheckWithSentencePunctuation + "), Area(" + zCheckWithAreaRatio + "), Words(" + zCheckWithLineLength + "), Digits(" + zCheckDigitFrequencyLastWordForEachLine + "), ");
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

    public CopyOnWriteArrayList<SceneText> getSceneTextFromOCR(LttOcrResult lttOcrResult, int i11, int i12, int i13) {
        CopyOnWriteArrayList<SceneText> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (!new OcrDataToSceneTextConverter().convert(lttOcrResult, copyOnWriteArrayList, i13, this.keyFrameParam.getContext())) {
            return null;
        }
        Dump.drawOCR(this.keyFrameParam.getInputImage(), copyOnWriteArrayList, false);
        for (LttOcrResult.BlockInfo blockInfo : lttOcrResult.getBlockInfoList()) {
            LTTLogger.m8354d(TAG, "Original block poly: " + Arrays.toString(blockInfo.getPoly()));
        }
        SceneTextUtils.updateSceneTextRotation(copyOnWriteArrayList, i13);
        updateBlockIdx(copyOnWriteArrayList);
        SceneTextUtils.detectVerticalLine(copyOnWriteArrayList);
        changeCoordinateToPreview(copyOnWriteArrayList);
        SceneTextUtils.updatePadding(copyOnWriteArrayList, i12, i11);
        if (Dump.IS_PADDED_POLY_ENABLED) {
            Dump.drawOCR(this.keyFrameParam.getInputImage(), copyOnWriteArrayList, true);
        }
        return copyOnWriteArrayList;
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
}
