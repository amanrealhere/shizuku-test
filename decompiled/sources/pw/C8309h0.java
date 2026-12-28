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
import p511vw.C10844u;

/* JADX INFO: renamed from: pw.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8309h0 extends AbstractC10835m {

    /* JADX INFO: renamed from: M */
    public static final C8309h0 f35036M;

    /* JADX INFO: renamed from: Q */
    public static final C8287a f35037Q = new C8287a(12);

    /* JADX INFO: renamed from: H */
    public byte f35038H;

    /* JADX INFO: renamed from: L */
    public int f35039L;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35040b;

    /* JADX INFO: renamed from: c */
    public int f35041c;

    /* JADX INFO: renamed from: d */
    public C8324o0 f35042d;

    /* JADX INFO: renamed from: e */
    public C8322n0 f35043e;

    /* JADX INFO: renamed from: f */
    public C8303f0 f35044f;

    /* JADX INFO: renamed from: s */
    public List f35045s;

    static {
        C8309h0 c8309h0 = new C8309h0();
        f35036M = c8309h0;
        c8309h0.f35042d = C8324o0.f35202e;
        c8309h0.f35043e = C8322n0.f35193e;
        c8309h0.f35044f = C8303f0.f34990Q;
        c8309h0.f35045s = Collections.EMPTY_LIST;
    }

    public C8309h0(C8306g0 c8306g0) {
        super(c8306g0);
        this.f35038H = (byte) -1;
        this.f35039L = -1;
        this.f35040b = c8306g0.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35036M;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35038H;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f35041c & 2) == 2 && !this.f35043e.mo17391b()) {
            this.f35038H = (byte) 0;
            return false;
        }
        if ((this.f35041c & 4) == 4 && !this.f35044f.mo17391b()) {
            this.f35038H = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f35045s.size(); i11++) {
            if (!((C8315k) this.f35045s.get(i11)).mo17391b()) {
                this.f35038H = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f35038H = (byte) 1;
            return true;
        }
        this.f35038H = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35039L;
        if (i11 != -1) {
            return i11;
        }
        int iM2866e = (this.f35041c & 1) == 1 ? C1192c.m2866e(1, this.f35042d) : 0;
        if ((this.f35041c & 2) == 2) {
            iM2866e += C1192c.m2866e(2, this.f35043e);
        }
        if ((this.f35041c & 4) == 4) {
            iM2866e += C1192c.m2866e(3, this.f35044f);
        }
        for (int i12 = 0; i12 < this.f35045s.size(); i12++) {
            iM2866e += C1192c.m2866e(4, (AbstractC10811a) this.f35045s.get(i12));
        }
        int size = this.f35040b.size() + m20212j() + iM2866e;
        this.f35039L = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8306g0.m17416i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8306g0 c8306g0M17416i = C8306g0.m17416i();
        c8306g0M17416i.m17418k(this);
        return c8306g0M17416i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35041c & 1) == 1) {
            c1192c.m2889v(1, this.f35042d);
        }
        if ((this.f35041c & 2) == 2) {
            c1192c.m2889v(2, this.f35043e);
        }
        if ((this.f35041c & 4) == 4) {
            c1192c.m2889v(3, this.f35044f);
        }
        for (int i11 = 0; i11 < this.f35045s.size(); i11++) {
            c1192c.m2889v(4, (AbstractC10811a) this.f35045s.get(i11));
        }
        c2023w5.m4721b(200, c1192c);
        c1192c.m2892y(this.f35040b);
    }

    public C8309h0() {
        this.f35038H = (byte) -1;
        this.f35039L = -1;
        this.f35040b = AbstractC10817d.f43128a;
    }

    public C8309h0(C10819e c10819e, C10823g c10823g) {
        this.f35038H = (byte) -1;
        this.f35039L = -1;
        this.f35042d = C8324o0.f35202e;
        this.f35043e = C8322n0.f35193e;
        this.f35044f = C8303f0.f34990Q;
        this.f35045s = Collections.EMPTY_LIST;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        char c11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        C8300e0 c8300e0M17408i = null;
                        C8323o c8323o = null;
                        C8323o c8323o2 = null;
                        if (iM20185n == 10) {
                            if ((this.f35041c & 1) == 1) {
                                C8324o0 c8324o0 = this.f35042d;
                                c8324o0.getClass();
                                c8323o = new C8323o(3);
                                c8323o.f35201d = C10844u.f43169b;
                                c8323o.m17440o(c8324o0);
                            }
                            C8324o0 c8324o1 = (C8324o0) c10819e.m20178g(C8324o0.f35203f, c10823g);
                            this.f35042d = c8324o1;
                            if (c8323o != null) {
                                c8323o.m17440o(c8324o1);
                                this.f35042d = c8323o.m17436i();
                            }
                            this.f35041c |= 1;
                        } else if (iM20185n == 18) {
                            if ((this.f35041c & 2) == 2) {
                                C8322n0 c8322n0 = this.f35043e;
                                c8322n0.getClass();
                                c8323o2 = new C8323o(1);
                                c8323o2.f35201d = Collections.EMPTY_LIST;
                                c8323o2.m17439n(c8322n0);
                            }
                            C8322n0 c8322n1 = (C8322n0) c10819e.m20178g(C8322n0.f35194f, c10823g);
                            this.f35043e = c8322n1;
                            if (c8323o2 != null) {
                                c8323o2.m17439n(c8322n1);
                                this.f35043e = c8323o2.m17435g();
                            }
                            this.f35041c |= 2;
                        } else if (iM20185n == 26) {
                            if ((this.f35041c & 4) == 4) {
                                C8303f0 c8303f0 = this.f35044f;
                                c8303f0.getClass();
                                c8300e0M17408i = C8300e0.m17408i();
                                c8300e0M17408i.m17410k(c8303f0);
                            }
                            C8303f0 c8303f1 = (C8303f0) c10819e.m20178g(C8303f0.f34991X, c10823g);
                            this.f35044f = c8303f1;
                            if (c8300e0M17408i != null) {
                                c8300e0M17408i.m17410k(c8303f1);
                                this.f35044f = c8300e0M17408i.m17409g();
                            }
                            this.f35041c |= 4;
                        } else if (iM20185n != 34) {
                            if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                            }
                        } else {
                            int i11 = (c11 == true ? 1 : 0) & '\b';
                            c11 = c11;
                            if (i11 != 8) {
                                this.f35045s = new ArrayList();
                                c11 = '\b';
                            }
                            this.f35045s.add(c10819e.m20178g(C8315k.f35123z2, c10823g));
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if (((c11 == true ? 1 : 0) & '\b') == 8) {
                        this.f35045s = Collections.unmodifiableList(this.f35045s);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f35040b = c10815c.m20154e();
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
        if (((c11 == true ? 1 : 0) & '\b') == 8) {
            this.f35045s = Collections.unmodifiableList(this.f35045s);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35040b = c10815c.m20154e();
        }
        m20215n();
    }
}
