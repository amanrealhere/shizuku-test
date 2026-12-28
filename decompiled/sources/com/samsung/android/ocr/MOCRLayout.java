package com.samsung.android.ocr;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MOCRLayout {
    public static final int LAYOUT_FIGURE = 4;
    public static final int LAYOUT_LIST = 2;
    public static final int LAYOUT_TABLE = 3;
    public static final int LAYOUT_TEXT = 0;
    public static final int LAYOUT_TITLE = 1;
    public static final int SUPPORT_COUNT = 5;

    public static List<Integer> getColors() {
        return Arrays.asList(-16711681, -16711936, -65281, -65536, -16776961);
    }

    public static String getString(int i11) {
        if (i11 == 0) {
            return "Text";
        }
        if (1 == i11) {
            return "Title";
        }
        if (2 == i11) {
            return "LIST";
        }
        if (3 == i11) {
            return "Table";
        }
        return 4 == i11 ? "Figure" : "";
    }
}
