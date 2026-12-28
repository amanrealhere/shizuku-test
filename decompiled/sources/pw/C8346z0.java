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

/* JADX INFO: renamed from: pw.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8346z0 extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8287a f35361H = new C8287a(21);

    /* JADX INFO: renamed from: s */
    public static final C8346z0 f35362s;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35363a;

    /* JADX INFO: renamed from: b */
    public int f35364b;

    /* JADX INFO: renamed from: c */
    public List f35365c;

    /* JADX INFO: renamed from: d */
    public int f35366d;

    /* JADX INFO: renamed from: e */
    public byte f35367e;

    /* JADX INFO: renamed from: f */
    public int f35368f;

    static {
        C8346z0 c8346z0 = new C8346z0();
        f35362s = c8346z0;
        c8346z0.f35365c = Collections.EMPTY_LIST;
        c8346z0.f35366d = -1;
    }

    public C8346z0() {
        this.f35367e = (byte) -1;
        this.f35368f = -1;
        this.f35363a = AbstractC10817d.f43128a;
    }

    /* JADX INFO: renamed from: i */
    public static C8305g m17470i(C8346z0 c8346z0) {
        C8305g c8305gM17411i = C8305g.m17411i();
        c8305gM17411i.m17415m(c8346z0);
        return c8305gM17411i;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35367e;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f35365c.size(); i11++) {
            if (!((C8334t0) this.f35365c.get(i11)).mo17391b()) {
                this.f35367e = (byte) 0;
                return false;
            }
        }
        this.f35367e = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35368f;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = 0;
        for (int i12 = 0; i12 < this.f35365c.size(); i12++) {
            iM2864c += C1192c.m2866e(1, (AbstractC10811a) this.f35365c.get(i12));
        }
        if ((this.f35364b & 1) == 1) {
            iM2864c += C1192c.m2864c(2, this.f35366d);
        }
        int size = this.f35363a.size() + iM2864c;
        this.f35368f = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8305g.m17411i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        return m17470i(this);
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        for (int i11 = 0; i11 < this.f35365c.size(); i11++) {
            c1192c.m2889v(1, (AbstractC10811a) this.f35365c.get(i11));
        }
        if ((this.f35364b & 1) == 1) {
            c1192c.m2887t(2, this.f35366d);
        }
        c1192c.m2892y(this.f35363a);
    }

    public C8346z0(C8305g c8305g) {
        this.f35367e = (byte) -1;
        this.f35368f = -1;
        this.f35363a = c8305g.f43155a;
    }

    public C8346z0(C10819e c10819e, C10823g c10823g) {
        this.f35367e = (byte) -1;
        this.f35368f = -1;
        this.f35365c = Collections.EMPTY_LIST;
        this.f35366d = -1;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        boolean z11 = false;
        while (!z9) {
            try {
                try {
                    try {
                        int iM20185n = c10819e.m20185n();
                        if (iM20185n != 0) {
                            if (iM20185n == 10) {
                                if (!z11) {
                                    this.f35365c = new ArrayList();
                                    z11 = true;
                                }
                                this.f35365c.add(c10819e.m20178g(C8334t0.f35251m2, c10823g));
                            } else if (iM20185n != 16) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                this.f35364b |= 1;
                                this.f35366d = c10819e.m20182k();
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
                if (z11) {
                    this.f35365c = Collections.unmodifiableList(this.f35365c);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35363a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f35365c = Collections.unmodifiableList(this.f35365c);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35363a = c10815c.m20154e();
        }
    }
}
