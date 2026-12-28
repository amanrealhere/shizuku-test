package com.samsung.android.ocr.stride.postocr.entity;

import android.graphics.Point;
import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
public class CorrectionBase {
    private static final String TAG = "CorrectionBase";

    public enum RegexActions {
        REPLACE_COMMA_IN_PHONE_NUMBER,
        REPLACE_COMMA_IN_EMAIL_OR_URL,
        REPLACE_DOUBLE_IN_EMAIL,
        REPLACE_DOUBLE_IN_URL,
        REPLACE_COMMA_MULTIPLE_IN_URL,
        REPLACE_DOUBLE_WITH_COMMA_IN_URL,
        REPLACE_SQUARE_BRACKET_IN_PHONE_NUMBER,
        ADD_SPACE_IN_TELPHONE_FAX,
        ADD_SPACE_IN_PHONE,
        REPLACE_O_IN_DATETIME,
        REPLACE_SUPERSCRIPT_2_IN_UNITS,
        REPLACE_SUPERSCRIPT_3_IN_UNITS
    }

    public static int[] getMatchingIds(Matcher matcher, MOCRResult.Line line) {
        return getMatchingIds(matcher, line, 0);
    }

    public static void joinWords(MOCRResult.Line line, int i11, int i12) {
        joinWords(line, i11, i12, null);
    }

