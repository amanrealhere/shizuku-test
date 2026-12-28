package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3692b0;

/* JADX INFO: renamed from: t0.t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9680t1 extends AbstractC3692b0 {

    /* JADX INFO: renamed from: c */
    public int f40000c;

    public C9680t1(int i11) {
        this.f40000c = i11;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: a */
    public final void mo10918a(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f40000c = ((C9680t1) abstractC3692b0).f40000c;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: b */
    public final AbstractC3692b0 mo10919b() {
        return new C9680t1(this.f40000c);
    }
}
