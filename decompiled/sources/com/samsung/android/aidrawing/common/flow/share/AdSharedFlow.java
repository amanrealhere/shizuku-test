package com.samsung.android.aidrawing.common.flow.share;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import p131ey.InterfaceC4390k;
import p131ey.InterfaceC4404o1;
import p131ey.InterfaceC4422v0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/AdSharedFlow;", "T", "Ley/v0;", "<init>", "()V", "EventFlow", "ViewEventFlow", "Lcom/samsung/android/aidrawing/common/flow/share/AdSharedFlow$EventFlow;", "Lcom/samsung/android/aidrawing/common/flow/share/AdSharedFlow$ViewEventFlow;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class AdSharedFlow<T> implements InterfaceC4422v0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4371d1 f8477a;

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/AdSharedFlow$EventFlow;", "Lcom/samsung/android/aidrawing/common/flow/share/AdSharedFlow;", "Lcom/samsung/android/aidrawing/common/flow/share/FlowEvent;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class EventFlow extends AdSharedFlow<FlowEvent> {
        public EventFlow() {
            super(0);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/AdSharedFlow$ViewEventFlow;", "Lcom/samsung/android/aidrawing/common/flow/share/AdSharedFlow;", "Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ViewEventFlow extends AdSharedFlow<ViewEvent> {
        public ViewEventFlow() {
            super(0);
        }
    }

    public /* synthetic */ AdSharedFlow(int i11) {
        this();
    }

    @Override // p131ey.InterfaceC4430z0
    /* JADX INFO: renamed from: a */
    public final List mo4801a() {
        return this.f8477a.mo4801a();
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        C4371d1 c4371d1 = this.f8477a;
        c4371d1.getClass();
        return C4371d1.m11818n(c4371d1, interfaceC4390k, continuation);
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: d */
    public final void mo4802d() throws Throwable {
        this.f8477a.mo4802d();
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: e */
    public final boolean mo4803e(Object obj) {
        return this.f8477a.mo4803e(obj);
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: g */
    public final InterfaceC4404o1 mo4804g() {
        return this.f8477a.m12365g();
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        return this.f8477a.mo2071h(obj, continuation);
    }

    private AdSharedFlow() {
        this.f8477a = AbstractC4374e1.m11835b(0, 0, null, 7);
    }
}
