package p079d0;

import kotlin.jvm.internal.C6415t;
import p040c0.C1275f;
import p042c2.AbstractC1426f;
import p042c2.InterfaceC1444l;
import p042c2.InterfaceC1452n1;
import p135f1.AbstractC4518k;
import p206i0.C5583x;

/* JADX INFO: renamed from: d0.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3632c0 extends AbstractC4518k implements InterfaceC1444l, InterfaceC1452n1 {

    /* JADX INFO: renamed from: V1 */
    public boolean f19599V1;

    /* JADX INFO: renamed from: Z */
    public C5583x f19600Z;

    @Override // p042c2.InterfaceC1452n1
    /* JADX INFO: renamed from: S */
    public final void mo3267S() {
        C6415t c6415t = new C6415t();
        AbstractC1426f.m3134s(this, new C1275f(4, c6415t, this));
        C5583x c5583x = (C5583x) c6415t.f28155a;
        if (this.f19599V1) {
            C5583x c5583x2 = this.f19600Z;
            if (c5583x2 != null) {
                c5583x2.m13103b();
            }
            if (c5583x != null) {
                c5583x.m13102a();
            } else {
                c5583x = null;
            }
            this.f19600Z = c5583x;
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: p0 */
    public final void mo10862p0() {
        C5583x c5583x = this.f19600Z;
        if (c5583x != null) {
            c5583x.m13103b();
        }
        this.f19600Z = null;
    }
}
