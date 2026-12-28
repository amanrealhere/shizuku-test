package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class TextChunkContext {
    private static final String CHUNK = "Chunk";
    private static final String TAG = "TextChunkContext";
    private final List<TextChunkStrategy> mStrategies = Arrays.asList(new ParagraphChunkStrategy(), new SentenceChunkStrategy(), new LineChunkStrategy(), new WordChunkStrategy());

    public List<String> chunkText(String str, int i11, int i12) {
        if (str == null || str.isEmpty()) {
            return new ArrayList();
        }
        for (TextChunkStrategy textChunkStrategy : this.mStrategies) {
            if (textChunkStrategy.canHandle(str, i11, i12)) {
                Log.i(TAG, "Selected strategy: " + textChunkStrategy.getStrategyName());
                List<String> listChunkText = textChunkStrategy.chunkText(str, i11, i12);
                TextChunkUtils.printLogs(CHUNK, listChunkText);
                return listChunkText;
            }
        }
        Log.w(TAG, "No strategy could handle the text, using fallback");
        return new ArrayList();
    }

    public List<String> chunkTextWithDefaultSize(String str) {
        return chunkText(str, 2950, 0);
    }
}
