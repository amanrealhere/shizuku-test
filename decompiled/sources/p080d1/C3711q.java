package p080d1;

import kotlin.jvm.internal.AbstractC6405j;
import p538x0.AbstractC11583b;

/* JADX INFO: renamed from: d1.q */
/* JADX INFO: loaded from: classes.dex */
public final class C3711q extends AbstractC3692b0 {

    /* JADX INFO: renamed from: c */
    public AbstractC11583b f19865c;

    /* JADX INFO: renamed from: d */
    public int f19866d;

    /* JADX INFO: renamed from: e */
    public int f19867e;

    public C3711q(AbstractC11583b abstractC11583b) {
        this.f19865c = abstractC11583b;
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: a */
    public final void mo10918a(AbstractC3692b0 abstractC3692b0) {
        synchronized (AbstractC3715u.f19874a) {
            AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f19865c = ((C3711q) abstractC3692b0).f19865c;
            this.f19866d = ((C3711q) abstractC3692b0).f19866d;
            this.f19867e = ((C3711q) abstractC3692b0).f19867e;
        }
    }

    @Override // p080d1.AbstractC3692b0
    /* JADX INFO: renamed from: b */
    public final AbstractC3692b0 mo10919b() {
        return new C3711q(this.f19865c);
    }
}
