package p080d1;

import kotlin.jvm.functions.Function1;
import p306m8.C7238b;

/* JADX INFO: renamed from: d1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3701g extends AbstractC3702h {

    /* JADX INFO: renamed from: e */
    public final Function1 f19828e;

    /* JADX INFO: renamed from: f */
    public int f19829f;

    public C3701g(int i11, C3707m c3707m, Function1 function1) {
        super(i11, c3707m);
        this.f19828e = function1;
        this.f19829f = 1;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: c */
    public final void mo10921c() {
        if (this.f19832c) {
            return;
        }
        mo10923l();
        this.f19832c = true;
        synchronized (AbstractC3709o.f19855b) {
            int i11 = this.f19833d;
            if (i11 >= 0) {
                AbstractC3709o.m10980u(i11);
                this.f19833d = -1;
            }
        }
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: f */
    public final Function1 mo10929f() {
        return this.f19828e;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: g */
    public final boolean mo10930g() {
        return true;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: i */
    public final Function1 mo10932i() {
        return null;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: k */
    public final void mo10922k() {
        this.f19829f++;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: l */
    public final void mo10923l() {
        int i11 = this.f19829f - 1;
        this.f19829f = i11;
        if (i11 == 0) {
            m10949a();
        }
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: m */
    public final void mo10924m() {
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: n */
    public final void mo10933n(InterfaceC3720z interfaceC3720z) {
        C7238b c7238b = AbstractC3709o.f19854a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: t */
    public final AbstractC3702h mo10925t(Function1 function1) {
        AbstractC3709o.m10963d(this);
        return new C3699f(this.f19831b, this.f19830a, AbstractC3709o.m10971l(function1, this.f19828e, true), this);
    }
}
