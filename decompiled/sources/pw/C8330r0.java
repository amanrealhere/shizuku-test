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

/* JADX INFO: renamed from: pw.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8330r0 extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8330r0 f35226H;

    /* JADX INFO: renamed from: L */
    public static final C8287a f35227L = new C8287a(18);

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35228a;

    /* JADX INFO: renamed from: b */
    public int f35229b;

    /* JADX INFO: renamed from: c */
    public EnumC8328q0 f35230c;

    /* JADX INFO: renamed from: d */
    public C8334t0 f35231d;

    /* JADX INFO: renamed from: e */
    public int f35232e;

    /* JADX INFO: renamed from: f */
    public byte f35233f;

    /* JADX INFO: renamed from: s */
    public int f35234s;

    static {
        C8330r0 c8330r0 = new C8330r0();
        f35226H = c8330r0;
        c8330r0.f35230c = EnumC8328q0.INV;
        c8330r0.f35231d = C8334t0.f35250l2;
        c8330r0.f35232e = 0;
    }

    public C8330r0() {
        this.f35233f = (byte) -1;
        this.f35234s = -1;
        this.f35228a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35233f;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f35229b & 2) != 2 || this.f35231d.mo17391b()) {
            this.f35233f = (byte) 1;
            return true;
        }
        this.f35233f = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35234s;
        if (i11 != -1) {
            return i11;
        }
        int iM2863b = (this.f35229b & 1) == 1 ? C1192c.m2863b(1, this.f35230c.mo17401a()) : 0;
        if ((this.f35229b & 2) == 2) {
            iM2863b += C1192c.m2866e(2, this.f35231d);
        }
        if ((this.f35229b & 4) == 4) {
            iM2863b += C1192c.m2864c(3, this.f35232e);
        }
        int size = this.f35228a.size() + iM2863b;
        this.f35234s = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8326p0.m17443g();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8326p0 c8326p0M17443g = C8326p0.m17443g();
        c8326p0M17443g.m17445i(this);
        return c8326p0M17443g;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f35229b & 1) == 1) {
            c1192c.m2886s(1, this.f35230c.mo17401a());
        }
        if ((this.f35229b & 2) == 2) {
            c1192c.m2889v(2, this.f35231d);
        }
        if ((this.f35229b & 4) == 4) {
            c1192c.m2887t(3, this.f35232e);
        }
        c1192c.m2892y(this.f35228a);
    }

    public C8330r0(C8326p0 c8326p0) {
        this.f35233f = (byte) -1;
        this.f35234s = -1;
        this.f35228a = c8326p0.f43155a;
    }

    public C8330r0(C10819e c10819e, C10823g c10823g) {
        this.f35233f = (byte) -1;
        this.f35234s = -1;
        this.f35230c = EnumC8328q0.INV;
        this.f35231d = C8334t0.f35250l2;
        boolean z9 = false;
        this.f35232e = 0;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        while (!z9) {
            try {
                try {
                    try {
                        int iM20185n = c10819e.m20185n();
                        if (iM20185n != 0) {
                            C8332s0 c8332s0M17455s = null;
                            EnumC8328q0 enumC8328q0 = null;
                            if (iM20185n == 8) {
                                int iM20182k = c10819e.m20182k();
                                if (iM20182k == 0) {
                                    enumC8328q0 = EnumC8328q0.IN;
                                } else if (iM20182k == 1) {
                                    enumC8328q0 = EnumC8328q0.OUT;
                                } else if (iM20182k == 2) {
                                    enumC8328q0 = EnumC8328q0.INV;
                                } else if (iM20182k == 3) {
                                    enumC8328q0 = EnumC8328q0.STAR;
                                }
                                if (enumC8328q0 == null) {
                                    c1192cM2871p.m2874C(iM20185n);
                                    c1192cM2871p.m2874C(iM20182k);
                                } else {
                                    this.f35229b |= 1;
                                    this.f35230c = enumC8328q0;
                                }
                            } else if (iM20185n == 18) {
                                if ((this.f35229b & 2) == 2) {
                                    C8334t0 c8334t0 = this.f35231d;
                                    c8334t0.getClass();
                                    c8332s0M17455s = C8334t0.m17455s(c8334t0);
                                }
                                C8334t0 c8334t1 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                                this.f35231d = c8334t1;
                                if (c8332s0M17455s != null) {
                                    c8332s0M17455s.m17454k(c8334t1);
                                    this.f35231d = c8332s0M17455s.m17453g();
                                }
                                this.f35229b |= 2;
                            } else if (iM20185n != 24) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                this.f35229b |= 4;
                                this.f35232e = c10819e.m20182k();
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
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35228a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35228a = c10815c.m20154e();
        }
    }
}
