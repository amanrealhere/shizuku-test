package pw;

import java.io.IOException;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8320m0 extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8320m0 f35173H;

    /* JADX INFO: renamed from: L */
    public static final C8287a f35174L = new C8287a(15);

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35175a;

    /* JADX INFO: renamed from: b */
    public int f35176b;

    /* JADX INFO: renamed from: c */
    public int f35177c;

    /* JADX INFO: renamed from: d */
    public int f35178d;

    /* JADX INFO: renamed from: e */
    public EnumC8318l0 f35179e;

    /* JADX INFO: renamed from: f */
    public byte f35180f;

    /* JADX INFO: renamed from: s */
    public int f35181s;

    static {
        C8320m0 c8320m0 = new C8320m0();
        f35173H = c8320m0;
        c8320m0.f35177c = -1;
        c8320m0.f35178d = 0;
        c8320m0.f35179e = EnumC8318l0.PACKAGE;
    }

    public C8320m0() {
        this.f35180f = (byte) -1;
        this.f35181s = -1;
        this.f35175a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35180f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f35176b & 2) == 2) {
            this.f35180f = (byte) 1;
            return true;
        }
        this.f35180f = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35181s;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35176b & 1) == 1 ? C1192c.m2864c(1, this.f35177c) : 0;
        if ((this.f35176b & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f35178d);
        }
        if ((this.f35176b & 4) == 4) {
            iM2864c += C1192c.m2863b(3, this.f35179e.mo17401a());
        }
        int size = this.f35175a.size() + iM2864c;
        this.f35181s = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8316k0.m17428g();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8316k0 c8316k0M17428g = C8316k0.m17428g();
        c8316k0M17428g.m17430i(this);
        return c8316k0M17428g;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f35176b & 1) == 1) {
            c1192c.m2887t(1, this.f35177c);
        }
        if ((this.f35176b & 2) == 2) {
            c1192c.m2887t(2, this.f35178d);
        }
        if ((this.f35176b & 4) == 4) {
            c1192c.m2886s(3, this.f35179e.mo17401a());
        }
        c1192c.m2892y(this.f35175a);
    }

    public C8320m0(C8316k0 c8316k0) {
        this.f35180f = (byte) -1;
        this.f35181s = -1;
        this.f35175a = c8316k0.f43155a;
    }

    public C8320m0(C10819e c10819e) {
        EnumC8318l0 enumC8318l0;
        this.f35180f = (byte) -1;
        this.f35181s = -1;
        this.f35177c = -1;
        boolean z9 = false;
        this.f35178d = 0;
        this.f35179e = EnumC8318l0.PACKAGE;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f35176b |= 1;
                            this.f35177c = c10819e.m20182k();
                        } else if (iM20185n == 16) {
                            this.f35176b |= 2;
                            this.f35178d = c10819e.m20182k();
                        } else if (iM20185n != 24) {
                            if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                            }
                        } else {
                            int iM20182k = c10819e.m20182k();
                            if (iM20182k == 0) {
                                enumC8318l0 = EnumC8318l0.CLASS;
                            } else if (iM20182k != 1) {
                                enumC8318l0 = iM20182k != 2 ? null : EnumC8318l0.LOCAL;
                            } else {
                                enumC8318l0 = EnumC8318l0.PACKAGE;
                            }
                            if (enumC8318l0 == null) {
                                c1192cM2871p.m2874C(iM20185n);
                                c1192cM2871p.m2874C(iM20182k);
                            } else {
                                this.f35176b |= 4;
                                this.f35179e = enumC8318l0;
                            }
                        }
                    }
                    z9 = true;
                } catch (C10843t e2) {
                    e2.f43168a = this;
                    throw e2;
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
                    this.f35175a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35175a = c10815c.m20154e();
        }
    }
}
