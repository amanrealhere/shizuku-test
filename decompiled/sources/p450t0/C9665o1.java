package p450t0;

import java.util.ArrayList;
import p004a3.AbstractC0073a;
import p042c2.C1474v;

/* JADX INFO: renamed from: t0.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9665o1 {

    /* JADX INFO: renamed from: a */
    public final C9668p1 f39926a;

    /* JADX INFO: renamed from: b */
    public final int[] f39927b;

    /* JADX INFO: renamed from: c */
    public final int f39928c;

    /* JADX INFO: renamed from: d */
    public final Object[] f39929d;

    /* JADX INFO: renamed from: e */
    public final int f39930e;

    /* JADX INFO: renamed from: f */
    public boolean f39931f;

    /* JADX INFO: renamed from: g */
    public int f39932g;

    /* JADX INFO: renamed from: h */
    public int f39933h;

    /* JADX INFO: renamed from: i */
    public int f39934i;

    /* JADX INFO: renamed from: j */
    public final C1474v f39935j;

    /* JADX INFO: renamed from: k */
    public int f39936k;

    /* JADX INFO: renamed from: l */
    public int f39937l;

    /* JADX INFO: renamed from: m */
    public int f39938m;

    /* JADX INFO: renamed from: n */
    public boolean f39939n;

    public C9665o1(C9668p1 c9668p1) {
        this.f39926a = c9668p1;
        this.f39927b = c9668p1.f39943a;
        int i11 = c9668p1.f39944b;
        this.f39928c = i11;
        this.f39929d = c9668p1.f39945c;
        this.f39930e = c9668p1.f39946d;
        this.f39933h = i11;
        this.f39934i = -1;
        this.f39935j = new C1474v(1, false);
    }

    /* JADX INFO: renamed from: a */
    public final C9625c m18884a(int i11) {
        ArrayList arrayList = this.f39926a.f39940H;
        int iM18754L = C9629d.m18754L(arrayList, i11, this.f39928c);
        if (iM18754L >= 0) {
            return (C9625c) arrayList.get(iM18754L);
        }
        C9625c c9625c = new C9625c(i11);
        arrayList.add(-(iM18754L + 1), c9625c);
        return c9625c;
    }

    /* JADX INFO: renamed from: b */
    public final Object m18885b(int i11, int[] iArr) {
        int length;
        if (!C9629d.m18768i(i11, iArr)) {
            return C9654l.f39858a;
        }
        int i12 = i11 * 5;
        if (i12 >= iArr.length) {
            length = iArr.length;
        } else {
            int i13 = iArr[i12 + 4];
            int i14 = 1;
            switch (iArr[i12 + 1] >> 29) {
                case 0:
                    i14 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                    break;
                case 3:
                case 5:
                case 6:
                    i14 = 2;
                    break;
                default:
                    i14 = 3;
                    break;
            }
            length = i14 + i13;
        }
        return this.f39929d[length];
    }

    /* JADX INFO: renamed from: c */
    public final void m18886c() {
        int i11;
        this.f39931f = true;
        C9668p1 c9668p1 = this.f39926a;
        c9668p1.getClass();
        if (this.f39926a != c9668p1 || (i11 = c9668p1.f39947e) <= 0) {
            C9629d.m18778s("Unexpected reader close()");
            throw null;
        }
        c9668p1.f39947e = i11 - 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m18887d() {
        if (this.f39936k == 0) {
            if (!(this.f39932g == this.f39933h)) {
                C9629d.m18778s("endGroup() not called at the end of a group");
                throw null;
            }
            int i11 = this.f39934i;
            int[] iArr = this.f39927b;
            int iM18773n = C9629d.m18773n(i11, iArr);
            this.f39934i = iM18773n;
            int i12 = this.f39928c;
            this.f39933h = iM18773n < 0 ? i12 : C9629d.m18767h(iM18773n, iArr) + iM18773n;
            int iM3306b = this.f39935j.m3306b();
            if (iM3306b < 0) {
                this.f39937l = 0;
                this.f39938m = 0;
            } else {
                this.f39937l = iM3306b;
                this.f39938m = iM18773n >= i12 - 1 ? this.f39930e : C9629d.m18766g(iM18773n + 1, iArr);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m18888e() {
        int i11 = this.f39932g;
        if (i11 < this.f39933h) {
            return m18885b(i11, this.f39927b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final int m18889f() {
        int i11 = this.f39932g;
        if (i11 >= this.f39933h) {
            return 0;
        }
        return this.f39927b[i11 * 5];
    }

    /* JADX INFO: renamed from: g */
    public final Object m18890g(int i11, int i12) {
        int[] iArr = this.f39927b;
        int iM18775p = C9629d.m18775p(i11, iArr);
        int i13 = i11 + 1;
        int i14 = iM18775p + i12;
        return i14 < (i13 < this.f39928c ? iArr[(i13 * 5) + 4] : this.f39930e) ? this.f39929d[i14] : C9654l.f39858a;
    }

    /* JADX INFO: renamed from: h */
    public final Object m18891h() {
        int i11;
        if (this.f39936k > 0 || (i11 = this.f39937l) >= this.f39938m) {
            this.f39939n = false;
            return C9654l.f39858a;
        }
        this.f39939n = true;
        this.f39937l = i11 + 1;
        return this.f39929d[i11];
    }

    /* JADX INFO: renamed from: i */
    public final Object m18892i(int i11) {
        int[] iArr = this.f39927b;
        if (!C9629d.m18770k(i11, iArr)) {
            return null;
        }
        if (!C9629d.m18770k(i11, iArr)) {
            return C9654l.f39858a;
        }
        return this.f39929d[iArr[(i11 * 5) + 4]];
    }

    /* JADX INFO: renamed from: j */
    public final Object m18893j(int i11, int[] iArr) {
        if (!C9629d.m18769j(i11, iArr)) {
            return null;
        }
        int i12 = i11 * 5;
        int i13 = iArr[i12 + 4];
        int i14 = 1;
        switch (iArr[i12 + 1] >> 30) {
            case 0:
                i14 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i14 = 2;
                break;
            default:
                i14 = 3;
                break;
        }
        return this.f39929d[i14 + i13];
    }

    /* JADX INFO: renamed from: k */
    public final void m18894k(int i11) {
        if (!(this.f39936k == 0)) {
            C9629d.m18778s("Cannot reposition while in an empty region");
            throw null;
        }
        this.f39932g = i11;
        int[] iArr = this.f39927b;
        int i12 = this.f39928c;
        int iM18773n = i11 < i12 ? C9629d.m18773n(i11, iArr) : -1;
        this.f39934i = iM18773n;
        if (iM18773n < 0) {
            this.f39933h = i12;
        } else {
            this.f39933h = C9629d.m18767h(iM18773n, iArr) + iM18773n;
        }
        this.f39937l = 0;
        this.f39938m = 0;
    }

    /* JADX INFO: renamed from: l */
    public final int m18895l() {
        if (!(this.f39936k == 0)) {
            C9629d.m18778s("Cannot skip while in an empty region");
            throw null;
        }
        int i11 = this.f39932g;
        int[] iArr = this.f39927b;
        int iM18772m = C9629d.m18770k(i11, iArr) ? 1 : C9629d.m18772m(this.f39932g, iArr);
        int i12 = this.f39932g;
        this.f39932g = C9629d.m18767h(i12, iArr) + i12;
        return iM18772m;
    }

    /* JADX INFO: renamed from: m */
    public final void m18896m() {
        if (!(this.f39936k == 0)) {
            C9629d.m18778s("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f39932g = this.f39933h;
        this.f39937l = 0;
        this.f39938m = 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m18897n() {
        if (this.f39936k <= 0) {
            int i11 = this.f39934i;
            int i12 = this.f39932g;
            int[] iArr = this.f39927b;
            if (C9629d.m18773n(i12, iArr) != i11) {
                C9629d.m18756N("Invalid slot table detected");
                throw null;
            }
            int i13 = this.f39937l;
            int i14 = this.f39938m;
            C1474v c1474v = this.f39935j;
            if (i13 == 0 && i14 == 0) {
                c1474v.m3307c(-1);
            } else {
                c1474v.m3307c(i13);
            }
            this.f39934i = i12;
            this.f39933h = C9629d.m18767h(i12, iArr) + i12;
            int i15 = i12 + 1;
            this.f39932g = i15;
            this.f39937l = C9629d.m18775p(i12, iArr);
            this.f39938m = i12 >= this.f39928c + (-1) ? this.f39930e : C9629d.m18766g(i15, iArr);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f39932g);
        sb2.append(", key=");
        sb2.append(m18889f());
        sb2.append(", parent=");
        sb2.append(this.f39934i);
        sb2.append(", end=");
        return AbstractC0073a.m166r(sb2, this.f39933h, ')');
    }
}
