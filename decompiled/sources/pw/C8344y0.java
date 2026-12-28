package pw;

import com.google.protobuf.C2023w5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p036bq.C1192c;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10835m;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8344y0 extends AbstractC10835m {

    /* JADX INFO: renamed from: Y */
    public static final C8344y0 f35335Y;

    /* JADX INFO: renamed from: Z */
    public static final C8287a f35336Z = new C8287a(20);

    /* JADX INFO: renamed from: H */
    public List f35337H;

    /* JADX INFO: renamed from: L */
    public List f35338L;

    /* JADX INFO: renamed from: M */
    public int f35339M;

    /* JADX INFO: renamed from: Q */
    public byte f35340Q;

    /* JADX INFO: renamed from: X */
    public int f35341X;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35342b;

    /* JADX INFO: renamed from: c */
    public int f35343c;

    /* JADX INFO: renamed from: d */
    public int f35344d;

    /* JADX INFO: renamed from: e */
    public int f35345e;

    /* JADX INFO: renamed from: f */
    public boolean f35346f;

    /* JADX INFO: renamed from: s */
    public EnumC8342x0 f35347s;

    static {
        C8344y0 c8344y0 = new C8344y0();
        f35335Y = c8344y0;
        c8344y0.f35344d = 0;
        c8344y0.f35345e = 0;
        c8344y0.f35346f = false;
        c8344y0.f35347s = EnumC8342x0.INV;
        List list = Collections.EMPTY_LIST;
        c8344y0.f35337H = list;
        c8344y0.f35338L = list;
    }

    public C8344y0(C8340w0 c8340w0) {
        super(c8340w0);
        this.f35339M = -1;
        this.f35340Q = (byte) -1;
        this.f35341X = -1;
        this.f35342b = c8340w0.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35335Y;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35340Q;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        int i11 = this.f35343c;
        if ((i11 & 1) != 1) {
            this.f35340Q = (byte) 0;
            return false;
        }
        if ((i11 & 2) != 2) {
            this.f35340Q = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f35337H.size(); i12++) {
            if (!((C8334t0) this.f35337H.get(i12)).mo17391b()) {
                this.f35340Q = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f35340Q = (byte) 1;
            return true;
        }
        this.f35340Q = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35341X;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35343c & 1) == 1 ? C1192c.m2864c(1, this.f35344d) : 0;
        if ((this.f35343c & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f35345e);
        }
        if ((this.f35343c & 4) == 4) {
            iM2864c += C1192c.m2870k(3) + 1;
        }
        if ((this.f35343c & 8) == 8) {
            iM2864c += C1192c.m2863b(4, this.f35347s.mo17401a());
        }
        for (int i12 = 0; i12 < this.f35337H.size(); i12++) {
            iM2864c += C1192c.m2866e(5, (AbstractC10811a) this.f35337H.get(i12));
        }
        int iM2865d = 0;
        for (int i13 = 0; i13 < this.f35338L.size(); i13++) {
            iM2865d += C1192c.m2865d(((Integer) this.f35338L.get(i13)).intValue());
        }
        int iM2865d2 = iM2864c + iM2865d;
        if (!this.f35338L.isEmpty()) {
            iM2865d2 = iM2865d2 + 1 + C1192c.m2865d(iM2865d);
        }
        this.f35339M = iM2865d;
        int size = this.f35342b.size() + m20212j() + iM2865d2;
        this.f35341X = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8340w0.m17464i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8340w0 c8340w0M17464i = C8340w0.m17464i();
        c8340w0M17464i.m17466k(this);
        return c8340w0M17464i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35343c & 1) == 1) {
            c1192c.m2887t(1, this.f35344d);
        }
        if ((this.f35343c & 2) == 2) {
            c1192c.m2887t(2, this.f35345e);
        }
        if ((this.f35343c & 4) == 4) {
            boolean z9 = this.f35346f;
            c1192c.m2876E(3, 0);
            c1192c.m2891x(z9 ? 1 : 0);
        }
        if ((this.f35343c & 8) == 8) {
            c1192c.m2886s(4, this.f35347s.mo17401a());
        }
        for (int i11 = 0; i11 < this.f35337H.size(); i11++) {
            c1192c.m2889v(5, (AbstractC10811a) this.f35337H.get(i11));
        }
        if (this.f35338L.size() > 0) {
            c1192c.m2874C(50);
            c1192c.m2874C(this.f35339M);
        }
        for (int i12 = 0; i12 < this.f35338L.size(); i12++) {
            c1192c.m2888u(((Integer) this.f35338L.get(i12)).intValue());
        }
        c2023w5.m4721b(1000, c1192c);
        c1192c.m2892y(this.f35342b);
    }

    public C8344y0() {
        this.f35339M = -1;
        this.f35340Q = (byte) -1;
        this.f35341X = -1;
        this.f35342b = AbstractC10817d.f43128a;
    }

    public C8344y0(C10819e c10819e, C10823g c10823g) {
        EnumC8342x0 enumC8342x0;
        this.f35339M = -1;
        this.f35340Q = (byte) -1;
        this.f35341X = -1;
        this.f35344d = 0;
        this.f35345e = 0;
        this.f35346f = false;
        this.f35347s = EnumC8342x0.INV;
        List list = Collections.EMPTY_LIST;
        this.f35337H = list;
        this.f35338L = list;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        int i11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f35343c |= 1;
                            this.f35344d = c10819e.m20182k();
                        } else if (iM20185n == 16) {
                            this.f35343c |= 2;
                            this.f35345e = c10819e.m20182k();
                        } else if (iM20185n == 24) {
                            this.f35343c |= 4;
                            this.f35346f = c10819e.m20183l() != 0;
                        } else if (iM20185n == 32) {
                            int iM20182k = c10819e.m20182k();
                            if (iM20182k == 0) {
                                enumC8342x0 = EnumC8342x0.IN;
                            } else if (iM20182k != 1) {
                                enumC8342x0 = iM20182k != 2 ? null : EnumC8342x0.INV;
                            } else {
                                enumC8342x0 = EnumC8342x0.OUT;
                            }
                            if (enumC8342x0 == null) {
                                c1192cM2871p.m2874C(iM20185n);
                                c1192cM2871p.m2874C(iM20182k);
                            } else {
                                this.f35343c |= 8;
                                this.f35347s = enumC8342x0;
                            }
                        } else if (iM20185n == 42) {
                            if ((i11 & 16) != 16) {
                                this.f35337H = new ArrayList();
                                i11 |= 16;
                            }
                            this.f35337H.add(c10819e.m20178g(C8334t0.f35251m2, c10823g));
                        } else if (iM20185n == 48) {
                            if ((i11 & 32) != 32) {
                                this.f35338L = new ArrayList();
                                i11 |= 32;
                            }
                            this.f35338L.add(Integer.valueOf(c10819e.m20182k()));
                        } else if (iM20185n != 50) {
                            if (!m20216o(c10819e, c1192cM2871p, c10823g, iM20185n)) {
                            }
                        } else {
                            int iM20175d = c10819e.m20175d(c10819e.m20182k());
                            if ((i11 & 32) != 32 && c10819e.m20173b() > 0) {
                                this.f35338L = new ArrayList();
                                i11 |= 32;
                            }
                            while (c10819e.m20173b() > 0) {
                                this.f35338L.add(Integer.valueOf(c10819e.m20182k()));
                            }
                            c10819e.m20174c(iM20175d);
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
                if ((i11 & 16) == 16) {
                    this.f35337H = Collections.unmodifiableList(this.f35337H);
                }
                if ((i11 & 32) == 32) {
                    this.f35338L = Collections.unmodifiableList(this.f35338L);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f35342b = c10815c.m20154e();
                }
                m20215n();
                throw th2;
            }
        }
        if ((i11 & 16) == 16) {
            this.f35337H = Collections.unmodifiableList(this.f35337H);
        }
        if ((i11 & 32) == 32) {
            this.f35338L = Collections.unmodifiableList(this.f35338L);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35342b = c10815c.m20154e();
        }
        m20215n();
    }
}
