package pw;

import com.google.protobuf.C2023w5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p036bq.C1192c;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10835m;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8292b1 extends AbstractC10835m {

    /* JADX INFO: renamed from: V1 */
    public static final C8287a f34926V1 = new C8287a(22);

    /* JADX INFO: renamed from: Z */
    public static final C8292b1 f34927Z;

    /* JADX INFO: renamed from: H */
    public C8334t0 f34928H;

    /* JADX INFO: renamed from: L */
    public int f34929L;

    /* JADX INFO: renamed from: M */
    public List f34930M;

    /* JADX INFO: renamed from: Q */
    public C8299e f34931Q;

    /* JADX INFO: renamed from: X */
    public byte f34932X;

    /* JADX INFO: renamed from: Y */
    public int f34933Y;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f34934b;

    /* JADX INFO: renamed from: c */
    public int f34935c;

    /* JADX INFO: renamed from: d */
    public int f34936d;

    /* JADX INFO: renamed from: e */
    public int f34937e;

    /* JADX INFO: renamed from: f */
    public C8334t0 f34938f;

    /* JADX INFO: renamed from: s */
    public int f34939s;

    static {
        C8292b1 c8292b1 = new C8292b1();
        f34927Z = c8292b1;
        c8292b1.f34936d = 0;
        c8292b1.f34937e = 0;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        c8292b1.f34938f = c8334t0;
        c8292b1.f34939s = 0;
        c8292b1.f34928H = c8334t0;
        c8292b1.f34929L = 0;
        c8292b1.f34930M = Collections.EMPTY_LIST;
        c8292b1.f34931Q = C8299e.f34959h2;
    }

    public C8292b1(C8289a1 c8289a1) {
        super(c8289a1);
        this.f34932X = (byte) -1;
        this.f34933Y = -1;
        this.f34934b = c8289a1.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f34927Z;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f34932X;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        int i11 = this.f34935c;
        if ((i11 & 2) != 2) {
            this.f34932X = (byte) 0;
            return false;
        }
        if ((i11 & 4) == 4 && !this.f34938f.mo17391b()) {
            this.f34932X = (byte) 0;
            return false;
        }
        if ((this.f34935c & 16) == 16 && !this.f34928H.mo17391b()) {
            this.f34932X = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f34930M.size(); i12++) {
            if (!((C8308h) this.f34930M.get(i12)).mo17391b()) {
                this.f34932X = (byte) 0;
                return false;
            }
        }
        if ((this.f34935c & 64) == 64 && !this.f34931Q.mo17391b()) {
            this.f34932X = (byte) 0;
            return false;
        }
        if (m20211i()) {
            this.f34932X = (byte) 1;
            return true;
        }
        this.f34932X = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f34933Y;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f34935c & 1) == 1 ? C1192c.m2864c(1, this.f34936d) : 0;
        if ((this.f34935c & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f34937e);
        }
        if ((this.f34935c & 4) == 4) {
            iM2864c += C1192c.m2866e(3, this.f34938f);
        }
        if ((this.f34935c & 16) == 16) {
            iM2864c += C1192c.m2866e(4, this.f34928H);
        }
        if ((this.f34935c & 8) == 8) {
            iM2864c += C1192c.m2864c(5, this.f34939s);
        }
        if ((this.f34935c & 32) == 32) {
            iM2864c += C1192c.m2864c(6, this.f34929L);
        }
        for (int i12 = 0; i12 < this.f34930M.size(); i12++) {
            iM2864c += C1192c.m2866e(7, (AbstractC10811a) this.f34930M.get(i12));
        }
        if ((this.f34935c & 64) == 64) {
            iM2864c += C1192c.m2866e(8, this.f34931Q);
        }
        int size = this.f34934b.size() + m20212j() + iM2864c;
        this.f34933Y = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8289a1.m17383i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8289a1 c8289a1M17383i = C8289a1.m17383i();
        c8289a1M17383i.m17385k(this);
        return c8289a1M17383i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f34935c & 1) == 1) {
            c1192c.m2887t(1, this.f34936d);
        }
        if ((this.f34935c & 2) == 2) {
            c1192c.m2887t(2, this.f34937e);
        }
        if ((this.f34935c & 4) == 4) {
            c1192c.m2889v(3, this.f34938f);
        }
        if ((this.f34935c & 16) == 16) {
            c1192c.m2889v(4, this.f34928H);
        }
        if ((this.f34935c & 8) == 8) {
            c1192c.m2887t(5, this.f34939s);
        }
        if ((this.f34935c & 32) == 32) {
            c1192c.m2887t(6, this.f34929L);
        }
        for (int i11 = 0; i11 < this.f34930M.size(); i11++) {
            c1192c.m2889v(7, (AbstractC10811a) this.f34930M.get(i11));
        }
        if ((this.f34935c & 64) == 64) {
            c1192c.m2889v(8, this.f34931Q);
        }
        c2023w5.m4721b(200, c1192c);
        c1192c.m2892y(this.f34934b);
    }

    /* JADX INFO: renamed from: q */
    public final C8289a1 m17397q() {
        C8289a1 c8289a1M17383i = C8289a1.m17383i();
        c8289a1M17383i.m17385k(this);
        return c8289a1M17383i;
    }

    public C8292b1() {
        this.f34932X = (byte) -1;
        this.f34933Y = -1;
        this.f34934b = AbstractC10817d.f43128a;
    }

    public C8292b1(C10819e c10819e, C10823g c10823g) {
        this.f34932X = (byte) -1;
        this.f34933Y = -1;
        boolean z9 = false;
        this.f34936d = 0;
        this.f34937e = 0;
        C8334t0 c8334t0 = C8334t0.f35250l2;
        this.f34938f = c8334t0;
        this.f34939s = 0;
        this.f34928H = c8334t0;
        this.f34929L = 0;
        this.f34930M = Collections.EMPTY_LIST;
        this.f34931Q = C8299e.f34959h2;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        char c11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f34935c |= 1;
                            this.f34936d = c10819e.m20182k();
                        } else if (iM20185n != 16) {
                            C8293c c8293cM17406j = null;
                            C8332s0 c8332s0M17455s = null;
                            C8332s0 c8332s0M17455s2 = null;
                            if (iM20185n == 26) {
                                if ((this.f34935c & 4) == 4) {
                                    C8334t0 c8334t1 = this.f34938f;
                                    c8334t1.getClass();
                                    c8332s0M17455s = C8334t0.m17455s(c8334t1);
                                }
                                C8334t0 c8334t2 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                                this.f34938f = c8334t2;
                                if (c8332s0M17455s != null) {
                                    c8332s0M17455s.m17454k(c8334t2);
                                    this.f34938f = c8332s0M17455s.m17453g();
                                }
                                this.f34935c |= 4;
                            } else if (iM20185n == 34) {
                                if ((this.f34935c & 16) == 16) {
                                    C8334t0 c8334t3 = this.f34928H;
                                    c8334t3.getClass();
                                    c8332s0M17455s2 = C8334t0.m17455s(c8334t3);
                                }
                                C8334t0 c8334t4 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                                this.f34928H = c8334t4;
                                if (c8332s0M17455s2 != null) {
                                    c8332s0M17455s2.m17454k(c8334t4);
                                    this.f34928H = c8332s0M17455s2.m17453g();
                                }
                                this.f34935c |= 16;
                            } else if (iM20185n == 40) {
                                this.f34935c |= 8;
                                this.f34939s = c10819e.m20182k();
                            } else if (iM20185n == 48) {
                                this.f34935c |= 32;
                                this.f34929L = c10819e.m20182k();
                            } else if (iM20185n == 58) {
                                int i11 = (c11 == true ? 1 : 0) & '@';
                                c11 = c11;
                                if (i11 != 64) {
                                    this.f34930M = new ArrayList();
                                    c11 = '@';
                                }
                                this.f34930M.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            } else if (iM20185n != 66) {
                                if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                                }
                            } else {
                                if ((this.f34935c & 64) == 64) {
                                    C8299e c8299e = this.f34931Q;
                                    c8299e.getClass();
                                    c8293cM17406j = C8299e.m17406j(c8299e);
                                }
                                C8299e c8299e2 = (C8299e) c10819e.m20178g(C8299e.f34960i2, c10823g);
                                this.f34931Q = c8299e2;
                                if (c8293cM17406j != null) {
                                    c8293cM17406j.m17400i(c8299e2);
                                    this.f34931Q = c8293cM17406j.m17399f();
                                }
                                this.f34935c |= 64;
                            }
                        } else {
                            this.f34935c |= 2;
                            this.f34937e = c10819e.m20182k();
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if (((c11 == true ? 1 : 0) & '@') == 64) {
                        this.f34930M = Collections.unmodifiableList(this.f34930M);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f34934b = c10815c.m20154e();
                    }
                    m20215n();
                    throw th2;
                }
            } catch (C10843t e2) {
                e2.f43168a = this;
                throw e2;
            } catch (IOException e11) {
                C10843t c10843t = new C10843t(e11.getMessage());
                c10843t.f43168a = this;
                throw c10843t;
            }
        }
        if (((c11 == true ? 1 : 0) & '@') == 64) {
            this.f34930M = Collections.unmodifiableList(this.f34930M);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f34934b = c10815c.m20154e();
        }
        m20215n();
    }
}
