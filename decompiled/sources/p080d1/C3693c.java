package p080d1;

import kotlin.jvm.functions.Function1;
import mu.AbstractC7332o;
import p023b0.C0960d;
import p040c0.C1298q0;

/* JADX INFO: renamed from: d1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3693c extends C3695d {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public C3693c(int i11, C3707m c3707m) {
        Function1 c0960d;
        synchronized (AbstractC3709o.f19855b) {
            ?? r1 = AbstractC3709o.f19861h;
            c0960d = (Function1) AbstractC7332o.m15751m0(r1);
            c0960d = c0960d == null ? new C0960d(8, r1) : c0960d;
        }
        super(i11, c3707m, null, c0960d);
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: B */
    public final C3695d mo10920B(Function1 function1, Function1 function2) {
        return (C3695d) ((AbstractC3702h) AbstractC3709o.m10965f(new C1298q0(1, new C3689a(0, function1, function2))));
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: c */
    public final void mo10921c() {
        synchronized (AbstractC3709o.f19855b) {
            int i11 = this.f19833d;
            if (i11 >= 0) {
                AbstractC3709o.m10980u(i11);
                this.f19833d = -1;
            }
        }
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: k */
    public final void mo10922k() {
        AbstractC3715u.m10995g();
        throw null;
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: l */
    public final void mo10923l() {
        AbstractC3715u.m10995g();
        throw null;
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: m */
    public final void mo10924m() {
        AbstractC3709o.m10960a();
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: t */
    public final AbstractC3702h mo10925t(Function1 function1) {
        return (AbstractC3702h) AbstractC3709o.m10965f(new C1298q0(1, new C3691b(0, function1)));
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: v */
    public final AbstractC3715u mo10926v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
