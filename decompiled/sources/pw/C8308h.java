package pw;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p036bq.C1192c;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8308h extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8287a f35028H = new C8287a(0);

    /* JADX INFO: renamed from: s */
    public static final C8308h f35029s;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35030a;

    /* JADX INFO: renamed from: b */
    public int f35031b;

    /* JADX INFO: renamed from: c */
    public int f35032c;

    /* JADX INFO: renamed from: d */
    public List f35033d;

    /* JADX INFO: renamed from: e */
    public byte f35034e;

    /* JADX INFO: renamed from: f */
    public int f35035f;

    static {
        C8308h c8308h = new C8308h();
        f35029s = c8308h;
        c8308h.f35032c = 0;
        c8308h.f35033d = Collections.EMPTY_LIST;
    }

    public C8308h() {
        this.f35034e = (byte) -1;
        this.f35035f = -1;
        this.f35030a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35034e;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f35031b & 1) != 1) {
            this.f35034e = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f35033d.size(); i11++) {
            if (!((C8302f) this.f35033d.get(i11)).mo17391b()) {
                this.f35034e = (byte) 0;
                return false;
            }
        }
        this.f35034e = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35035f;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35031b & 1) == 1 ? C1192c.m2864c(1, this.f35032c) : 0;
        for (int i12 = 0; i12 < this.f35033d.size(); i12++) {
            iM2864c += C1192c.m2866e(2, (AbstractC10811a) this.f35033d.get(i12));
        }
        int size = this.f35030a.size() + iM2864c;
        this.f35035f = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C8305g c8305g = new C8305g(0);
        c8305g.f35015d = Collections.EMPTY_LIST;
        return c8305g;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8305g c8305g = new C8305g(0);
        c8305g.f35015d = Collections.EMPTY_LIST;
        c8305g.m17414k(this);
        return c8305g;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f35031b & 1) == 1) {
            c1192c.m2887t(1, this.f35032c);
        }
        for (int i11 = 0; i11 < this.f35033d.size(); i11++) {
            c1192c.m2889v(2, (AbstractC10811a) this.f35033d.get(i11));
        }
        c1192c.m2892y(this.f35030a);
    }

    public C8308h(C8305g c8305g) {
        this.f35034e = (byte) -1;
        this.f35035f = -1;
        this.f35030a = c8305g.f43155a;
    }

    public C8308h(C10819e c10819e, C10823g c10823g) {
        this.f35034e = (byte) -1;
        this.f35035f = -1;
        boolean z9 = false;
        this.f35032c = 0;
        this.f35033d = Collections.EMPTY_LIST;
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
                                this.f35031b |= 1;
                                this.f35032c = c10819e.m20182k();
                            } else if (iM20185n != 18) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                if ((c11 & 2) != 2) {
                                    this.f35033d = new ArrayList();
                                    c11 = 2;
                                }
                                this.f35033d.add(c10819e.m20178g(C8302f.f34982H, c10823g));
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
                    this.f35033d = Collections.unmodifiableList(this.f35033d);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35030a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        if ((c11 & 2) == 2) {
            this.f35033d = Collections.unmodifiableList(this.f35033d);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35030a = c10815c.m20154e();
        }
    }
}
