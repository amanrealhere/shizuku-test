package p079d0;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p042c2.AbstractC1426f;
import p042c2.C1439j0;
import p042c2.C1448m0;
import p042c2.InterfaceC1452n1;
import p042c2.InterfaceC1453o;
import p135f1.AbstractC4518k;
import p274l1.AbstractC6516a;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6520e;
import p274l1.C6521f;
import p299m1.AbstractC7038a0;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;
import p299m1.C7072x;
import p299m1.C7073y;
import p299m1.C7074z;
import p299m1.InterfaceC7042c0;
import p299m1.InterfaceC7052h0;
import p333o1.C7763b;
import p333o1.C7767f;
import p333o1.InterfaceC7765d;
import p494v2.EnumC10649j;
import p522w9.AbstractC11209nd;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11304sd;

/* JADX INFO: renamed from: d0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3649i extends AbstractC4518k implements InterfaceC1453o, InterfaceC1452n1 {

    /* JADX INFO: renamed from: V1 */
    public InterfaceC7052h0 f19658V1;

    /* JADX INFO: renamed from: Z */
    public long f19659Z;

    /* JADX INFO: renamed from: h2 */
    public long f19660h2;

    /* JADX INFO: renamed from: i2 */
    public EnumC10649j f19661i2;

    /* JADX INFO: renamed from: j2 */
    public AbstractC7038a0 f19662j2;

    /* JADX INFO: renamed from: k2 */
    public InterfaceC7052h0 f19663k2;

    @Override // p042c2.InterfaceC1452n1
    /* JADX INFO: renamed from: S */
    public final void mo3267S() {
        this.f19660h2 = 9205357640488583168L;
        this.f19661i2 = null;
        this.f19662j2 = null;
        this.f19663k2 = null;
        AbstractC1426f.m3129n(this);
    }

    @Override // p042c2.InterfaceC1453o
    /* JADX INFO: renamed from: a */
    public final void mo3088a(C1439j0 c1439j0) {
        C1439j0 c1439j1;
        InterfaceC7042c0 interfaceC7042c0;
        C1439j0 c1439j2 = c1439j0;
        C7763b c7763b = c1439j2.f5805a;
        if (this.f19658V1 != AbstractC7044d0.f30154a) {
            C6415t c6415t = new C6415t();
            if (C6521f.m14536a(c7763b.mo3204c(), this.f19660h2) && c1439j2.getLayoutDirection() == this.f19661i2 && AbstractC6405j.m14274b(this.f19663k2, this.f19658V1)) {
                AbstractC7038a0 abstractC7038a0 = this.f19662j2;
                AbstractC6405j.m14275c(abstractC7038a0);
                c6415t.f28155a = abstractC7038a0;
            } else {
                AbstractC1426f.m3134s(this, new C1448m0(c6415t, this, c1439j2, 2));
            }
            this.f19662j2 = (AbstractC7038a0) c6415t.f28155a;
            this.f19660h2 = c7763b.mo3204c();
            this.f19661i2 = c1439j2.getLayoutDirection();
            this.f19663k2 = this.f19658V1;
            Object obj = c6415t.f28155a;
            AbstractC6405j.m14275c(obj);
            AbstractC7038a0 abstractC7038a1 = (AbstractC7038a0) obj;
            if (!C7064p.m15307c(this.f19659Z, C7064p.f30210g)) {
                long j11 = this.f19659Z;
                boolean z9 = abstractC7038a1 instanceof C7073y;
                C7767f c7767f = C7767f.f32519b;
                if (z9) {
                    C6519d c6519d = ((C7073y) abstractC7038a1).f30221a;
                    long jM20526a = AbstractC11247pd.m20526a(c6519d.f28598a, c6519d.f28599b);
                    long jM20561a = AbstractC11304sd.m20561a(c6519d.m14531c(), c6519d.m14530b());
                    c1439j1 = c1439j0;
                    c1439j1.mo3208s(j11, jM20526a, jM20561a, c7767f, 3);
                } else {
                    c1439j1 = c1439j2;
                    if (abstractC7038a1 instanceof C7074z) {
                        C7074z c7074z = (C7074z) abstractC7038a1;
                        interfaceC7042c0 = c7074z.f30223b;
                        if (interfaceC7042c0 == null) {
                            C6520e c6520e = c7074z.f30222a;
                            float fM14514b = AbstractC6516a.m14514b(c6520e.f28609h);
                            long jM20526a2 = AbstractC11247pd.m20526a(c6520e.f28602a, c6520e.f28603b);
                            long jM20561a2 = AbstractC11304sd.m20561a(c6520e.m14535b(), c6520e.m14534a());
                            long jM20504a = AbstractC11209nd.m20504a(fM14514b, fM14514b);
                            c7763b.f32514a.f32512c.mo15253k(C6518c.m14522d(jM20526a2), C6518c.m14523e(jM20526a2), C6521f.m14539d(jM20561a2) + C6518c.m14522d(jM20526a2), C6521f.m14537b(jM20561a2) + C6518c.m14523e(jM20526a2), AbstractC6516a.m14514b(jM20504a), AbstractC6516a.m14515c(jM20504a), C7763b.m16444a(c7763b, j11, c7767f, 3));
                        }
                    } else {
                        if (!(abstractC7038a1 instanceof C7072x)) {
                            throw new C0436e0(7);
                        }
                        interfaceC7042c0 = ((C7072x) abstractC7038a1).f30220a;
                    }
                    c1439j1.mo3200K(interfaceC7042c0, j11, c7767f);
                }
            }
            c1439j1.m3203a();
        }
        if (!C7064p.m15307c(this.f19659Z, C7064p.f30210g)) {
            InterfaceC7765d.m16451p(c1439j0, this.f19659Z, 0L, 126);
            c1439j2 = c1439j0;
        }
        c1439j1 = c1439j2;
        c1439j1.m3203a();
    }
}
