package pw;

import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8295c1 extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: H */
    public EnumC8301e1 f34952H;

    /* JADX INFO: renamed from: b */
    public int f34953b;

    /* JADX INFO: renamed from: c */
    public int f34954c;

    /* JADX INFO: renamed from: d */
    public int f34955d;

    /* JADX INFO: renamed from: e */
    public EnumC8298d1 f34956e;

    /* JADX INFO: renamed from: f */
    public int f34957f;

    /* JADX INFO: renamed from: s */
    public int f34958s;

    /* JADX INFO: renamed from: g */
    public static C8295c1 m17402g() {
        C8295c1 c8295c1 = new C8295c1();
        c8295c1.f34956e = EnumC8298d1.ERROR;
        c8295c1.f34952H = EnumC8301e1.LANGUAGE_VERSION;
        return c8295c1;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8304f1 c8304f1M17403f = m17403f();
        c8304f1M17403f.mo17391b();
        return c8304f1M17403f;
    }

    public final Object clone() {
        C8295c1 c8295c1M17402g = m17402g();
        c8295c1M17402g.m17404i(m17403f());
        return c8295c1M17402g;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8304f1 c8304f1 = null;
        try {
            try {
                C8304f1.f35002X.getClass();
                m17404i(new C8304f1(c10819e));
                return this;
            } catch (C10843t e2) {
                C8304f1 c8304f2 = (C8304f1) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8304f1 = c8304f2;
                    if (c8304f1 != null) {
                        m17404i(c8304f1);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8304f1 != null) {
                m17404i(c8304f1);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17404i((C8304f1) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C8304f1 m17403f() {
        C8304f1 c8304f1 = new C8304f1(this);
        int i11 = this.f34953b;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8304f1.f35008c = this.f34954c;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8304f1.f35009d = this.f34955d;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8304f1.f35010e = this.f34956e;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c8304f1.f35011f = this.f34957f;
        if ((i11 & 16) == 16) {
            i12 |= 16;
        }
        c8304f1.f35012s = this.f34958s;
        if ((i11 & 32) == 32) {
            i12 |= 32;
        }
        c8304f1.f35003H = this.f34952H;
        c8304f1.f35007b = i12;
        return c8304f1;
    }

    /* JADX INFO: renamed from: i */
    public final void m17404i(C8304f1 c8304f1) {
        if (c8304f1 == C8304f1.f35001Q) {
            return;
        }
        int i11 = c8304f1.f35007b;
        if ((i11 & 1) == 1) {
            int i12 = c8304f1.f35008c;
            this.f34953b = 1 | this.f34953b;
            this.f34954c = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8304f1.f35009d;
            this.f34953b = 2 | this.f34953b;
            this.f34955d = i13;
        }
        if ((i11 & 4) == 4) {
            EnumC8298d1 enumC8298d1 = c8304f1.f35010e;
            enumC8298d1.getClass();
            this.f34953b = 4 | this.f34953b;
            this.f34956e = enumC8298d1;
        }
        int i14 = c8304f1.f35007b;
        if ((i14 & 8) == 8) {
            int i15 = c8304f1.f35011f;
            this.f34953b = 8 | this.f34953b;
            this.f34957f = i15;
        }
        if ((i14 & 16) == 16) {
            int i16 = c8304f1.f35012s;
            this.f34953b = 16 | this.f34953b;
            this.f34958s = i16;
        }
        if ((i14 & 32) == 32) {
            EnumC8301e1 enumC8301e1 = c8304f1.f35003H;
            enumC8301e1.getClass();
            this.f34953b = 32 | this.f34953b;
            this.f34952H = enumC8301e1;
        }
        this.f43155a = this.f43155a.m20157f(c8304f1.f35006a);
    }
}
