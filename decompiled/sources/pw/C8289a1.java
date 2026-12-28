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

/* JADX INFO: renamed from: pw.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8289a1 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public int f34888H;

    /* JADX INFO: renamed from: L */
    public C8334t0 f34889L;

    /* JADX INFO: renamed from: M */
    public int f34890M;

    /* JADX INFO: renamed from: Q */
    public List f34891Q;

    /* JADX INFO: renamed from: X */
    public C8299e f34892X;

    /* JADX INFO: renamed from: d */
    public int f34893d;

    /* JADX INFO: renamed from: e */
    public int f34894e;

    /* JADX INFO: renamed from: f */
    public int f34895f;

    /* JADX INFO: renamed from: s */
    public C8334t0 f34896s;

    /* JADX INFO: renamed from: i */
    public static C8289a1 m17383i() {
        C8289a1 c8289a1 = new C8289a1();
        C8334t0 c8334t0 = C8334t0.f35250l2;
        c8289a1.f34896s = c8334t0;
        c8289a1.f34889L = c8334t0;
        c8289a1.f34891Q = Collections.EMPTY_LIST;
        c8289a1.f34892X = C8299e.f34959h2;
        return c8289a1;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8292b1 c8292b1M17384g = m17384g();
        if (c8292b1M17384g.mo17391b()) {
            return c8292b1M17384g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8289a1 c8289a1M17383i = m17383i();
        c8289a1M17383i.m17385k(m17384g());
        return c8289a1M17383i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8292b1 c8292b1 = null;
        try {
            try {
                C8292b1.f34926V1.getClass();
                m17385k(new C8292b1(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8292b1 c8292b2 = (C8292b1) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8292b1 = c8292b2;
                    if (c8292b1 != null) {
                        m17385k(c8292b1);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8292b1 != null) {
                m17385k(c8292b1);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17385k((C8292b1) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8292b1 m17384g() {
        C8292b1 c8292b1 = new C8292b1(this);
        int i11 = this.f34893d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8292b1.f34936d = this.f34894e;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8292b1.f34937e = this.f34895f;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8292b1.f34938f = this.f34896s;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c8292b1.f34939s = this.f34888H;
        if ((i11 & 16) == 16) {
            i12 |= 16;
        }
        c8292b1.f34928H = this.f34889L;
        if ((i11 & 32) == 32) {
            i12 |= 32;
        }
        c8292b1.f34929L = this.f34890M;
        if ((i11 & 64) == 64) {
            this.f34891Q = Collections.unmodifiableList(this.f34891Q);
            this.f34893d &= -65;
        }
        c8292b1.f34930M = this.f34891Q;
        if ((i11 & 128) == 128) {
            i12 |= 64;
        }
        c8292b1.f34931Q = this.f34892X;
        c8292b1.f34935c = i12;
        return c8292b1;
    }

    /* JADX INFO: renamed from: k */
    public final void m17385k(C8292b1 c8292b1) {
        C8299e c8299e;
        C8334t0 c8334t0;
        C8334t0 c8334t1;
        if (c8292b1 == C8292b1.f34927Z) {
            return;
        }
        int i11 = c8292b1.f34935c;
        if ((i11 & 1) == 1) {
            int i12 = c8292b1.f34936d;
            this.f34893d = 1 | this.f34893d;
            this.f34894e = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8292b1.f34937e;
            this.f34893d = 2 | this.f34893d;
            this.f34895f = i13;
        }
        if ((i11 & 4) == 4) {
            C8334t0 c8334t2 = c8292b1.f34938f;
            if ((this.f34893d & 4) != 4 || (c8334t1 = this.f34896s) == C8334t0.f35250l2) {
                this.f34896s = c8334t2;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t1);
                c8332s0M17455s.m17454k(c8334t2);
                this.f34896s = c8332s0M17455s.m17453g();
            }
            this.f34893d |= 4;
        }
        int i14 = c8292b1.f34935c;
        if ((i14 & 8) == 8) {
            int i15 = c8292b1.f34939s;
            this.f34893d = 8 | this.f34893d;
            this.f34888H = i15;
        }
        if ((i14 & 16) == 16) {
            C8334t0 c8334t3 = c8292b1.f34928H;
            if ((this.f34893d & 16) != 16 || (c8334t0 = this.f34889L) == C8334t0.f35250l2) {
                this.f34889L = c8334t3;
            } else {
                C8332s0 c8332s0M17455s2 = C8334t0.m17455s(c8334t0);
                c8332s0M17455s2.m17454k(c8334t3);
                this.f34889L = c8332s0M17455s2.m17453g();
            }
            this.f34893d |= 16;
        }
        if ((c8292b1.f34935c & 32) == 32) {
            int i16 = c8292b1.f34929L;
            this.f34893d = 32 | this.f34893d;
            this.f34890M = i16;
        }
        if (!c8292b1.f34930M.isEmpty()) {
            if (this.f34891Q.isEmpty()) {
                this.f34891Q = c8292b1.f34930M;
                this.f34893d &= -65;
            } else {
                if ((this.f34893d & 64) != 64) {
                    this.f34891Q = new ArrayList(this.f34891Q);
                    this.f34893d |= 64;
                }
                this.f34891Q.addAll(c8292b1.f34930M);
            }
        }
        if ((c8292b1.f34935c & 64) == 64) {
            C8299e c8299e2 = c8292b1.f34931Q;
            if ((this.f34893d & 128) != 128 || (c8299e = this.f34892X) == C8299e.f34959h2) {
                this.f34892X = c8299e2;
            } else {
                C8293c c8293cM17406j = C8299e.m17406j(c8299e);
                c8293cM17406j.m17400i(c8299e2);
                this.f34892X = c8293cM17406j.m17399f();
            }
            this.f34893d |= 128;
        }
        m20208f(c8292b1);
        this.f43155a = this.f43155a.m20157f(c8292b1.f34934b);
    }
}
