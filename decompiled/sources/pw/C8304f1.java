package pw;

import java.io.IOException;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8304f1 extends AbstractC10839p {

    /* JADX INFO: renamed from: Q */
    public static final C8304f1 f35001Q;

    /* JADX INFO: renamed from: X */
    public static final C8287a f35002X = new C8287a(23);

    /* JADX INFO: renamed from: H */
    public EnumC8301e1 f35003H;

    /* JADX INFO: renamed from: L */
    public byte f35004L;

    /* JADX INFO: renamed from: M */
    public int f35005M;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35006a;

    /* JADX INFO: renamed from: b */
    public int f35007b;

    /* JADX INFO: renamed from: c */
    public int f35008c;

    /* JADX INFO: renamed from: d */
    public int f35009d;

    /* JADX INFO: renamed from: e */
    public EnumC8298d1 f35010e;

    /* JADX INFO: renamed from: f */
    public int f35011f;

    /* JADX INFO: renamed from: s */
    public int f35012s;

    static {
        C8304f1 c8304f1 = new C8304f1();
        f35001Q = c8304f1;
        c8304f1.f35008c = 0;
        c8304f1.f35009d = 0;
        c8304f1.f35010e = EnumC8298d1.ERROR;
        c8304f1.f35011f = 0;
        c8304f1.f35012s = 0;
        c8304f1.f35003H = EnumC8301e1.LANGUAGE_VERSION;
    }

    public C8304f1() {
        this.f35004L = (byte) -1;
        this.f35005M = -1;
        this.f35006a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        if (this.f35004L == 1) {
            return true;
        }
        this.f35004L = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35005M;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35007b & 1) == 1 ? C1192c.m2864c(1, this.f35008c) : 0;
        if ((this.f35007b & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f35009d);
        }
        if ((this.f35007b & 4) == 4) {
            iM2864c += C1192c.m2863b(3, this.f35010e.mo17401a());
        }
        if ((this.f35007b & 8) == 8) {
            iM2864c += C1192c.m2864c(4, this.f35011f);
        }
        if ((this.f35007b & 16) == 16) {
            iM2864c += C1192c.m2864c(5, this.f35012s);
        }
        if ((this.f35007b & 32) == 32) {
            iM2864c += C1192c.m2863b(6, this.f35003H.mo17401a());
        }
        int size = this.f35006a.size() + iM2864c;
        this.f35005M = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8295c1.m17402g();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8295c1 c8295c1M17402g = C8295c1.m17402g();
        c8295c1M17402g.m17404i(this);
        return c8295c1M17402g;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f35007b & 1) == 1) {
            c1192c.m2887t(1, this.f35008c);
        }
        if ((this.f35007b & 2) == 2) {
            c1192c.m2887t(2, this.f35009d);
        }
        if ((this.f35007b & 4) == 4) {
            c1192c.m2886s(3, this.f35010e.mo17401a());
        }
        if ((this.f35007b & 8) == 8) {
            c1192c.m2887t(4, this.f35011f);
        }
        if ((this.f35007b & 16) == 16) {
            c1192c.m2887t(5, this.f35012s);
        }
        if ((this.f35007b & 32) == 32) {
            c1192c.m2886s(6, this.f35003H.mo17401a());
        }
        c1192c.m2892y(this.f35006a);
    }

    public C8304f1(C8295c1 c8295c1) {
        this.f35004L = (byte) -1;
        this.f35005M = -1;
        this.f35006a = c8295c1.f43155a;
    }

    public C8304f1(C10819e c10819e) {
        this.f35004L = (byte) -1;
        this.f35005M = -1;
        boolean z9 = false;
        this.f35008c = 0;
        this.f35009d = 0;
        this.f35010e = EnumC8298d1.ERROR;
        this.f35011f = 0;
        this.f35012s = 0;
        this.f35003H = EnumC8301e1.LANGUAGE_VERSION;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f35007b |= 1;
                            this.f35008c = c10819e.m20182k();
                        } else if (iM20185n != 16) {
                            EnumC8301e1 enumC8301e1 = null;
                            EnumC8298d1 enumC8298d1 = null;
                            if (iM20185n == 24) {
                                int iM20182k = c10819e.m20182k();
                                if (iM20182k == 0) {
                                    enumC8298d1 = EnumC8298d1.WARNING;
                                } else if (iM20182k == 1) {
                                    enumC8298d1 = EnumC8298d1.ERROR;
                                } else if (iM20182k == 2) {
                                    enumC8298d1 = EnumC8298d1.HIDDEN;
                                }
                                if (enumC8298d1 == null) {
                                    c1192cM2871p.m2874C(iM20185n);
                                    c1192cM2871p.m2874C(iM20182k);
                                } else {
                                    this.f35007b |= 4;
                                    this.f35010e = enumC8298d1;
                                }
                            } else if (iM20185n == 32) {
                                this.f35007b |= 8;
                                this.f35011f = c10819e.m20182k();
                            } else if (iM20185n == 40) {
                                this.f35007b |= 16;
                                this.f35012s = c10819e.m20182k();
                            } else if (iM20185n != 48) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                int iM20182k2 = c10819e.m20182k();
                                if (iM20182k2 == 0) {
                                    enumC8301e1 = EnumC8301e1.LANGUAGE_VERSION;
                                } else if (iM20182k2 == 1) {
                                    enumC8301e1 = EnumC8301e1.COMPILER_VERSION;
                                } else if (iM20182k2 == 2) {
                                    enumC8301e1 = EnumC8301e1.API_VERSION;
                                }
                                if (enumC8301e1 == null) {
                                    c1192cM2871p.m2874C(iM20185n);
                                    c1192cM2871p.m2874C(iM20182k2);
                                } else {
                                    this.f35007b |= 32;
                                    this.f35003H = enumC8301e1;
                                }
                            }
                        } else {
                            this.f35007b |= 2;
                            this.f35009d = c10819e.m20182k();
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f35006a = c10815c.m20154e();
                    }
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
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35006a = c10815c.m20154e();
        }
    }
}
