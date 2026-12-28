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

/* JADX INFO: renamed from: pw.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C8321n extends AbstractC10835m {

    /* JADX INFO: renamed from: Q */
    public static final C8321n f35182Q;

    /* JADX INFO: renamed from: X */
    public static final C8287a f35183X = new C8287a(5);

    /* JADX INFO: renamed from: H */
    public List f35184H;

    /* JADX INFO: renamed from: L */
    public byte f35185L;

    /* JADX INFO: renamed from: M */
    public int f35186M;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35187b;

    /* JADX INFO: renamed from: c */
    public int f35188c;

    /* JADX INFO: renamed from: d */
    public int f35189d;

    /* JADX INFO: renamed from: e */
    public List f35190e;

    /* JADX INFO: renamed from: f */
    public List f35191f;

    /* JADX INFO: renamed from: s */
    public List f35192s;

    static {
        C8321n c8321n = new C8321n();
        f35182Q = c8321n;
        c8321n.f35189d = 6;
        List list = Collections.EMPTY_LIST;
        c8321n.f35190e = list;
        c8321n.f35191f = list;
        c8321n.f35192s = list;
        c8321n.f35184H = list;
    }

    public C8321n(C8319m c8319m) {
        super(c8319m);
        this.f35185L = (byte) -1;
        this.f35186M = -1;
        this.f35187b = c8319m.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35182Q;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35185L;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f35190e.size(); i11++) {
            if (!((C8292b1) this.f35190e.get(i11)).mo17391b()) {
                this.f35185L = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f35192s.size(); i12++) {
            if (!((C8317l) this.f35192s.get(i12)).mo17391b()) {
                this.f35185L = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f35184H.size(); i13++) {
            if (!((C8308h) this.f35184H.get(i13)).mo17391b()) {
                this.f35185L = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f35185L = (byte) 1;
            return true;
        }
        this.f35185L = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35186M;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35188c & 1) == 1 ? C1192c.m2864c(1, this.f35189d) : 0;
        for (int i12 = 0; i12 < this.f35190e.size(); i12++) {
            iM2864c += C1192c.m2866e(2, (AbstractC10811a) this.f35190e.get(i12));
        }
        for (int i13 = 0; i13 < this.f35184H.size(); i13++) {
            iM2864c += C1192c.m2866e(3, (AbstractC10811a) this.f35184H.get(i13));
        }
        int iM2865d = 0;
        for (int i14 = 0; i14 < this.f35191f.size(); i14++) {
            iM2865d += C1192c.m2865d(((Integer) this.f35191f.get(i14)).intValue());
        }
        int size = (this.f35191f.size() * 2) + iM2864c + iM2865d;
        for (int i15 = 0; i15 < this.f35192s.size(); i15++) {
            size += C1192c.m2866e(32, (AbstractC10811a) this.f35192s.get(i15));
        }
        int size2 = this.f35187b.size() + m20212j() + size;
        this.f35186M = size2;
        return size2;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8319m.m17431i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8319m c8319mM17431i = C8319m.m17431i();
        c8319mM17431i.m17433k(this);
        return c8319mM17431i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35188c & 1) == 1) {
            c1192c.m2887t(1, this.f35189d);
        }
        for (int i11 = 0; i11 < this.f35190e.size(); i11++) {
            c1192c.m2889v(2, (AbstractC10811a) this.f35190e.get(i11));
        }
        for (int i12 = 0; i12 < this.f35184H.size(); i12++) {
            c1192c.m2889v(3, (AbstractC10811a) this.f35184H.get(i12));
        }
        for (int i13 = 0; i13 < this.f35191f.size(); i13++) {
            c1192c.m2887t(31, ((Integer) this.f35191f.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f35192s.size(); i14++) {
            c1192c.m2889v(32, (AbstractC10811a) this.f35192s.get(i14));
        }
        c2023w5.m4721b(19000, c1192c);
        c1192c.m2892y(this.f35187b);
    }

    public C8321n() {
        this.f35185L = (byte) -1;
        this.f35186M = -1;
        this.f35187b = AbstractC10817d.f43128a;
    }

    public C8321n(C10819e c10819e, C10823g c10823g) {
        this.f35185L = (byte) -1;
        this.f35186M = -1;
        this.f35189d = 6;
        List list = Collections.EMPTY_LIST;
        this.f35190e = list;
        this.f35191f = list;
        this.f35192s = list;
        this.f35184H = list;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        int i11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f35188c |= 1;
                            this.f35189d = c10819e.m20182k();
                        } else if (iM20185n == 18) {
                            if ((i11 & 2) != 2) {
                                this.f35190e = new ArrayList();
                                i11 |= 2;
                            }
                            this.f35190e.add(c10819e.m20178g(C8292b1.f34926V1, c10823g));
                        } else if (iM20185n == 26) {
                            if ((i11 & 16) != 16) {
                                this.f35184H = new ArrayList();
                                i11 |= 16;
                            }
                            this.f35184H.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                        } else if (iM20185n == 248) {
                            if ((i11 & 4) != 4) {
                                this.f35191f = new ArrayList();
                                i11 |= 4;
                            }
                            this.f35191f.add(Integer.valueOf(c10819e.m20182k()));
                        } else if (iM20185n == 250) {
                            int iM20175d = c10819e.m20175d(c10819e.m20182k());
                            if ((i11 & 4) != 4 && c10819e.m20173b() > 0) {
                                this.f35191f = new ArrayList();
                                i11 |= 4;
                            }
                            while (c10819e.m20173b() > 0) {
                                this.f35191f.add(Integer.valueOf(c10819e.m20182k()));
                            }
                            c10819e.m20174c(iM20175d);
                        } else if (iM20185n != 258) {
                            if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                            }
                        } else {
                            if ((i11 & 8) != 8) {
                                this.f35192s = new ArrayList();
                                i11 |= 8;
                            }
                            this.f35192s.add(c10819e.m20178g(C8317l.f35159H, c10823g));
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if ((i11 & 2) == 2) {
                        this.f35190e = Collections.unmodifiableList(this.f35190e);
                    }
                    if ((i11 & 16) == 16) {
                        this.f35184H = Collections.unmodifiableList(this.f35184H);
                    }
                    if ((i11 & 4) == 4) {
                        this.f35191f = Collections.unmodifiableList(this.f35191f);
                    }
                    if ((i11 & 8) == 8) {
                        this.f35192s = Collections.unmodifiableList(this.f35192s);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f35187b = c10815c.m20154e();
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
        if ((i11 & 2) == 2) {
            this.f35190e = Collections.unmodifiableList(this.f35190e);
        }
        if ((i11 & 16) == 16) {
            this.f35184H = Collections.unmodifiableList(this.f35184H);
        }
        if ((i11 & 4) == 4) {
            this.f35191f = Collections.unmodifiableList(this.f35191f);
        }
        if ((i11 & 8) == 8) {
            this.f35192s = Collections.unmodifiableList(this.f35192s);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35187b = c10815c.m20154e();
        }
        m20215n();
    }
}
