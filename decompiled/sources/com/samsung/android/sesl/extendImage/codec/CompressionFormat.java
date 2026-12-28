package com.samsung.android.sesl.extendImage.codec;

import com.samsung.android.sesl.extendImage.ExpandAnalysisData;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public interface CompressionFormat {
    ExpandAnalysisData decodeFromBuffer(ByteBuffer byteBuffer);

    byte[] encodeToBytes(ExpandAnalysisData expandAnalysisData);
}
