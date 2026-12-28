package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/PipelineException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PipelineException extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final PipelineErrorCode f16574a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineException(PipelineErrorCode code, Throwable th2) {
        super(code.name(), th2);
        AbstractC6405j.m14278f(code, "code");
        this.f16574a = code;
    }
}
