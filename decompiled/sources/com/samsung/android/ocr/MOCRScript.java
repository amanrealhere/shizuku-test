package com.samsung.android.ocr;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MOCRScript {
    public static final int ARABIC = 4;
    public static final int ARMENIAN = 16;
    public static final int BENGALI = 11;
    public static final int CHINESE = 2;
    public static final int CYRILLIC = 9;
    public static final int DEVANAGARI = 5;
    public static final int GREEK = 19;
    public static final int GUJARATI = 12;
    public static final int GURUMUKHI = 13;
    public static final int HEBREW = 17;
    public static final int JAPANESE = 3;
    public static final int KANNADA = 8;
    public static final int KHMER = 15;
    public static final int KOREAN = 1;
    public static final int LAO = 18;
    public static final int LATIN = 0;
    public static final int MALAYALAM = 14;
    public static final int SUPPORTED_COUNT = 20;
    public static final int TAMIL = 6;
    public static final int TELUGU = 7;
    public static final int THAI = 10;

    public static List<Integer> getColors() {
        return Arrays.asList(-8388608, -1697461, -344364, -6659292, -687567, -10063, -8355840, -7911, -1336, -4198587, -12798901, -5570621, -12150384, -12397324, -12360744, -16777099, -7266636, -2310401, -1035546, -5658199, -16777216);
    }

    public static int getScriptID(int i11) {
        if (i11 >= 0 && i11 < 40) {
            return 0;
        }
        if (i11 >= 40 && i11 < 50) {
            return 1;
        }
        if (i11 >= 50 && i11 < 60) {
            return 9;
        }
        if (i11 >= 60 && i11 < 70) {
            return 2;
        }
        if (i11 >= 70 && i11 < 80) {
            return 3;
        }
        if (i11 >= 80 && i11 < 90) {
            return 4;
        }
        if (i11 >= 90 && i11 < 100) {
            return 5;
        }
        if (i11 < 130 || i11 >= 140) {
            return (i11 < 150 || i11 >= 160) ? -1 : 12;
        }
        return 10;
    }

    public static String getString(int i11) {
        if (i11 == 0) {
            return "Latin";
        }
        if (i11 == 1) {
            return "Korean";
        }
        if (i11 == 2) {
            return "Chinese";
        }
        if (i11 == 3) {
            return "Japanese";
        }
        if (i11 == 4) {
            return "Arabic";
        }
        if (i11 == 5) {
            return "Devanagari";
        }
        if (i11 == 6) {
            return "Tamil";
        }
        if (i11 == 7) {
            return "Telugu";
        }
        if (i11 == 8) {
            return "Kannada";
        }
        if (i11 == 9) {
            return "Cyrillic";
        }
        if (i11 == 10) {
            return "Thai";
        }
        if (i11 == 11) {
            return "Bengali";
        }
        if (i11 == 12) {
            return "Gujarati";
        }
        if (i11 == 13) {
            return "Gurumukhi";
        }
        if (i11 == 15) {
            return "Khmer";
        }
        if (i11 == 14) {
            return "Malayalam";
        }
        if (i11 == 19) {
            return "Greek";
        }
        if (i11 == 17) {
            return "Hebrew";
        }
        if (i11 == 16) {
            return "Armenian";
        }
        return i11 == 18 ? "Lao" : "NoScript";
    }
}
