package com.samsung.android.aidrawing.common.flow.share;

import kotlin.Metadata;
import p131ey.C4426x0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/SharedFlow;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SharedFlow {

    /* JADX INFO: renamed from: a */
    public final C4426x0 f8547a;

    /* JADX INFO: renamed from: b */
    public final C4426x0 f8548b;

    public SharedFlow(AdSharedFlow.EventFlow eventFlow, AdSharedFlow.ViewEventFlow viewEventFlow) {
        this.f8547a = new C4426x0(eventFlow, null);
        this.f8548b = new C4426x0(viewEventFlow, null);
    }
}
