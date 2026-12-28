package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class TextChunkUtils {
    private static final String TAG = "TextChunkUtils";

    private TextChunkUtils() {
    }

    public static void printLogs(String str, List<String> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str2 = list.get(i11);
            Log.i(TAG, str + " " + i11 + " (" + str2.length() + "): " + str2);
        }
    }

    public static List<String> splitWordsIntoChunks(String[] strArr, int i11) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            if (str.length() + sb2.length() <= i11) {
                sb2.append(str);
                sb2.append(" ");
            } else {
                if (sb2.length() > 0) {
                    arrayList.add(sb2.toString().trim());
                    sb2.setLength(0);
                }
                sb2.append(str);
                sb2.append(" ");
            }
        }
        if (sb2.length() > 0) {
            arrayList.add(sb2.toString().trim());
        }
        return arrayList;
    }
}
