package nc;

import p392qc.AbstractC8564e;
import p392qc.C8566g;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: nc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7522b extends AbstractC8564e {

    /* JADX INFO: renamed from: c */
    public final C8566g f31416c;

    /* JADX INFO: renamed from: d */
    public int f31417d;

    public C7522b(int i11) {
        super(i11);
        this.f31416c = new C8566g(i11);
        this.f31417d = -1;
    }

    /* JADX INFO: renamed from: g */
    public final int m16049g() {
        C8566g c8566g = this.f31416c;
        int i11 = c8566g.f36194c - 1;
        while (i11 >= 0 && c8566g.m17676e(i11) < 0) {
            i11--;
        }
        int i12 = i11 + 1;
        if (i12 < 0) {
            c8566g.getClass();
            throw new IllegalArgumentException("newSize < 0");
        }
        if (i12 > c8566g.f36194c) {
            throw new IllegalArgumentException("newSize > size");
        }
        c8566g.m17678c();
        c8566g.f36194c = i12;
        return i12;
    }

    /* JADX INFO: renamed from: h */
    public final C7521a m16050h(int i11) {
        C8566g c8566g = this.f31416c;
        int iM17676e = i11 >= c8566g.f36194c ? -1 : c8566g.m17676e(i11);
        if (iM17676e >= 0) {
            return (C7521a) m17672d(iM17676e);
        }
        throw new IllegalArgumentException("no such label: ".concat(AbstractC11828o6.m21129b(i11)));
    }

    /* JADX INFO: renamed from: i */
    public final void m16051i(int i11, C7521a c7521a) {
        C7521a c7521a2 = (C7521a) this.f36185b[i11];
        m17673e(i11, c7521a);
        C8566g c8566g = this.f31416c;
        if (c7521a2 != null) {
            c8566g.m17677f(c7521a2.f31412a, -1);
        }
        int i12 = c7521a.f31412a;
        int i13 = c8566g.f36194c;
        for (int i14 = 0; i14 <= i12 - i13; i14++) {
            c8566g.m17675d(-1);
        }
        c8566g.m17677f(i12, i11);
    }
}
