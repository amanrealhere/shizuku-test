package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3692b0;

/* JADX INFO: renamed from: t0.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9686v1 extends AbstractC3692b0 {

    /* JADX INFO: renamed from: c */
    public Object f40006c;

    public C9686v1(Object obj) {
        this.f40006c = obj;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: a */
    public final void mo10918a(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f40006c = ((C9686v1) abstractC3692b0).f40006c;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: b */
    public final AbstractC3692b0 mo10919b() {
        return new C9686v1(this.f40006c);
    }
}
