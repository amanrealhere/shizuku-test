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

/* JADX INFO: renamed from: pw.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C8335u extends AbstractC10839p {

    /* JADX INFO: renamed from: M */
    public static final C8335u f35270M;

    /* JADX INFO: renamed from: Q */
    public static final C8287a f35271Q = new C8287a(7);

    /* JADX INFO: renamed from: H */
    public byte f35272H;

    /* JADX INFO: renamed from: L */
    public int f35273L;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f35274a;

    /* JADX INFO: renamed from: b */
    public int f35275b;

    /* JADX INFO: renamed from: c */
    public EnumC8331s f35276c;

    /* JADX INFO: renamed from: d */
    public List f35277d;

    /* JADX INFO: renamed from: e */
    public C8345z f35278e;

    /* JADX INFO: renamed from: f */
    public EnumC8333t f35279f;

    /* JADX INFO: renamed from: s */
    public EnumC8329r f35280s;

    static {
        C8335u c8335u = new C8335u();
        f35270M = c8335u;
        c8335u.f35276c = EnumC8331s.RETURNS_CONSTANT;
        c8335u.f35277d = Collections.EMPTY_LIST;
        c8335u.f35278e = C8345z.f35348X;
        c8335u.f35279f = EnumC8333t.AT_MOST_ONCE;
        c8335u.f35280s = EnumC8329r.CONCLUSION_CONDITION;
    }

    public C8335u() {
        this.f35272H = (byte) -1;
        this.f35273L = -1;
        this.f35274a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35272H;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < this.f35277d.size(); i11++) {
            if (!((C8345z) this.f35277d.get(i11)).mo17391b()) {
                this.f35272H = (byte) 0;
                return false;
            }
        }
        if ((this.f35275b & 2) != 2 || this.f35278e.mo17391b()) {
            this.f35272H = (byte) 1;
            return true;
        }
        this.f35272H = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35273L;
        if (i11 != -1) {
            return i11;
        }
        int iM2863b = (this.f35275b & 1) == 1 ? C1192c.m2863b(1, this.f35276c.mo17401a()) : 0;
        for (int i12 = 0; i12 < this.f35277d.size(); i12++) {
            iM2863b += C1192c.m2866e(2, (AbstractC10811a) this.f35277d.get(i12));
        }
        if ((this.f35275b & 2) == 2) {
            iM2863b += C1192c.m2866e(3, this.f35278e);
        }
        if ((this.f35275b & 4) == 4) {
            iM2863b += C1192c.m2863b(4, this.f35279f.mo17401a());
        }
        if ((this.f35275b & 8) == 8) {
            iM2863b += C1192c.m2863b(5, this.f35280s.mo17401a());
        }
        int size = this.f35274a.size() + iM2863b;
        this.f35273L = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8327q.m17446i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8327q c8327qM17446i = C8327q.m17446i();
        c8327qM17446i.m17450m(this);
        return c8327qM17446i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f35275b & 1) == 1) {
            c1192c.m2886s(1, this.f35276c.mo17401a());
        }
        for (int i11 = 0; i11 < this.f35277d.size(); i11++) {
            c1192c.m2889v(2, (AbstractC10811a) this.f35277d.get(i11));
        }
        if ((this.f35275b & 2) == 2) {
            c1192c.m2889v(3, this.f35278e);
        }
        if ((this.f35275b & 4) == 4) {
            c1192c.m2886s(4, this.f35279f.mo17401a());
        }
        if ((this.f35275b & 8) == 8) {
            c1192c.m2886s(5, this.f35280s.mo17401a());
        }
        c1192c.m2892y(this.f35274a);
    }

    public C8335u(C8327q c8327q) {
        this.f35272H = (byte) -1;
        this.f35273L = -1;
        this.f35274a = c8327q.f43155a;
    }

    public C8335u(C10819e c10819e, C10823g c10823g) {
        this.f35272H = (byte) -1;
        this.f35273L = -1;
        this.f35276c = EnumC8331s.RETURNS_CONSTANT;
        this.f35277d = Collections.EMPTY_LIST;
        this.f35278e = C8345z.f35348X;
        this.f35279f = EnumC8333t.AT_MOST_ONCE;
        this.f35280s = EnumC8329r.CONCLUSION_CONDITION;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        char c11 = 0;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        EnumC8329r enumC8329r = null;
                        EnumC8331s enumC8331s = null;
                        C8341x c8341xM17467g = null;
                        EnumC8333t enumC8333t = null;
                        if (iM20185n == 8) {
                            int iM20182k = c10819e.m20182k();
                            if (iM20182k == 0) {
                                enumC8331s = EnumC8331s.RETURNS_CONSTANT;
                            } else if (iM20182k == 1) {
                                enumC8331s = EnumC8331s.CALLS;
                            } else if (iM20182k == 2) {
                                enumC8331s = EnumC8331s.RETURNS_NOT_NULL;
                            }
                            if (enumC8331s == null) {
                                c1192cM2871p.m2874C(iM20185n);
                                c1192cM2871p.m2874C(iM20182k);
                            } else {
                                this.f35275b |= 1;
                                this.f35276c = enumC8331s;
                            }
                        } else if (iM20185n == 18) {
                            int i11 = (c11 == true ? 1 : 0) & 2;
                            c11 = c11;
                            if (i11 != 2) {
                                this.f35277d = new ArrayList();
                                c11 = 2;
                            }
                            this.f35277d.add(c10819e.m20178g(C8345z.f35349Y, c10823g));
                        } else if (iM20185n == 26) {
                            if ((this.f35275b & 2) == 2) {
                                C8345z c8345z = this.f35278e;
                                c8345z.getClass();
                                c8341xM17467g = C8341x.m17467g();
                                c8341xM17467g.m17469i(c8345z);
                            }
                            C8345z c8345z2 = (C8345z) c10819e.m20178g(C8345z.f35349Y, c10823g);
                            this.f35278e = c8345z2;
                            if (c8341xM17467g != null) {
                                c8341xM17467g.m17469i(c8345z2);
                                this.f35278e = c8341xM17467g.m17468f();
                            }
                            this.f35275b |= 2;
                        } else if (iM20185n == 32) {
                            int iM20182k2 = c10819e.m20182k();
                            if (iM20182k2 == 0) {
                                enumC8333t = EnumC8333t.AT_MOST_ONCE;
                            } else if (iM20182k2 == 1) {
                                enumC8333t = EnumC8333t.EXACTLY_ONCE;
                            } else if (iM20182k2 == 2) {
                                enumC8333t = EnumC8333t.AT_LEAST_ONCE;
                            }
                            if (enumC8333t == null) {
                                c1192cM2871p.m2874C(iM20185n);
                                c1192cM2871p.m2874C(iM20182k2);
                            } else {
                                this.f35275b |= 4;
                                this.f35279f = enumC8333t;
                            }
                        } else if (iM20185n != 40) {
                            if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                            }
                        } else {
                            int iM20182k3 = c10819e.m20182k();
                            if (iM20182k3 == 0) {
                                enumC8329r = EnumC8329r.CONCLUSION_CONDITION;
                            } else if (iM20182k3 == 1) {
                                enumC8329r = EnumC8329r.RETURNS_CONDITION;
                            } else if (iM20182k3 == 2) {
                                enumC8329r = EnumC8329r.HOLDSIN_CONDITION;
                            }
                            if (enumC8329r == null) {
                                c1192cM2871p.m2874C(iM20185n);
                                c1192cM2871p.m2874C(iM20182k3);
                            } else {
                                this.f35275b |= 8;
                                this.f35280s = enumC8329r;
                            }
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    if (((c11 == true ? 1 : 0) & 2) == 2) {
                        this.f35277d = Collections.unmodifiableList(this.f35277d);
                    }
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f35274a = c10815c.m20154e();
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
        if (((c11 == true ? 1 : 0) & 2) == 2) {
            this.f35277d = Collections.unmodifiableList(this.f35277d);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f35274a = c10815c.m20154e();
        }
    }
}
