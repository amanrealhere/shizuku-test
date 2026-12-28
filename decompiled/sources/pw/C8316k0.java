package pw;

import androidx.fragment.app.C0436e0;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8316k0 extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public int f35155b;

    /* JADX INFO: renamed from: c */
    public int f35156c;

    /* JADX INFO: renamed from: d */
    public int f35157d;

    /* JADX INFO: renamed from: e */
    public EnumC8318l0 f35158e;

    /* JADX INFO: renamed from: g */
    public static C8316k0 m17428g() {
        C8316k0 c8316k0 = new C8316k0();
        c8316k0.f35156c = -1;
        c8316k0.f35158e = EnumC8318l0.PACKAGE;
        return c8316k0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8320m0 c8320m0M17429f = m17429f();
        if (c8320m0M17429f.mo17391b()) {
            return c8320m0M17429f;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8316k0 c8316k0M17428g = m17428g();
        c8316k0M17428g.m17430i(m17429f());
        return c8316k0M17428g;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8320m0 c8320m0 = null;
        try {
            try {
                C8320m0.f35174L.getClass();
                m17430i(new C8320m0(c10819e));
                return this;
            } catch (C10843t e2) {
                C8320m0 c8320m1 = (C8320m0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8320m0 = c8320m1;
                    if (c8320m0 != null) {
                        m17430i(c8320m0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8320m0 != null) {
                m17430i(c8320m0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17430i((C8320m0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C8320m0 m17429f() {
        C8320m0 c8320m0 = new C8320m0(this);
        int i11 = this.f35155b;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8320m0.f35177c = this.f35156c;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8320m0.f35178d = this.f35157d;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8320m0.f35179e = this.f35158e;
        c8320m0.f35176b = i12;
        return c8320m0;
    }

    /* JADX INFO: renamed from: i */
    public final void m17430i(C8320m0 c8320m0) {
        if (c8320m0 == C8320m0.f35173H) {
            return;
        }
        int i11 = c8320m0.f35176b;
        if ((i11 & 1) == 1) {
            int i12 = c8320m0.f35177c;
            this.f35155b = 1 | this.f35155b;
            this.f35156c = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8320m0.f35178d;
            this.f35155b = 2 | this.f35155b;
            this.f35157d = i13;
        }
        if ((i11 & 4) == 4) {
            EnumC8318l0 enumC8318l0 = c8320m0.f35179e;
            enumC8318l0.getClass();
            this.f35155b = 4 | this.f35155b;
            this.f35158e = enumC8318l0;
        }
        this.f43155a = this.f43155a.m20157f(c8320m0.f35175a);
    }
}
