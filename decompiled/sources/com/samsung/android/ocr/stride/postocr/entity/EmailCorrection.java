package com.samsung.android.ocr.stride.postocr.entity;

import android.graphics.Point;
import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class EmailCorrection extends CorrectionBase {
    private static final String DOMAIN_EXTNS = "(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|ac)";
    private static final String TAG = "EmailCorrection";
    private static final String REGEX_SPACE_BW_NAME = "([a-zA-Z0-9]+)(\\s)*(\\.)(\\s)*([a-zA-Z0-9]+)(\\s)*@(\\s)*([a-zA-Z0-9]+)(\\s)*(\\.)(\\s)*(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|ac)";
    private static final Pattern PAT_SPACE_BW_NAMES = Pattern.compile(REGEX_SPACE_BW_NAME, 2);
    private static final String REGEX_EMAIL_BASIC = "([a-zA-Z0-9-._]+)(\\s)*@(\\s)*([a-zA-Z0-9]+)(\\s)*(\\.)(\\s)*(\\.)?(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|ac)";
    private static final Pattern PAT_EMAIL_BASIC = Pattern.compile(REGEX_EMAIL_BASIC, 2);
    private static final String REGEX_EMAIL_COMMA = "([a-zA-Z0-9-._]+)(\\s)*@(\\s)*([a-zA-Z0-9]+)(\\s)*(,)(\\s)*(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|ac)";
    private static final Pattern PAT_EMAIL_COMMA = Pattern.compile(REGEX_EMAIL_COMMA, 2);
    private static final String REGEX_EMAIL_SPACE = "([a-zA-Z0-9-._]+)@([a-zA-Z0-9]+)(\\s)(kr)(?=($|\\s))";
    private static final Pattern PAT_EMAIL_SPACE = Pattern.compile(REGEX_EMAIL_SPACE, 2);

    private static void joinWordByDot(MOCRResult.Line line, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(line.words[i12]);
        }
        MOCRResult.Word word = new MOCRResult.Word();
        word.wRect = new Point[]{pointArr[0], pointArr[1], pointArr[2], pointArr[3]};
        MOCRResult.Word[] wordArr = line.words;
        MOCRResult.Word word2 = wordArr[i11];
        MOCRResult.Word word3 = wordArr[i11 + 1];
        Point[] pointArr = word2.wRect;
        Point[] pointArr2 = word3.wRect;
        String str = word2.wordText + "." + word3.wordText;
        word.wordText = str;
        word.conf = (word2.conf + word3.conf) / 2.0f;
        if (word2.chars != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(Arrays.asList(word2.chars));
            MOCRResult.Char r11 = new MOCRResult.Char();
            r11.unicode = 46;
            r11.cRect = (Point[]) word2.chars[word2.charCount - 1].cRect.clone();
            arrayList2.add(r11);
            arrayList2.addAll(Arrays.asList(word3.chars));
            MOCRResult.Char[] charArr = (MOCRResult.Char[]) arrayList2.toArray(new MOCRResult.Char[0]);
            word.chars = charArr;
            word.charCount = charArr.length;
        } else {
            word.charCount = str.length();
        }
        arrayList.add(word);
        for (int i13 = i11 + 2; i13 < line.wordCount; i13++) {
            arrayList.add(line.words[i13]);
        }
        MOCRResult.Word[] wordArr2 = (MOCRResult.Word[]) arrayList.toArray(new MOCRResult.Word[0]);
        line.words = wordArr2;
        line.wordCount = wordArr2.length;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c3  */
    public static void validateEmailLine(MOCRResult.Page page) {
        char c11;
        boolean z9;
        for (MOCRResult.Block block : page.blocks) {
            for (MOCRResult.Line line : block.lines) {
                String text = line.getText();
                Matcher matcher = PAT_SPACE_BW_NAMES.matcher(text);
                boolean z11 = true;
                if (matcher.find()) {
                    String str = TAG;
                    StringBuilder sbM17554o = AbstractC8471a.m17554o("Original line :: ", text, str, "PAT_SPACE_BW_NAMES match: ");
                    c11 = 3;
                    sbM17554o.append(matcher.group());
                    MOCRLog.m8464d(str, sbM17554o.toString());
                    int[] matchingIds = CorrectionBase.getMatchingIds(matcher, line);
                    int i11 = matchingIds[2];
                    int i12 = matchingIds[3];
                    if (i11 < i12) {
                        CorrectionBase.joinWords(line, i11, i12);
                        MOCRLog.m8466i(str, "Post OCR Entity Validation");
                    }
                    z9 = true;
                } else {
                    c11 = 3;
                    z9 = false;
                }
                if (!z9) {
                    Matcher matcher2 = PAT_EMAIL_BASIC.matcher(text);
                    if (matcher2.find()) {
                        String str2 = TAG;
                        StringBuilder sbM17554o2 = AbstractC8471a.m17554o("Original line :: ", text, str2, "PAT_EMAIL_BASIC match: ");
                        sbM17554o2.append(matcher2.group());
                        MOCRLog.m8464d(str2, sbM17554o2.toString());
                        int[] matchingIds2 = CorrectionBase.getMatchingIds(matcher2, line);
                        int i13 = matchingIds2[2];
                        int i14 = matchingIds2[c11];
                        if (i13 < i14) {
                            CorrectionBase.joinWords(line, i13, i14, CorrectionBase.RegexActions.REPLACE_DOUBLE_IN_EMAIL);
                            MOCRLog.m8466i(str2, "Post OCR Entity Validation");
                        }
                        z9 = true;
                    }
                }
                if (z9) {
                    z11 = z9;
                } else {
                    Matcher matcher3 = PAT_EMAIL_COMMA.matcher(text);
                    if (matcher3.find()) {
                        String str3 = TAG;
                        StringBuilder sbM17554o3 = AbstractC8471a.m17554o("Original line :: ", text, str3, "PAT_EMAIL_COMMA match: ");
                        sbM17554o3.append(matcher3.group());
                        MOCRLog.m8464d(str3, sbM17554o3.toString());
                        int[] matchingIds3 = CorrectionBase.getMatchingIds(matcher3, line);
                        int i15 = matchingIds3[2];
                        int i16 = matchingIds3[c11];
                        if (i15 < i16) {
                            CorrectionBase.joinWords(line, i15, i16, CorrectionBase.RegexActions.REPLACE_COMMA_IN_EMAIL_OR_URL);
                            MOCRLog.m8466i(str3, "Post OCR Entity Validation");
                        }
                    } else {
                        z11 = z9;
                    }
                }
                if (!z11) {
                    Matcher matcher4 = PAT_EMAIL_SPACE.matcher(text);
                    if (matcher4.find()) {
                        String str4 = TAG;
                        StringBuilder sbM17554o4 = AbstractC8471a.m17554o("Original line :: ", text, str4, "PAT_EMAIL_SPACE match: ");
                        sbM17554o4.append(matcher4.group());
                        MOCRLog.m8464d(str4, sbM17554o4.toString());
                        int[] matchingIds4 = CorrectionBase.getMatchingIds(matcher4, line);
                        int i17 = matchingIds4[2];
                        if (i17 + 1 == matchingIds4[c11]) {
                            joinWordByDot(line, i17);
                            MOCRLog.m8466i(str4, "Post OCR Entity Validation");
                        }
                    }
                }
            }
        }
    }
}
