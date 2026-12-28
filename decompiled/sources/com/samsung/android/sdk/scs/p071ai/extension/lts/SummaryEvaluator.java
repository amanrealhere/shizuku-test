package com.samsung.android.sdk.scs.p071ai.extension.lts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
class SummaryEvaluator {
    public static double calculateCompression(String str, String str2) {
        String[] strArrNormalizeAndTokenize = normalizeAndTokenize(str);
        String[] strArrNormalizeAndTokenize2 = normalizeAndTokenize(str2);
        if (strArrNormalizeAndTokenize2.length == 0) {
            return 0.0d;
        }
        if (strArrNormalizeAndTokenize2.length == 1 && strArrNormalizeAndTokenize2[0].isEmpty()) {
            return 0.0d;
        }
        return ((double) strArrNormalizeAndTokenize.length) / ((double) strArrNormalizeAndTokenize2.length);
    }

    public static double calculateCoverage(String str, String str2) {
        HashSet hashSet = new HashSet(Arrays.asList(normalizeAndTokenize(str)));
        String[] strArrNormalizeAndTokenize = normalizeAndTokenize(str2);
        int i11 = 0;
        for (String str3 : strArrNormalizeAndTokenize) {
            if (hashSet.contains(str3)) {
                i11++;
            }
        }
        if (strArrNormalizeAndTokenize.length == 0) {
            return 0.0d;
        }
        return ((double) i11) / ((double) strArrNormalizeAndTokenize.length);
    }

    public static double calculateDensity(String str, String str2) {
        String[] strArrNormalizeAndTokenize = normalizeAndTokenize(str);
        String[] strArrNormalizeAndTokenize2 = normalizeAndTokenize(str2);
        ArrayList arrayList = new ArrayList();
        boolean[] zArr = new boolean[strArrNormalizeAndTokenize.length];
        int i11 = 0;
        for (String str3 : strArrNormalizeAndTokenize2) {
            for (int i12 = 0; i12 < strArrNormalizeAndTokenize.length && (!str3.equals(strArrNormalizeAndTokenize[i12]) || !zArr[i12]); i12++) {
                if (str3.equals(strArrNormalizeAndTokenize[i12]) && !zArr[i12]) {
                    arrayList.add(Integer.valueOf(i12));
                    zArr[i12] = true;
                    break;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            int i13 = 1;
            for (int i14 = 1; i14 < arrayList.size(); i14++) {
                if (((Integer) arrayList.get(i14)).intValue() == ((Integer) arrayList.get(i14 - 1)).intValue() + 1) {
                    i13++;
                } else {
                    i11 = (i13 * i13) + i11;
                    i13 = 1;
                }
            }
            i11 += i13 * i13;
        }
        if (strArrNormalizeAndTokenize2.length == 0) {
            return 0.0d;
        }
        return ((double) i11) / ((double) strArrNormalizeAndTokenize2.length);
    }

    public static String[] normalizeAndTokenize(String str) {
        if (str == null || str.trim().isEmpty()) {
            return new String[0];
        }
        String strTrim = str.toLowerCase().replaceAll("[^\\p{L}\\p{N}\\s]", "").trim();
        return strTrim.isEmpty() ? new String[0] : strTrim.split("\\s+");
    }
}
