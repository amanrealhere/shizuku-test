package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/PipelineErrorCode;", "", "NETWORK", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PipelineErrorCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PipelineErrorCode[] $VALUES;
    public static final PipelineErrorCode NETWORK;

    static {
        PipelineErrorCode pipelineErrorCode = new PipelineErrorCode("NETWORK", 0);
        NETWORK = pipelineErrorCode;
        PipelineErrorCode[] pipelineErrorCodeArr = {pipelineErrorCode};
        $VALUES = pipelineErrorCodeArr;
        $ENTRIES = AbstractC11664aa.m20951a(pipelineErrorCodeArr);
    }

    public static PipelineErrorCode valueOf(String str) {
        return (PipelineErrorCode) Enum.valueOf(PipelineErrorCode.class, str);
    }

    public static PipelineErrorCode[] values() {
        return (PipelineErrorCode[]) $VALUES.clone();
    }
}
