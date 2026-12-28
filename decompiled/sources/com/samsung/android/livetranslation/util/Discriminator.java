package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.List;
import p044c4.C1531b;

/* JADX INFO: loaded from: classes.dex */
public class Discriminator {
    private static final String TAG = "Discriminator";

    private static double calculateScore(List<LttOcrResult.BlockInfo> list) {
        double dDoubleValue = 0.0d;
        double d11 = 0.0d;
        for (C1531b c1531b : getWeightedRules()) {
            Object obj = c1531b.f6232b;
            Object obj2 = c1531b.f6231a;
            dDoubleValue += ((Double) obj).doubleValue();
            double dDoubleValue2 = ((Double) c1531b.f6232b).doubleValue() * ((Rule) obj2).getScore(list);
            d11 += dDoubleValue2;
            LTTLogger.m8426d(TAG, ((Rule) obj2).getClass().getSimpleName() + " weighted score : " + dDoubleValue2);
        }
        double d12 = dDoubleValue > 0.0d ? d11 / dDoubleValue : 0.0d;
        LTTLogger.m8426d(TAG, "score: " + d12);
        return d12;
    }

    private static List<C1531b> getWeightedRules() {
        WordCountRule wordCountRule = new WordCountRule();
        Double dValueOf = Double.valueOf(1.0d);
        return List.of(new C1531b(wordCountRule, dValueOf), new C1531b(new LineWidthRule(), dValueOf));
    }

    public static boolean isDocument(LttOcrResult lttOcrResult) {
        return calculateScore(lttOcrResult.getBlockInfoList()) > 0.5d;
    }

    public static boolean isParagraph(LttOcrResult.BlockInfo blockInfo) {
        return calculateScore(List.of(blockInfo)) > 0.5d;
    }
}
