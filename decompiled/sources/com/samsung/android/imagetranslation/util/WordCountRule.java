package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class WordCountRule implements Rule {
    private static final int MIN_CHARACTER_COUNT_FOR_CJ = 10;
    private static final int MIN_WORD_COUNT = 3;

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    @Override // com.samsung.android.imagetranslation.util.Rule
    public double getScore(List<LttOcrResult.BlockInfo> list) {
        double d11 = 0.0d;
        double d12 = 0.0d;
        for (LttOcrResult.BlockInfo blockInfo : list) {
            BrokenLineDetector brokenLineDetector = new BrokenLineDetector(blockInfo);
            for (LttOcrResult.LineInfo lineInfo : blockInfo.getLineInfo()) {
                if (CJDetector.isCJLanguage(lineInfo.getString())) {
                    if (lineInfo.getString().length() > 10) {
                        d12 += 1.0d;
                    }
                } else if (lineInfo.getWordInfo().size() > 3 || brokenLineDetector.isContinuousLine(lineInfo)) {
                    d12 += 1.0d;
                }
                d11 += 1.0d;
            }
        }
        if (d11 > 0.0d) {
            return d12 / d11;
        }
        return 0.0d;
    }
}
