package com.samsung.android.ocr.stride.postocr.entity;

import android.graphics.Point;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLog;
import com.samsung.android.ocr.MOCRResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q00.AbstractC8471a;
import sl.C9459a;

/* JADX INFO: loaded from: classes2.dex */
public class URLCorrection extends CorrectionBase {
    private static final String DOMAIN_EXTNS = "(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog)";
    private static final String HTTP_SYMBOL_VARIATIONS = "(([.:;\\s]{1,3})([/1l])?\\s*(/))";
    private static final String HTTP_VARIATIONS = "((http|nttp|ntip|htip|htto|httr|htp)(s)?)";
    private static final String TAG = "URLCorrection";
    private static final String WWW_VARIATIONS = "(www|vww)";
    private static final String REGEX_HTTP_SPACE_COMMA = "((http|nttp|ntip|htip|htto|httr|htp)(s)?)(([.:;\\s]{1,3})([/1l])?\\s*(/))(www)(\\.|\\s)+((([a-zA-Z0-9-]+)(\\s)*(,)(\\s)*)+)(\\s)*(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog)";
    private static final Pattern PAT_HTTP_SPACE_COMMA = Pattern.compile(REGEX_HTTP_SPACE_COMMA, 2);
    private static final String REGEX_URL_COMMA_WO_SPACE = "((www)\\s*(,)\\s*([a-zA-Z0-9-.]+)\\s*([,.])\\s*(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog))|((www)\\s*([,.])\\s*([a-zA-Z0-9-._]+)\\s*(,)\\s*(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog))";
    private static final Pattern PAT_URL_COMMA_WO_SPACE = Pattern.compile(REGEX_URL_COMMA_WO_SPACE, 2);
    private static final String REGEX_URL_COMMA = "(www)(\\s)*(,)(\\s)*([a-zA-Z0-9-.]+)(\\s)*(,)(\\s)*(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog)";
    private static final Pattern PAT_URL_COMMA = Pattern.compile(REGEX_URL_COMMA, 2);
    private static final String REGEX_URL_HTTP_BASIC = "((http|nttp|ntip|htip|htto|httr|htp)(s)?)(([.:;\\s]{1,3})([/1l])?\\s*(/))(((([a-zA-Z0-9-]+)\\s?+(\\.)\\s?+(\\.)?+\\s?+)+)(\\s)?+(\\.)?(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog))";
    private static final Pattern PAT_URL_HTTP_BASIC = Pattern.compile(REGEX_URL_HTTP_BASIC, 2);
    private static final String REGEX_URL_WWW_BASIC = "(www|vww)(\\s)*(\\.{0,2})(\\s)*((([a-zA-Z0-9-]+)\\s*(\\.)\\s*(\\.)?\\s*)+)(\\s)*(\\.)?(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog)";
    private static final Pattern PAT_URL_WWW_BASIC = Pattern.compile(REGEX_URL_WWW_BASIC, 2);
    private static final String REGEX_URL_BASIC = "\\b((([a-zA-Z0-9-]+)\\s*(\\.)\\s*(\\.)?\\s*){2,3})(\\s)*(\\.)?(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog)";
    private static final Pattern PAT_URL_BASIC = Pattern.compile(REGEX_URL_BASIC, 2);
    private static final String REGEX_STRICT_DOMAIN = "(?<=^|\\s)((([a-zA-Z0-9-]+)\\s*(\\.)\\s*(\\.)?\\s*)+)(\\s)*(com|in|kr|se|org|net|io|gle|mil|tk|cn|de|uk|nl|icu|ru|ir|au|ua|us|fr|es|ca|it|sg|gov|edu|co|ms|at|blog)(?=($|\\s|/))";
    private static final Pattern PAT_STRICT_DOMAIN = Pattern.compile(REGEX_STRICT_DOMAIN, 2);
    private static final String REGEX_WEB_PAGE_URL = "(?<!\\/)((\\s*\\/\\s*([a-zA-Z0-9-_]+))+)((\\s*(\\.)\\s*[a-zA-Z]{2,4})|(\\s*(\\?)\\s*)[A-Za-z0-9-_#=+&$%();\\p{InHangul_Syllables}\\p{InCJK_Unified_Ideographs}]+)?";
    private static final Pattern PAT_WEB_PAGE_URL = Pattern.compile(REGEX_WEB_PAGE_URL, 2);
    private static String[] FIND_DOMAIN = {"Inkd.in", "inkd.in"};
    private static String[] REPLACE_DOMAIN = {"lnkd.in", "lnkd.in"};
    private static int GROUP_URL_HTTP = 1;
    private static int GROUP_URL_HTTP_SYMBOLS = 4;
    private static int GROUP_URL_HTTP_POPULAR_DOMAIN = 8;

