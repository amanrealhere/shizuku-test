package com.samsung.android.aidrawing.base;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.SharedFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/base/Component;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class Component {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f8397a;

    /* JADX INFO: renamed from: b */
    public final SharedFlow f8398b;

    /* JADX INFO: renamed from: c */
    public final StateFlow f8399c;

    public Component(DrawingActivity drawingActivity) {
        this.f8397a = drawingActivity;
        FlowFactory.f8474a.getClass();
        this.f8398b = FlowFactory.f8476c.f8553e;
        this.f8399c = FlowFactory.f8475b.f8632Q;
        mo4790b();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo4789a();

    /* JADX INFO: renamed from: b */
    public abstract void mo4790b();
}
