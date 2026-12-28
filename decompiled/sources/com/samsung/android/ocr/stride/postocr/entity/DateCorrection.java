package com.samsung.android.ocr.stride.postocr.entity;

import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class DateCorrection extends CorrectionBase {
    private static final String DATE_SUFFIX = "(st|nd|rd|th)";
    private static final int GROUP_REPLACE_O_IN_DATE = 1;
    private static final int GROUP_REPLACE_O_IN_DATE1 = 3;
    private static final String MONTH_NAMES = "(January|February|March|April|June|July|August|September|October|November|December|Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)";
    private static final String TAG = "DateCorrection";
    private static final String REGEX_DATE_BASIC1 = "\\b(\\d)([0-9\\s]{0,1})(-)([0-9\\s]{1,3})(-)(\\d{2}|\\d{4})\\b";
    private static final Pattern PAT_DATE_BASIC1 = Pattern.compile(REGEX_DATE_BASIC1, 2);
    private static final String REGEX_DATE_REPLACE_O = "\\b(?!O[^\\d])([\\dO]{1,2})(\\s?)(?i:(st|nd|rd|th))?(\\s+)(?i:(January|February|March|April|June|July|August|September|October|November|December|Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec))(\\s+(\\d{2}|\\d{4}))?\\b";
    private static final Pattern PAT_DATE_REPLACE_O = Pattern.compile(REGEX_DATE_REPLACE_O);
    private static final String REGEX_DATE1_REPLACE_O = "\\b(January|February|March|April|June|July|August|September|October|November|December|Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)(\\s+)([\\dOo]{1,2})(\\s?)(st|nd|rd|th)((\\s+)(\\d{4}))?\\b";
    private static final Pattern PAT_DATE1_REPLACE_O = Pattern.compile(REGEX_DATE1_REPLACE_O, 2);

    public static void validateDateFormat(MOCRResult.Page page) {
        char c11;
        for (MOCRResult.Block block : page.blocks) {
            for (MOCRResult.Line line : block.lines) {
                String text = line.getText();
                Matcher matcher = PAT_DATE_BASIC1.matcher(text);
                while (true) {
                    c11 = 2;
                    if (!matcher.find()) {
                        break;
                    }
                    String str = TAG;
                    StringBuilder sbM17554o = AbstractC8471a.m17554o("Original line :: ", text, str, "PAT_DATE_BASIC1 match: ");
                    sbM17554o.append(matcher.group());
                    MOCRLog.m8464d(str, sbM17554o.toString());
                    int[] matchingIds = CorrectionBase.getMatchingIds(matcher, line);
                    int i11 = matchingIds[2];
                    int i12 = matchingIds[3];
                    if (i11 < i12) {
                        CorrectionBase.joinWords(line, i11, i12);
                        MOCRLog.m8466i(str, "Post OCR Entity Validation");
                    }
                }
                Matcher matcher2 = PAT_DATE_REPLACE_O.matcher(text);
                while (matcher2.find()) {
                    String str2 = TAG;
                    StringBuilder sbM17554o2 = AbstractC8471a.m17554o("Original line :: ", text, str2, "PAT_DATE_REPLACE_O match: ");
                    sbM17554o2.append(matcher2.group());
                    MOCRLog.m8464d(str2, sbM17554o2.toString());
                    int[] matchingIds2 = CorrectionBase.getMatchingIds(matcher2, line, 1);
                    int i13 = matchingIds2[c11];
                    int i14 = matchingIds2[3];
                    char c12 = c11;
                    if (i13 <= i14) {
                        CorrectionBase.joinWords(line, i13, i14, CorrectionBase.RegexActions.REPLACE_O_IN_DATETIME);
                    }
                    MOCRLog.m8466i(str2, "Post OCR Entity Validation");
                    c11 = c12;
                }
                char c13 = c11;
                Matcher matcher3 = PAT_DATE1_REPLACE_O.matcher(text);
                while (matcher3.find()) {
                    String str3 = TAG;
                    StringBuilder sbM17554o3 = AbstractC8471a.m17554o("Original line :: ", text, str3, "PAT_DATE1_REPLACE_O match: ");
                    sbM17554o3.append(matcher3.group());
                    MOCRLog.m8464d(str3, sbM17554o3.toString());
                    int[] matchingIds3 = CorrectionBase.getMatchingIds(matcher3, line, 3);
                    int i15 = matchingIds3[c13];
                    int i16 = matchingIds3[3];
                    if (i15 <= i16) {
                        CorrectionBase.joinWords(line, i15, i16, CorrectionBase.RegexActions.REPLACE_O_IN_DATETIME);
                    }
                    MOCRLog.m8466i(str3, "Post OCR Entity Validation");
                }
            }
        }
    }
}
