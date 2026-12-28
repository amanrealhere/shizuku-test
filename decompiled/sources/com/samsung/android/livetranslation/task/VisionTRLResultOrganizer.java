package com.samsung.android.livetranslation.task;

import android.content.Context;
import android.graphics.Paint;
import com.samsung.android.livetranslation.text.KeyFrame;
import com.samsung.android.livetranslation.text.LiveTranslation;
import com.samsung.android.livetranslation.text.SceneText;
import com.samsung.android.livetranslation.util.LTTLogger;
import com.samsung.android.livetranslation.util.SceneTextUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class VisionTRLResultOrganizer extends TRLResultOrganizer {
    private static final String TAG = "VisionTRLResultOrganizer";
    private static final List<String> noSpaceLangCode = new ArrayList(Arrays.asList("ja", "zh", "lo", "th"));
    private static boolean use_space_based_trl_distribute = true;

    /* JADX INFO: renamed from: com.samsung.android.livetranslation.task.VisionTRLResultOrganizer$1 */
    public static /* synthetic */ class C27911 {

        /* JADX INFO: renamed from: $SwitchMap$com$samsung$android$livetranslation$text$KeyFrame$TRL_UNIT */
        static final /* synthetic */ int[] f17871xda194fb5;

        static {
            int[] iArr = new int[KeyFrame.TRL_UNIT.values().length];
            f17871xda194fb5 = iArr;
            try {
                iArr[KeyFrame.TRL_UNIT.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17871xda194fb5[KeyFrame.TRL_UNIT.PARAGRAPH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public VisionTRLResultOrganizer(Context context, KeyFrame keyFrame, List<String> list) {
        super(keyFrame, list);
        use_space_based_trl_distribute = true;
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
        LTTLogger.m8426d(str2, sbM19444j.toString());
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
        LTTLogger.m8426d(TAG, "distributeTrsStrToLinesWithSpace");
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
        String str = isLangWithoutSpaceDelimiter(this.mKeyFrame.getTarLang()) ? "" : " ";
        int iMin = Math.min((int) (((double) i11) * 0.075d * 2.0d), 30);
        LTTLogger.m8426d(TAG, "Left padding: " + iMin);
        double d11 = (double) i12;
        int i13 = (int) (0.1d * d11);
        arrayList.clear();
        double d12 = 0.0d;
        String str2 = "";
        int textHeight = 0;
        int i14 = 1;
        int i15 = 0;
        while (true) {
            String str3 = str2;
            if (i15 >= strArr.length) {
                double d13 = d12;
                if (!str3.equals("")) {
                    LTTLogger.m8426d(TAG, "Current Line width: " + SceneTextUtil.getTextWidth(str3, paint));
                    arrayList.add(str3);
                }
                String str4 = TAG;
                LTTLogger.m8426d(str4, "TOTAL line generated: " + i14);
                int maxTextSize = SceneTextUtil.getMaxTextSize(arrayList, paint);
                LTTLogger.m8426d(str4, "Updated Margin: " + Math.min(maxTextSize / 2, i13));
                double d14 = d11 - d13;
                double d15 = d14 / ((double) (i14 + 1));
                LTTLogger.m8426d(str4, "Updated Margin: totalHeightLeft - " + d14);
                LTTLogger.m8426d(str4, "Updated Margin: spacingBetweenLine - " + d15);
                if (i14 > 1 && d15 < ((double) maxTextSize) / 3.0d) {
                    return false;
                }
                if (i14 == 1 && d14 < ((double) maxTextSize) / 3.0d) {
                    return false;
                }
                sceneText.setMarginY(d15);
                return true;
            }
            String str5 = strArr[i15];
            double d16 = d12;
            if (str5.equals("\n")) {
                arrayList.add(str2);
                i14++;
                textHeight = SceneTextUtil.getTextHeight(str2, paint);
                d12 = d16 + ((double) textHeight);
                str2 = "";
            } else {
                String strM19442h = str2.equals("") ? str5 : AbstractC10177l0.m19442h(str2, str, str5);
                if (SceneTextUtil.getTextWidth(strM19442h, paint) + iMin < i11) {
                    String str6 = TAG;
                    LTTLogger.m8426d(str6, "Current string can fit in the given width");
                    int textHeight2 = SceneTextUtil.getTextHeight(strM19442h, paint);
                    String str7 = strM19442h;
                    if (i15 == strArr.length - 1) {
                        d12 = d16 + ((double) textHeight2);
                        LTTLogger.m8426d(str6, "Total Height: " + d12);
                    } else {
                        d12 = d16;
                    }
                    textHeight = textHeight2;
                    str2 = str7;
                } else {
                    if (!str3.equals("")) {
                        LTTLogger.m8426d(TAG, "Current Line width: " + SceneTextUtil.getTextWidth(str3, paint));
                        arrayList.add(str3);
                    }
                    d12 = d16 + ((double) textHeight);
                    String str8 = TAG;
                    LTTLogger.m8426d(str8, "Cumulative Height: " + d12);
                    if (SceneTextUtil.getTextWidth(str5, paint) + iMin > i11) {
                        LTTLogger.m8426d(str8, "This text can't fit to any line break now");
                        return false;
                    }
                    int textHeight3 = SceneTextUtil.getTextHeight(str5, paint);
                    if (i15 == strArr.length - 1) {
                        d12 += (double) textHeight3;
                        LTTLogger.m8426d(str8, "Total Height: " + d12);
                    }
                    i14++;
                    str2 = str5;
                    textHeight = textHeight3;
                }
            }
            i15++;
            str = str;
        }
    }

    private String getCharsFromString(String str, int i11, int i12, boolean z9) {
        if (!z9 && i12 - i11 < 2) {
            return " ";
        }
        String strSubstring = str.substring(i11, i12);
        return (strSubstring.length() == 1 && strSubstring.equals(" ")) ? "\u3000" : strSubstring;
    }

    private List<Integer> getGoogleBlockIdxList() {
        HashSet hashSet = new HashSet();
        Iterator<SceneText> it = this.mKeyFrame.getSceneTexts().iterator();
        while (it.hasNext()) {
            Iterator<SceneText> it2 = it.next().getComponents().iterator();
            while (it2.hasNext()) {
                hashSet.add(Integer.valueOf(it2.next().getGoogleBlockIdx()));
            }
        }
        ArrayList arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        return arrayList;
    }

    private boolean isLangWithoutSpaceDelimiter(String str) {
        return noSpaceLangCode.contains(str);
    }

    private boolean isSingleLine(ArrayList<SceneText> arrayList) {
        return arrayList.size() == 1;
    }

    private ArrayList<SceneText> retrieveLinesWithGoogleBlockIdx(int i11) {
        ArrayList<SceneText> arrayList = new ArrayList<>();
        Iterator<SceneText> it = this.mKeyFrame.getSceneTexts().iterator();
        while (it.hasNext()) {
            for (SceneText sceneText : it.next().getComponents()) {
                if (sceneText.getGoogleBlockIdx() == i11) {
                    arrayList.add(sceneText);
                }
            }
        }
        return arrayList;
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

    @Override // com.samsung.android.livetranslation.task.TRLResultOrganizer
    public int countTRLReqElements() {
        int i11 = C27911.f17871xda194fb5[this.mKeyFrame.getTRLUnit().ordinal()];
        if (i11 == 1) {
            return this.mKeyFrame.getTRLReqString().size();
        }
        if (i11 != 2) {
            return 0;
        }
        LTTLogger.m8426d(TAG, "countTRLReqElements:" + this.mKeyFrame.getTRLReqString());
        return this.mKeyFrame.getTRLReqString().size();
    }

    @Override // com.samsung.android.livetranslation.task.TRLResultOrganizer
    public int countTRLResElements() {
        return this.mTRLResultStr.size();
    }

    @Override // com.samsung.android.livetranslation.task.TRLResultOrganizer
    public void distributeTRLResultsBasedOnBlockSpace(String str, int i11, int i12, SceneText sceneText) {
        String[] strArrSplit;
        int i13 = i12;
        LTTLogger.m8426d(TAG, "distributeTRLResultsBasedOnBlockSpace");
        String strReplaceAll = (!LiveTranslation.isJarAndNativeCompatible ? str.replaceAll("\n", " ") : str).replaceAll("\n", " \n ");
        ArrayList arrayList = new ArrayList();
        for (float f11 = 0.5f; f11 <= i13; f11 += 0.5f) {
            arrayList.add(Float.valueOf(f11));
        }
        if (isLangWithoutSpaceDelimiter(this.mKeyFrame.getTarLang())) {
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
        LTTLogger.m8426d(TAG, "trsStr = [" + strReplaceAll + "]");
        int length2 = strArrSplit.length;
        for (int i15 = 0; i15 < length2; i15++) {
            String str2 = strArrSplit[i15];
            LTTLogger.m8426d(TAG, "token = [" + str2 + "]");
        }
        int length3 = strArrSplit.length;
        String str3 = TAG;
        int i16 = i11;
        StringBuilder sbM8502s = AbstractC2834b.m8502s("Token Num: ", " blockWidth: ", " blockHeight: ", length3, i16);
        sbM8502s.append(i13);
        LTTLogger.m8426d(str3, sbM8502s.toString());
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size() - 1;
        Paint paint = new Paint();
        int i17 = size;
        float fFloatValue = ((Float) arrayList.get(size)).floatValue();
        int i18 = 0;
        while (i17 > i18) {
            String str4 = TAG;
            LTTLogger.m8426d(str4, "CURRENT L: " + arrayList.get(i18) + " R: " + arrayList.get(i17));
            int i19 = ((i17 - i18) / 2) + i18;
            float fFloatValue2 = ((Float) arrayList.get(i19)).floatValue();
            LTTLogger.m8426d(str4, "Checking for font Size of: " + fFloatValue2);
            paint.setTextSize(fFloatValue2);
            if (fitTokensForGivenFontSize(sceneText, strArrSplit, i16, i13, paint, arrayList2)) {
                LTTLogger.m8426d(str4, "Current best Fit size: " + fFloatValue2);
                i18 = i19 + 1;
                fFloatValue = fFloatValue2;
            } else {
                i17 = i19 - 1;
            }
            i16 = i11;
            i13 = i12;
        }
        String str5 = TAG;
        LTTLogger.m8426d(str5, "Best fit found for size: " + fFloatValue);
        sceneText.setFontSize(fFloatValue);
        paint.setTextSize(fFloatValue);
        fitTokensForGivenFontSize(sceneText, strArrSplit, i11, i12, paint, arrayList2);
        LTTLogger.m8426d(str5, "Generated following lines:");
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            LTTLogger.m8426d(TAG, it.next());
        }
        sceneText.setSplitTRSLines(arrayList2);
    }

    @Override // com.samsung.android.livetranslation.task.TRLResultOrganizer
    public boolean distributeTrsResultsBasedOnLinesSpace(String str, ParaBlockData paraBlockData) {
        if (paraBlockData.linesInBlock == null) {
            LTTLogger.m8427e(TAG, "Got a null block");
        }
        if (isSingleLine(paraBlockData.linesInBlock)) {
            paraBlockData.linesInBlock.get(0).setTrsValue(str);
            return true;
        }
        if (!use_space_based_trl_distribute || distributeTrsStrToLinesWithSpace(paraBlockData.linesInBlock, str)) {
            return true;
        }
        distributeTrsStrToLines(paraBlockData.linesInBlock, str);
        return true;
    }

    @Override // com.samsung.android.livetranslation.task.TRLResultOrganizer
    public boolean setTRLResultToKeyFrame() {
        if (isInvalidTRLResult()) {
            return false;
        }
        processTRLUnitParagraph();
        distributeTRLResultsToLines();
        return true;
    }
}
