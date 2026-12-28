package p448sw;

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
import pw.C8287a;

/* JADX INFO: renamed from: sw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9558i extends AbstractC10839p {

    /* JADX INFO: renamed from: H */
    public static final C8287a f39241H = new C8287a(28);

    /* JADX INFO: renamed from: s */
    public static final C9558i f39242s;

    /* JADX INFO: renamed from: a */
    public final AbstractC10817d f39243a;

    /* JADX INFO: renamed from: b */
    public List f39244b;

    /* JADX INFO: renamed from: c */
    public List f39245c;

    /* JADX INFO: renamed from: d */
    public int f39246d;

    /* JADX INFO: renamed from: e */
    public byte f39247e;

    /* JADX INFO: renamed from: f */
    public int f39248f;

    static {
        C9558i c9558i = new C9558i();
        f39242s = c9558i;
        List list = Collections.EMPTY_LIST;
        c9558i.f39244b = list;
        c9558i.f39245c = list;
    }

    public C9558i() {
        this.f39246d = -1;
        this.f39247e = (byte) -1;
        this.f39248f = -1;
        this.f39243a = AbstractC10817d.f43128a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        if (this.f39247e == 1) {
            return true;
        }
        this.f39247e = (byte) 1;
        return true;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f39248f;
        if (i11 != -1) {
            return i11;
        }
        int iM2866e = 0;
        for (int i12 = 0; i12 < this.f39244b.size(); i12++) {
            iM2866e += C1192c.m2866e(1, (AbstractC10811a) this.f39244b.get(i12));
        }
        int iM2865d = 0;
        for (int i13 = 0; i13 < this.f39245c.size(); i13++) {
            iM2865d += C1192c.m2865d(((Integer) this.f39245c.get(i13)).intValue());
        }
        int iM2865d2 = iM2866e + iM2865d;
        if (!this.f39245c.isEmpty()) {
            iM2865d2 = iM2865d2 + 1 + C1192c.m2865d(iM2865d);
        }
        this.f39246d = iM2865d;
        int size = this.f39243a.size() + iM2865d2;
        this.f39248f = size;
        return size;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        C9554e c9554e = new C9554e();
        List list = Collections.EMPTY_LIST;
        c9554e.f39218c = list;
        c9554e.f39219d = list;
        return c9554e;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C9554e c9554e = new C9554e();
        List list = Collections.EMPTY_LIST;
        c9554e.f39218c = list;
        c9554e.f39219d = list;
        c9554e.m18706g(this);
        return c9554e;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        for (int i11 = 0; i11 < this.f39244b.size(); i11++) {
            c1192c.m2889v(1, (AbstractC10811a) this.f39244b.get(i11));
        }
        if (this.f39245c.size() > 0) {
            c1192c.m2874C(42);
            c1192c.m2874C(this.f39246d);
        }
        for (int i12 = 0; i12 < this.f39245c.size(); i12++) {
            c1192c.m2888u(((Integer) this.f39245c.get(i12)).intValue());
        }
        c1192c.m2892y(this.f39243a);
    }

    public C9558i(C9554e c9554e) {
        this.f39246d = -1;
        this.f39247e = (byte) -1;
        this.f39248f = -1;
        this.f39243a = c9554e.f43155a;
    }

    public C9558i(C10819e c10819e, C10823g c10823g) {
        this.f39246d = -1;
        this.f39247e = (byte) -1;
        this.f39248f = -1;
        List list = Collections.EMPTY_LIST;
        this.f39244b = list;
        this.f39245c = list;
        C10815c c10815c = new C10815c();
        C1192c c1192cM2871p = C1192c.m2871p(c10815c, 1);
        boolean z9 = false;
        int i11 = 0;
        while (!z9) {
            try {
                try {
                    try {
                        int iM20185n = c10819e.m20185n();
                        if (iM20185n != 0) {
                            if (iM20185n == 10) {
                                if ((i11 & 1) != 1) {
                                    this.f39244b = new ArrayList();
                                    i11 |= 1;
                                }
                                this.f39244b.add(c10819e.m20178g(C9557h.f39228Z, c10823g));
                            } else if (iM20185n == 40) {
                                if ((i11 & 2) != 2) {
                                    this.f39245c = new ArrayList();
                                    i11 |= 2;
                                }
                                this.f39245c.add(Integer.valueOf(c10819e.m20182k()));
                            } else if (iM20185n != 42) {
                                if (!c10819e.m20188q(iM20185n, c1192cM2871p)) {
                                }
                            } else {
                                int iM20175d = c10819e.m20175d(c10819e.m20182k());
                                if ((i11 & 2) != 2 && c10819e.m20173b() > 0) {
                                    this.f39245c = new ArrayList();
                                    i11 |= 2;
                                }
                                while (c10819e.m20173b() > 0) {
                                    this.f39245c.add(Integer.valueOf(c10819e.m20182k()));
                                }
                                c10819e.m20174c(iM20175d);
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
                if ((i11 & 1) == 1) {
                    this.f39244b = Collections.unmodifiableList(this.f39244b);
                }
                if ((i11 & 2) == 2) {
                    this.f39245c = Collections.unmodifiableList(this.f39245c);
                }
                try {
                    c1192cM2871p.m2880l();
                } catch (IOException unused) {
                } finally {
                    this.f39243a = c10815c.m20154e();
                }
                throw th2;
            }
        }
        if ((i11 & 1) == 1) {
            this.f39244b = Collections.unmodifiableList(this.f39244b);
        }
        if ((i11 & 2) == 2) {
            this.f39245c = Collections.unmodifiableList(this.f39245c);
        }
        try {
            c1192cM2871p.m2880l();
        } catch (IOException unused2) {
        } finally {
            this.f39243a = c10815c.m20154e();
        }
    }
}
