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

/* JADX INFO: renamed from: pw.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8322n0 extends AbstractC10839p {

    /* JADX INFO: renamed from: e */
    public static final C8322n0 f35193e;

    /* JADX INFO: renamed from: f */
    public static final C8287a f35194f = new C8287a(14);

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35195a;

    /* JADX INFO: renamed from: b */
    public List f35196b;

    /* JADX INFO: renamed from: c */
    public byte f35197c;

    /* JADX INFO: renamed from: d */
    public int f35198d;

    static {
        C8322n0 c8322n0 = new C8322n0();
        f35193e = c8322n0;
        c8322n0.f35196b = Collections.EMPTY_LIST;
    }

    public C8322n0() {
        this.f35197c = (byte) -1;
        this.f35198d = -1;
        this.f35195a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35197c;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f35196b.size(); i11++) {
            if (!((C8320m0) this.f35196b.get(i11)).mo17391b()) {
                this.f35197c = (byte) 0;
                return false;
            }
        }
        this.f35197c = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35198d;
        if (i11 != -1) {
            return i11;
        }
        int iM2866e = 0;
        for (int i12 = 0; i12 < this.f35196b.size(); i12++) {
            iM2866e += C1192c.m2866e(1, (AbstractC10811a) this.f35196b.get(i12));
        }
        int size = this.f35195a.size() + iM2866e;
        this.f35198d = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C8323o c8323o = new C8323o(1);
        c8323o.f35201d = Collections.EMPTY_LIST;
        return c8323o;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8323o c8323o = new C8323o(1);
        c8323o.f35201d = Collections.EMPTY_LIST;
        c8323o.m17439n(this);
        return c8323o;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        for (int i11 = 0; i11 < this.f35196b.size(); i11++) {
            c1192c.m2889v(1, (AbstractC10811a) this.f35196b.get(i11));
        }
        c1192c.m2892y(this.f35195a);
    }

    public C8322n0(C8323o c8323o) {
        this.f35197c = (byte) -1;
        this.f35198d = -1;
        this.f35195a = c8323o.f43155a;
    }

    public C8322n0(C10819e c10819e, C10823g c10823g) {
        this.f35197c = (byte) -1;
        this.f35198d = -1;
        this.f35196b = Collections.EMPTY_LIST;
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
                                    this.f35196b = new ArrayList();
                                    z11 = true;
                                }
                                this.f35196b.add(c10819e.m20178g(C8320m0.f35174L, c10823g));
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
                    this.f35196b = Collections.unmodifiableList(this.f35196b);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35195a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f35196b = Collections.unmodifiableList(this.f35196b);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35195a = c10815c.m20154e();
        }
    }
}
