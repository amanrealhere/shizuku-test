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

/* JADX INFO: renamed from: pw.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C8345z extends AbstractC10839p {

    /* JADX INFO: renamed from: X */
    public static final C8345z f35348X;

    /* JADX INFO: renamed from: Y */
    public static final C8287a f35349Y = new C8287a(9);

    /* JADX INFO: renamed from: H */
    public List f35350H;

    /* JADX INFO: renamed from: L */
    public List f35351L;

    /* JADX INFO: renamed from: M */
    public byte f35352M;

    /* JADX INFO: renamed from: Q */
    public int f35353Q;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35354a;

    /* JADX INFO: renamed from: b */
    public int f35355b;

    /* JADX INFO: renamed from: c */
    public int f35356c;

    /* JADX INFO: renamed from: d */
    public int f35357d;

    /* JADX INFO: renamed from: e */
    public EnumC8343y f35358e;

    /* JADX INFO: renamed from: f */
    public C8334t0 f35359f;

    /* JADX INFO: renamed from: s */
    public int f35360s;

    static {
        C8345z c8345z = new C8345z();
        f35348X = c8345z;
        c8345z.f35356c = 0;
        c8345z.f35357d = 0;
        c8345z.f35358e = EnumC8343y.TRUE;
        c8345z.f35359f = C8334t0.f35250l2;
        c8345z.f35360s = 0;
        List list = Collections.EMPTY_LIST;
        c8345z.f35350H = list;
        c8345z.f35351L = list;
    }

    public C8345z() {
        this.f35352M = (byte) -1;
        this.f35353Q = -1;
        this.f35354a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35352M;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f35355b & 8) == 8 && !this.f35359f.mo17391b()) {
            this.f35352M = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f35350H.size(); i11++) {
            if (!((C8345z) this.f35350H.get(i11)).mo17391b()) {
                this.f35352M = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f35351L.size(); i12++) {
            if (!((C8345z) this.f35351L.get(i12)).mo17391b()) {
                this.f35352M = (byte) 0;
                return false;
            }
        }
        this.f35352M = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35353Q;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35355b & 1) == 1 ? C1192c.m2864c(1, this.f35356c) : 0;
        if ((this.f35355b & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f35357d);
        }
        if ((this.f35355b & 4) == 4) {
            iM2864c += C1192c.m2863b(3, this.f35358e.mo17401a());
        }
        if ((this.f35355b & 8) == 8) {
            iM2864c += C1192c.m2866e(4, this.f35359f);
        }
        if ((this.f35355b & 16) == 16) {
            iM2864c += C1192c.m2864c(5, this.f35360s);
        }
        for (int i12 = 0; i12 < this.f35350H.size(); i12++) {
            iM2864c += C1192c.m2866e(6, (AbstractC10811a) this.f35350H.get(i12));
        }
        for (int i13 = 0; i13 < this.f35351L.size(); i13++) {
            iM2864c += C1192c.m2866e(7, (AbstractC10811a) this.f35351L.get(i13));
        }
        int size = this.f35354a.size() + iM2864c;
        this.f35353Q = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8341x.m17467g();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8341x c8341xM17467g = C8341x.m17467g();
        c8341xM17467g.m17469i(this);
        return c8341xM17467g;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f35355b & 1) == 1) {
            c1192c.m2887t(1, this.f35356c);
        }
        if ((this.f35355b & 2) == 2) {
            c1192c.m2887t(2, this.f35357d);
        }
        if ((this.f35355b & 4) == 4) {
            c1192c.m2886s(3, this.f35358e.mo17401a());
        }
        if ((this.f35355b & 8) == 8) {
            c1192c.m2889v(4, this.f35359f);
        }
        if ((this.f35355b & 16) == 16) {
            c1192c.m2887t(5, this.f35360s);
        }
        for (int i11 = 0; i11 < this.f35350H.size(); i11++) {
            c1192c.m2889v(6, (AbstractC10811a) this.f35350H.get(i11));
        }
        for (int i12 = 0; i12 < this.f35351L.size(); i12++) {
            c1192c.m2889v(7, (AbstractC10811a) this.f35351L.get(i12));
        }
        c1192c.m2892y(this.f35354a);
    }

    public C8345z(C8341x c8341x) {
        this.f35352M = (byte) -1;
        this.f35353Q = -1;
        this.f35354a = c8341x.f43155a;
    }

    public C8345z(C10819e c10819e, C10823g c10823g) {
        this.f35352M = (byte) -1;
        this.f35353Q = -1;
        boolean z9 = false;
        this.f35356c = 0;
        this.f35357d = 0;
        this.f35358e = EnumC8343y.TRUE;
        this.f35359f = C8334t0.f35250l2;
        this.f35360s = 0;
        List list = Collections.EMPTY_LIST;
        this.f35350H = list;
        this.f35351L = list;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        int i11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f35355b |= 1;
                            this.f35356c = c10819e.m20182k();
                        } else if (iM20185n != 16) {
                            C8332s0 c8332s0M17455s = null;
                            EnumC8343y enumC8343y = null;
                            if (iM20185n == 24) {
                                int iM20182k = c10819e.m20182k();
                                if (iM20182k == 0) {
                                    enumC8343y = EnumC8343y.TRUE;
                                } else if (iM20182k == 1) {
                                    enumC8343y = EnumC8343y.FALSE;
                                } else if (iM20182k == 2) {
                                    enumC8343y = EnumC8343y.NULL;
                                }
                                if (enumC8343y == null) {
                                    c1192cM2871p.m2874C(iM20185n);
                                    c1192cM2871p.m2874C(iM20182k);
                                } else {
                                    this.f35355b |= 4;
                                    this.f35358e = enumC8343y;
                                }
                            } else if (iM20185n == 34) {
                                if ((this.f35355b & 8) == 8) {
                                    C8334t0 c8334t0 = this.f35359f;
                                    c8334t0.getClass();
                                    c8332s0M17455s = C8334t0.m17455s(c8334t0);
                                }
                                C8334t0 c8334t1 = (C8334t0) c10819e.m20178g(C8334t0.f35251m2, c10823g);
                                this.f35359f = c8334t1;
                                if (c8332s0M17455s != null) {
                                    c8332s0M17455s.m17454k(c8334t1);
                                    this.f35359f = c8332s0M17455s.m17453g();
                                }
                                this.f35355b |= 8;
                            } else if (iM20185n != 40) {
                                C8287a c8287a = f35349Y;
                                if (iM20185n == 50) {
                                    int i12 = (i11 == true ? 1 : 0) & 32;
                                    i11 = i11;
                                    if (i12 != 32) {
                                        this.f35350H = new ArrayList();
                                        i11 = (i11 == true ? 1 : 0) | 32;
                                    }
                                    this.f35350H.add(c10819e.m20178g(c8287a, c10823g));
                                } else if (iM20185n != 58) {
                                    if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                    }
                                } else {
                                    int i13 = (i11 == true ? 1 : 0) & 64;
                                    i11 = i11;
                                    if (i13 != 64) {
                                        this.f35351L = new ArrayList();
                                        i11 = (i11 == true ? 1 : 0) | 64;
                                    }
                                    this.f35351L.add(c10819e.m20178g(c8287a, c10823g));
                                }
                            } else {
                                this.f35355b |= 16;
                                this.f35360s = c10819e.m20182k();
                            }
                        } else {
                            this.f35355b |= 2;
                            this.f35357d = c10819e.m20182k();
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if (((i11 == true ? 1 : 0) & 32) == 32) {
                        this.f35350H = Collections.unmodifiableList(this.f35350H);
                    }
                    if (((i11 == true ? 1 : 0) & 64) == 64) {
                        this.f35351L = Collections.unmodifiableList(this.f35351L);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f35354a = c10815c.m20154e();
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
        if (((i11 == true ? 1 : 0) & 32) == 32) {
            this.f35350H = Collections.unmodifiableList(this.f35350H);
        }
        if (((i11 == true ? 1 : 0) & 64) == 64) {
            this.f35351L = Collections.unmodifiableList(this.f35351L);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35354a = c10815c.m20154e();
        }
    }
}
