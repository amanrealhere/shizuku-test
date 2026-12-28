package p080d1;

import kotlin.jvm.functions.Function1;
import p450t0.C9629d;

/* JADX INFO: renamed from: d1.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3700f0 extends AbstractC3702h {

    /* JADX INFO: renamed from: e */
    public final AbstractC3702h f19824e;

    /* JADX INFO: renamed from: f */
    public final boolean f19825f;

    /* JADX INFO: renamed from: g */
    public Function1 f19826g;

    /* JADX INFO: renamed from: h */
    public final long f19827h;

    public C3700f0(AbstractC3702h abstractC3702h, Function1 function1, boolean z9) {
        Function1 function1Mo10929f;
        super(0, C3707m.f19846e);
        this.f19824e = abstractC3702h;
        this.f19825f = z9;
        this.f19826g = AbstractC3709o.m10971l(function1, (abstractC3702h == null || (function1Mo10929f = abstractC3702h.mo10929f()) == null) ? ((C3693c) AbstractC3709o.f19862i.get()).f19801e : function1Mo10929f, false);
        this.f19827h = C9629d.m18781v();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: c */
    public final void mo10921c() {
        AbstractC3702h abstractC3702h;
        this.f19832c = true;
        if (!this.f19825f || (abstractC3702h = this.f19824e) == null) {
            return;
        }
        abstractC3702h.mo10921c();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: d */
    public final int mo10943d() {
        return m10947u().mo10943d();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: e */
    public final C3707m mo10944e() {
        return m10947u().mo10944e();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: f */
    public final Function1 mo10929f() {
        return this.f19826g;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: g */
    public final boolean mo10930g() {
        return m10947u().mo10930g();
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
        m10947u().mo10924m();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: n */
    public final void mo10933n(InterfaceC3720z interfaceC3720z) {
        m10947u().mo10933n(interfaceC3720z);
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: t */
    public final AbstractC3702h mo10925t(Function1 function1) {
        return AbstractC3709o.m10967h(m10947u().mo10925t(null), AbstractC3709o.m10971l(function1, this.f19826g, true), true);
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC3702h m10947u() {
        AbstractC3702h abstractC3702h = this.f19824e;
        return abstractC3702h == null ? (AbstractC3702h) AbstractC3709o.f19862i.get() : abstractC3702h;
    }
}
