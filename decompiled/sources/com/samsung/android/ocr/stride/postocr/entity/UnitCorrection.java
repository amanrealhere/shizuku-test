package com.samsung.android.ocr.stride.postocr.entity;

import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class UnitCorrection extends CorrectionBase {
    private static final int GROUP_REPLACE_SUPERSCRIPT_2 = 4;
    private static final String TAG = "UnitCorrection";
    private static final String UNITS_WITH_CUBE = "(cm|ft|in|m|km|mm|g\\/cm|m\\/s)";
    private static final String UNITS_WITH_SQUARE = "(cm|ft|in|m|km|mm|g\\/cm|m\\/s)";
    private static final String REGEX_DIGIT_WITH_UNITS_2 = "(\\d)+(\\s)?(cm|ft|in|m|km|mm|g\\/cm|m\\/s)((2\\b)|(\\?))";
    private static final Pattern PAT_DIGIT_WITH_UNITS_2 = Pattern.compile(REGEX_DIGIT_WITH_UNITS_2, 2);
    private static final String REGEX_DIGIT_WITH_UNITS_3 = "(\\d)+(\\s)?(cm|ft|in|m|km|mm|g\\/cm|m\\/s)(3)\\b";
    private static final Pattern PAT_DIGIT_WITH_UNITS_3 = Pattern.compile(REGEX_DIGIT_WITH_UNITS_3, 2);

    public static void validateUnits(MOCRResult.Page page) {
        char c11;
        for (MOCRResult.Block block : page.blocks) {
            for (MOCRResult.Line line : block.lines) {
                String text = line.getText();
                Matcher matcher = PAT_DIGIT_WITH_UNITS_2.matcher(text);
                while (true) {
                    c11 = 3;
                    if (!matcher.find()) {
                        break;
                    }
                    String str = TAG;
                    StringBuilder sbM17554o = AbstractC8471a.m17554o("Original line :: ", text, str, "PAT_DIGIT_WITH_UNITS_2 match: ");
                    sbM17554o.append(matcher.group());
                    MOCRLog.m8464d(str, sbM17554o.toString());
                    int[] matchingIds = CorrectionBase.getMatchingIds(matcher, line);
                    int i11 = matchingIds[2];
                    int i12 = matchingIds[3];
                    if (i11 <= i12) {
                        CorrectionBase.replaceCharInWord(line, i12, CorrectionBase.RegexActions.REPLACE_SUPERSCRIPT_2_IN_UNITS, matcher.group(4));
                        MOCRLog.m8464d(str, "Post OCR Entity Validation");
                    }
                }
                Matcher matcher2 = PAT_DIGIT_WITH_UNITS_3.matcher(text);
                while (matcher2.find()) {
                    String str2 = TAG;
                    StringBuilder sbM17554o2 = AbstractC8471a.m17554o("Original line :: ", text, str2, "PAT_DIGIT_WITH_UNITS_3 match: ");
                    char c12 = c11;
                    sbM17554o2.append(matcher2.group());
                    MOCRLog.m8464d(str2, sbM17554o2.toString());
                    int[] matchingIds2 = CorrectionBase.getMatchingIds(matcher2, line, 4);
                    int i13 = matchingIds2[2];
                    int i14 = matchingIds2[c12];
                    if (i13 <= i14) {
                        CorrectionBase.replaceCharInWord(line, i14, CorrectionBase.RegexActions.REPLACE_SUPERSCRIPT_3_IN_UNITS);
                        MOCRLog.m8464d(str2, "Post OCR Entity Validation");
                    }
                    c11 = c12;
                }
            }
        }
    }
}
