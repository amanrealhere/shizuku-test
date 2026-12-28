package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3692b0;

/* JADX INFO: renamed from: t0.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9683u1 extends AbstractC3692b0 {

    /* JADX INFO: renamed from: c */
    public long f40003c;

    public C9683u1(long j11) {
        this.f40003c = j11;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: a */
    public final void mo10918a(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f40003c = ((C9683u1) abstractC3692b0).f40003c;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: b */
    public final AbstractC3692b0 mo10919b() {
        return new C9683u1(this.f40003c);
    }
}
