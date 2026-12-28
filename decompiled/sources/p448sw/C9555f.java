package p448sw;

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

/* JADX INFO: renamed from: sw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9555f extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: H */
    public List f39220H;

    /* JADX INFO: renamed from: b */
    public int f39221b;

    /* JADX INFO: renamed from: c */
    public int f39222c;

    /* JADX INFO: renamed from: d */
    public int f39223d;

    /* JADX INFO: renamed from: e */
    public Object f39224e;

    /* JADX INFO: renamed from: f */
    public EnumC9556g f39225f;

    /* JADX INFO: renamed from: s */
    public List f39226s;

    /* JADX INFO: renamed from: g */
    public static C9555f m18707g() {
        C9555f c9555f = new C9555f();
        c9555f.f39222c = 1;
        c9555f.f39224e = "";
        c9555f.f39225f = EnumC9556g.NONE;
        List list = Collections.EMPTY_LIST;
        c9555f.f39226s = list;
        c9555f.f39220H = list;
        return c9555f;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C9557h c9557hM18708f = m18708f();
        c9557hM18708f.mo17391b();
        return c9557hM18708f;
    }

    public final Object clone() {
        C9555f c9555fM18707g = m18707g();
        c9555fM18707g.m18709i(m18708f());
        return c9555fM18707g;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C9557h c9557h = null;
        try {
            try {
                C9557h.f39228Z.getClass();
                m18709i(new C9557h(c10819e));
                return this;
            } catch (C10843t e2) {
                C9557h c9557h2 = (C9557h) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c9557h = c9557h2;
                    if (c9557h != null) {
                        m18709i(c9557h);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c9557h != null) {
                m18709i(c9557h);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m18709i((C9557h) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C9557h m18708f() {
        C9557h c9557h = new C9557h(this);
        int i11 = this.f39221b;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c9557h.f39236c = this.f39222c;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c9557h.f39237d = this.f39223d;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c9557h.f39238e = this.f39224e;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c9557h.f39239f = this.f39225f;
        if ((i11 & 16) == 16) {
            this.f39226s = Collections.unmodifiableList(this.f39226s);
            this.f39221b &= -17;
        }
        c9557h.f39240s = this.f39226s;
        if ((this.f39221b & 32) == 32) {
            this.f39220H = Collections.unmodifiableList(this.f39220H);
            this.f39221b &= -33;
        }
        c9557h.f39230L = this.f39220H;
        c9557h.f39235b = i12;
        return c9557h;
    }

    /* JADX INFO: renamed from: i */
    public final void m18709i(C9557h c9557h) {
        if (c9557h == C9557h.f39227Y) {
            return;
        }
        int i11 = c9557h.f39235b;
        if ((i11 & 1) == 1) {
            int i12 = c9557h.f39236c;
            this.f39221b = 1 | this.f39221b;
            this.f39222c = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c9557h.f39237d;
            this.f39221b = 2 | this.f39221b;
            this.f39223d = i13;
        }
        if ((i11 & 4) == 4) {
            this.f39221b |= 4;
            this.f39224e = c9557h.f39238e;
        }
        if ((i11 & 8) == 8) {
            EnumC9556g enumC9556g = c9557h.f39239f;
            enumC9556g.getClass();
            this.f39221b = 8 | this.f39221b;
            this.f39225f = enumC9556g;
        }
        if (!c9557h.f39240s.isEmpty()) {
            if (this.f39226s.isEmpty()) {
                this.f39226s = c9557h.f39240s;
                this.f39221b &= -17;
            } else {
                if ((this.f39221b & 16) != 16) {
                    this.f39226s = new ArrayList(this.f39226s);
                    this.f39221b |= 16;
                }
                this.f39226s.addAll(c9557h.f39240s);
            }
        }
        if (!c9557h.f39230L.isEmpty()) {
            if (this.f39220H.isEmpty()) {
                this.f39220H = c9557h.f39230L;
                this.f39221b &= -33;
            } else {
                if ((this.f39221b & 32) != 32) {
                    this.f39220H = new ArrayList(this.f39220H);
                    this.f39221b |= 32;
                }
                this.f39220H.addAll(c9557h.f39230L);
            }
        }
        this.f43155a = this.f43155a.m20157f(c9557h.f39234a);
    }
}
