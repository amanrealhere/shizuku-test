package mx;

import cz.C3604m;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7007p0;
import p295lx.C6993i0;
import p295lx.InterfaceC7001m0;
import p329nx.C7694l;
import p329nx.EnumC7690h;
import p360ox.EnumC8060b;
import p360ox.InterfaceC8061c;

/* JADX INFO: renamed from: mx.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7400h extends AbstractC6977b0 implements InterfaceC8061c {

    /* JADX INFO: renamed from: b */
    public final EnumC8060b f31020b;

    /* JADX INFO: renamed from: c */
    public final C7401i f31021c;

    /* JADX INFO: renamed from: d */
    public final AbstractC6978b1 f31022d;

    /* JADX INFO: renamed from: e */
    public final C6993i0 f31023e;

    /* JADX INFO: renamed from: f */
    public final boolean f31024f;

    /* JADX INFO: renamed from: s */
    public final boolean f31025s;

    public C7400h(EnumC8060b captureStatus, C7401i constructor, AbstractC6978b1 abstractC6978b1, C6993i0 attributes, boolean z9, boolean z11) {
        AbstractC6405j.m14278f(captureStatus, "captureStatus");
        AbstractC6405j.m14278f(constructor, "constructor");
        AbstractC6405j.m14278f(attributes, "attributes");
        this.f31020b = captureStatus;
        this.f31021c = constructor;
        this.f31022d = abstractC6978b1;
        this.f31023e = attributes;
        this.f31024f = z9;
        this.f31025s = z11;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        return new C7400h(this.f31020b, this.f31021c, this.f31022d, this.f31023e, z9, 32);
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return new C7400h(this.f31020b, this.f31021c, this.f31022d, newAttributes, this.f31024f, this.f31025s);
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final C7400h mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        C7401i c7401i = this.f31021c;
        c7401i.getClass();
        AbstractC7007p0 abstractC7007p0Mo15192d = c7401i.f31026a.mo15192d(kotlinTypeRefiner);
        C3604m c3604m = c7401i.f31027b != null ? new C3604m(13, c7401i, kotlinTypeRefiner, false) : null;
        C7401i c7401i2 = c7401i.f31028c;
        if (c7401i2 == null) {
            c7401i2 = c7401i;
        }
        C7401i c7401i3 = new C7401i(abstractC7007p0Mo15192d, c3604m, c7401i2, c7401i.f31029d);
        AbstractC6978b1 abstractC6978b1 = this.f31022d;
        return new C7400h(this.f31020b, c7401i3, abstractC6978b1 != null ? abstractC6978b1 : null, this.f31023e, this.f31024f, 32);
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo14019O() {
        return C7694l.m16249a(EnumC7690h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: R */
    public final List mo15166R() {
        return C7339v.f30921a;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: a0 */
    public final C6993i0 mo15167a0() {
        return this.f31023e;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: i0 */
    public final InterfaceC7001m0 mo15168i0() {
        return this.f31021c;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        return this.f31024f;
    }

    @Override // p295lx.AbstractC6977b0, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: u0 */
    public final AbstractC6978b1 mo14021u0(boolean z9) {
        return new C7400h(this.f31020b, this.f31021c, this.f31022d, this.f31023e, z9, 32);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7400h(EnumC8060b enumC8060b, C7401i c7401i, AbstractC6978b1 abstractC6978b1, C6993i0 c6993i0, boolean z9, int i11) {
        if ((i11 & 8) != 0) {
            C6993i0.f30074b.getClass();
            c6993i0 = C6993i0.f30075c;
        }
        this(enumC8060b, c7401i, abstractC6978b1, c6993i0, (i11 & 16) != 0 ? false : z9, false);
    }
}
