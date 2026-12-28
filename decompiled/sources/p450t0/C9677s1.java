package p450t0;

import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3692b0;

/* JADX INFO: renamed from: t0.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9677s1 extends AbstractC3692b0 {

    /* JADX INFO: renamed from: c */
    public float f39997c;

    public C9677s1(float f11) {
        this.f39997c = f11;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: a */
    public final void mo10918a(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f39997c = ((C9677s1) abstractC3692b0).f39997c;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: b */
    public final AbstractC3692b0 mo10919b() {
        return new C9677s1(this.f39997c);
    }
}
