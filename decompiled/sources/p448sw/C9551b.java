package p448sw;

import java.io.IOException;
import p036bq.C1192c;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10815c;
import p511vw.C10819e;
import p511vw.C10843t;
import pw.C8287a;

/* JADX INFO: renamed from: sw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C9551b extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8287a f39190H = new C8287a(25);

    /* JADX INFO: renamed from: s */
    public static final C9551b f39191s;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f39192a;

    /* JADX INFO: renamed from: b */
    public int f39193b;

    /* JADX INFO: renamed from: c */
    public int f39194c;

    /* JADX INFO: renamed from: d */
    public int f39195d;

    /* JADX INFO: renamed from: e */
    public byte f39196e;

    /* JADX INFO: renamed from: f */
    public int f39197f;

    static {
        C9551b c9551b = new C9551b();
        f39191s = c9551b;
        c9551b.f39194c = 0;
        c9551b.f39195d = 0;
    }

    public C9551b() {
        this.f39196e = (byte) -1;
        this.f39197f = -1;
        this.f39192a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        if (this.f39196e == 1) {
            return true;
        }
        this.f39196e = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f39197f;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f39193b & 1) == 1 ? C1192c.m2864c(1, this.f39194c) : 0;
        if ((this.f39193b & 2) == 2) {
            iM2864c += C1192c.m2864c(2, this.f39195d);
        }
        int size = this.f39192a.size() + iM2864c;
        this.f39197f = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return new C9550a(0);
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C9550a c9550a = new C9550a(0);
        c9550a.m18701i(this);
        return c9550a;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        if ((this.f39193b & 1) == 1) {
            c1192c.m2887t(1, this.f39194c);
        }
        if ((this.f39193b & 2) == 2) {
            c1192c.m2887t(2, this.f39195d);
        }
        c1192c.m2892y(this.f39192a);
    }

    public C9551b(C9550a c9550a) {
        this.f39196e = (byte) -1;
        this.f39197f = -1;
        this.f39192a = c9550a.f43155a;
    }

    public C9551b(C10819e c10819e) {
        this.f39196e = (byte) -1;
        this.f39197f = -1;
        boolean z9 = false;
        this.f39194c = 0;
        this.f39195d = 0;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        while (!z9) {
            try {
                try {
                    int iM20185n = c10819e.m20185n();
                    if (iM20185n != 0) {
                        if (iM20185n == 8) {
                            this.f39193b |= 1;
                            this.f39194c = c10819e.m20182k();
                        } else if (iM20185n != 16) {
                            if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                            }
                        } else {
                            this.f39193b |= 2;
                            this.f39195d = c10819e.m20182k();
                        }
                    }
                    z9 = true;
                } catch (Throwable th2) {
                    try {
                        c1192cM2871p.m2880l();
                    } catch (IOException unused) {
                    } finally {
                        this.f39192a = c10815c.m20154e();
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
            this.f39192a = c10815c.m20154e();
        }
    }
}
