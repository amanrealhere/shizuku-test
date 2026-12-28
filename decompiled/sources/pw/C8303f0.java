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

/* JADX INFO: renamed from: pw.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8303f0 extends AbstractC10835m {

    /* JADX INFO: renamed from: Q */
    public static final C8303f0 f34990Q;

    /* JADX INFO: renamed from: X */
    public static final C8287a f34991X = new C8287a(11);

    /* JADX INFO: renamed from: H */
    public C8307g1 f34992H;

    /* JADX INFO: renamed from: L */
    public byte f34993L;

    /* JADX INFO: renamed from: M */
    public int f34994M;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f34995b;

    /* JADX INFO: renamed from: c */
    public int f34996c;

    /* JADX INFO: renamed from: d */
    public List f34997d;

    /* JADX INFO: renamed from: e */
    public List f34998e;

    /* JADX INFO: renamed from: f */
    public List f34999f;

    /* JADX INFO: renamed from: s */
    public C8346z0 f35000s;

    static {
        C8303f0 c8303f0 = new C8303f0();
        f34990Q = c8303f0;
        List list = Collections.EMPTY_LIST;
        c8303f0.f34997d = list;
        c8303f0.f34998e = list;
        c8303f0.f34999f = list;
        c8303f0.f35000s = C8346z0.f35362s;
        c8303f0.f34992H = C8307g1.f35022e;
    }

    public C8303f0(C8300e0 c8300e0) {
        super(c8300e0);
        this.f34993L = (byte) -1;
        this.f34994M = -1;
        this.f34995b = c8300e0.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f34990Q;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f34993L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f34997d.size(); i11++) {
            if (!((C8291b0) this.f34997d.get(i11)).mo17391b()) {
                this.f34993L = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f34998e.size(); i12++) {
            if (!((C8314j0) this.f34998e.get(i12)).mo17391b()) {
                this.f34993L = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f34999f.size(); i13++) {
            if (!((C8338v0) this.f34999f.get(i13)).mo17391b()) {
                this.f34993L = (byte) 0;
                return false;
            }
        }
        if ((this.f34996c & 1) == 1 && !this.f35000s.mo17391b()) {
            this.f34993L = (byte) 0;
            return false;
        }
        if (m20211i()) {
            this.f34993L = (byte) 1;
            return true;
        }
        this.f34993L = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f34994M;
        if (i11 != -1) {
            return i11;
        }
        int iM2866e = 0;
        for (int i12 = 0; i12 < this.f34997d.size(); i12++) {
            iM2866e += C1192c.m2866e(3, (AbstractC10811a) this.f34997d.get(i12));
        }
        for (int i13 = 0; i13 < this.f34998e.size(); i13++) {
            iM2866e += C1192c.m2866e(4, (AbstractC10811a) this.f34998e.get(i13));
        }
        for (int i14 = 0; i14 < this.f34999f.size(); i14++) {
            iM2866e += C1192c.m2866e(5, (AbstractC10811a) this.f34999f.get(i14));
        }
        if ((this.f34996c & 1) == 1) {
            iM2866e += C1192c.m2866e(30, this.f35000s);
        }
        if ((this.f34996c & 2) == 2) {
            iM2866e += C1192c.m2866e(32, this.f34992H);
        }
        int size = this.f34995b.size() + m20212j() + iM2866e;
        this.f34994M = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8300e0.m17408i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8300e0 c8300e0M17408i = C8300e0.m17408i();
        c8300e0M17408i.m17410k(this);
        return c8300e0M17408i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        for (int i11 = 0; i11 < this.f34997d.size(); i11++) {
            c1192c.m2889v(3, (AbstractC10811a) this.f34997d.get(i11));
        }
        for (int i12 = 0; i12 < this.f34998e.size(); i12++) {
            c1192c.m2889v(4, (AbstractC10811a) this.f34998e.get(i12));
        }
        for (int i13 = 0; i13 < this.f34999f.size(); i13++) {
            c1192c.m2889v(5, (AbstractC10811a) this.f34999f.get(i13));
        }
        if ((this.f34996c & 1) == 1) {
            c1192c.m2889v(30, this.f35000s);
        }
        if ((this.f34996c & 2) == 2) {
            c1192c.m2889v(32, this.f34992H);
        }
        c2023w5.m4721b(200, c1192c);
        c1192c.m2892y(this.f34995b);
    }

    public C8303f0() {
        this.f34993L = (byte) -1;
        this.f34994M = -1;
        this.f34995b = AbstractC10817d.f43128a;
    }

    public C8303f0(C10819e c10819e, C10823g c10823g) {
        this.f34993L = (byte) -1;
        this.f34994M = -1;
        List list = Collections.EMPTY_LIST;
        this.f34997d = list;
        this.f34998e = list;
        this.f34999f = list;
        this.f35000s = C8346z0.f35362s;
        this.f34992H = C8307g1.f35022e;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        int i11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 26) {
                            int i12 = (i11 == true ? 1 : 0) & 1;
                            i11 = i11;
                            if (i12 != 1) {
                                this.f34997d = new ArrayList();
                                i11 = (i11 == true ? 1 : 0) | 1;
                            }
                            this.f34997d.add(c10819e.m20178g(C8291b0.f34902r2, c10823g));
                        } else if (iM20185n == 34) {
                            int i13 = (i11 == true ? 1 : 0) & 2;
                            i11 = i11;
                            if (i13 != 2) {
                                this.f34998e = new ArrayList();
                                i11 = (i11 == true ? 1 : 0) | 2;
                            }
                            this.f34998e.add(c10819e.m20178g(C8314j0.f35094v2, c10823g));
                        } else if (iM20185n != 42) {
                            C8323o c8323o = null;
                            C8305g c8305gM17470i = null;
                            if (iM20185n == 242) {
                                if ((this.f34996c & 1) == 1) {
                                    C8346z0 c8346z0 = this.f35000s;
                                    c8346z0.getClass();
                                    c8305gM17470i = C8346z0.m17470i(c8346z0);
                                }
                                C8346z0 c8346z1 = (C8346z0) c10819e.m20178g(C8346z0.f35361H, c10823g);
                                this.f35000s = c8346z1;
                                if (c8305gM17470i != null) {
                                    c8305gM17470i.m17415m(c8346z1);
                                    this.f35000s = c8305gM17470i.m17413g();
                                }
                                this.f34996c |= 1;
                            } else if (iM20185n != 258) {
                                if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                                }
                            } else {
                                if ((this.f34996c & 2) == 2) {
                                    C8307g1 c8307g1 = this.f34992H;
                                    c8307g1.getClass();
                                    c8323o = new C8323o(2);
                                    c8323o.f35201d = Collections.EMPTY_LIST;
                                    c8323o.m17441p(c8307g1);
                                }
                                C8307g1 c8307g2 = (C8307g1) c10819e.m20178g(C8307g1.f35023f, c10823g);
                                this.f34992H = c8307g2;
                                if (c8323o != null) {
                                    c8323o.m17441p(c8307g2);
                                    this.f34992H = c8323o.m17437k();
                                }
                                this.f34996c |= 2;
                            }
                        } else {
                            int i14 = (i11 == true ? 1 : 0) & 4;
                            i11 = i11;
                            if (i14 != 4) {
                                this.f34999f = new ArrayList();
                                i11 = (i11 == true ? 1 : 0) | 4;
                            }
                            this.f34999f.add(c10819e.m20178g(C8338v0.f35296i2, c10823g));
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if (((i11 == true ? 1 : 0) & 1) == 1) {
                        this.f34997d = Collections.unmodifiableList(this.f34997d);
                    }
                    if (((i11 == true ? 1 : 0) & 2) == 2) {
                        this.f34998e = Collections.unmodifiableList(this.f34998e);
                    }
                    if (((i11 == true ? 1 : 0) & 4) == 4) {
                        this.f34999f = Collections.unmodifiableList(this.f34999f);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f34995b = c10815c.m20154e();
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
        if (((i11 == true ? 1 : 0) & 1) == 1) {
            this.f34997d = Collections.unmodifiableList(this.f34997d);
        }
        if (((i11 == true ? 1 : 0) & 2) == 2) {
            this.f34998e = Collections.unmodifiableList(this.f34998e);
        }
        if (((i11 == true ? 1 : 0) & 4) == 4) {
            this.f34999f = Collections.unmodifiableList(this.f34999f);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f34995b = c10815c.m20154e();
        }
        m20215n();
    }
}
