package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.util.Log;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
class ParagraphChunkStrategy implements TextChunkStrategy {
    private static final double MARGIN_RATIO = 0.3d;
    private static final String PARAGRAPH_SPLIT_PATTERN = "(?m)^$.*?^";
    private static final String TAG = "ParagraphChunkStrategy";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$canHandle$0(int i11, String str) {
        return str.length() > i11;
    }

    private String[] splitByParagraph(String str) {
        return Pattern.compile(PARAGRAPH_SPLIT_PATTERN).split(str);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public boolean canHandle(String str, int i11, int i12) {
        return Arrays.stream(splitByParagraph(str)).noneMatch(new C2984a((int) ((((double) i12) * MARGIN_RATIO) + ((double) i11)), 1));
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public List<String> chunkText(String str, int i11, int i12) {
        Log.d(TAG, "Using paragraph chunking strategy");
        return TextChunkUtils.splitWordsIntoChunks(splitByParagraph(str), (int) ((((double) i12) * MARGIN_RATIO) + ((double) i11)));
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.TextChunkStrategy
    public String getStrategyName() {
        return "Paragraph";
    }
}