    public static void replaceCharInWord(MOCRResult.Line line, int i11, RegexActions regexActions) {
        replaceCharInWord(line, i11, regexActions, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x003d A[LOOP:0: B:15:0x002f->B:19:0x003d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[LOOP:1: B:23:0x004b->B:27:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x005f A[SYNTHETIC] */
    public static int[] getMatchingIds(Matcher matcher, MOCRResult.Line line, int i11) {
        int i12;
        int i13;
        int iIndexOf;
        int length;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        if (i11 != 0) {
            String strGroup = matcher.group(i11);
            if (strGroup != null) {
                iIndexOf = line.getText().indexOf(strGroup);
                if (strGroup.isEmpty()) {
                    i12 = iIndexOf;
                } else {
                    length = strGroup.length() + iIndexOf;
                }
            } else {
                i12 = -1;
            }
            i13 = i12;
            i14 = 0;
            i15 = 0;
            while (true) {
                if (i14 < line.wordCount) {
                    i16 = -1;
                    i17 = -1;
                    break;
                }
                i23 = line.words[i14].charCount;
                if (i23 + i15 < i12) {
                    i17 = i12 - i15;
                    i16 = i14;
                    break;
                }
                i15 = i15 + i23 + 1;
                i14++;
            }
            for (i18 = i16; i18 < line.wordCount; i18++) {
                i22 = line.words[i18].charCount;
                if (i22 + i15 < i13) {
                    i19 = i18;
                    i21 = i13 - i15;
                    MOCRLog.m8464d(TAG, i12 + " - " + i13 + " - " + i16 + " " + i19);
                    return new int[]{i12, i13, i16, i19, i17, i21};
                }
                i15 = i15 + i22 + 1;
            }
            i19 = -1;
            i21 = -1;
            MOCRLog.m8464d(TAG, i12 + " - " + i13 + " - " + i16 + " " + i19);
            return new int[]{i12, i13, i16, i19, i17, i21};
        }
        iIndexOf = matcher.start();
        length = matcher.end();
        i13 = length;
        i12 = iIndexOf;
        i14 = 0;
        i15 = 0;
        while (true) {
            if (i14 < line.wordCount) {
                i16 = -1;
                i17 = -1;
                break;
            }
            i23 = line.words[i14].charCount;
            if (i23 + i15 < i12) {
                i17 = i12 - i15;
                i16 = i14;
                break;
            }
            i15 = i15 + i23 + 1;
            i14++;
        }
        while (i18 < line.wordCount) {
            i22 = line.words[i18].charCount;
            if (i22 + i15 < i13) {
                i19 = i18;
                i21 = i13 - i15;
                MOCRLog.m8464d(TAG, i12 + " - " + i13 + " - " + i16 + " " + i19);
                return new int[]{i12, i13, i16, i19, i17, i21};
            }
            i15 = i15 + i22 + 1;
        }
        i19 = -1;
        i21 = -1;
        MOCRLog.m8464d(TAG, i12 + " - " + i13 + " - " + i16 + " " + i19);
        return new int[]{i12, i13, i16, i19, i17, i21};
    }

    public static void joinWords(MOCRResult.Line line, int i11, int i12, RegexActions regexActions) {
        int iIndexOf;
        int iIndexOf2;
        int iIndexOf3;
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < i11; i13++) {
            arrayList.add(line.words[i13]);
        }
        boolean z9 = line.words[i11].chars != null;
        MOCRResult.Word word = new MOCRResult.Word();
        word.wRect = new Point[]{pointArr[0], pointArr[1], pointArr[2], pointArr[3]};
        MOCRResult.Word[] wordArr = line.words;
        MOCRResult.Word word2 = wordArr[i11];
        MOCRResult.Word word3 = wordArr[i12];
        Point[] pointArr = word2.wRect;
        Point[] pointArr2 = word3.wRect;
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        float f11 = 0.0f;
        for (int i14 = i11; i14 <= i12; i14++) {
            MOCRResult.Word word4 = line.words[i14];
            sb2.append(word4.wordText);
            f11 += word4.conf;
            if (z9) {
                arrayList2.addAll(Arrays.asList(word4.chars));
            }
        }
        if (regexActions == RegexActions.REPLACE_COMMA_IN_PHONE_NUMBER) {
            for (int iIndexOf4 = sb2.indexOf(","); iIndexOf4 >= 0; iIndexOf4 = sb2.indexOf(",", iIndexOf4 + 1)) {
                if (iIndexOf4 != 0 && iIndexOf4 != sb2.length() - 1) {
                    sb2.setCharAt(iIndexOf4, '.');
                    if (z9) {
                        ((MOCRResult.Char) arrayList2.get(iIndexOf4)).unicode = 46;
                    }
                }
            }
        }
        if (regexActions == RegexActions.REPLACE_SQUARE_BRACKET_IN_PHONE_NUMBER && (iIndexOf3 = sb2.indexOf("]")) != -1) {
            sb2.setCharAt(iIndexOf3, ')');
            if (z9) {
                ((MOCRResult.Char) arrayList2.get(iIndexOf3)).unicode = 41;
            }
        }
        if (regexActions == RegexActions.REPLACE_COMMA_IN_EMAIL_OR_URL && (iIndexOf2 = sb2.indexOf(",")) != -1) {
            sb2.setCharAt(iIndexOf2, '.');
            if (z9) {
                ((MOCRResult.Char) arrayList2.get(iIndexOf2)).unicode = 46;
            }
        }
        if (regexActions == RegexActions.REPLACE_DOUBLE_IN_EMAIL && (iIndexOf = sb2.indexOf("..")) != -1) {
            sb2.deleteCharAt(iIndexOf);
            if (z9) {
                arrayList2.remove(iIndexOf);
            }
        }
        if (regexActions == RegexActions.REPLACE_DOUBLE_IN_URL) {
            int iIndexOf5 = sb2.indexOf("..");
            if (iIndexOf5 != -1) {
                sb2.deleteCharAt(iIndexOf5);
                if (z9) {
                    arrayList2.remove(iIndexOf5);
                }
            }
            int iIndexOf6 = sb2.indexOf("::");
            if (iIndexOf6 != -1) {
                sb2.deleteCharAt(iIndexOf6);
                if (z9) {
                    arrayList2.remove(iIndexOf6);
                }
            }
        }
        if (regexActions == RegexActions.REPLACE_COMMA_MULTIPLE_IN_URL) {
            for (int iIndexOf7 = sb2.indexOf(","); iIndexOf7 >= 0; iIndexOf7 = sb2.indexOf(",", iIndexOf7 + 1)) {
                if (iIndexOf7 != 0 && iIndexOf7 != sb2.length() - 1) {
                    sb2.setCharAt(iIndexOf7, '.');
                    if (z9) {
                        ((MOCRResult.Char) arrayList2.get(iIndexOf7)).unicode = 46;
                    }
                }
            }
        }
        if (regexActions == RegexActions.REPLACE_DOUBLE_WITH_COMMA_IN_URL) {
            int iIndexOf8 = sb2.indexOf("..");
            if (iIndexOf8 != -1) {
                sb2.deleteCharAt(iIndexOf8);
                if (z9) {
                    arrayList2.remove(iIndexOf8);
                }
            }
            for (int iIndexOf9 = sb2.indexOf(","); iIndexOf9 >= 0; iIndexOf9 = sb2.indexOf(",", iIndexOf9 + 1)) {
                if (iIndexOf9 != 0 && iIndexOf9 != sb2.length() - 1) {
                    sb2.setCharAt(iIndexOf9, '.');
                    if (z9) {
                        ((MOCRResult.Char) arrayList2.get(iIndexOf9)).unicode = 46;
                    }
                }
            }
        }
        if (regexActions == RegexActions.REPLACE_O_IN_DATETIME) {
            for (int iIndexOf10 = sb2.indexOf("O"); iIndexOf10 >= 0; iIndexOf10 = sb2.indexOf("O", iIndexOf10 + 1)) {
                if (iIndexOf10 != 0 && iIndexOf10 != sb2.length() - 1) {
                    sb2.setCharAt(iIndexOf10, '0');
                    if (z9) {
                        ((MOCRResult.Char) arrayList2.get(iIndexOf10)).unicode = 48;
                    }
                }
            }
            for (int iIndexOf11 = sb2.indexOf("o"); iIndexOf11 >= 0; iIndexOf11 = sb2.indexOf("o", iIndexOf11 + 1)) {
                sb2.setCharAt(iIndexOf11, '0');
                if (z9) {
                    ((MOCRResult.Char) arrayList2.get(iIndexOf11)).unicode = 48;
                }
            }
        }
        String string = sb2.toString();
        word.wordText = string;
        word.conf = f11 / ((i12 - i11) + 1);
        if (z9) {
            MOCRResult.Char[] charArr = (MOCRResult.Char[]) arrayList2.toArray(new MOCRResult.Char[0]);
            word.chars = charArr;
            word.charCount = charArr.length;
        } else {
            word.chars = null;
            word.charCount = string.length();
        }
        arrayList.add(word);
        for (int i15 = i12 + 1; i15 < line.wordCount; i15++) {
            arrayList.add(line.words[i15]);
        }
        MOCRResult.Word[] wordArr2 = (MOCRResult.Word[]) arrayList.toArray(new MOCRResult.Word[0]);
        line.words = wordArr2;
        line.wordCount = wordArr2.length;
    }

    public static void replaceCharInWord(MOCRResult.Line line, int i11, RegexActions regexActions, String str) {
        int iLastIndexOf;
        MOCRResult.Word word = line.words[i11];
        boolean z9 = word.chars != null;
        StringBuilder sb2 = new StringBuilder(word.wordText);
        if (regexActions == RegexActions.REPLACE_SUPERSCRIPT_2_IN_UNITS) {
            if (str == null || str.isEmpty()) {
                str = "2";
            }
            int iLastIndexOf2 = sb2.lastIndexOf(str);
            if (iLastIndexOf2 != -1) {
                sb2.setCharAt(iLastIndexOf2, (char) 178);
                line.words[i11].wordText = sb2.toString();
                if (z9) {
                    line.words[i11].chars[iLastIndexOf2].unicode = 178;
                }
            }
        }
        if (regexActions != RegexActions.REPLACE_SUPERSCRIPT_3_IN_UNITS || (iLastIndexOf = sb2.lastIndexOf("3")) == -1) {
            return;
        }
        sb2.setCharAt(iLastIndexOf, (char) 179);
        line.words[i11].wordText = sb2.toString();
        if (z9) {
            line.words[i11].chars[iLastIndexOf].unicode = 179;
        }
    }
}
