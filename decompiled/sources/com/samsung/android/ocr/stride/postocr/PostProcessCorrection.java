package com.samsung.android.ocr.stride.postocr;

import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class PostProcessCorrection {
    private static final String TAG = "PostProcessCorrection";
    private static List<Character> slashSurroundingChars = Arrays.asList('.', ',', '\"', '\'');
    private static String[] findAndReplaceWords = {"l'd", "lt"};
    private static String[] toReplaceWords = {"I'd", "It"};
    private static final String REGEX_CURR_KO = "^₩[A-Za-z]+";
    private static final Pattern PAT_CURR_KO = Pattern.compile(REGEX_CURR_KO, 2);

    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:96:0x0186  */
    private static void correctCharI(MOCRResult.Word word, MOCRResult.Line line, int i11) {
        int i12;
        boolean z9;
        int i13 = 0;
        int i14 = 1;
        if (word.charCount != 1) {
            if (word.wordText.contains("|")) {
                MOCRLog.m8464d(TAG, "Pipe replaced with I - condition 2");
                word.wordText = word.wordText.replaceAll("\\|", "I");
                MOCRResult.Char[] charArr = word.chars;
                if (charArr == null || charArr.length <= 0) {
                    return;
                }
                while (i13 < word.wordText.length()) {
                    if (word.wordText.charAt(i13) == '|') {
                        word.chars[i13].unicode = 73;
                    }
                    i13++;
                }
                return;
            }
            if (word.wordText.contains("\\")) {
                int iIndexOf = word.wordText.indexOf(92);
                int i15 = iIndexOf - 1;
                if (i15 >= 0) {
                    if (slashSurroundingChars.contains(Character.valueOf(word.wordText.charAt(i15)))) {
                        i13 = 1;
                    }
                }
                int i16 = iIndexOf + 1;
                if (i16 < word.wordText.length()) {
                    i14 = slashSurroundingChars.contains(Character.valueOf(word.wordText.charAt(i16))) ? 1 : i13;
                }
                if (i14 != 0) {
                    word.wordText = word.wordText.replace('\\', 'I');
                    MOCRResult.Char[] charArr2 = word.chars;
                    if (charArr2 == null || charArr2.length <= 0) {
                        return;
                    }
                    charArr2[iIndexOf].unicode = 73;
                    return;
                }
                return;
            }
            return;
        }
        String str = word.wordText;
        str.getClass();
        switch (str) {
            case "\":
                int i17 = i11 + 1;
                MOCRResult.Word[] wordArr = line.words;
                if (i17 < wordArr.length) {
                    char cCharAt = wordArr[i17].wordText.charAt(0);
                    if (Character.isLowerCase(cCharAt) || slashSurroundingChars.contains(Character.valueOf(cCharAt))) {
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                } else {
                    i12 = 0;
                }
                int i18 = i11 - 1;
                if (i18 >= 0) {
                    String str2 = line.words[i18].wordText;
                    char cCharAt2 = str2.charAt(str2.length() - 1);
                    if (!Character.isLowerCase(cCharAt2) && !slashSurroundingChars.contains(Character.valueOf(cCharAt2))) {
                        i14 = i12;
                    }
                } else {
                    i14 = i12;
                }
                if (i14 != 0) {
                    MOCRLog.m8464d(TAG, "\\ replaced with I - 1 char");
                    word.wordText = "I";
                    MOCRResult.Char[] charArr3 = word.chars;
                    if (charArr3 != null && charArr3.length > 0) {
                        charArr3[0].unicode = 73;
                        break;
                    }
                }
                break;
            case "l":
                MOCRLog.m8464d(TAG, "l replaced with I - 1 char");
                word.wordText = "I";
                MOCRResult.Char[] charArr4 = word.chars;
                if (charArr4 != null && charArr4.length > 0) {
                    charArr4[0].unicode = 73;
                    break;
                }
                break;
            case "|":
                int i19 = i11 + 1;
                MOCRResult.Word[] wordArr2 = line.words;
                if (i19 < wordArr2.length) {
                    char cCharAt3 = wordArr2[i19].wordText.charAt(0);
                    if (Character.isUpperCase(cCharAt3) || Character.isDigit(cCharAt3)) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                } else {
                    z9 = true;
                }
                int i21 = i11 - 1;
                if (i21 >= 0) {
                    String str3 = line.words[i21].wordText;
                    char cCharAt4 = str3.charAt(str3.length() - 1);
                    if (Character.isUpperCase(cCharAt4) || Character.isDigit(cCharAt4)) {
                        z9 = false;
                    }
                }
                if (z9) {
                    MOCRLog.m8464d(TAG, "Pipe replaced with I - 1 char");
                    word.wordText = "I";
                    MOCRResult.Char[] charArr5 = word.chars;
                    if (charArr5 != null && charArr5.length > 0) {
                        charArr5[0].unicode = 73;
                        break;
                    }
                }
                break;
        }
    }

    public static void process(MOCRResult.Page page) {
        for (MOCRResult.Block block : page.blocks) {
            for (MOCRResult.Line line : block.lines) {
                int i11 = 0;
                while (true) {
                    MOCRResult.Word[] wordArr = line.words;
                    if (i11 < wordArr.length) {
                        MOCRResult.Word word = wordArr[i11];
                        correctCharI(word, line, i11);
                        replaceWord(word);
                        replaceInvalidCurrency(word);
                        i11++;
                    }
                }
            }
        }
    }

    private static void replaceInvalidCurrency(MOCRResult.Word word) {
        String str = word.wordText;
        if (PAT_CURR_KO.matcher(str).find()) {
            word.wordText = "W" + str.substring(1);
            MOCRResult.Char[] charArr = word.chars;
            if (charArr == null || charArr.length <= 0) {
                return;
            }
            charArr[0].unicode = 87;
        }
    }

    private static void replaceWord(MOCRResult.Word word) {
        int i11 = 0;
        while (true) {
            String[] strArr = findAndReplaceWords;
            if (i11 >= strArr.length) {
                return;
            }
            if (word.wordText.equals(strArr[i11])) {
                word.wordText = toReplaceWords[i11];
                MOCRResult.Char[] charArr = word.chars;
                if (charArr != null && charArr.length > 0) {
                    for (int i12 = 0; i12 < word.wordText.length(); i12++) {
                        word.chars[i12].unicode = word.wordText.charAt(i12);
                    }
                }
            }
            i11++;
        }
    }
}
