package pw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C8341x extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: H */
    public List f35326H;

    /* JADX INFO: renamed from: L */
    public List f35327L;

    /* JADX INFO: renamed from: b */
    public int f35328b;

    /* JADX INFO: renamed from: c */
    public int f35329c;

    /* JADX INFO: renamed from: d */
    public int f35330d;

    /* JADX INFO: renamed from: e */
    public EnumC8343y f35331e;

    /* JADX INFO: renamed from: f */
    public C8334t0 f35332f;

    /* JADX INFO: renamed from: s */
    public int f35333s;

    /* JADX INFO: renamed from: g */
    public static C8341x m17467g() {
        C8341x c8341x = new C8341x();
        c8341x.f35331e = EnumC8343y.TRUE;
        c8341x.f35332f = C8334t0.f35250l2;
        List list = Collections.EMPTY_LIST;
        c8341x.f35326H = list;
        c8341x.f35327L = list;
        return c8341x;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8345z c8345zM17468f = m17468f();
        if (c8345zM17468f.mo17391b()) {
            return c8345zM17468f;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8341x c8341xM17467g = m17467g();
        c8341xM17467g.m17469i(m17468f());
        return c8341xM17467g;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8345z c8345z = null;
        try {
            try {
                C8345z.f35349Y.getClass();
                m17469i(new C8345z(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8345z c8345z2 = (C8345z) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8345z = c8345z2;
                    if (c8345z != null) {
                        m17469i(c8345z);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8345z != null) {
                m17469i(c8345z);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17469i((C8345z) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C8345z m17468f() {
        C8345z c8345z = new C8345z(this);
        int i11 = this.f35328b;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8345z.f35356c = this.f35329c;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8345z.f35357d = this.f35330d;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8345z.f35358e = this.f35331e;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c8345z.f35359f = this.f35332f;
        if ((i11 & 16) == 16) {
            i12 |= 16;
        }
        c8345z.f35360s = this.f35333s;
        if ((i11 & 32) == 32) {
            this.f35326H = Collections.unmodifiableList(this.f35326H);
            this.f35328b &= -33;
        }
        c8345z.f35350H = this.f35326H;
        if ((this.f35328b & 64) == 64) {
            this.f35327L = Collections.unmodifiableList(this.f35327L);
            this.f35328b &= -65;
        }
        c8345z.f35351L = this.f35327L;
        c8345z.f35355b = i12;
        return c8345z;
    }

    /* JADX INFO: renamed from: i */
    public final void m17469i(C8345z c8345z) {
        C8334t0 c8334t0;
        if (c8345z == C8345z.f35348X) {
            return;
        }
        int i11 = c8345z.f35355b;
        if ((i11 & 1) == 1) {
            int i12 = c8345z.f35356c;
            this.f35328b = 1 | this.f35328b;
            this.f35329c = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8345z.f35357d;
            this.f35328b = 2 | this.f35328b;
            this.f35330d = i13;
        }
        if ((i11 & 4) == 4) {
            EnumC8343y enumC8343y = c8345z.f35358e;
            enumC8343y.getClass();
            this.f35328b = 4 | this.f35328b;
            this.f35331e = enumC8343y;
        }
        if ((c8345z.f35355b & 8) == 8) {
            C8334t0 c8334t1 = c8345z.f35359f;
            if ((this.f35328b & 8) != 8 || (c8334t0 = this.f35332f) == C8334t0.f35250l2) {
                this.f35332f = c8334t1;
            } else {
                C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t0);
                c8332s0M17455s.m17454k(c8334t1);
                this.f35332f = c8332s0M17455s.m17453g();
            }
            this.f35328b |= 8;
        }
        if ((c8345z.f35355b & 16) == 16) {
            int i14 = c8345z.f35360s;
            this.f35328b = 16 | this.f35328b;
            this.f35333s = i14;
        }
        if (!c8345z.f35350H.isEmpty()) {
            if (this.f35326H.isEmpty()) {
                this.f35326H = c8345z.f35350H;
                this.f35328b &= -33;
            } else {
                if ((this.f35328b & 32) != 32) {
                    this.f35326H = new ArrayList(this.f35326H);
                    this.f35328b |= 32;
                }
                this.f35326H.addAll(c8345z.f35350H);
            }
        }
        if (!c8345z.f35351L.isEmpty()) {
            if (this.f35327L.isEmpty()) {
                this.f35327L = c8345z.f35351L;
                this.f35328b &= -65;
            } else {
                if ((this.f35328b & 64) != 64) {
                    this.f35327L = new ArrayList(this.f35327L);
                    this.f35328b |= 64;
                }
                this.f35327L.addAll(c8345z.f35351L);
            }
        }
        this.f43155a = this.f43155a.m20157f(c8345z.f35354a);
    }
}
