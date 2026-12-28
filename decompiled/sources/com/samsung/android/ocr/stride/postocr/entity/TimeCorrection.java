package com.samsung.android.ocr.stride.postocr.entity;

import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class TimeCorrection extends CorrectionBase {
    private static final int GROUP_REPLACE_O_IN_TIME = 1;
    private static final int GROUP_REPLACE_O_IN_TIME1 = 1;
    private static final String TAG = "TimeCorrection";
    private static final String TIME_POSTFIX = "(?i:(AM|PM))";
    private static final String REGEX_TIME_REPLACE_O = "\\b([\\dO]{1,2})(\\.|:)([\\dO]{1,2})(\\s?)(?i:(AM|PM))\\b";
    private static final Pattern PAT_TIME_REPLACE_O = Pattern.compile(REGEX_TIME_REPLACE_O);
    private static final String REGEX_TIME1_REPLACE_O = "\\b(\\d{1}(\\s+)\\d{1})(\\s?)(o'(\\s?)clock)";
    private static final Pattern PAT_TIME1_REPLACE_0 = Pattern.compile(REGEX_TIME1_REPLACE_O);

    public static void validateTimeFormat(MOCRResult.Page page) {
        char c11;
        for (MOCRResult.Block block : page.blocks) {
            for (MOCRResult.Line line : block.lines) {
                String text = line.getText();
                Matcher matcher = PAT_TIME_REPLACE_O.matcher(text);
                while (true) {
                    c11 = 3;
                    if (!matcher.find()) {
                        break;
                    }
                    String str = TAG;
                    StringBuilder sbM17554o = AbstractC8471a.m17554o("Original line :: ", text, str, "PAT_TIME_REPLACE_O match: ");
                    sbM17554o.append(matcher.group());
                    MOCRLog.m8464d(str, sbM17554o.toString());
                    int[] matchingIds = CorrectionBase.getMatchingIds(matcher, line, 1);
                    int i11 = matchingIds[2];
                    int i12 = matchingIds[3];
                    if (i11 <= i12) {
                        CorrectionBase.joinWords(line, i11, i12, CorrectionBase.RegexActions.REPLACE_O_IN_DATETIME);
                    }
                    MOCRLog.m8466i(str, "Post OCR Entity Validation");
                }
                Matcher matcher2 = PAT_TIME1_REPLACE_0.matcher(text);
                while (matcher2.find()) {
                    String str2 = TAG;
                    StringBuilder sbM17554o2 = AbstractC8471a.m17554o("Original line :: ", text, str2, "PAT_TIME1_REPLACE_O match: ");
                    char c12 = c11;
                    sbM17554o2.append(matcher2.group());
                    MOCRLog.m8464d(str2, sbM17554o2.toString());
                    int[] matchingIds2 = CorrectionBase.getMatchingIds(matcher2, line, 1);
                    int i13 = matchingIds2[2];
                    int i14 = matchingIds2[c12];
                    if (i13 < i14) {
                        CorrectionBase.joinWords(line, i13, i14);
                    }
                    MOCRLog.m8466i(str2, "Post OCR Entity Validation");
                    c11 = c12;
                }
            }
        }
    }
}
