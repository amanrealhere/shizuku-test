package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/PipelineState;", "", "START", "IN_PROGRESS", "END", "ERROR", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PipelineState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PipelineState[] $VALUES;
    public static final PipelineState END;
    public static final PipelineState ERROR;
    public static final PipelineState IN_PROGRESS;
    public static final PipelineState START;

    static {
        PipelineState pipelineState = new PipelineState("START", 0);
        START = pipelineState;
        PipelineState pipelineState2 = new PipelineState("IN_PROGRESS", 1);
        IN_PROGRESS = pipelineState2;
        PipelineState pipelineState3 = new PipelineState("END", 2);
        END = pipelineState3;
        PipelineState pipelineState4 = new PipelineState("ERROR", 3);
        ERROR = pipelineState4;
        PipelineState[] pipelineStateArr = {pipelineState, pipelineState2, pipelineState3, pipelineState4};
        $VALUES = pipelineStateArr;
        $ENTRIES = AbstractC11664aa.m20951a(pipelineStateArr);
    }

    public static PipelineState valueOf(String str) {
        return (PipelineState) Enum.valueOf(PipelineState.class, str);
    }

    public static PipelineState[] values() {
        return (PipelineState[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7864a() {
        return this == END || this == ERROR;
    }
}
