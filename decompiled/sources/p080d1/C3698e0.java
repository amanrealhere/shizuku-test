package p080d1;

import kotlin.jvm.functions.Function1;
import p450t0.C9629d;
import p600z.C12958y;

/* JADX INFO: renamed from: d1.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3698e0 extends C3695d {

    /* JADX INFO: renamed from: o */
    public final C3695d f19816o;

    /* JADX INFO: renamed from: p */
    public final boolean f19817p;

    /* JADX INFO: renamed from: q */
    public final boolean f19818q;

    /* JADX INFO: renamed from: r */
    public Function1 f19819r;

    /* JADX INFO: renamed from: s */
    public Function1 f19820s;

    /* JADX INFO: renamed from: t */
    public final long f19821t;

    public C3698e0(C3695d c3695d, Function1 function1, Function1 function2, boolean z9, boolean z11) {
        Function1 function1Mo10932i;
        Function1 function1Mo10929f;
        super(0, C3707m.f19846e, AbstractC3709o.m10971l(function1, (c3695d == null || (function1Mo10929f = c3695d.mo10929f()) == null) ? ((C3693c) AbstractC3709o.f19862i.get()).f19801e : function1Mo10929f, z9), AbstractC3709o.m10961b(function2, (c3695d == null || (function1Mo10932i = c3695d.mo10932i()) == null) ? ((C3693c) AbstractC3709o.f19862i.get()).f19802f : function1Mo10932i));
        this.f19816o = c3695d;
        this.f19817p = z9;
        this.f19818q = z11;
        this.f19819r = this.f19801e;
        this.f19820s = this.f19802f;
        this.f19821t = C9629d.m18781v();
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: A */
    public final void mo10927A(C12958y c12958y) {
        AbstractC3715u.m10995g();
        throw null;
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: B */
    public final C3695d mo10920B(Function1 function1, Function1 function2) {
        Function1 function1M10971l = AbstractC3709o.m10971l(function1, this.f19819r, true);
        Function1 function1M10961b = AbstractC3709o.m10961b(function2, this.f19820s);
        return !this.f19817p ? new C3698e0(m10942C().mo10920B(null, function1M10961b), function1M10971l, function1M10961b, false, true) : m10942C().mo10920B(function1M10971l, function1M10961b);
    }

    /* JADX INFO: renamed from: C */
    public final C3695d m10942C() {
        C3695d c3695d = this.f19816o;
        return c3695d == null ? (C3695d) AbstractC3709o.f19862i.get() : c3695d;
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: c */
    public final void mo10921c() {
        C3695d c3695d;
        this.f19832c = true;
        if (!this.f19818q || (c3695d = this.f19816o) == null) {
            return;
        }
        c3695d.mo10921c();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: d */
    public final int mo10943d() {
        return m10942C().mo10943d();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: e */
    public final C3707m mo10944e() {
        return m10942C().mo10944e();
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: f */
    public final Function1 mo10929f() {
        return this.f19819r;
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: g */
    public final boolean mo10930g() {
        return m10942C().mo10930g();
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: h */
    public final int mo10931h() {
        return m10942C().mo10931h();
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: i */
    public final Function1 mo10932i() {
        return this.f19820s;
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
        m10942C().mo10924m();
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: n */
    public final void mo10933n(InterfaceC3720z interfaceC3720z) {
        m10942C().mo10933n(interfaceC3720z);
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: q */
    public final void mo10945q(int i11) {
        AbstractC3715u.m10995g();
        throw null;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: r */
    public final void mo10946r(C3707m c3707m) {
        AbstractC3715u.m10995g();
        throw null;
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: s */
    public final void mo10935s(int i11) {
        m10942C().mo10935s(i11);
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: t */
    public final AbstractC3702h mo10925t(Function1 function1) {
        Function1 function1M10971l = AbstractC3709o.m10971l(function1, this.f19819r, true);
        return !this.f19817p ? AbstractC3709o.m10967h(m10942C().mo10925t(null), function1M10971l, true) : m10942C().mo10925t(function1M10971l);
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: v */
    public final AbstractC3715u mo10926v() {
        return m10942C().mo10926v();
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: w */
    public final C12958y mo10937w() {
        return m10942C().mo10937w();
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: x */
    public final Function1 mo10929f() {
        return this.f19819r;
    }
}
