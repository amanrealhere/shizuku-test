package pw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10833l;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8340w0 extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public EnumC8342x0 f35319H;

    /* JADX INFO: renamed from: L */
    public List f35320L;

    /* JADX INFO: renamed from: M */
    public List f35321M;

    /* JADX INFO: renamed from: d */
    public int f35322d;

    /* JADX INFO: renamed from: e */
    public int f35323e;

    /* JADX INFO: renamed from: f */
    public int f35324f;

    /* JADX INFO: renamed from: s */
    public boolean f35325s;

    /* JADX INFO: renamed from: i */
    public static C8340w0 m17464i() {
        C8340w0 c8340w0 = new C8340w0();
        c8340w0.f35319H = EnumC8342x0.INV;
        List list = Collections.EMPTY_LIST;
        c8340w0.f35320L = list;
        c8340w0.f35321M = list;
        return c8340w0;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8344y0 c8344y0M17465g = m17465g();
        if (c8344y0M17465g.mo17391b()) {
            return c8344y0M17465g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8340w0 c8340w0M17464i = m17464i();
        c8340w0M17464i.m17466k(m17465g());
        return c8340w0M17464i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8344y0 c8344y0 = null;
        try {
            try {
                C8344y0.f35336Z.getClass();
                m17466k(new C8344y0(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8344y0 c8344y1 = (C8344y0) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8344y0 = c8344y1;
                    if (c8344y0 != null) {
                        m17466k(c8344y0);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8344y0 != null) {
                m17466k(c8344y0);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17466k((C8344y0) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8344y0 m17465g() {
        C8344y0 c8344y0 = new C8344y0(this);
        int i11 = this.f35322d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8344y0.f35344d = this.f35323e;
        if ((i11 & 2) == 2) {
            i12 |= 2;
        }
        c8344y0.f35345e = this.f35324f;
        if ((i11 & 4) == 4) {
            i12 |= 4;
        }
        c8344y0.f35346f = this.f35325s;
        if ((i11 & 8) == 8) {
            i12 |= 8;
        }
        c8344y0.f35347s = this.f35319H;
        if ((i11 & 16) == 16) {
            this.f35320L = Collections.unmodifiableList(this.f35320L);
            this.f35322d &= -17;
        }
        c8344y0.f35337H = this.f35320L;
        if ((this.f35322d & 32) == 32) {
            this.f35321M = Collections.unmodifiableList(this.f35321M);
            this.f35322d &= -33;
        }
        c8344y0.f35338L = this.f35321M;
        c8344y0.f35343c = i12;
        return c8344y0;
    }

    /* JADX INFO: renamed from: k */
    public final void m17466k(C8344y0 c8344y0) {
        if (c8344y0 == C8344y0.f35335Y) {
            return;
        }
        int i11 = c8344y0.f35343c;
        if ((i11 & 1) == 1) {
            int i12 = c8344y0.f35344d;
            this.f35322d = 1 | this.f35322d;
            this.f35323e = i12;
        }
        if ((i11 & 2) == 2) {
            int i13 = c8344y0.f35345e;
            this.f35322d = 2 | this.f35322d;
            this.f35324f = i13;
        }
        if ((i11 & 4) == 4) {
            boolean z9 = c8344y0.f35346f;
            this.f35322d = 4 | this.f35322d;
            this.f35325s = z9;
        }
        if ((i11 & 8) == 8) {
            EnumC8342x0 enumC8342x0 = c8344y0.f35347s;
            enumC8342x0.getClass();
            this.f35322d = 8 | this.f35322d;
            this.f35319H = enumC8342x0;
        }
        if (!c8344y0.f35337H.isEmpty()) {
            if (this.f35320L.isEmpty()) {
                this.f35320L = c8344y0.f35337H;
                this.f35322d &= -17;
            } else {
                if ((this.f35322d & 16) != 16) {
                    this.f35320L = new ArrayList(this.f35320L);
                    this.f35322d |= 16;
                }
                this.f35320L.addAll(c8344y0.f35337H);
            }
        }
        if (!c8344y0.f35338L.isEmpty()) {
            if (this.f35321M.isEmpty()) {
                this.f35321M = c8344y0.f35338L;
                this.f35322d &= -33;
            } else {
                if ((this.f35322d & 32) != 32) {
                    this.f35321M = new ArrayList(this.f35321M);
                    this.f35322d |= 32;
                }
                this.f35321M.addAll(c8344y0.f35338L);
            }
        }
        m20208f(c8344y0);
        this.f43155a = this.f43155a.m20157f(c8344y0.f35342b);
    }
}
