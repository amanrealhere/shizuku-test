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

/* JADX INFO: renamed from: pw.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C8325p extends AbstractC10839p {

    /* JADX INFO: renamed from: e */
    public static final C8325p f35208e;

    /* JADX INFO: renamed from: f */
    public static final C8287a f35209f = new C8287a(6);

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35210a;

    /* JADX INFO: renamed from: b */
    public List f35211b;

    /* JADX INFO: renamed from: c */
    public byte f35212c;

    /* JADX INFO: renamed from: d */
    public int f35213d;

    static {
        C8325p c8325p = new C8325p();
        f35208e = c8325p;
        c8325p.f35211b = Collections.EMPTY_LIST;
    }

    public C8325p() {
        this.f35212c = (byte) -1;
        this.f35213d = -1;
        this.f35210a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35212c;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f35211b.size(); i11++) {
            if (!((C8335u) this.f35211b.get(i11)).mo17391b()) {
                this.f35212c = (byte) 0;
                return false;
            }
        }
        this.f35212c = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35213d;
        if (i11 != -1) {
            return i11;
        }
        int iM2866e = 0;
        for (int i12 = 0; i12 < this.f35211b.size(); i12++) {
            iM2866e += C1192c.m2866e(1, (AbstractC10811a) this.f35211b.get(i12));
        }
        int size = this.f35210a.size() + iM2866e;
        this.f35213d = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C8323o c8323o = new C8323o(0);
        c8323o.f35201d = Collections.EMPTY_LIST;
        return c8323o;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8323o c8323o = new C8323o(0);
        c8323o.f35201d = Collections.EMPTY_LIST;
        c8323o.m17438m(this);
        return c8323o;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        for (int i11 = 0; i11 < this.f35211b.size(); i11++) {
            c1192c.m2889v(1, (AbstractC10811a) this.f35211b.get(i11));
        }
        c1192c.m2892y(this.f35210a);
    }

    /* JADX INFO: renamed from: i */
    public final C8323o m17442i() {
        C8323o c8323o = new C8323o(0);
        c8323o.f35201d = Collections.EMPTY_LIST;
        c8323o.m17438m(this);
        return c8323o;
    }

    public C8325p(C8323o c8323o) {
        this.f35212c = (byte) -1;
        this.f35213d = -1;
        this.f35210a = c8323o.f43155a;
    }

    public C8325p(C10819e c10819e, C10823g c10823g) {
        this.f35212c = (byte) -1;
        this.f35213d = -1;
        this.f35211b = Collections.EMPTY_LIST;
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
                            if (iM20185n != 10) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                if (!z11) {
                                    this.f35211b = new ArrayList();
                                    z11 = true;
                                }
                                this.f35211b.add(c10819e.m20178g(C8335u.f35271Q, c10823g));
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
                if (z11) {
                    this.f35211b = Collections.unmodifiableList(this.f35211b);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35210a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f35211b = Collections.unmodifiableList(this.f35211b);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35210a = c10815c.m20154e();
        }
    }
}
