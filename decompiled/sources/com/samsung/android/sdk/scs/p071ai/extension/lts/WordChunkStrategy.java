package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class WordChunkStrategy implements TextChunkStrategy {
    private static final double MARGIN_RATIO = 0.05d;
    private static final String TAG = "WordChunkStrategy";
    private static final String WORD_SPLIT_PATTERN = "\\s+";

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public boolean canHandle(String str, int i11, int i12) {
        return true;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public List<String> chunkText(String str, int i11, int i12) {
        Log.d(TAG, "Using word chunking strategy (fallback)");
        return TextChunkUtils.splitWordsIntoChunks(str.trim().split(WORD_SPLIT_PATTERN), (int) ((((double) i12) * MARGIN_RATIO) + ((double) i11)));
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public String getStrategyName() {
        return "Word";
    }
}
