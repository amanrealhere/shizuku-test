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

/* JADX INFO: renamed from: pw.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C8339w extends AbstractC10835m {

    /* JADX INFO: renamed from: H */
    public static final C8339w f35311H;

    /* JADX INFO: renamed from: L */
    public static final C8287a f35312L = new C8287a(8);

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35313b;

    /* JADX INFO: renamed from: c */
    public int f35314c;

    /* JADX INFO: renamed from: d */
    public int f35315d;

    /* JADX INFO: renamed from: e */
    public List f35316e;

    /* JADX INFO: renamed from: f */
    public byte f35317f;

    /* JADX INFO: renamed from: s */
    public int f35318s;

    static {
        C8339w c8339w = new C8339w();
        f35311H = c8339w;
        c8339w.f35315d = 0;
        c8339w.f35316e = Collections.EMPTY_LIST;
    }

    public C8339w(C8337v c8337v) {
        super(c8337v);
        this.f35317f = (byte) -1;
        this.f35318s = -1;
        this.f35313b = c8337v.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35311H;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35317f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f35316e.size(); i11++) {
            if (!((C8308h) this.f35316e.get(i11)).mo17391b()) {
                this.f35317f = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f35317f = (byte) 1;
            return true;
        }
        this.f35317f = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35318s;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35314c & 1) == 1 ? C1192c.m2864c(1, this.f35315d) : 0;
        for (int i12 = 0; i12 < this.f35316e.size(); i12++) {
            iM2864c += C1192c.m2866e(2, (AbstractC10811a) this.f35316e.get(i12));
        }
        int size = this.f35313b.size() + m20212j() + iM2864c;
        this.f35318s = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C8337v c8337v = new C8337v();
        c8337v.f35294f = Collections.EMPTY_LIST;
        return c8337v;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8337v c8337v = new C8337v();
        c8337v.f35294f = Collections.EMPTY_LIST;
        c8337v.m17463i(this);
        return c8337v;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35314c & 1) == 1) {
            c1192c.m2887t(1, this.f35315d);
        }
        for (int i11 = 0; i11 < this.f35316e.size(); i11++) {
            c1192c.m2889v(2, (AbstractC10811a) this.f35316e.get(i11));
        }
        c2023w5.m4721b(200, c1192c);
        c1192c.m2892y(this.f35313b);
    }

    public C8339w() {
        this.f35317f = (byte) -1;
        this.f35318s = -1;
        this.f35313b = AbstractC10817d.f43128a;
    }

    public C8339w(C10819e c10819e, C10823g c10823g) {
        this.f35317f = (byte) -1;
        this.f35318s = -1;
        boolean z9 = false;
        this.f35315d = 0;
        this.f35316e = Collections.EMPTY_LIST;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        char c11 = 0;
        while (!z9) {
            try {
                try {
                    try {
                        int iM20185n = c10819e.m20185n();
                        if (iM20185n != 0) {
                            if (iM20185n == 8) {
                                this.f35314c |= 1;
                                this.f35315d = c10819e.m20182k();
                            } else if (iM20185n != 18) {
                                if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                                }
                            } else {
                                if ((c11 & 2) != 2) {
                                    this.f35316e = new ArrayList();
                                    c11 = 2;
                                }
                                this.f35316e.add(c10819e.m20178g(C8308h.f35028H, c10823g));
                            }
                        }
                        z9 = true;
                    } catch (IOException e2) {
                        C10843t c10843t = new C10843t(e2.getMessage());
                        c10843t.f43168a = this;
                        throw c10843t;
                    }
                } catch (C10843t e11) {
                    e11.f43168a = this;
                    throw e11;
                }
            } catch (Throwable th2) {
                if ((c11 & 2) == 2) {
                    this.f35316e = Collections.unmodifiableList(this.f35316e);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35313b = c10815c.m20154e();
                }
                m20215n();
                throw th2;
            }
        }
        if ((c11 & 2) == 2) {
            this.f35316e = Collections.unmodifiableList(this.f35316e);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35313b = c10815c.m20154e();
        }
        m20215n();
    }
}
