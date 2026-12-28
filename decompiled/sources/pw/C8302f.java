package pw;

import java.io.IOException;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C8302f extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8287a f34982H = new C8287a(1);

    /* JADX INFO: renamed from: s */
    public static final C8302f f34983s;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f34984a;

    /* JADX INFO: renamed from: b */
    public int f34985b;

    /* JADX INFO: renamed from: c */
    public int f34986c;

    /* JADX INFO: renamed from: d */
    public C8299e f34987d;

    /* JADX INFO: renamed from: e */
    public byte f34988e;

    /* JADX INFO: renamed from: f */
    public int f34989f;

    static {
        C8302f c8302f = new C8302f();
        f34983s = c8302f;
        c8302f.f34986c = 0;
        c8302f.f34987d = C8299e.f34959h2;
    }

    public C8302f() {
        this.f34988e = (byte) -1;
        this.f34989f = -1;
        this.f34984a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f34988e;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        int i11 = this.f34985b;
        if ((i11 & 1) != 1) {
            this.f34988e = (byte) 0;
            return false;
        }
        if ((i11 & 2) != 2) {
            this.f34988e = (byte) 0;
            return false;
        }
        if (this.f34987d.mo17391b()) {
            this.f34988e = (byte) 1;
            return true;
        }
        this.f34988e = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f34989f;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f34985b & 1) == 1 ? C1192c.m2864c(1, this.f34986c) : 0;
        if ((this.f34985b & 2) == 2) {
            iM2864c += C1192c.m2866e(2, this.f34987d);
        }
        int size = this.f34984a.size() + iM2864c;
        this.f34989f = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C8290b c8290b = new C8290b(0);
        c8290b.f34900e = C8299e.f34959h2;
        return c8290b;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8290b c8290b = new C8290b(0);
        c8290b.f34900e = C8299e.f34959h2;
        c8290b.m17388i(this);
        return c8290b;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f34985b & 1) == 1) {
            c1192c.m2887t(1, this.f34986c);
        }
        if ((this.f34985b & 2) == 2) {
            c1192c.m2889v(2, this.f34987d);
        }
        c1192c.m2892y(this.f34984a);
    }

    public C8302f(C8290b c8290b) {
        this.f34988e = (byte) -1;
        this.f34989f = -1;
        this.f34984a = c8290b.f43155a;
    }

    public C8302f(C10819e c10819e, C10823g c10823g) {
        C8293c c8293cM17406j;
        this.f34988e = (byte) -1;
        this.f34989f = -1;
        boolean z9 = false;
        this.f34986c = 0;
        this.f34987d = C8299e.f34959h2;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        while (!z9) {
            try {
                try {
                    try {
                        int iM20185n = c10819e.m20185n();
                        if (iM20185n != 0) {
                            if (iM20185n == 8) {
                                this.f34985b |= 1;
                                this.f34986c = c10819e.m20182k();
                            } else if (iM20185n != 18) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                if ((this.f34985b & 2) == 2) {
                                    C8299e c8299e = this.f34987d;
                                    c8299e.getClass();
                                    c8293cM17406j = C8299e.m17406j(c8299e);
                                } else {
                                    c8293cM17406j = null;
                                }
                                C8299e c8299e2 = (C8299e) c10819e.m20178g(C8299e.f34960i2, c10823g);
                                this.f34987d = c8299e2;
                                if (c8293cM17406j != null) {
                                    c8293cM17406j.m17400i(c8299e2);
                                    this.f34987d = c8293cM17406j.m17399f();
                                }
                                this.f34985b |= 2;
                            }
                        }
                        z9 = true;
                    } catch (C10843t e2) {
                        e2.f43168a = this;
                        throw e2;
                    }
                } catch (IOException e11) {
                    C10843t c10843t = new C10843t(e11.getMessage());
                    c10843t.f43168a = this;
                    throw c10843t;
                }
            } catch (Throwable th2) {
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f34984a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f34984a = c10815c.m20154e();
        }
    }
}
