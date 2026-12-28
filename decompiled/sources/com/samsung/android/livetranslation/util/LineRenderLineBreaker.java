package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import com.samsung.android.imagetranslation.util.C2761a;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
class LineRenderLineBreaker implements LineBreaker {
    @Override // com.samsung.android.livetranslation.util.LineBreaker
    public String getLinedString(LttOcrResult.BlockInfo blockInfo) {
        return (String) blockInfo.getLineInfo().stream().map(new C2761a(2)).collect(Collectors.joining("\n"));
    }
}
