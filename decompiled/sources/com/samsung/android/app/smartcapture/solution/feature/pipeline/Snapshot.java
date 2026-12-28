package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/pipeline/Snapshot;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class Snapshot {

    /* JADX INFO: renamed from: a */
    public final ScreenAiOption f16638a;

    /* JADX INFO: renamed from: b */
    public final PipelineState f16639b;

    /* JADX INFO: renamed from: c, reason: from toString */
    public final List data;

    /* JADX INFO: renamed from: d, reason: from toString */
    public final PipelineErrorCode errorCode;

    public Snapshot(ScreenAiOption screenAiOption, PipelineState state, List data, PipelineErrorCode pipelineErrorCode) {
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(data, "data");
        this.f16638a = screenAiOption;
        this.f16639b = state;
        this.data = data;
        this.errorCode = pipelineErrorCode;
    }

    /* JADX INFO: renamed from: a */
    public static Snapshot m7865a(Snapshot snapshot, ScreenAiOption screenAiOption, ArrayList arrayList, int i11) {
        if ((i11 & 1) != 0) {
            screenAiOption = snapshot.f16638a;
        }
        PipelineState state = snapshot.f16639b;
        List data = arrayList;
        if ((i11 & 4) != 0) {
            data = snapshot.data;
        }
        PipelineErrorCode pipelineErrorCode = snapshot.errorCode;
        snapshot.getClass();
        AbstractC6405j.m14278f(screenAiOption, "screenAiOption");
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(data, "data");
        return new Snapshot(screenAiOption, state, data, pipelineErrorCode);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getData() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Snapshot)) {
            return false;
        }
        Snapshot snapshot = (Snapshot) obj;
        return AbstractC6405j.m14274b(this.f16638a, snapshot.f16638a) && this.f16639b == snapshot.f16639b && AbstractC6405j.m14274b(this.data, snapshot.data) && this.errorCode == snapshot.errorCode;
    }

    public final int hashCode() {
        int iM17541b = AbstractC8471a.m17541b((this.f16639b.hashCode() + (this.f16638a.hashCode() * 31)) * 31, 31, this.data);
        PipelineErrorCode pipelineErrorCode = this.errorCode;
        return iM17541b + (pipelineErrorCode == null ? 0 : pipelineErrorCode.hashCode());
    }

    public final String toString() {
        return "Snapshot(option=(" + this.f16638a.m7845a() + "), state=" + this.f16639b + ", errorCode=" + this.errorCode + ", data=" + this.data + ")";
    }
}
