package p448sw;

import java.io.IOException;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import pw.C8287a;
import pw.C8327q;

/* JADX INFO: renamed from: sw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9553d extends AbstractC10839p {

    /* JADX INFO: renamed from: M */
    public static final C9553d f39206M;

    /* JADX INFO: renamed from: Q */
    public static final C8287a f39207Q = new C8287a(27);

    /* JADX INFO: renamed from: H */
    public byte f39208H;

    /* JADX INFO: renamed from: L */
    public int f39209L;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f39210a;

    /* JADX INFO: renamed from: b */
    public int f39211b;

    /* JADX INFO: renamed from: c */
    public C9551b f39212c;

    /* JADX INFO: renamed from: d */
    public C9552c f39213d;

    /* JADX INFO: renamed from: e */
    public C9552c f39214e;

    /* JADX INFO: renamed from: f */
    public C9552c f39215f;

    /* JADX INFO: renamed from: s */
    public C9552c f39216s;

    static {
        C9553d c9553d = new C9553d();
        f39206M = c9553d;
        c9553d.f39212c = C9551b.f39191s;
        C9552c c9552c = C9552c.f39199s;
        c9553d.f39213d = c9552c;
        c9553d.f39214e = c9552c;
        c9553d.f39215f = c9552c;
        c9553d.f39216s = c9552c;
    }

    public C9553d() {
        this.f39208H = (byte) -1;
        this.f39209L = -1;
        this.f39210a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        if (this.f39208H == 1) {
            return true;
        }
        this.f39208H = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f39209L;
        if (i11 != -1) {
            return i11;
        }
        int iM2866e = (this.f39211b & 1) == 1 ? C1192c.m2866e(1, this.f39212c) : 0;
        if ((this.f39211b & 2) == 2) {
            iM2866e += C1192c.m2866e(2, this.f39213d);
        }
        if ((this.f39211b & 4) == 4) {
            iM2866e += C1192c.m2866e(3, this.f39214e);
        }
        if ((this.f39211b & 8) == 8) {
            iM2866e += C1192c.m2866e(4, this.f39215f);
        }
        if ((this.f39211b & 16) == 16) {
            iM2866e += C1192c.m2866e(5, this.f39216s);
        }
        int size = this.f39210a.size() + iM2866e;
        this.f39209L = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8327q.m17447k();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8327q c8327qM17447k = C8327q.m17447k();
        c8327qM17447k.m17451n(this);
        return c8327qM17447k;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f39211b & 1) == 1) {
            c1192c.m2889v(1, this.f39212c);
        }
        if ((this.f39211b & 2) == 2) {
            c1192c.m2889v(2, this.f39213d);
        }
        if ((this.f39211b & 4) == 4) {
            c1192c.m2889v(3, this.f39214e);
        }
        if ((this.f39211b & 8) == 8) {
            c1192c.m2889v(4, this.f39215f);
        }
        if ((this.f39211b & 16) == 16) {
            c1192c.m2889v(5, this.f39216s);
        }
        c1192c.m2892y(this.f39210a);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m18704i() {
        return (this.f39211b & 4) == 4;
    }

    public C9553d(C8327q c8327q) {
        this.f39208H = (byte) -1;
        this.f39209L = -1;
        this.f39210a = c8327q.f43155a;
    }

    public C9553d(C10819e c10819e, C10823g c10823g) {
        this.f39208H = (byte) -1;
        this.f39209L = -1;
        this.f39212c = C9551b.f39191s;
        C9552c c9552c = C9552c.f39199s;
        this.f39213d = c9552c;
        this.f39214e = c9552c;
        this.f39215f = c9552c;
        this.f39216s = c9552c;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        C9550a c9550aM18703i = null;
                        if (iM20185n == 10) {
                            if ((this.f39211b & 1) == 1) {
                                C9551b c9551b = this.f39212c;
                                c9551b.getClass();
                                c9550aM18703i = new C9550a(0);
                                c9550aM18703i.m18701i(c9551b);
                            }
                            C9551b c9551b2 = (C9551b) c10819e.m20178g(C9551b.f39190H, c10823g);
                            this.f39212c = c9551b2;
                            if (c9550aM18703i != null) {
                                c9550aM18703i.m18701i(c9551b2);
                                this.f39212c = c9550aM18703i.m18699f();
                            }
                            this.f39211b |= 1;
                        } else if (iM20185n == 18) {
                            if ((this.f39211b & 2) == 2) {
                                C9552c c9552c2 = this.f39213d;
                                c9552c2.getClass();
                                c9550aM18703i = C9552c.m18703i(c9552c2);
                            }
                            C9552c c9552c3 = (C9552c) c10819e.m20178g(C9552c.f39198H, c10823g);
                            this.f39213d = c9552c3;
                            if (c9550aM18703i != null) {
                                c9550aM18703i.m18702k(c9552c3);
                                this.f39213d = c9550aM18703i.m18700g();
                            }
                            this.f39211b |= 2;
                        } else if (iM20185n == 26) {
                            if ((this.f39211b & 4) == 4) {
                                C9552c c9552c4 = this.f39214e;
                                c9552c4.getClass();
                                c9550aM18703i = C9552c.m18703i(c9552c4);
                            }
                            C9552c c9552c5 = (C9552c) c10819e.m20178g(C9552c.f39198H, c10823g);
                            this.f39214e = c9552c5;
                            if (c9550aM18703i != null) {
                                c9550aM18703i.m18702k(c9552c5);
                                this.f39214e = c9550aM18703i.m18700g();
                            }
                            this.f39211b |= 4;
                        } else if (iM20185n == 34) {
                            if ((this.f39211b & 8) == 8) {
                                C9552c c9552c6 = this.f39215f;
                                c9552c6.getClass();
                                c9550aM18703i = C9552c.m18703i(c9552c6);
                            }
                            C9552c c9552c7 = (C9552c) c10819e.m20178g(C9552c.f39198H, c10823g);
                            this.f39215f = c9552c7;
                            if (c9550aM18703i != null) {
                                c9550aM18703i.m18702k(c9552c7);
                                this.f39215f = c9550aM18703i.m18700g();
                            }
                            this.f39211b |= 8;
                        } else if (iM20185n != 42) {
                            if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                            }
                        } else {
                            if ((this.f39211b & 16) == 16) {
                                C9552c c9552c8 = this.f39216s;
                                c9552c8.getClass();
                                c9550aM18703i = C9552c.m18703i(c9552c8);
                            }
                            C9552c c9552c9 = (C9552c) c10819e.m20178g(C9552c.f39198H, c10823g);
                            this.f39216s = c9552c9;
                            if (c9550aM18703i != null) {
                                c9550aM18703i.m18702k(c9552c9);
                                this.f39216s = c9550aM18703i.m18700g();
                            }
                            this.f39211b |= 16;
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
                    this.f39210a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f39210a = c10815c.m20154e();
        }
    }
}
