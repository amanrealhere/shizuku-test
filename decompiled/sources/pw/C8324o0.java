package pw;

import java.io.IOException;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10843t;
import p511vw.C10844u;
import p511vw.C10846w;
import p511vw.InterfaceC10845v;

/* JADX INFO: renamed from: pw.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8324o0 extends AbstractC10839p {

    /* JADX INFO: renamed from: e */
    public static final C8324o0 f35202e;

    /* JADX INFO: renamed from: f */
    public static final C8287a f35203f = new C8287a(16);

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35204a;

    /* JADX INFO: renamed from: b */
    public InterfaceC10845v f35205b;

    /* JADX INFO: renamed from: c */
    public byte f35206c;

    /* JADX INFO: renamed from: d */
    public int f35207d;

    static {
        C8324o0 c8324o0 = new C8324o0();
        f35202e = c8324o0;
        c8324o0.f35205b = C10844u.f43169b;
    }

    public C8324o0() {
        this.f35206c = (byte) -1;
        this.f35207d = -1;
        this.f35204a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        if (this.f35206c == 1) {
            return true;
        }
        this.f35206c = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35207d;
        if (i11 != -1) {
            return i11;
        }
        int size = 0;
        for (int i12 = 0; i12 < this.f35205b.size(); i12++) {
            AbstractC10817d abstractC10817dMo20195o = this.f35205b.mo20195o(i12);
            size += abstractC10817dMo20195o.size() + C1192c.m2868h(abstractC10817dMo20195o.size());
        }
        int size2 = this.f35204a.size() + this.f35205b.size() + size;
        this.f35207d = size2;
        return size2;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C8323o c8323o = new C8323o(3);
        c8323o.f35201d = C10844u.f43169b;
        return c8323o;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8323o c8323o = new C8323o(3);
        c8323o.f35201d = C10844u.f43169b;
        c8323o.m17440o(this);
        return c8323o;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        for (int i11 = 0; i11 < this.f35205b.size(); i11++) {
            AbstractC10817d abstractC10817dMo20195o = this.f35205b.mo20195o(i11);
            c1192c.m2876E(1, 2);
            c1192c.m2874C(abstractC10817dMo20195o.size());
            c1192c.m2892y(abstractC10817dMo20195o);
        }
        c1192c.m2892y(this.f35204a);
    }

    public C8324o0(C8323o c8323o) {
        this.f35206c = (byte) -1;
        this.f35207d = -1;
        this.f35204a = c8323o.f43155a;
    }

    public C8324o0(C10819e c10819e) {
        this.f35206c = (byte) -1;
        this.f35207d = -1;
        this.f35205b = C10844u.f43169b;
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
                                C10846w c10846wM20176e = c10819e.m20176e();
                                if (!z11) {
                                    this.f35205b = new C10844u();
                                    z11 = true;
                                }
                                this.f35205b.mo20194i(c10846wM20176e);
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
                    this.f35205b = this.f35205b.mo20193d();
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35204a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        if (z11) {
            this.f35205b = this.f35205b.mo20193d();
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35204a = c10815c.m20154e();
        }
    }
}
