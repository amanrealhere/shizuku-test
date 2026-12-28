package com.samsung.android.sdk.scs.p071ai.extension.lts;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
interface TextChunkStrategy {
    boolean canHandle(String str, int i11, int i12);

    List<String> chunkText(String str, int i11, int i12);

    String getStrategyName();
}
