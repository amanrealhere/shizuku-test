package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.imagetranslation.util.C2763c;

/* JADX INFO: loaded from: classes.dex */
class BlockInfoUtil {
    public static int getMaxLineWidth(LttOcrResult.BlockInfo blockInfo) {
        return ((Integer) blockInfo.getLineInfo().stream().map(new C2801a(0)).max(new C2763c()).orElse(0)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getMaxLineWidth$0(LttOcrResult.LineInfo lineInfo) {
        return Integer.valueOf(lineInfo.getRect().width());
    }
}
