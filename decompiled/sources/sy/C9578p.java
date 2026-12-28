package sy;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.C7339v;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11768j6;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C9578p implements InterfaceC8354g {

    /* JADX INFO: renamed from: a */
    public final C6866o f39301a;

    public C9578p(Function0 function0) {
        this.f39301a = AbstractC11248pe.m20529b(function0);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8354g m18721a() {
        return (InterfaceC8354g) this.f39301a.getValue();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return m18721a().mo17472f();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return m18721a().mo17473g();
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        return m18721a().mo17475i(name);
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return m18721a().mo17476j();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        return m18721a().mo17477k(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        return m18721a().mo17478l(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        return m18721a().mo17479m(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        return m18721a().mo17480n(i11);
    }
}
