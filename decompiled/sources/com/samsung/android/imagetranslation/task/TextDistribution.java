package com.samsung.android.imagetranslation.task;

import android.graphics.Paint;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.data.BlockData;
import com.samsung.android.imagetranslation.jni.KeyFrameParam;
import com.samsung.android.imagetranslation.jni.SceneText;
import com.samsung.android.imagetranslation.util.SceneTextUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class TextDistribution {
    private static final String TAG = "TextDistribution";
    private static final List<String> noSpaceLangCode = new ArrayList(Arrays.asList("ja", "zh", "lo", "th"));
    KeyFrameParam keyFrameParam;
    List<String> mTRLResultStr;

    public TextDistribution(KeyFrameParam keyFrameParam, List<String> list) {
        this.keyFrameParam = keyFrameParam;
        this.mTRLResultStr = list;
    }

    private ArrayList<Integer> calcTrsCharIdxBasedOnStrLength(ArrayList<SceneText> arrayList, int i11, String str) {
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        Iterator<SceneText> it = arrayList.iterator();
        int length = 0;
        int length2 = 0;
        while (it.hasNext()) {
            length2 += it.next().getValue().length();
        }
        Iterator<SceneText> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            length += it2.next().getValue().length();
            int iCeil = (int) Math.ceil((((double) length) / ((double) length2)) * ((double) i11));
            arrayList2.add(Integer.valueOf(checkWordBreakUsingIndex(iCeil, str) + iCeil));
        }
        String str2 = TAG;
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "calcTrsCharIdxBasedOnStrLength : tarTRLLength(", ") : ");
        sbM19444j.append(arrayList2.toString());
        LTTLogger.m8354d(str2, sbM19444j.toString());
        return arrayList2;
    }

    private void charUnitRelativeDistribution(ArrayList<SceneText> arrayList, String str) {
        ArrayList<Integer> arrayListCalcTrsCharIdxBasedOnStrLength = calcTrsCharIdxBasedOnStrLength(arrayList, str.length(), str);
        boolean z9 = arrayList.size() > 1;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (i11 == 0) {
                arrayList.get(i11).setTrsValue(getCharsFromString(str, 0, arrayListCalcTrsCharIdxBasedOnStrLength.get(i11).intValue(), z9));
            } else {
                arrayList.get(i11).setTrsValue(getCharsFromString(str, arrayListCalcTrsCharIdxBasedOnStrLength.get(i11 - 1).intValue(), arrayListCalcTrsCharIdxBasedOnStrLength.get(i11).intValue(), z9));
            }
        }
    }

    private void distributeTrsStrToLines(ArrayList<SceneText> arrayList, String str) {
        charUnitRelativeDistribution(arrayList, str);
    }

    private boolean distributeTrsStrToLinesWithSpace(ArrayList<SceneText> arrayList, String str) {
        boolean z9;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        LTTLogger.m8354d(TAG, "distributeTrsStrToLinesWithSpace");
        String strReplace = str.replace("\n", "");
        String[] strArrSplit = strReplace.split(" ");
        int length = strArrSplit.length;
        int size = arrayList.size();
        Iterator<SceneText> it = arrayList.iterator();
        SceneText next = it.next();
        int length2 = 0;
        for (SceneText sceneText : arrayList) {
            sceneText.setTrsValue("");
            length2 += sceneText.getValue().length();
        }
        int length3 = strArrSplit.length;
        int i11 = 0;
        while (true) {
            if (i11 < length3) {
                String str2 = strArrSplit[i11];
                float length4 = str2.length() / strReplace.length();
                z9 = true;
                float length5 = next.getTrsValue().length() / strReplace.length();
                float length6 = next.getValue().length() / length2;
                int i12 = length3;
                if (length4 == 1.0d) {
                    next.setTrsValue(next.getTrsValue() + " " + str2);
                    z13 = true;
                    z12 = true;
                    z11 = false;
                    break;
                }
                float f11 = length4 + length5;
                if (f11 <= length6) {
                    next.setTrsValue(next.getTrsValue() + " " + str2);
                } else {
                    float f12 = length6 * 0.5f;
                    if (f11 >= f12 || size > length) {
                        z11 = false;
                        if (!it.hasNext()) {
                            next.setTrsValue(next.getTrsValue() + " " + str2);
                            if (!str2.equals(strArrSplit[strArrSplit.length - 1])) {
                                z13 = z11;
                                z12 = z13;
                                break;
                            }
                        } else {
                            next = it.next();
                            next.setTrsValue(str2);
                        }
                    } else {
                        int iRound = Math.round((f12 - length5) * str2.length());
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(next.getTrsValue());
                        sb2.append(" ");
                        z11 = false;
                        sb2.append(str2.substring(0, iRound));
                        next.setTrsValue(sb2.toString());
                        if (!it.hasNext()) {
                            z13 = z11;
                            z12 = z13;
                            break;
                        }
                        next = it.next();
                        next.setTrsValue(str2.substring(iRound));
                    }
                }
                i11++;
                length3 = i12;
            } else {
                z9 = true;
                z11 = false;
            }
            z12 = z9;
            z13 = z11;
            break;
        }
        Iterator<SceneText> it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z14 = z12;
                break;
            }
            SceneText next2 = it2.next();
            float length7 = next2.getTrsValue().length() / strReplace.length();
            float length8 = next2.getValue().length() / length2;
            if (!z13 && length7 > ((double) length8) * 2.5d) {
                z14 = z11;
                break;
            }
            if (next2.getTrsValue().equals("")) {
                next2.setTrsValue("\u3000");
            }
        }
        if (!z14) {
            Iterator<SceneText> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                it3.next().setTrsValue(null);
            }
        }
        return z14;
    }

    private boolean fitTokensForGivenFontSize(SceneText sceneText, String[] strArr, int i11, int i12, Paint paint, ArrayList<String> arrayList) {
        String str;
        int i13 = i11;
        String str2 = isLangWithoutSpaceDelimiter(this.keyFrameParam.getDestLanguage()) ? "" : " ";
        int iMin = Math.min((int) (((double) i13) * 0.075d * 2.0d), 30);
        LTTLogger.m8354d(TAG, "Left padding: " + iMin);
        double d11 = (double) i12;
        int i14 = (int) (0.1d * d11);
        arrayList.clear();
        double d12 = 0.0d;
        String str3 = "";
        int textHeight = 0;
        int i15 = 1;
        int i16 = 0;
        while (true) {
            String str4 = str3;
            if (i16 >= strArr.length) {
                double d13 = d12;
                if (!str4.equals("")) {
                    LTTLogger.m8354d(TAG, "Current Line width: " + SceneTextUtil.getTextWidth(str4, paint));
                    arrayList.add(str4);
                }
                String str5 = TAG;
                LTTLogger.m8354d(str5, "TOTAL line generated: " + i15);
                int maxTextSize = SceneTextUtil.getMaxTextSize(arrayList, paint);
                LTTLogger.m8354d(str5, "Updated Margin: " + Math.min(maxTextSize / 2, i14));
                double d14 = d11 - d13;
                double d15 = d14 / ((double) (i15 + 1));
                LTTLogger.m8354d(str5, "Updated Margin: totalHeightLeft - " + d14);
                LTTLogger.m8354d(str5, "Updated Margin: spacingBetweenLine - " + d15);
                if (i15 > 1 && d15 < ((double) maxTextSize) / 3.0d) {
                    return false;
                }
                if (i15 == 1 && d14 < ((double) maxTextSize) / 3.0d) {
                    return false;
                }
                sceneText.setMarginY(d15);
                return true;
            }
            String str6 = strArr[i16];
            if (str6.equals("\n")) {
                arrayList.add(str3);
                i15++;
                textHeight = SceneTextUtil.getTextHeight(str3, paint);
                d12 += (double) textHeight;
                str = str2;
                str3 = "";
            } else {
                String strM19442h = str3.equals("") ? str6 : AbstractC10177l0.m19442h(str3, str2, str6);
                str = str2;
                if (SceneTextUtil.getTextWidth(strM19442h, paint) + iMin < i13) {
                    textHeight = SceneTextUtil.getTextHeight(strM19442h, paint);
                    str3 = strM19442h;
                    if (i16 == strArr.length - 1) {
                        d12 += (double) textHeight;
                        LTTLogger.m8354d(TAG, "Total Height: " + d12);
                    }
                } else {
                    if (!str4.equals("")) {
                        arrayList.add(str4);
                    }
                    d12 += (double) textHeight;
                    if (SceneTextUtil.getTextWidth(str6, paint) + iMin > i13) {
                        return false;
                    }
                    textHeight = SceneTextUtil.getTextHeight(str6, paint);
                    if (i16 == strArr.length - 1) {
                        d12 += (double) textHeight;
                        LTTLogger.m8354d(TAG, "Total Height: " + d12);
                    }
                    i15++;
                    str3 = str6;
                }
            }
            i16++;
            i13 = i11;
            str2 = str;
        }
    }

    private String getCharsFromString(String str, int i11, int i12, boolean z9) {
        if (!z9 && i12 - i11 < 2) {
            return " ";
        }
        String strSubstring = str.substring(i11, i12);
        return (strSubstring.length() == 1 && strSubstring.equals(" ")) ? "\u3000" : strSubstring;
    }

    private boolean isLangWithoutSpaceDelimiter(String str) {
        return noSpaceLangCode.contains(str);
    }

    private boolean isSingleLine(ArrayList<SceneText> arrayList) {
        return arrayList.size() == 1;
    }

    public boolean LineBreakDistribution(String str, SceneText sceneText) {
        String str2 = TAG;
        LTTLogger.m8354d(str2, "LineBreakDistribution" + str);
        List listAsList = Arrays.asList(str.split("\n"));
        LTTLogger.m8354d(str2, "After split trl lines count = " + listAsList.size());
        int i11 = 0;
        if (listAsList.size() == sceneText.getComponents().size()) {
            Iterator<SceneText> it = sceneText.getComponents().iterator();
            while (it.hasNext()) {
                it.next().setTrsValue((String) listAsList.get(i11));
                i11++;
            }
            return true;
        }
        LTTLogger.m8354d(str2, "LineBreakDistribution" + listAsList.size() + " != " + sceneText.getComponents().size());
        return false;
    }

    public int checkWordBreakUsingIndex(int i11, String str) {
        StringBuilder sb2 = null;
        for (String str2 : str.split(" ")) {
            if (sb2 == null) {
                sb2 = new StringBuilder(str2);
            } else {
                sb2.append(' ');
                sb2.append(str2);
            }
            if (sb2.length() > i11) {
                int length = sb2.length() - i11;
                return str2.length() - length > length ? length : -(str2.length() - length);
            }
        }
        return 0;
    }

    public int countTRLReqElements() {
        return this.keyFrameParam.getTrlResult().size();
    }

    public int countTRLResElements() {
        return this.mTRLResultStr.size();
    }

    public boolean distribute() {
        if (isInvalidTRLResult()) {
            return false;
        }
        processTRLUnitParagraph();
        distributeTRLResultsToLines();
        return true;
    }

    public void distributeTRLResultsBasedOnBlockSpace(String str, int i11, int i12, SceneText sceneText) {
        String[] strArrSplit;
        int i13 = i12;
        LTTLogger.m8354d(TAG, "distributeTRLResultsBasedOnBlockSpace");
        String strReplaceAll = str.replaceAll("\n", " \n ");
        ArrayList arrayList = new ArrayList();
        for (float f11 = 0.5f; f11 <= i13; f11 += 0.5f) {
            arrayList.add(Float.valueOf(f11));
        }
        if (isLangWithoutSpaceDelimiter(this.keyFrameParam.getDestLanguage())) {
            strReplaceAll = strReplaceAll.replaceAll(" ", "");
            int length = strReplaceAll.length();
            String[] strArr = new String[length];
            for (int i14 = 0; i14 < length; i14++) {
                strArr[i14] = strReplaceAll.charAt(i14) + "";
            }
            strArrSplit = strArr;
        } else {
            strArrSplit = strReplaceAll.trim().split(" ");
        }
        LTTLogger.m8354d(TAG, "trsStr = [" + strReplaceAll + "]");
        int length2 = strArrSplit.length;
        for (int i15 = 0; i15 < length2; i15++) {
            String str2 = strArrSplit[i15];
            LTTLogger.m8354d(TAG, "token = [" + str2 + "]");
        }
        int length3 = strArrSplit.length;
        String str3 = TAG;
        int i16 = i11;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("Token Num: ", " blockWidth: ", " blockHeight: ", length3, i16);
        sbM8502s.append(i13);
        LTTLogger.m8354d(str3, sbM8502s.toString());
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size() - 1;
        Paint paint = new Paint();
        int i17 = size;
        float fFloatValue = ((Float) arrayList.get(size)).floatValue();
        int i18 = 0;
        while (i17 > i18) {
            int iM19435a = AbstractC10177l0.m19435a(i17, i18, 2, i18);
            float fFloatValue2 = ((Float) arrayList.get(iM19435a)).floatValue();
            String str4 = TAG;
            LTTLogger.m8354d(str4, "Checking for font Size of: " + fFloatValue2);
            paint.setTextSize(fFloatValue2);
            if (fitTokensForGivenFontSize(sceneText, strArrSplit, i16, i13, paint, arrayList2)) {
                LTTLogger.m8354d(str4, "Current best Fit size: " + fFloatValue2);
                i18 = iM19435a + 1;
                fFloatValue = fFloatValue2;
            } else {
                i17 = iM19435a - 1;
            }
            i16 = i11;
            i13 = i12;
        }
        String str5 = TAG;
        LTTLogger.m8354d(str5, "Best fit found for size: " + fFloatValue);
        sceneText.setFontSize(fFloatValue);
        paint.setTextSize(fFloatValue);
        fitTokensForGivenFontSize(sceneText, strArrSplit, i11, i12, paint, arrayList2);
        LTTLogger.m8354d(str5, "Generated following lines:");
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            LTTLogger.m8354d(TAG, it.next());
        }
        sceneText.setSplitTRSLines(arrayList2);
    }

    public void distributeTRLResultsToLines() {
        if (this.keyFrameParam.getBlockCount() != this.mTRLResultStr.size()) {
            LTTLogger.m8355e(TAG, "distributeTRLResultsToLineBasedOnSpace : Error! Block(" + this.keyFrameParam.getBlockCount() + ") != Trs elements" + this.mTRLResultStr.size() + ")");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (SceneText sceneText : this.keyFrameParam.getSceneTexts()) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(sceneText.getComponents());
            arrayList.add(new BlockData(arrayList2, sceneText));
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            BlockData blockData = (BlockData) arrayList.get(i11);
            String str = this.mTRLResultStr.get(i11);
            if (blockData.getParagraph().isParagraphRendering()) {
                distributeTRLResultsBasedOnBlockSpace(str, blockData.getBlockWidth(), blockData.getBlockHeight(), blockData.getParagraph());
            } else if (!LineBreakDistribution(str, blockData.getParagraph())) {
                distributeTrsResultsBasedOnLinesSpace(str, blockData);
            }
        }
    }

    public void distributeTrsResultsBasedOnLinesSpace(String str, BlockData blockData) {
        if (blockData.getLinesInBlock() == null) {
            LTTLogger.m8355e(TAG, "Got a null block");
        } else if (isSingleLine(blockData.getLinesInBlock())) {
            blockData.getLinesInBlock().get(0).setTrsValue(str);
        } else {
            if (distributeTrsStrToLinesWithSpace(blockData.getLinesInBlock(), str)) {
                return;
            }
            distributeTrsStrToLines(blockData.getLinesInBlock(), str);
        }
    }

    public boolean isInvalidTRLResult() {
        int iCountTRLReqElements = countTRLReqElements();
        int iCountTRLResElements = countTRLResElements();
        boolean z9 = iCountTRLResElements != iCountTRLReqElements;
        if (z9) {
            LTTLogger.m8355e(TAG, "ERROR : TRL Req Element Count=" + iCountTRLReqElements + " TRL Res Element Count=" + iCountTRLResElements);
        }
        return z9;
    }

    public void processTRLUnitLine() {
        Iterator<SceneText> it = this.keyFrameParam.getSceneTexts().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Iterator<SceneText> it2 = it.next().getComponents().iterator();
            while (it2.hasNext()) {
                it2.next().setTrsValue(this.mTRLResultStr.get(i11));
                i11++;
            }
        }
    }

    public void processTRLUnitParagraph() {
        Iterator<SceneText> it = this.keyFrameParam.getSceneTexts().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next().setTrsValue(this.mTRLResultStr.get(i11));
            i11++;
        }
    }
}
