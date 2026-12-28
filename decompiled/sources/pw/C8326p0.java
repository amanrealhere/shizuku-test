package pw;

import androidx.fragment.app.C0436e0;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8326p0 extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public int f35214b;

    /* JADX INFO: renamed from: c */
    public EnumC8328q0 f35215c;

    /* JADX INFO: renamed from: d */
    public C8334t0 f35216d;

    /* JADX INFO: renamed from: e */
    public int f35217e;

    /* JADX INFO: renamed from: g */
    public static C8326p0 m17443g() {
        C8326p0 c8326p0 = new C8326p0();
        c8326p0.f35215c = EnumC8328q0.INV;
        c8326p0.f35216d = C8334t0.f35250l2;
        return c8326p0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8330r0 c8330r0M17444f = m17444f();
        if (c8330r0M17444f.mo17391b()) {
            return c8330r0M17444f;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8326p0 c8326p0M17443g = m17443g();
        c8326p0M17443g.m17445i(m17444f());
        return c8326p0M17443g;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8330r0 c8330r0 = null;
        try {
            try {
                C8330r0.f35227L.getClass();
                m17445i(new C8330r0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8330r0 c8330r1 = (C8330r0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8330r0 = c8330r1;
                    if (c8330r0 != null) {
                        m17445i(c8330r0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8330r0 != null) {
                m17445i(c8330r0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17445i((C8330r0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C8330r0 m17444f() {
        C8330r0 c8330r0 = new C8330r0(this);
        int i11 = this.f35214b;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8330r0.f35230c = this.f35215c;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8330r0.f35231d = this.f35216d;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8330r0.f35232e = this.f35217e;
        c8330r0.f35229b = i12;
        return c8330r0;
    }

    /* JADX INFO: renamed from: i */
    public final void m17445i(C8330r0 c8330r0) {
        C8334t0 c8334t0;
        if (c8330r0 == C8330r0.f35226H) {
            return;
        }
        if ((c8330r0.f35229b & 1) == 1) {
            EnumC8328q0 enumC8328q0 = c8330r0.f35230c;
            enumC8328q0.getClass();
            this.f35214b = 1 | this.f35214b;
            this.f35215c = enumC8328q0;
        }
        if ((c8330r0.f35229b & 2) == 2) {
            C8334t0 c8334t1 = c8330r0.f35231d;
            if ((this.f35214b & 2) != 2 || (c8334t0 = this.f35216d) == C8334t0.f35250l2) {
                this.f35216d = c8334t1;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t0);
                c8332s0M17455s.m17454k(c8334t1);
                this.f35216d = c8332s0M17455s.m17453g();
            }
            this.f35214b |= 2;
        }
        if ((c8330r0.f35229b & 4) == 4) {
            int i11 = c8330r0.f35232e;
            this.f35214b = 4 | this.f35214b;
            this.f35217e = i11;
        }
        this.f43155a = this.f43155a.m20157f(c8330r0.f35228a);
    }
}
