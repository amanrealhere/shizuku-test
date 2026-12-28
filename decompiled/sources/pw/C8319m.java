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

/* JADX INFO: renamed from: pw.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C8319m extends AbstractC10833l {

    /* JADX INFO: renamed from: H */
    public List f35167H;

    /* JADX INFO: renamed from: L */
    public List f35168L;

    /* JADX INFO: renamed from: d */
    public int f35169d;

    /* JADX INFO: renamed from: e */
    public int f35170e;

    /* JADX INFO: renamed from: f */
    public List f35171f;

    /* JADX INFO: renamed from: s */
    public List f35172s;

    /* JADX INFO: renamed from: i */
    public static C8319m m17431i() {
        C8319m c8319m = new C8319m();
        c8319m.f35170e = 6;
        List list = Collections.EMPTY_LIST;
        c8319m.f35171f = list;
        c8319m.f35172s = list;
        c8319m.f35167H = list;
        c8319m.f35168L = list;
        return c8319m;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8321n c8321nM17432g = m17432g();
        if (c8321nM17432g.mo17391b()) {
            return c8321nM17432g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8319m c8319mM17431i = m17431i();
        c8319mM17431i.m17433k(m17432g());
        return c8319mM17431i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8321n c8321n = null;
        try {
            try {
                C8321n.f35183X.getClass();
                m17433k(new C8321n(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8321n c8321n2 = (C8321n) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8321n = c8321n2;
                    if (c8321n != null) {
                        m17433k(c8321n);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8321n != null) {
                m17433k(c8321n);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17433k((C8321n) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8321n m17432g() {
        C8321n c8321n = new C8321n(this);
        int i11 = this.f35169d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8321n.f35189d = this.f35170e;
        if ((i11 & 2) == 2) {
            this.f35171f = Collections.unmodifiableList(this.f35171f);
            this.f35169d &= -3;
        }
        c8321n.f35190e = this.f35171f;
        if ((this.f35169d & 4) == 4) {
            this.f35172s = Collections.unmodifiableList(this.f35172s);
            this.f35169d &= -5;
        }
        c8321n.f35191f = this.f35172s;
        if ((this.f35169d & 8) == 8) {
            this.f35167H = Collections.unmodifiableList(this.f35167H);
            this.f35169d &= -9;
        }
        c8321n.f35192s = this.f35167H;
        if ((this.f35169d & 16) == 16) {
            this.f35168L = Collections.unmodifiableList(this.f35168L);
            this.f35169d &= -17;
        }
        c8321n.f35184H = this.f35168L;
        c8321n.f35188c = i12;
        return c8321n;
    }

    /* JADX INFO: renamed from: k */
    public final void m17433k(C8321n c8321n) {
        if (c8321n == C8321n.f35182Q) {
            return;
        }
        if ((c8321n.f35188c & 1) == 1) {
            int i11 = c8321n.f35189d;
            this.f35169d = 1 | this.f35169d;
            this.f35170e = i11;
        }
        if (!c8321n.f35190e.isEmpty()) {
            if (this.f35171f.isEmpty()) {
                this.f35171f = c8321n.f35190e;
                this.f35169d &= -3;
            } else {
                if ((this.f35169d & 2) != 2) {
                    this.f35171f = new ArrayList(this.f35171f);
                    this.f35169d |= 2;
                }
                this.f35171f.addAll(c8321n.f35190e);
            }
        }
        if (!c8321n.f35191f.isEmpty()) {
            if (this.f35172s.isEmpty()) {
                this.f35172s = c8321n.f35191f;
                this.f35169d &= -5;
            } else {
                if ((this.f35169d & 4) != 4) {
                    this.f35172s = new ArrayList(this.f35172s);
                    this.f35169d |= 4;
                }
                this.f35172s.addAll(c8321n.f35191f);
            }
        }
        if (!c8321n.f35192s.isEmpty()) {
            if (this.f35167H.isEmpty()) {
                this.f35167H = c8321n.f35192s;
                this.f35169d &= -9;
            } else {
                if ((this.f35169d & 8) != 8) {
                    this.f35167H = new ArrayList(this.f35167H);
                    this.f35169d |= 8;
                }
                this.f35167H.addAll(c8321n.f35192s);
            }
        }
        if (!c8321n.f35184H.isEmpty()) {
            if (this.f35168L.isEmpty()) {
                this.f35168L = c8321n.f35184H;
                this.f35169d &= -17;
            } else {
                if ((this.f35169d & 16) != 16) {
                    this.f35168L = new ArrayList(this.f35168L);
                    this.f35169d |= 16;
                }
                this.f35168L.addAll(c8321n.f35184H);
            }
        }
        m20208f(c8321n);
        this.f43155a = this.f43155a.m20157f(c8321n.f35187b);
    }
}