    private static void correctDomainName(MOCRResult.Line line, int i11, Matcher matcher, int i12) {
        int iIndexOf;
        if (matcher == null) {
            return;
        }
        MOCRResult.Word[] wordArr = line.words;
        if (i11 >= wordArr.length) {
            return;
        }
        MOCRResult.Word word = wordArr[i11];
        String strGroup = matcher.group(i12);
        if (strGroup == null || (iIndexOf = word.wordText.indexOf(strGroup)) == -1) {
            return;
        }
        int length = strGroup.length() + iIndexOf;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(word.wordText.substring(0, iIndexOf));
        int i13 = 0;
        while (true) {
            String[] strArr = FIND_DOMAIN;
            if (i13 >= strArr.length) {
                return;
            }
            if (strGroup.equals(strArr[i13])) {
                sb2.append(REPLACE_DOMAIN[i13]);
                sb2.append(word.wordText.substring(length));
                word.wordText = sb2.toString();
                MOCRResult.Char[] charArr = word.chars;
                if (charArr != null && charArr.length > 0) {
                    for (int i14 = 0; i14 < word.wordText.length(); i14++) {
                        word.chars[i14].unicode = word.wordText.charAt(i14);
                    }
                }
                MOCRLog.m8464d(TAG, "Domain corrected :: " + word.getText());
                return;
            }
            i13++;
        }
    }

    private static void correctHttpPrefix(MOCRResult.Line line, int i11, Matcher matcher) {
        if (matcher == null) {
            return;
        }
        MOCRResult.Word[] wordArr = line.words;
        if (i11 >= wordArr.length) {
            return;
        }
        MOCRResult.Word word = wordArr[i11];
        String strGroup = matcher.group(GROUP_URL_HTTP);
        if (strGroup == null) {
            return;
        }
        int iIndexOf = word.wordText.indexOf(strGroup);
        int length = strGroup.length() + iIndexOf;
        if (!strGroup.equalsIgnoreCase("http") && !strGroup.equalsIgnoreCase("https") && iIndexOf != -1) {
            String str = TAG;
            MOCRLog.m8464d(str, strGroup + " " + iIndexOf + " " + length);
            String str2 = word.wordText;
            String str3 = str2.substring(0, iIndexOf) + (strGroup.endsWith("s") ? "https" : "http") + str2.substring(length);
            word.wordText = str3;
            word.charCount = str3.length();
            MOCRLog.m8464d(str, "Http Word Correction :: " + line.getText());
        }
        String strGroup2 = matcher.group(GROUP_URL_HTTP_SYMBOLS);
        if (strGroup2 == null) {
            return;
        }
        String strReplaceAll = strGroup2.replaceAll("\\s", "");
        int iIndexOf2 = word.wordText.indexOf(strReplaceAll);
        int length2 = strReplaceAll.length() + iIndexOf2;
        if (strReplaceAll.equalsIgnoreCase("://") || iIndexOf2 == -1) {
            return;
        }
        MOCRLog.m8464d(TAG, strReplaceAll + " " + iIndexOf2 + " " + length2);
        int iCount = length2 - ((int) strReplaceAll.chars().filter(new C9459a()).count());
        String str4 = word.wordText;
        int length3 = strReplaceAll.length();
        String str5 = str4.substring(0, iIndexOf2) + "://" + str4.substring(iCount);
        word.wordText = str5;
        if (word.chars == null) {
            word.charCount = str5.length();
        } else {
            ArrayList arrayList = new ArrayList(Arrays.asList(word.chars));
            MOCRResult.Char r5 = (MOCRResult.Char) arrayList.get(iIndexOf2);
            MOCRResult.Char r11 = (MOCRResult.Char) arrayList.get(iIndexOf2 + 1);
            int i12 = iIndexOf2 + 2;
            MOCRResult.Char r12 = (MOCRResult.Char) arrayList.get(i12);
            if (length3 < 3) {
                r5.unicode = 58;
                r11.unicode = 47;
                MOCRResult.Char r13 = new MOCRResult.Char();
                r13.unicode = 47;
                r13.cRect = (Point[]) r11.cRect.clone();
                arrayList.add(i12, r13);
            } else if (length3 == 3) {
                r5.unicode = 58;
                r11.unicode = 47;
                r12.unicode = 47;
            } else {
                r5.unicode = 58;
                r11.unicode = 47;
                r12.unicode = 47;
                for (int i13 = 0; i13 < length3 - 3; i13++) {
                    arrayList.remove(iIndexOf2 + 3 + i13);
                }
            }
            MOCRResult.Char[] charArr = (MOCRResult.Char[]) arrayList.toArray(new MOCRResult.Char[0]);
            word.chars = charArr;
            word.charCount = charArr.length;
        }
        MOCRLog.m8464d(TAG, "Http Symbol Correction :: " + line.getText());
    }

