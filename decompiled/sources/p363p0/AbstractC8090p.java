package p363p0;

import g10.C5020e;
import mu.AbstractC7329l;
import p021ay.AbstractC0878d0;
import p042c2.AbstractC1426f;
import p042c2.C1439j0;
import p042c2.InterfaceC1444l;
import p042c2.InterfaceC1453o;
import p042c2.InterfaceC1480x;
import p115e8.C4206c;
import p134f0.C4462i;
import p134f0.C4463j;
import p134f0.C4464k;
import p134f0.C4465l;
import p134f0.InterfaceC4466m;
import p135f1.AbstractC4518k;
import p292lp.C6803g0;
import p382q0.C8420n0;
import p494v2.InterfaceC10641b;
import p578y9.AbstractC12396fa;
import p600z.C12955v;

/* JADX INFO: renamed from: p0.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8090p extends AbstractC4518k implements InterfaceC1444l, InterfaceC1453o, InterfaceC1480x {

    /* JADX INFO: renamed from: V1 */
    public final boolean f34202V1;

    /* JADX INFO: renamed from: Z */
    public final C4462i f34203Z;

    /* JADX INFO: renamed from: h2 */
    public final float f34204h2;

    /* JADX INFO: renamed from: i2 */
    public final C4206c f34205i2;

    /* JADX INFO: renamed from: j2 */
    public final C8420n0 f34206j2;

    /* JADX INFO: renamed from: k2 */
    public C5020e f34207k2;

    /* JADX INFO: renamed from: l2 */
    public float f34208l2;

    /* JADX INFO: renamed from: n2 */
    public boolean f34210n2;

    /* JADX INFO: renamed from: m2 */
    public long f34209m2 = 0;

    /* JADX INFO: renamed from: o2 */
    public final C12955v f34211o2 = new C12955v();

    public AbstractC8090p(C4462i c4462i, boolean z9, float f11, C4206c c4206c, C8420n0 c8420n0) {
        this.f34203Z = c4462i;
        this.f34202V1 = z9;
        this.f34204h2 = f11;
        this.f34205i2 = c4206c;
        this.f34206j2 = c8420n0;
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        c1439j0.m3203a();
        C5020e c5020e = this.f34207k2;
        if (c5020e != null) {
            c5020e.m12456m(c1439j0, this.f34208l2, this.f34205i2.m11612T());
        }
        mo17165w0(c1439j0);
    }

    @Override // p042c2.InterfaceC1480x
    /* JADX INFO: renamed from: i */
    public final void mo113i(long j11) {
        this.f34210n2 = true;
        InterfaceC10641b interfaceC10641b = AbstractC1426f.m3137v(this).f5756i2;
        this.f34209m2 = AbstractC12396fa.m21910b(j11);
        float f11 = this.f34204h2;
        this.f34208l2 = Float.isNaN(f11) ? AbstractC8085k.m17170a(interfaceC10641b, this.f34202V1, this.f34209m2) : interfaceC10641b.mo118N(f11);
        C12955v c12955v = this.f34211o2;
        Object[] objArr = c12955v.f47913a;
        int i11 = c12955v.f47914b;
        for (int i12 = 0; i12 < i11; i12++) {
            m17177x0((InterfaceC4466m) objArr[i12]);
        }
        AbstractC7329l.m15700q(0, c12955v.f47914b, null, c12955v.f47913a);
        c12955v.f47914b = 0;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        AbstractC0878d0.m2345C(m11933j0(), null, null, new C6803g0(this, null, 4), 3);
    }

    /* JADX INFO: renamed from: v0 */
    public abstract void mo17164v0(C4464k c4464k, long j11, float f11);

    /* JADX INFO: renamed from: w0 */
    public abstract void mo17165w0(C1439j0 c1439j0);

    /* JADX INFO: renamed from: x0 */
    public final void m17177x0(InterfaceC4466m interfaceC4466m) {
        if (interfaceC4466m instanceof C4464k) {
            mo17164v0((C4464k) interfaceC4466m, this.f34209m2, this.f34208l2);
        } else if (interfaceC4466m instanceof C4465l) {
            mo17166y0(((C4465l) interfaceC4466m).f21990a);
        } else if (interfaceC4466m instanceof C4463j) {
            mo17166y0(((C4463j) interfaceC4466m).f21988a);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public abstract void mo17166y0(C4464k c4464k);
}
