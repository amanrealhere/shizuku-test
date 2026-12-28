package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;

/* JADX INFO: loaded from: classes.dex */
class BlockInfoUtil {
    public static int getMaxLineWidth(LttOcrResult.BlockInfo blockInfo) {
        return ((Integer) blockInfo.getLineInfo().stream().map(new C2761a(1)).max(new C2763c()).orElse(0)).intValue();
    }

    public static int getWordCount(LttOcrResult.BlockInfo blockInfo) {
        return ((Integer) blockInfo.getLineInfo().stream().map(new C2761a(0)).reduce(0, new C2762b())).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getMaxLineWidth$0(LttOcrResult.LineInfo lineInfo) {
        return Integer.valueOf(lineInfo.getRect().width());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getWordCount$1(LttOcrResult.LineInfo lineInfo) {
        return Integer.valueOf(lineInfo.getWordInfo().size());
    }
}
