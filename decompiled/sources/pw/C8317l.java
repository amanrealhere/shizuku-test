package pw;

import java.io.IOException;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10843t;
import p511vw.C10846w;

/* JADX INFO: renamed from: pw.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C8317l extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8287a f35159H = new C8287a(4);

    /* JADX INFO: renamed from: s */
    public static final C8317l f35160s;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35161a;

    /* JADX INFO: renamed from: b */
    public int f35162b;

    /* JADX INFO: renamed from: c */
    public int f35163c;

    /* JADX INFO: renamed from: d */
    public C10846w f35164d;

    /* JADX INFO: renamed from: e */
    public byte f35165e;

    /* JADX INFO: renamed from: f */
    public int f35166f;

    static {
        C8317l c8317l = new C8317l();
        f35160s = c8317l;
        c8317l.f35163c = 0;
        c8317l.f35164d = AbstractC10817d.f43128a;
    }

    public C8317l() {
        this.f35165e = (byte) -1;
        this.f35166f = -1;
        this.f35161a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35165e;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        int i11 = this.f35162b;
        if ((i11 & 1) != 1) {
            this.f35165e = (byte) 0;
            return false;
        }
        if ((i11 & 2) == 2) {
            this.f35165e = (byte) 1;
            return true;
        }
        this.f35165e = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35166f;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35162b & 1) == 1 ? C1192c.m2864c(1, this.f35163c) : 0;
        if ((this.f35162b & 2) == 2) {
            C10846w c10846w = this.f35164d;
            iM2864c += c10846w.size() + C1192c.m2868h(c10846w.size()) + C1192c.m2870k(2);
        }
        int size = this.f35161a.size() + iM2864c;
        this.f35166f = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C8290b c8290b = new C8290b(1);
        c8290b.f34900e = AbstractC10817d.f43128a;
        return c8290b;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8290b c8290b = new C8290b(1);
        c8290b.f34900e = AbstractC10817d.f43128a;
        c8290b.m17389k(this);
        return c8290b;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f35162b & 1) == 1) {
            c1192c.m2887t(1, this.f35163c);
        }
        if ((this.f35162b & 2) == 2) {
            C10846w c10846w = this.f35164d;
            c1192c.m2876E(2, 2);
            c1192c.m2874C(c10846w.size());
            c1192c.m2892y(c10846w);
        }
        c1192c.m2892y(this.f35161a);
    }

    public C8317l(C8290b c8290b) {
        this.f35165e = (byte) -1;
        this.f35166f = -1;
        this.f35161a = c8290b.f43155a;
    }

    public C8317l(C10819e c10819e) {
        this.f35165e = (byte) -1;
        this.f35166f = -1;
        boolean z9 = false;
        this.f35163c = 0;
        this.f35164d = AbstractC10817d.f43128a;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        while (!z9) {
            try {
                try {
                    try {
                        int iM20185n = c10819e.m20185n();
                        if (iM20185n != 0) {
                            if (iM20185n == 8) {
                                this.f35162b |= 1;
                                this.f35163c = c10819e.m20182k();
                            } else if (iM20185n != 18) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                this.f35162b |= 2;
                                this.f35164d = c10819e.m20176e();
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
                    this.f35161a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35161a = c10815c.m20154e();
        }
    }
}