    private static void correctWwwDot(MOCRResult.Line line, int i11) {
        int iIndexOf;
        MOCRResult.Word word = line.words[i11];
        String str = word.wordText;
        if (str.indexOf("www.") == -1 && (iIndexOf = str.indexOf("www")) != -1) {
            StringBuilder sb2 = new StringBuilder();
            int i12 = iIndexOf + 3;
            sb2.append(str.substring(0, i12));
            sb2.append(".");
            sb2.append(str.substring(i12));
            String string = sb2.toString();
            word.wordText = string;
            if (word.chars == null) {
                word.charCount = string.length();
                return;
            }
            ArrayList arrayList = new ArrayList(Arrays.asList(word.chars));
            MOCRResult.Char r1 = (MOCRResult.Char) arrayList.get(iIndexOf + 2);
            MOCRResult.Char r5 = new MOCRResult.Char();
            r5.unicode = 46;
            r5.cRect = (Point[]) r1.cRect.clone();
            arrayList.add(i12, r5);
            MOCRResult.Char[] charArr = (MOCRResult.Char[]) arrayList.toArray(new MOCRResult.Char[0]);
            word.chars = charArr;
            word.charCount = charArr.length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$correctHttpPrefix$0(int i11) {
        return i11 == 32;
    }

    private static void validatePageURL(MOCRResult.Line line, int i11) {
        String text = line.getText();
        validateWwwCase(line.words[i11]);
        Matcher matcher = PAT_WEB_PAGE_URL.matcher(text);
        if (matcher.find()) {
            String str = TAG;
            StringBuilder sbM17554o = AbstractC8471a.m17554o("Original line :: ", text, str, "PAT_WEB_PAGE_URL match: ");
            sbM17554o.append(matcher.group());
            MOCRLog.m8464d(str, sbM17554o.toString());
            int[] matchingIds = CorrectionBase.getMatchingIds(matcher, line);
            int i12 = matchingIds[2];
            int i13 = matchingIds[3];
            StringBuilder sbM8502s = AbstractC2834b.m8502s("Page ids: ", " ", " ", i12, i13);
            sbM8502s.append(i11);
            MOCRLog.m8464d(str, sbM8502s.toString());
            if ((i12 == i11 || i12 == i11 + 1) && i12 <= i13) {
                CorrectionBase.joinWords(line, i11, i13);
            }
            MOCRLog.m8464d(str, "Updated line :: " + line.getText());
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x019b  */
    public static void validateURLLine(MOCRResult.Page page) {
        char c11;
        boolean z9;
        for (MOCRResult.Block block : page.blocks) {
            for (MOCRResult.Line line : block.lines) {
                String text = line.getText();
                Matcher matcher = PAT_HTTP_SPACE_COMMA.matcher(text);
                boolean z11 = true;
                if (matcher.find()) {
                    String str = TAG;
                    StringBuilder sbM17554o = AbstractC8471a.m17554o("Original line :: ", text, str, "PAT_HTTP_SPACE_COMMA match: ");
                    c11 = 3;
                    sbM17554o.append(matcher.group());
                    MOCRLog.m8464d(str, sbM17554o.toString());
                    int[] matchingIds = CorrectionBase.getMatchingIds(matcher, line);
                    int i11 = matchingIds[2];
                    int i12 = matchingIds[3];
                    if (i11 <= i12) {
                        CorrectionBase.joinWords(line, i11, i12, CorrectionBase.RegexActions.REPLACE_COMMA_IN_EMAIL_OR_URL);
                    }
                    correctHttpPrefix(line, i11, matcher);
                    correctWwwDot(line, i11);
                    validatePageURL(line, i11);
                    MOCRLog.m8466i(str, "Post OCR Entity Validation");
                    z9 = true;
                } else {
                    c11 = 3;
                    z9 = false;
                }
                if (!z9) {
                    Matcher matcher2 = PAT_URL_COMMA_WO_SPACE.matcher(text);
                    if (matcher2.find()) {
                        String str2 = TAG;
                        StringBuilder sbM17554o2 = AbstractC8471a.m17554o("Original line :: ", text, str2, "PAT_URL_COMMA_WO_SPACE match: ");
                        sbM17554o2.append(matcher2.group());
                        MOCRLog.m8464d(str2, sbM17554o2.toString());
                        int[] matchingIds2 = CorrectionBase.getMatchingIds(matcher2, line);
                        int i13 = matchingIds2[2];
                        int i14 = matchingIds2[c11];
                        if (i13 <= i14) {
                            CorrectionBase.joinWords(line, i13, i14, CorrectionBase.RegexActions.REPLACE_COMMA_MULTIPLE_IN_URL);
                        }
                        validatePageURL(line, i13);
                        MOCRLog.m8466i(str2, "Post OCR Entity Validation");
                        z9 = true;
                    }
                }
                if (!z9) {
                    Matcher matcher3 = PAT_URL_COMMA.matcher(text);
                    if (matcher3.find()) {
                        String str3 = TAG;
                        StringBuilder sbM17554o3 = AbstractC8471a.m17554o("Original line :: ", text, str3, "PAT_URL_COMMA match: ");
                        sbM17554o3.append(matcher3.group());
                        MOCRLog.m8464d(str3, sbM17554o3.toString());
                        int[] matchingIds3 = CorrectionBase.getMatchingIds(matcher3, line);
                        int i15 = matchingIds3[r13];
                        int i16 = matchingIds3[c11];
                        if (i15 <= i16) {
                            CorrectionBase.joinWords(line, i15, i16, CorrectionBase.RegexActions.REPLACE_COMMA_IN_EMAIL_OR_URL);
                            MOCRLog.m8466i(str3, "Post OCR Entity Validation");
                        }
                        validatePageURL(line, i15);
                        z9 = true;
                    }
                }
                if (!z9) {
                    Matcher matcher4 = PAT_URL_HTTP_BASIC.matcher(text);
                    if (matcher4.find()) {
                        String str4 = TAG;
                        StringBuilder sbM17554o4 = AbstractC8471a.m17554o("Original line :: ", text, str4, "PAT_URL_HTTP_BASIC match: ");
                        sbM17554o4.append(matcher4.group());
                        MOCRLog.m8464d(str4, sbM17554o4.toString());
                        int[] matchingIds4 = CorrectionBase.getMatchingIds(matcher4, line);
                        int i17 = matchingIds4[r13];
                        int i18 = matchingIds4[c11];
                        if (i17 <= i18) {
                            CorrectionBase.joinWords(line, i17, i18, CorrectionBase.RegexActions.REPLACE_DOUBLE_IN_URL);
                        }
                        correctHttpPrefix(line, i17, matcher4);
                        correctWwwDot(line, i17);
                        correctDomainName(line, i17, matcher4, GROUP_URL_HTTP_POPULAR_DOMAIN);
                        MOCRLog.m8466i(str4, "Post OCR Entity Validation");
                        validatePageURL(line, i17);
                        z9 = true;
                    }
                }
                if (!z9) {
                    Matcher matcher5 = PAT_URL_WWW_BASIC.matcher(text);
                    if (matcher5.find()) {
                        String str5 = TAG;
                        StringBuilder sbM17554o5 = AbstractC8471a.m17554o("Original line :: ", text, str5, "PAT_URL_WWW_BASIC match: ");
                        sbM17554o5.append(matcher5.group());
                        MOCRLog.m8464d(str5, sbM17554o5.toString());
                        int[] matchingIds5 = CorrectionBase.getMatchingIds(matcher5, line);
                        int i19 = matchingIds5[r13];
                        int i21 = matchingIds5[c11];
                        if (i19 <= i21) {
                            CorrectionBase.joinWords(line, i19, i21, CorrectionBase.RegexActions.REPLACE_DOUBLE_WITH_COMMA_IN_URL);
                            MOCRLog.m8466i(str5, "Post OCR Entity Validation");
                        }
                        validatePageURL(line, i19);
                        z9 = true;
                    }
                }
                if (z9) {
                    z11 = z9;
                } else {
                    Matcher matcher6 = PAT_URL_BASIC.matcher(text);
                    if (matcher6.find() && validateUrl(matcher6.group())) {
                        String str6 = TAG;
                        StringBuilder sbM17554o6 = AbstractC8471a.m17554o("Original line :: ", text, str6, "PAT_URL_BASIC match: ");
                        sbM17554o6.append(matcher6.group());
                        MOCRLog.m8464d(str6, sbM17554o6.toString());
                        int[] matchingIds6 = CorrectionBase.getMatchingIds(matcher6, line);
                        int i22 = matchingIds6[r13];
                        int i23 = matchingIds6[c11];
                        if (i22 <= i23) {
                            CorrectionBase.joinWords(line, i22, i23, CorrectionBase.RegexActions.REPLACE_DOUBLE_IN_URL);
                            MOCRLog.m8466i(str6, "Post OCR Entity Validation");
                        }
                        validatePageURL(line, i22);
                    } else {
                        z11 = z9;
                    }
                }
                if (!z11) {
                    Matcher matcher7 = PAT_STRICT_DOMAIN.matcher(text);
                    if (matcher7.find() && validateUrl(matcher7.group())) {
                        String str7 = TAG;
                        StringBuilder sbM17554o7 = AbstractC8471a.m17554o("Original line :: ", text, str7, "PAT_STRICT_DOMAIN match: ");
                        sbM17554o7.append(matcher7.group());
                        MOCRLog.m8464d(str7, sbM17554o7.toString());
                        int[] matchingIds7 = CorrectionBase.getMatchingIds(matcher7, line);
                        int i24 = matchingIds7[r13];
                        int i25 = matchingIds7[c11];
                        if (i24 <= i25) {
                            CorrectionBase.joinWords(line, i24, i25, CorrectionBase.RegexActions.REPLACE_DOUBLE_IN_URL);
                            MOCRLog.m8466i(str7, "Post OCR Entity Validation");
                        }
                        validatePageURL(line, i24);
                    }
                }
            }
        }
    }

    private static boolean validateUrl(String str) {
        String strTrim = str.toLowerCase().trim();
        return (strTrim.endsWith(". in") || strTrim.endsWith(". it") || strTrim.endsWith(". at")) ? false : true;
    }

    private static void validateWwwCase(MOCRResult.Word word) {
        String str = word.wordText;
        int iIndexOf = str.toLowerCase().indexOf("www");
        if (iIndexOf == -1) {
            iIndexOf = str.toLowerCase().indexOf("vww");
        }
        if (iIndexOf != -1) {
            int i11 = iIndexOf + 3;
            if (str.substring(iIndexOf, i11).equals("www") || str.toUpperCase().equals(str)) {
                return;
            }
            MOCRLog.m8464d(TAG, "www correction");
            word.wordText = str.substring(0, iIndexOf) + "www" + str.substring(i11);
            MOCRResult.Char[] charArr = word.chars;
            if (charArr != null) {
                charArr[iIndexOf].unicode = 119;
                charArr[iIndexOf + 1].unicode = 119;
                charArr[iIndexOf + 2].unicode = 119;
            }
        }
    }
}
