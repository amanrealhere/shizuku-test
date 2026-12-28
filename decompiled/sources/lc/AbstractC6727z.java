package lc;

import p392qc.C8561b;
import p392qc.C8563d;

/* JADX INFO: renamed from: lc.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6727z extends AbstractC6717p implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f29312a;

    /* JADX INFO: renamed from: b */
    public int f29313b;

    /* JADX INFO: renamed from: c */
    public C6726y f29314c;

    /* JADX INFO: renamed from: d */
    public int f29315d;

    public AbstractC6727z(int i11, int i12) {
        if (i11 <= 0 || ((i11 - 1) & i11) != 0) {
            throw new IllegalArgumentException("invalid alignment");
        }
        if (i12 < -1) {
            throw new IllegalArgumentException("writeSize < -1");
        }
        this.f29312a = i11;
        this.f29313b = i12;
        this.f29314c = null;
        this.f29315d = -1;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: c */
    public final int mo14823c() {
        int i11 = this.f29313b;
        if (i11 >= 0) {
            return i11;
        }
        throw new UnsupportedOperationException("writeSize is unknown");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AbstractC6727z abstractC6727z = (AbstractC6727z) obj;
        if (this == abstractC6727z) {
            return 0;
        }
        EnumC6718q enumC6718qMo14819b = mo14819b();
        EnumC6718q enumC6718qMo14819b2 = abstractC6727z.mo14819b();
        return enumC6718qMo14819b != enumC6718qMo14819b2 ? enumC6718qMo14819b.compareTo(enumC6718qMo14819b2) : mo14820e(abstractC6727z);
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: d */
    public final void mo14824d(C6703f c6703f, C8561b c8561b) {
        c8561b.m17658a(this.f29312a);
        try {
            if (this.f29313b < 0) {
                throw new UnsupportedOperationException("writeSize is unknown");
            }
            int iM14868f = m14868f();
            if (c8561b.f36180c == iM14868f) {
                mo14822k(c6703f, c8561b);
                return;
            }
            throw new C8563d(null, "expected cursor " + iM14868f + "; actual value: " + c8561b.f36180c);
        } catch (RuntimeException e2) {
            throw C8563d.m17671a(e2, "...while writing " + this);
        }
    }

    /* JADX INFO: renamed from: e */
    public int mo14820e(AbstractC6727z abstractC6727z) {
        throw new UnsupportedOperationException("unsupported");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AbstractC6727z abstractC6727z = (AbstractC6727z) obj;
        return mo14819b() == abstractC6727z.mo14819b() && mo14820e(abstractC6727z) == 0;
    }

    /* JADX INFO: renamed from: f */
    public final int m14868f() {
        int i11 = this.f29315d;
        if (i11 < 0) {
            throw new RuntimeException("offset not yet known");
        }
        C6726y c6726y = this.f29314c;
        if (i11 < 0) {
            c6726y.getClass();
            throw new IllegalArgumentException("relative < 0");
        }
        int i12 = c6726y.f29261d;
        if (i12 >= 0) {
            return i12 + i11;
        }
        throw new RuntimeException("fileOffset not yet set");
    }

    /* JADX INFO: renamed from: g */
    public final String m14869g() {
        return "[" + Integer.toHexString(m14868f()) + ']';
    }

    /* JADX INFO: renamed from: h */
    public final int m14870h(C6726y c6726y, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("offset < 0");
        }
        if (this.f29314c != null) {
            throw new RuntimeException("already written");
        }
        int i12 = this.f29312a - 1;
        int i13 = (i11 + i12) & (~i12);
        this.f29314c = c6726y;
        this.f29315d = i13;
        mo14821i(c6726y, i13);
        return i13;
    }

    /* JADX INFO: renamed from: i */
    public void mo14821i(C6726y c6726y, int i11) {
    }

    /* JADX INFO: renamed from: j */
    public final void m14871j(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("writeSize < 0");
        }
        if (this.f29313b >= 0) {
            throw new UnsupportedOperationException("writeSize already set");
        }
        this.f29313b = i11;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo14822k(C6703f c6703f, C8561b c8561b);
}
