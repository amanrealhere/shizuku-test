package nc;

import com.samsung.android.ocr.AbstractC2834b;
import p342oc.AbstractC7853a;
import p342oc.C7872t;
import p373pc.InterfaceC8220e;

/* JADX INFO: renamed from: nc.q */
/* JADX INFO: loaded from: classes.dex */
public final class C7537q extends AbstractC7523c {

    /* JADX INFO: renamed from: f */
    public final InterfaceC8220e f31617f;

    public C7537q(C7534n c7534n, C7536p c7536p, C7532l c7532l, InterfaceC8220e interfaceC8220e, AbstractC7853a abstractC7853a) {
        super(c7534n, c7536p, null, c7532l, abstractC7853a);
        if (c7534n.f31444e != 6) {
            throw new IllegalArgumentException("bogus branchingness");
        }
        if (interfaceC8220e == null) {
            throw new NullPointerException("catches == null");
        }
        this.f31617f = interfaceC8220e;
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: c */
    public final void mo16053c(InterfaceC7525e interfaceC7525e) {
        interfaceC7525e.mo2249e(this);
    }

    @Override // nc.AbstractC7526f
    /* JADX INFO: renamed from: d */
    public final InterfaceC8220e mo16054d() {
        return this.f31617f;
    }

    @Override // nc.AbstractC7523c, nc.AbstractC7526f
    /* JADX INFO: renamed from: e */
    public final String mo16052e() {
        AbstractC7853a abstractC7853a = this.f31418e;
        String strMo13896a = abstractC7853a.mo13896a();
        if (abstractC7853a instanceof C7872t) {
            strMo13896a = ((C7872t) abstractC7853a).m16613f();
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(strMo13896a, " ");
        sbM8500q.append(C7538r.m16070f(this.f31617f));
        return sbM8500q.toString();
    }
}
