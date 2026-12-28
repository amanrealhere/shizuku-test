package pw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10833l;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8336u0 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public C8334t0 f35281H;

    /* JADX INFO: renamed from: L */
    public int f35282L;

    /* JADX INFO: renamed from: M */
    public C8334t0 f35283M;

    /* JADX INFO: renamed from: Q */
    public int f35284Q;

    /* JADX INFO: renamed from: X */
    public List f35285X;

    /* JADX INFO: renamed from: Y */
    public List f35286Y;

    /* JADX INFO: renamed from: Z */
    public List f35287Z;

    /* JADX INFO: renamed from: d */
    public int f35288d;

    /* JADX INFO: renamed from: e */
    public int f35289e;

    /* JADX INFO: renamed from: f */
    public int f35290f;

    /* JADX INFO: renamed from: s */
    public List f35291s;

    /* JADX INFO: renamed from: i */
    public static C8336u0 m17459i() {
        C8336u0 c8336u0 = new C8336u0();
        c8336u0.f35289e = 6;
        List list = Collections.EMPTY_LIST;
        c8336u0.f35291s = list;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        c8336u0.f35281H = c8334t0;
        c8336u0.f35283M = c8334t0;
        c8336u0.f35285X = list;
        c8336u0.f35286Y = list;
        c8336u0.f35287Z = list;
        return c8336u0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8338v0 c8338v0M17460g = m17460g();
        if (c8338v0M17460g.mo17391b()) {
            return c8338v0M17460g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8336u0 c8336u0M17459i = m17459i();
        c8336u0M17459i.m17461k(m17460g());
        return c8336u0M17459i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8338v0 c8338v0 = null;
        try {
            try {
                C8338v0.f35296i2.getClass();
                m17461k(new C8338v0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8338v0 c8338v1 = (C8338v0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8338v0 = c8338v1;
                    if (c8338v0 != null) {
                        m17461k(c8338v0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8338v0 != null) {
                m17461k(c8338v0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17461k((C8338v0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8338v0 m17460g() {
        C8338v0 c8338v0 = new C8338v0(this);
        int i11 = this.f35288d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8338v0.f35307d = this.f35289e;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8338v0.f35308e = this.f35290f;
        if ((i11 & 4) == 4) {
            this.f35291s = Collections.unmodifiableList(this.f35291s);
            this.f35288d &= -5;
        }
        c8338v0.f35309f = this.f35291s;
        if ((i11 & 8) == 8) {
            i12 |= 4;
        }
        c8338v0.f35310s = this.f35281H;
        if ((i11 & 16) == 16) {
            i12 |= 8;
        }
        c8338v0.f35297H = this.f35282L;
        if ((i11 & 32) == 32) {
            i12 |= 16;
        }
        c8338v0.f35298L = this.f35283M;
        if ((i11 & 64) == 64) {
            i12 |= 32;
        }
        c8338v0.f35299M = this.f35284Q;
        if ((this.f35288d & 128) == 128) {
            this.f35285X = Collections.unmodifiableList(this.f35285X);
            this.f35288d &= -129;
        }
        c8338v0.f35300Q = this.f35285X;
        if ((this.f35288d & 256) == 256) {
            this.f35286Y = Collections.unmodifiableList(this.f35286Y);
            this.f35288d &= -257;
        }
        c8338v0.f35302X = this.f35286Y;
        if ((this.f35288d & 512) == 512) {
            this.f35287Z = Collections.unmodifiableList(this.f35287Z);
            this.f35288d &= -513;
        }
        c8338v0.f35303Y = this.f35287Z;
        c8338v0.f35306c = i12;
        return c8338v0;
    }

    /* JADX INFO: renamed from: k */
    public final void m17461k(C8338v0 c8338v0) {
        C8334t0 c8334t0;
        C8334t0 c8334t1;
        if (c8338v0 == C8338v0.f35295h2) {
            return;
        }
        int i11 = c8338v0.f35306c;
        if ((i11 & 1) == 1) {
            int i12 = c8338v0.f35307d;
            this.f35288d = 1 | this.f35288d;
            this.f35289e = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8338v0.f35308e;
            this.f35288d = 2 | this.f35288d;
            this.f35290f = i13;
        }
        if (!c8338v0.f35309f.isEmpty()) {
            if (this.f35291s.isEmpty()) {
                this.f35291s = c8338v0.f35309f;
                this.f35288d &= -5;
            } else {
                if ((this.f35288d & 4) != 4) {
                    this.f35291s = new ArrayList(this.f35291s);
                    this.f35288d |= 4;
                }
                this.f35291s.addAll(c8338v0.f35309f);
            }
        }
        if ((c8338v0.f35306c & 4) == 4) {
            C8334t0 c8334t2 = c8338v0.f35310s;
            if ((this.f35288d & 8) != 8 || (c8334t1 = this.f35281H) == C8334t0.f35250l2) {
                this.f35281H = c8334t2;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t1);
                c8332s0M17455s.m17454k(c8334t2);
                this.f35281H = c8332s0M17455s.m17453g();
            }
            this.f35288d |= 8;
        }
        int i14 = c8338v0.f35306c;
        if ((i14 & 8) == 8) {
            int i15 = c8338v0.f35297H;
            this.f35288d |= 16;
            this.f35282L = i15;
        }
        if ((i14 & 16) == 16) {
            C8334t0 c8334t3 = c8338v0.f35298L;
            if ((this.f35288d & 32) != 32 || (c8334t0 = this.f35283M) == C8334t0.f35250l2) {
                this.f35283M = c8334t3;
            } else {
                C8332s0 c8332s0M17455s2 = C8334t0.m17455s(c8334t0);
                c8332s0M17455s2.m17454k(c8334t3);
                this.f35283M = c8332s0M17455s2.m17453g();
            }
            this.f35288d |= 32;
        }
        if ((c8338v0.f35306c & 32) == 32) {
            int i16 = c8338v0.f35299M;
            this.f35288d |= 64;
            this.f35284Q = i16;
        }
        if (!c8338v0.f35300Q.isEmpty()) {
            if (this.f35285X.isEmpty()) {
                this.f35285X = c8338v0.f35300Q;
                this.f35288d &= -129;
            } else {
                if ((this.f35288d & 128) != 128) {
                    this.f35285X = new ArrayList(this.f35285X);
                    this.f35288d |= 128;
                }
                this.f35285X.addAll(c8338v0.f35300Q);
            }
        }
        if (!c8338v0.f35302X.isEmpty()) {
            if (this.f35286Y.isEmpty()) {
                this.f35286Y = c8338v0.f35302X;
                this.f35288d &= -257;
            } else {
                if ((this.f35288d & 256) != 256) {
                    this.f35286Y = new ArrayList(this.f35286Y);
                    this.f35288d |= 256;
                }
                this.f35286Y.addAll(c8338v0.f35302X);
            }
        }
        if (!c8338v0.f35303Y.isEmpty()) {
            if (this.f35287Z.isEmpty()) {
                this.f35287Z = c8338v0.f35303Y;
                this.f35288d &= -513;
            } else {
                if ((this.f35288d & 512) != 512) {
                    this.f35287Z = new ArrayList(this.f35287Z);
                    this.f35288d |= 512;
                }
                this.f35287Z.addAll(c8338v0.f35303Y);
            }
        }
        m20208f(c8338v0);
        this.f43155a = this.f43155a.m20157f(c8338v0.f35305b);
    }
}
