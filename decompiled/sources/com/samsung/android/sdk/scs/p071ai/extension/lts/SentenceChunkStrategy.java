package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.util.Log;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class SentenceChunkStrategy implements TextChunkStrategy {
    private static final double MARGIN_RATIO = 0.2d;
    private static final String SENTENCE_SPLIT_PATTERN = "(?<=[.!?]) +";
    private static final String TAG = "SentenceChunkStrategy";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$canHandle$0(int i11, String str) {
        return str.length() > i11;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public boolean canHandle(String str, int i11, int i12) {
        return Arrays.stream(str.trim().split(SENTENCE_SPLIT_PATTERN)).noneMatch(new C2984a((int) ((((double) i12) * MARGIN_RATIO) + ((double) i11)), 2));
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public List<String> chunkText(String str, int i11, int i12) {
        Log.d(TAG, "Using sentence chunking strategy");
        return TextChunkUtils.splitWordsIntoChunks(str.trim().split(SENTENCE_SPLIT_PATTERN), (int) ((((double) i12) * MARGIN_RATIO) + ((double) i11)));
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public String getStrategyName() {
        return "Sentence";
    }
}
