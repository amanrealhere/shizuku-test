package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.model;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/extractor/model/GenerationConfig;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class GenerationConfig {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GenerationConfig) && Double.compare(0.0d, 0.0d) == 0;
    }

    public final int hashCode() {
        return Integer.hashCode(SpenSettingSelectionInfo.FIND_TYPE_TABLE) + AbstractC2834b.m8485b(3, Double.hashCode(0.0d) * 31, 31);
    }

    public final String toString() {
        return "GenerationConfig(temperature=0.0, topK=3, maxToken=2048)";
    }
}
