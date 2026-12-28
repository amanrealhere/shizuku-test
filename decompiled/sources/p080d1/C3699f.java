package p080d1;

import kotlin.jvm.functions.Function1;
import p306m8.C7238b;

/* JADX INFO: renamed from: d1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3699f extends AbstractC3702h {

    /* JADX INFO: renamed from: e */
    public final Function1 f19822e;

    /* JADX INFO: renamed from: f */
    public final AbstractC3702h f19823f;

    public C3699f(int i11, C3707m c3707m, Function1 function1, AbstractC3702h abstractC3702h) {
        super(i11, c3707m);
        this.f19822e = function1;
        this.f19823f = abstractC3702h;
        abstractC3702h.mo10922k();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: c */
    public final void mo10921c() {
        AbstractC3702h abstractC3702h = this.f19823f;
        if (this.f19832c) {
            return;
        }
        if (this.f19831b != abstractC3702h.mo10943d()) {
            m10949a();
        }
        abstractC3702h.mo10923l();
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
        return this.f19822e;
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
        AbstractC3715u.m10995g();
        throw null;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: l */
    public final void mo10923l() {
        AbstractC3715u.m10995g();
        throw null;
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
        return new C3699f(this.f19831b, this.f19830a, AbstractC3709o.m10971l(function1, this.f19822e, true), this.f19823f);
    }
}
