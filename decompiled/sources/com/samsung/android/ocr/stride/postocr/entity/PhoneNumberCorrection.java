package com.samsung.android.ocr.stride.postocr.entity;

import android.graphics.Point;
import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class PhoneNumberCorrection extends CorrectionBase {
    private static final int GROUP_COMMA_PHONE = 1;
    private static final int GROUP_ZERO_BRACKETS = 3;
    private static final int PHONE_CNTRY_CODE_MAX_DIGITS = 15;
    private static final int PHONE_CNTRY_CODE_MIN_DIGITS = 11;
    private static final int PHONE_MAX_DIGITS = 12;
    private static final int PHONE_MIN_DIGITS = 10;
    private static final String PHONE_PREFIX = "mobile|mob|m\\.p\\.|m\\.p|phone|ph|phn|tel|fax";
    private static final String TAG = "PhoneNumberCorrection";
    private static final String REGEX_NO_SPACE_CORRECTION = "(?:^|\\s)([mft](:?))(\\+)(\\d{1,3})\\s*([()0O\\[\\]]{3})\\s*(\\d+)\\s";
    private static final Pattern PAT_REGEX_NO_SPACE_CORRECTION = Pattern.compile(REGEX_NO_SPACE_CORRECTION, 2);
    private static final String REGEX_COMMA_PHONE = "(?:mobile|mob|m\\.p\\.|m\\.p|phone|ph|phn|tel|fax)(?:\\s*:?\\s*)(\\+(\\d){1,3}\\s*(\\.|,)(([\\s0-9]+)\\s*(\\.|,)\\s*){2}\\d+)(?:$|\\s|,|\\.)";
    private static final Pattern PAT_COMMA_PHONE = Pattern.compile(REGEX_COMMA_PHONE, 2);
    private static final String REGEX_PHONE_BASIC1 = "(?<!\\d)(\\+\\s*)?(\\d){1,3}\\s*(-|\\.)\\s*(\\d){1,3}\\s*(-|\\.)\\s*(\\d)+";
    private static final Pattern PAT_REGEX_PHONE_BASIC1 = Pattern.compile(REGEX_PHONE_BASIC1, 2);
    private static final String REGEX_PHONE_BASIC2 = "(\\+)\\s*(\\d){1,3}\\s*([()0O\\[\\]]{3})\\s*(\\d)+\\s*(\\d)+";
    private static final Pattern PAT_REGEX_PHONE_BASIC2 = Pattern.compile(REGEX_PHONE_BASIC2, 2);
    private static final String REGEX_PHONE_BASIC3 = "(?<!\\d)(((\\d{1,3})(\\s\\d)?(-))(\\d{2,4})((-)?)(\\d{2,6}))(?!\\d)";
    private static final Pattern PAT_REGEX_PHONE_BASIC3 = Pattern.compile(REGEX_PHONE_BASIC3, 2);
    private static final String REGEX_PHONE_BASIC4 = "(?<![\\d-])(\\d{1,3})(-)(\\d{1,2})(-)((\\d|\\s){3,5})(-)((\\d|\\s){3,6})";
    private static final Pattern PAT_REGEX_PHONE_BASIC4 = Pattern.compile(REGEX_PHONE_BASIC4, 2);

    private static void correctPhoneNumberZeroBracket(MOCRResult.Line line, Matcher matcher, int i11, int i12) {
        String strGroup = matcher.group(3);
        if (strGroup == null || strGroup.equals("(0)")) {
            return;
        }
        while (i11 <= i12) {
            MOCRResult.Word word = line.words[i11];
            if (word.wordText.contains(strGroup)) {
                int iIndexOf = word.wordText.indexOf(strGroup);
                String str = TAG;
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(iIndexOf, "Zero correction at pos ", " in word ");
                sbM19444j.append(word.wordText);
                MOCRLog.m8464d(str, sbM19444j.toString());
                if (iIndexOf != -1) {
                    String str2 = word.wordText.substring(0, iIndexOf) + "(0)" + word.wordText.substring(iIndexOf + 3);
                    word.wordText = str2;
                    if (word.chars == null) {
                        word.charCount = str2.length();
                    } else {
                        ArrayList arrayList = new ArrayList(Arrays.asList(word.chars));
                        ((MOCRResult.Char) arrayList.get(iIndexOf)).unicode = 40;
                        ((MOCRResult.Char) arrayList.get(iIndexOf + 1)).unicode = 48;
                        ((MOCRResult.Char) arrayList.get(iIndexOf + 2)).unicode = 41;
                        MOCRResult.Char[] charArr = (MOCRResult.Char[]) arrayList.toArray(new MOCRResult.Char[0]);
                        word.chars = charArr;
                        word.charCount = charArr.length;
                    }
                    MOCRLog.m8464d(str, "Post OCR Phone Zero bracket correction");
                    return;
                }
                return;
            }
            i11++;
        }
    }

    private static void splitPhonePrefix(MOCRResult.Line line, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(line.words[i12]);
        }
        MOCRResult.Word word = line.words[i11];
        boolean z9 = word.chars != null;
        String str = word.wordText;
        int iIndexOf = str.indexOf(43);
        if (iIndexOf != -1) {
            int i13 = word.charCount;
            MOCRResult.Word word2 = new MOCRResult.Word();
            word2.wordText = str.substring(0, iIndexOf);
            MOCRResult.Word word3 = new MOCRResult.Word();
            word3.wordText = str.substring(iIndexOf);
            if (z9) {
                word2.wRect = new Point[]{charArr[0].cRect[0], charArr[i].cRect[1], charArr[i].cRect[2], charArr[0].cRect[3]};
                MOCRResult.Char[] charArr = word.chars;
                int i14 = iIndexOf - 1;
                word3.wRect = new Point[]{charArr[iIndexOf].cRect[0], charArr[i].cRect[1], charArr[i].cRect[2], charArr[iIndexOf].cRect[3]};
                int i15 = i13 - 1;
            } else {
                word2.wRect = (Point[]) word.wRect.clone();
                word3.wRect = (Point[]) word.wRect.clone();
            }
            float f11 = word.conf / word.charCount;
            word2.conf = word2.wordText.length() * f11;
            word3.conf = word3.wordText.length() * f11;
            if (z9) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i16 = 0; i16 < i13; i16++) {
                    MOCRResult.Char r13 = word.chars[i16];
                    if (i16 < iIndexOf) {
                        arrayList2.add(r13);
                    } else {
                        arrayList3.add(r13);
                    }
                }
                word2.chars = (MOCRResult.Char[]) arrayList2.toArray(new MOCRResult.Char[0]);
                MOCRResult.Char[] charArr2 = (MOCRResult.Char[]) arrayList3.toArray(new MOCRResult.Char[0]);
                word3.chars = charArr2;
                word2.charCount = word2.chars.length;
                word3.charCount = charArr2.length;
            } else {
                word2.chars = null;
                word3.chars = null;
                word2.charCount = word2.wordText.length();
                word3.charCount = word3.wordText.length();
            }
            arrayList.add(word2);
            arrayList.add(word3);
        }
        for (int i17 = i11 + 1; i17 < line.wordCount; i17++) {
            arrayList.add(line.words[i17]);
        }
        MOCRResult.Word[] wordArr = (MOCRResult.Word[]) arrayList.toArray(new MOCRResult.Word[0]);
        line.words = wordArr;
        line.wordCount = wordArr.length;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:43:0x013b  */
    public static void validatePhoneLine(MOCRResult.Page page) {
        boolean z9;
        boolean z11;
        int[] matchingIds;
        int i11;
        int i12;
        for (MOCRResult.Block block : page.blocks) {
            for (MOCRResult.Line line : block.lines) {
                String text = line.getText();
                Matcher matcher = PAT_COMMA_PHONE.matcher(text);
                while (true) {
                    z9 = false;
                    while (true) {
                        if (!matcher.find()) {
                            break;
                        }
                        String str = TAG;
                        StringBuilder sbM17554o = AbstractC8471a.m17554o("Original line :: ", text, str, "PAT_COMMA_PHONE match: ");
                        sbM17554o.append(matcher.group(1));
                        MOCRLog.m8464d(str, sbM17554o.toString());
                        if (validatePhoneNumber(matcher.group().replaceAll("\\D", "").length(), true)) {
                            int[] matchingIds2 = CorrectionBase.getMatchingIds(matcher, line, 1);
                            int i13 = matchingIds2[2];
                            int i14 = matchingIds2[3];
                            if (i13 <= i14) {
                                CorrectionBase.joinWords(line, i13, i14, CorrectionBase.RegexActions.REPLACE_COMMA_IN_PHONE_NUMBER);
                                MOCRLog.m8466i(str, "Post OCR Entity Validation");
                            }
                            z9 = true;
                        }
                    }
                }
                if (!z9) {
                    Matcher matcher2 = PAT_REGEX_PHONE_BASIC1.matcher(text);
                    while (matcher2.find()) {
                        String str2 = TAG;
                        StringBuilder sbM17554o2 = AbstractC8471a.m17554o("Original line :: ", text, str2, "PAT_REGEX_PHONE_BASIC1 match: ");
                        sbM17554o2.append(matcher2.group());
                        MOCRLog.m8464d(str2, sbM17554o2.toString());
                        if (validatePhoneNumber(matcher2.group().replaceAll("\\D", "").length(), true)) {
                            int[] matchingIds3 = CorrectionBase.getMatchingIds(matcher2, line);
                            int i15 = matchingIds3[2];
                            int i16 = matchingIds3[3];
                            if (i15 < i16) {
                                CorrectionBase.joinWords(line, i15, i16);
                                MOCRLog.m8466i(str2, "Post OCR Entity Validation");
                            }
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    }
                }
                if (z9) {
                    z11 = z9;
                } else {
                    Matcher matcher3 = PAT_REGEX_PHONE_BASIC2.matcher(text);
                    if (matcher3.find()) {
                        String str3 = TAG;
                        StringBuilder sbM17554o3 = AbstractC8471a.m17554o("Original line :: ", text, str3, "PAT_REGEX_PHONE_BASIC2 match: ");
                        sbM17554o3.append(matcher3.group());
                        MOCRLog.m8464d(str3, sbM17554o3.toString());
                        int[] matchingIds4 = CorrectionBase.getMatchingIds(matcher3, line);
                        correctPhoneNumberZeroBracket(line, matcher3, matchingIds4[2], matchingIds4[3]);
                        MOCRLog.m8466i(str3, "Post OCR Entity Validation");
                        z11 = true;
                    } else {
                        z11 = z9;
                    }
                }
                if (!z11) {
                    Matcher matcher4 = PAT_REGEX_PHONE_BASIC3.matcher(text);
                    if (matcher4.find()) {
                        String str4 = TAG;
                        StringBuilder sbM17554o4 = AbstractC8471a.m17554o("Original line :: ", text, str4, "PAT_REGEX_PHONE_BASIC3 match: ");
                        sbM17554o4.append(matcher4.group());
                        MOCRLog.m8464d(str4, sbM17554o4.toString());
                        z11 = false;
                        if (validatePhoneNumber(matcher4.group().replaceAll("\\D", "").length(), false)) {
                            int[] matchingIds5 = CorrectionBase.getMatchingIds(matcher4, line);
                            int i17 = matchingIds5[2];
                            int i18 = matchingIds5[3];
                            if (i17 < i18) {
                                CorrectionBase.joinWords(line, i17, i18);
                                MOCRLog.m8466i(str4, "Post OCR Entity Validation");
                            }
                            z11 = true;
                        }
                    }
                }
                if (!z11) {
                    Matcher matcher5 = PAT_REGEX_PHONE_BASIC4.matcher(text);
                    if (matcher5.find()) {
                        String str5 = TAG;
                        StringBuilder sbM17554o5 = AbstractC8471a.m17554o("Original line :: ", text, str5, "PAT_REGEX_PHONE_BASIC4 match: ");
                        sbM17554o5.append(matcher5.group());
                        MOCRLog.m8464d(str5, sbM17554o5.toString());
                        if (validatePhoneNumber(matcher5.group().replaceAll("\\D", "").length(), true) && (i11 = (matchingIds = CorrectionBase.getMatchingIds(matcher5, line))[2]) < (i12 = matchingIds[3])) {
                            CorrectionBase.joinWords(line, i11, i12);
                            MOCRLog.m8466i(str5, "Post OCR Entity Validation");
                        }
                    }
                }
            }
        }
    }

    private static boolean validatePhoneNumber(int i11, boolean z9) {
        if (z9) {
            return i11 >= 11 && i11 <= 15;
        }
        return i11 >= 10 && i11 <= 12;
    }
}
