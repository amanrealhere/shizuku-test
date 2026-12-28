package bd;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;
import p004a3.C0079g;

/* JADX INFO: renamed from: bd.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1118n extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: L */
    public static final C0079g f4972L = new C0079g(1);

    /* JADX INFO: renamed from: H */
    public C1116l f4973H;

    /* JADX INFO: renamed from: b */
    public final boolean f4975b;

    /* JADX INFO: renamed from: c */
    public C1117m f4976c;

    /* JADX INFO: renamed from: f */
    public final C1117m f4979f;

    /* JADX INFO: renamed from: s */
    public C1116l f4980s;

    /* JADX INFO: renamed from: d */
    public int f4977d = 0;

    /* JADX INFO: renamed from: e */
    public int f4978e = 0;

    /* JADX INFO: renamed from: a */
    public final Comparator f4974a = f4972L;

    public C1118n(boolean z9) {
        this.f4975b = z9;
        this.f4979f = new C1117m(z9);
    }

    /* JADX INFO: renamed from: a */
    public final C1117m m2790a(Object obj, boolean z9) {
        int iCompareTo;
        C1117m c1117m;
        C1117m c1117m2 = this.f4976c;
        C0079g c0079g = f4972L;
        Comparator comparator = this.f4974a;
        if (c1117m2 != null) {
            Comparable comparable = comparator == c0079g ? (Comparable) obj : null;
            while (true) {
                Object obj2 = c1117m2.f4970f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return c1117m2;
                }
                C1117m c1117m3 = iCompareTo < 0 ? c1117m2.f4966b : c1117m2.f4967c;
                if (c1117m3 == null) {
                    break;
                }
                c1117m2 = c1117m3;
            }
        } else {
            iCompareTo = 0;
        }
        C1117m c1117m4 = c1117m2;
        if (!z9) {
            return null;
        }
        C1117m c1117m5 = this.f4979f;
        if (c1117m4 != null) {
            c1117m = new C1117m(this.f4975b, c1117m4, obj, c1117m5, c1117m5.f4969e);
            if (iCompareTo < 0) {
                c1117m4.f4966b = c1117m;
            } else {
                c1117m4.f4967c = c1117m;
            }
            m2791b(c1117m4, true);
        } else {
            if (comparator == c0079g && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            c1117m = new C1117m(this.f4975b, c1117m4, obj, c1117m5, c1117m5.f4969e);
            this.f4976c = c1117m;
        }
        this.f4977d++;
        this.f4978e++;
        return c1117m;
    }

    /* JADX INFO: renamed from: b */
    public final void m2791b(C1117m c1117m, boolean z9) {
        while (c1117m != null) {
            C1117m c1117m2 = c1117m.f4966b;
            C1117m c1117m3 = c1117m.f4967c;
            int i11 = c1117m2 != null ? c1117m2.f4964L : 0;
            int i12 = c1117m3 != null ? c1117m3.f4964L : 0;
            int i13 = i11 - i12;
            if (i13 == -2) {
                C1117m c1117m4 = c1117m3.f4966b;
                C1117m c1117m5 = c1117m3.f4967c;
                int i14 = (c1117m4 != null ? c1117m4.f4964L : 0) - (c1117m5 != null ? c1117m5.f4964L : 0);
                if (i14 == -1 || (i14 == 0 && !z9)) {
                    m2794e(c1117m);
                } else {
                    m2795f(c1117m3);
                    m2794e(c1117m);
                }
                if (z9) {
                    return;
                }
            } else if (i13 == 2) {
                C1117m c1117m6 = c1117m2.f4966b;
                C1117m c1117m7 = c1117m2.f4967c;
                int i15 = (c1117m6 != null ? c1117m6.f4964L : 0) - (c1117m7 != null ? c1117m7.f4964L : 0);
                if (i15 == 1 || (i15 == 0 && !z9)) {
                    m2795f(c1117m);
                } else {
                    m2794e(c1117m2);
                    m2795f(c1117m);
                }
                if (z9) {
                    return;
                }
            } else if (i13 == 0) {
                c1117m.f4964L = i11 + 1;
                if (z9) {
                    return;
                }
            } else {
                c1117m.f4964L = Math.max(i11, i12) + 1;
                if (!z9) {
                    return;
                }
            }
            c1117m = c1117m.f4965a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2792c(C1117m c1117m, boolean z9) {
        C1117m c1117m2;
        C1117m c1117m3;
        int i11;
        if (z9) {
            C1117m c1117m4 = c1117m.f4969e;
            c1117m4.f4968d = c1117m.f4968d;
            c1117m.f4968d.f4969e = c1117m4;
        }
        C1117m c1117m5 = c1117m.f4966b;
        C1117m c1117m6 = c1117m.f4967c;
        C1117m c1117m7 = c1117m.f4965a;
        int i12 = 0;
        if (c1117m5 == null || c1117m6 == null) {
            if (c1117m5 != null) {
                m2793d(c1117m, c1117m5);
                c1117m.f4966b = null;
            } else if (c1117m6 != null) {
                m2793d(c1117m, c1117m6);
                c1117m.f4967c = null;
            } else {
                m2793d(c1117m, null);
            }
            m2791b(c1117m7, false);
            this.f4977d--;
            this.f4978e++;
            return;
        }
        if (c1117m5.f4964L > c1117m6.f4964L) {
            C1117m c1117m8 = c1117m5.f4967c;
            while (true) {
                C1117m c1117m9 = c1117m8;
                c1117m3 = c1117m5;
                c1117m5 = c1117m9;
                if (c1117m5 == null) {
                    break;
                } else {
                    c1117m8 = c1117m5.f4967c;
                }
            }
        } else {
            C1117m c1117m10 = c1117m6.f4966b;
            while (true) {
                c1117m2 = c1117m6;
                c1117m6 = c1117m10;
                if (c1117m6 == null) {
                    break;
                } else {
                    c1117m10 = c1117m6.f4966b;
                }
            }
            c1117m3 = c1117m2;
        }
        m2792c(c1117m3, false);
        C1117m c1117m11 = c1117m.f4966b;
        if (c1117m11 != null) {
            i11 = c1117m11.f4964L;
            c1117m3.f4966b = c1117m11;
            c1117m11.f4965a = c1117m3;
            c1117m.f4966b = null;
        } else {
            i11 = 0;
        }
        C1117m c1117m12 = c1117m.f4967c;
        if (c1117m12 != null) {
            i12 = c1117m12.f4964L;
            c1117m3.f4967c = c1117m12;
            c1117m12.f4965a = c1117m3;
            c1117m.f4967c = null;
        }
        c1117m3.f4964L = Math.max(i11, i12) + 1;
        m2793d(c1117m, c1117m3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f4976c = null;
        this.f4977d = 0;
        this.f4978e++;
        C1117m c1117m = this.f4979f;
        c1117m.f4969e = c1117m;
        c1117m.f4968d = c1117m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        C1117m c1117mM2790a = null;
        if (obj != null) {
            try {
                c1117mM2790a = m2790a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return c1117mM2790a != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m2793d(C1117m c1117m, C1117m c1117m2) {
        C1117m c1117m3 = c1117m.f4965a;
        c1117m.f4965a = null;
        if (c1117m2 != null) {
            c1117m2.f4965a = c1117m3;
        }
        if (c1117m3 == null) {
            this.f4976c = c1117m2;
        } else if (c1117m3.f4966b == c1117m) {
            c1117m3.f4966b = c1117m2;
        } else {
            c1117m3.f4967c = c1117m2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2794e(C1117m c1117m) {
        C1117m c1117m2 = c1117m.f4966b;
        C1117m c1117m3 = c1117m.f4967c;
        C1117m c1117m4 = c1117m3.f4966b;
        C1117m c1117m5 = c1117m3.f4967c;
        c1117m.f4967c = c1117m4;
        if (c1117m4 != null) {
            c1117m4.f4965a = c1117m;
        }
        m2793d(c1117m, c1117m3);
        c1117m3.f4966b = c1117m;
        c1117m.f4965a = c1117m3;
        int iMax = Math.max(c1117m2 != null ? c1117m2.f4964L : 0, c1117m4 != null ? c1117m4.f4964L : 0) + 1;
        c1117m.f4964L = iMax;
        c1117m3.f4964L = Math.max(iMax, c1117m5 != null ? c1117m5.f4964L : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C1116l c1116l = this.f4980s;
        if (c1116l != null) {
            return c1116l;
        }
        C1116l c1116l2 = new C1116l(this, 0);
        this.f4980s = c1116l2;
        return c1116l2;
    }

    /* JADX INFO: renamed from: f */
    public final void m2795f(C1117m c1117m) {
        C1117m c1117m2 = c1117m.f4966b;
        C1117m c1117m3 = c1117m.f4967c;
        C1117m c1117m4 = c1117m2.f4966b;
        C1117m c1117m5 = c1117m2.f4967c;
        c1117m.f4966b = c1117m5;
        if (c1117m5 != null) {
            c1117m5.f4965a = c1117m;
        }
        m2793d(c1117m, c1117m2);
        c1117m2.f4967c = c1117m;
        c1117m.f4965a = c1117m2;
        int iMax = Math.max(c1117m3 != null ? c1117m3.f4964L : 0, c1117m5 != null ? c1117m5.f4964L : 0) + 1;
        c1117m.f4964L = iMax;
        c1117m2.f4964L = Math.max(iMax, c1117m4 != null ? c1117m4.f4964L : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        C1117m c1117mM2790a;
        if (obj != null) {
            try {
                c1117mM2790a = m2790a(obj, false);
            } catch (ClassCastException unused) {
                c1117mM2790a = null;
            }
        } else {
            c1117mM2790a = null;
        }
        if (c1117mM2790a != null) {
            return c1117mM2790a.f4963H;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C1116l c1116l = this.f4973H;
        if (c1116l != null) {
            return c1116l;
        }
        C1116l c1116l2 = new C1116l(this, 1);
        this.f4973H = c1116l2;
        return c1116l2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f4975b) {
            throw new NullPointerException("value == null");
        }
        C1117m c1117mM2790a = m2790a(obj, true);
        Object obj3 = c1117mM2790a.f4963H;
        c1117mM2790a.f4963H = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        C1117m c1117mM2790a;
        if (obj != null) {
            try {
                c1117mM2790a = m2790a(obj, false);
            } catch (ClassCastException unused) {
                c1117mM2790a = null;
            }
        } else {
            c1117mM2790a = null;
        }
        if (c1117mM2790a != null) {
            m2792c(c1117mM2790a, true);
        }
        if (c1117mM2790a != null) {
            return c1117mM2790a.f4963H;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4977d;
    }
}
