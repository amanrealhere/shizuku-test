package p079d0;

import androidx.room.C0637e1;
import p021ay.AbstractC0878d0;
import p042c2.C1439j0;
import p042c2.InterfaceC1453o;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p299m1.C7064p;
import p333o1.C7763b;
import p333o1.InterfaceC7765d;

/* JADX INFO: renamed from: d0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C3675v extends AbstractC4518k implements InterfaceC1453o {

    /* JADX INFO: renamed from: V1 */
    public boolean f19753V1;

    /* JADX INFO: renamed from: Z */
    public final C4462i f19754Z;

    /* JADX INFO: renamed from: h2 */
    public boolean f19755h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f19756i2;

    public C3675v(C4462i c4462i) {
        this.f19754Z = c4462i;
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        c1439j0.m3203a();
        C7763b c7763b = c1439j0.f5805a;
        if (this.f19753V1) {
            InterfaceC7765d.m16451p(c1439j0, C7064p.m15306b(C7064p.f30205b, 0.3f), c7763b.mo3204c(), 122);
        } else if (this.f19755h2 || this.f19756i2) {
            InterfaceC7765d.m16451p(c1439j0, C7064p.m15306b(C7064p.f30205b, 0.1f), c7763b.mo3204c(), 122);
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        AbstractC0878d0.m2345C(m11933j0(), null, null, new C0637e1(this, null, 1), 3);
    }
}
