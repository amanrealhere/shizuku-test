package androidx.recyclerview.widget;

import java.util.ArrayList;
import p004a3.C0078f;
import p359ow.C8056e;
import p367p5.C8123a;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0582a {

    /* JADX INFO: renamed from: d */
    public final C0618v f2906d;

    /* JADX INFO: renamed from: a */
    public final C0078f f2903a = new C0078f(30);

    /* JADX INFO: renamed from: b */
    public final ArrayList f2904b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f2905c = new ArrayList();

    /* JADX INFO: renamed from: f */
    public int f2908f = 0;

    /* JADX INFO: renamed from: e */
    public final C8056e f2907e = new C8056e(1, this);

    public C0582a(C0618v c0618v) {
        this.f2906d = c0618v;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1912a(int i11) {
        ArrayList arrayList = this.f2905c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C8123a c8123a = (C8123a) arrayList.get(i12);
            int i13 = c8123a.f34372a;
            if (i13 != 8) {
                if (i13 == 1) {
                    int i14 = c8123a.f34373b;
                    int i15 = c8123a.f34375d + i14;
                    while (i14 < i15) {
                        if (m1917f(i14, i12 + 1) == i11) {
                            return true;
                        }
                        i14++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m1917f(c8123a.f34375d, i12 + 1) == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m1913b() {
        ArrayList arrayList = this.f2905c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f2906d.m2034a((C8123a) arrayList.get(i11));
        }
        m1922k(arrayList);
        this.f2908f = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m1914c() {
        m1913b();
        ArrayList arrayList = this.f2904b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C8123a c8123a = (C8123a) arrayList.get(i11);
            int i12 = c8123a.f34372a;
            C0618v c0618v = this.f2906d;
            if (i12 == 1) {
                c0618v.m2034a(c8123a);
                c0618v.m2037d(c8123a.f34373b, c8123a.f34375d);
            } else if (i12 == 2) {
                c0618v.m2034a(c8123a);
                int i13 = c8123a.f34373b;
                int i14 = c8123a.f34375d;
                RecyclerView recyclerView = c0618v.f3074a;
                recyclerView.m1826m0(i13, i14, true);
                recyclerView.f2772d3 = true;
                recyclerView.f2760a3.f2989c += i14;
            } else if (i12 == 4) {
                c0618v.m2034a(c8123a);
                c0618v.m2036c(c8123a.f34373b, c8123a.f34375d, c8123a.f34374c);
            } else if (i12 == 8) {
                c0618v.m2034a(c8123a);
                c0618v.m2038e(c8123a.f34373b, c8123a.f34375d);
            }
        }
        m1922k(arrayList);
        this.f2908f = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m1915d(C8123a c8123a) {
        int i11;
        C0078f c0078f;
        int i12 = c8123a.f34372a;
        if (i12 == 1 || i12 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM1923l = m1923l(c8123a.f34373b, i12);
        int i13 = c8123a.f34373b;
        int i14 = c8123a.f34372a;
        if (i14 == 2) {
            i11 = 0;
        } else {
            if (i14 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c8123a);
            }
            i11 = 1;
        }
        int i15 = 1;
        int i16 = 1;
        while (true) {
            int i17 = c8123a.f34375d;
            c0078f = this.f2903a;
            if (i15 >= i17) {
                break;
            }
            int iM1923l2 = m1923l((i11 * i15) + c8123a.f34373b, c8123a.f34372a);
            int i18 = c8123a.f34372a;
            if (i18 == 2 ? iM1923l2 != iM1923l : !(i18 == 4 && iM1923l2 == iM1923l + 1)) {
                C8123a c8123aM1919h = m1919h(c8123a.f34374c, i18, iM1923l, i16);
                m1916e(c8123aM1919h, i13);
                c8123aM1919h.f34374c = null;
                c0078f.mo254c(c8123aM1919h);
                if (c8123a.f34372a == 4) {
                    i13 += i16;
                }
                i16 = 1;
                iM1923l = iM1923l2;
            } else {
                i16++;
            }
            i15++;
        }
        Object obj = c8123a.f34374c;
        c8123a.f34374c = null;
        c0078f.mo254c(c8123a);
        if (i16 > 0) {
            C8123a c8123aM1919h2 = m1919h(obj, c8123a.f34372a, iM1923l, i16);
            m1916e(c8123aM1919h2, i13);
            c8123aM1919h2.f34374c = null;
            c0078f.mo254c(c8123aM1919h2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1916e(C8123a c8123a, int i11) {
        C0618v c0618v = this.f2906d;
        c0618v.m2034a(c8123a);
        int i12 = c8123a.f34372a;
        if (i12 != 2) {
            if (i12 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            c0618v.m2036c(i11, c8123a.f34375d, c8123a.f34374c);
        } else {
            int i13 = c8123a.f34375d;
            RecyclerView recyclerView = c0618v.f3074a;
            recyclerView.m1826m0(i11, i13, true);
            recyclerView.f2772d3 = true;
            recyclerView.f2760a3.f2989c += i13;
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m1917f(int i11, int i12) {
        ArrayList arrayList = this.f2905c;
        int size = arrayList.size();
        while (i12 < size) {
            C8123a c8123a = (C8123a) arrayList.get(i12);
            int i13 = c8123a.f34372a;
            if (i13 == 8) {
                int i14 = c8123a.f34373b;
                if (i14 == i11) {
                    i11 = c8123a.f34375d;
                } else {
                    if (i14 < i11) {
                        i11--;
                    }
                    if (c8123a.f34375d <= i11) {
                        i11++;
                    }
                }
            } else {
                int i15 = c8123a.f34373b;
                if (i15 > i11) {
                    continue;
                } else if (i13 == 2) {
                    int i16 = c8123a.f34375d;
                    if (i11 < i15 + i16) {
                        return -1;
                    }
                    i11 -= i16;
                } else if (i13 == 1) {
                    i11 += c8123a.f34375d;
                }
            }
            i12++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1918g() {
        return this.f2904b.size() > 0;
    }

    /* JADX INFO: renamed from: h */
    public final C8123a m1919h(Object obj, int i11, int i12, int i13) {
        C8123a c8123a = (C8123a) this.f2903a.mo252a();
        if (c8123a != null) {
            c8123a.f34372a = i11;
            c8123a.f34373b = i12;
            c8123a.f34375d = i13;
            c8123a.f34374c = obj;
            return c8123a;
        }
        C8123a c8123a2 = new C8123a();
        c8123a2.f34372a = i11;
        c8123a2.f34373b = i12;
        c8123a2.f34375d = i13;
        c8123a2.f34374c = obj;
        return c8123a2;
    }

    /* JADX INFO: renamed from: i */
    public final void m1920i(C8123a c8123a) {
        this.f2905c.add(c8123a);
        int i11 = c8123a.f34372a;
        C0618v c0618v = this.f2906d;
        if (i11 == 1) {
            c0618v.m2037d(c8123a.f34373b, c8123a.f34375d);
            return;
        }
        if (i11 == 2) {
            int i12 = c8123a.f34373b;
            int i13 = c8123a.f34375d;
            RecyclerView recyclerView = c0618v.f3074a;
            recyclerView.m1826m0(i12, i13, false);
            recyclerView.f2772d3 = true;
            return;
        }
        if (i11 == 4) {
            c0618v.m2036c(c8123a.f34373b, c8123a.f34375d, c8123a.f34374c);
        } else if (i11 == 8) {
            c0618v.m2038e(c8123a.f34373b, c8123a.f34375d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c8123a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017d  */
    /* JADX WARN: Code duplicated, block: B:104:0x018b  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f  */
    /* JADX WARN: Code duplicated, block: B:186:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0125  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x0143  */
    /* JADX WARN: Code duplicated, block: B:88:0x014e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154  */
    /* JADX WARN: Code duplicated, block: B:90:0x0156  */
    /* JADX WARN: Code duplicated, block: B:92:0x015c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0167  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    /* JADX INFO: renamed from: j */
    public final void m1921j() {
        ArrayList arrayList;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        C8123a c8123aM1919h;
        int i16;
        int i17;
        int i18;
        C8123a c8123aM1919h2;
        boolean z9;
        boolean z11;
        Object obj;
        C8123a c8123a;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        C8056e c8056e = this.f2907e;
        c8056e.getClass();
        while (true) {
            arrayList = this.f2904b;
            i11 = 1;
            int size = arrayList.size() - 1;
            boolean z12 = false;
            while (true) {
                i12 = 8;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((C8123a) arrayList.get(size)).f34372a != 8) {
                    z12 = true;
                } else if (z12) {
                    break;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i28 = size + 1;
            C0582a c0582a = (C0582a) c8056e.f34116b;
            C0078f c0078f = c0582a.f2903a;
            C8123a c8123a2 = (C8123a) arrayList.get(size);
            C8123a c8123a3 = (C8123a) arrayList.get(i28);
            int i29 = c8123a3.f34372a;
            if (i29 == 1) {
                int i31 = c8123a2.f34375d;
                int i32 = c8123a3.f34373b;
                int i33 = i31 < i32 ? -1 : 0;
                int i34 = c8123a2.f34373b;
                if (i34 < i32) {
                    i33++;
                }
                if (i32 <= i34) {
                    c8123a2.f34373b = i34 + c8123a3.f34375d;
                }
                int i35 = c8123a3.f34373b;
                if (i35 <= i31) {
                    c8123a2.f34375d = i31 + c8123a3.f34375d;
                }
                c8123a3.f34373b = i35 + i33;
                arrayList.set(size, c8123a3);
                arrayList.set(i28, c8123a2);
            } else if (i29 == 2) {
                int i36 = c8123a2.f34373b;
                int i37 = c8123a2.f34375d;
                if (i36 < i37) {
                    z11 = c8123a3.f34373b == i36 && c8123a3.f34375d == i37 - i36;
                    z9 = false;
                } else if (c8123a3.f34373b == i37 + 1 && c8123a3.f34375d == i36 - i37) {
                    z11 = true;
                    z9 = true;
                } else {
                    z9 = true;
                    z11 = false;
                }
                int i38 = c8123a3.f34373b;
                if (i37 < i38) {
                    c8123a3.f34373b = i38 - 1;
                } else {
                    int i39 = c8123a3.f34375d;
                    if (i37 < i38 + i39) {
                        c8123a3.f34375d = i39 - 1;
                        c8123a2.f34372a = 2;
                        c8123a2.f34375d = 1;
                        if (c8123a3.f34375d == 0) {
                            arrayList.remove(i28);
                            c8123a3.f34374c = null;
                            c0078f.mo254c(c8123a3);
                        }
                    }
                }
                int i41 = c8123a2.f34373b;
                int i42 = c8123a3.f34373b;
                if (i41 <= i42) {
                    c8123a3.f34373b = i42 + 1;
                } else {
                    int i43 = i42 + c8123a3.f34375d;
                    if (i41 < i43) {
                        obj = null;
                        C8123a c8123aM1919h3 = c0582a.m1919h(null, 2, i41 + 1, i43 - i41);
                        c8123a3.f34375d = c8123a2.f34373b - c8123a3.f34373b;
                        c8123a = c8123aM1919h3;
                    }
                    if (z11) {
                        arrayList.set(size, c8123a3);
                        arrayList.remove(i28);
                        c8123a2.f34374c = obj;
                        c0078f.mo254c(c8123a2);
                    } else {
                        if (z9) {
                            if (c8123a != null) {
                                i26 = c8123a2.f34373b;
                                if (i26 > c8123a.f34373b) {
                                    c8123a2.f34373b = i26 - c8123a.f34375d;
                                }
                                i27 = c8123a2.f34375d;
                                if (i27 > c8123a.f34373b) {
                                    c8123a2.f34375d = i27 - c8123a.f34375d;
                                }
                            }
                            i24 = c8123a2.f34373b;
                            if (i24 > c8123a3.f34373b) {
                                c8123a2.f34373b = i24 - c8123a3.f34375d;
                            }
                            i25 = c8123a2.f34375d;
                            if (i25 > c8123a3.f34373b) {
                                c8123a2.f34375d = i25 - c8123a3.f34375d;
                            }
                        } else {
                            if (c8123a != null) {
                                i22 = c8123a2.f34373b;
                                if (i22 >= c8123a.f34373b) {
                                    c8123a2.f34373b = i22 - c8123a.f34375d;
                                }
                                i23 = c8123a2.f34375d;
                                if (i23 >= c8123a.f34373b) {
                                    c8123a2.f34375d = i23 - c8123a.f34375d;
                                }
                            }
                            i19 = c8123a2.f34373b;
                            if (i19 >= c8123a3.f34373b) {
                                c8123a2.f34373b = i19 - c8123a3.f34375d;
                            }
                            i21 = c8123a2.f34375d;
                            if (i21 >= c8123a3.f34373b) {
                                c8123a2.f34375d = i21 - c8123a3.f34375d;
                            }
                        }
                        arrayList.set(size, c8123a3);
                        if (c8123a2.f34373b != c8123a2.f34375d) {
                            arrayList.set(i28, c8123a2);
                        } else {
                            arrayList.remove(i28);
                        }
                        if (c8123a != null) {
                            arrayList.add(size, c8123a);
                        }
                    }
                }
                obj = null;
                c8123a = null;
                if (z11) {
                    arrayList.set(size, c8123a3);
                    arrayList.remove(i28);
                    c8123a2.f34374c = obj;
                    c0078f.mo254c(c8123a2);
                } else {
                    if (z9) {
                        if (c8123a != null) {
                            i26 = c8123a2.f34373b;
                            if (i26 > c8123a.f34373b) {
                                c8123a2.f34373b = i26 - c8123a.f34375d;
                            }
                            i27 = c8123a2.f34375d;
                            if (i27 > c8123a.f34373b) {
                                c8123a2.f34375d = i27 - c8123a.f34375d;
                            }
                        }
                        i24 = c8123a2.f34373b;
                        if (i24 > c8123a3.f34373b) {
                            c8123a2.f34373b = i24 - c8123a3.f34375d;
                        }
                        i25 = c8123a2.f34375d;
                        if (i25 > c8123a3.f34373b) {
                            c8123a2.f34375d = i25 - c8123a3.f34375d;
                        }
                    } else {
                        if (c8123a != null) {
                            i22 = c8123a2.f34373b;
                            if (i22 >= c8123a.f34373b) {
                                c8123a2.f34373b = i22 - c8123a.f34375d;
                            }
                            i23 = c8123a2.f34375d;
                            if (i23 >= c8123a.f34373b) {
                                c8123a2.f34375d = i23 - c8123a.f34375d;
                            }
                        }
                        i19 = c8123a2.f34373b;
                        if (i19 >= c8123a3.f34373b) {
                            c8123a2.f34373b = i19 - c8123a3.f34375d;
                        }
                        i21 = c8123a2.f34375d;
                        if (i21 >= c8123a3.f34373b) {
                            c8123a2.f34375d = i21 - c8123a3.f34375d;
                        }
                    }
                    arrayList.set(size, c8123a3);
                    if (c8123a2.f34373b != c8123a2.f34375d) {
                        arrayList.set(i28, c8123a2);
                    } else {
                        arrayList.remove(i28);
                    }
                    if (c8123a != null) {
                        arrayList.add(size, c8123a);
                    }
                }
            } else if (i29 == 4) {
                int i44 = c8123a2.f34375d;
                int i45 = c8123a3.f34373b;
                if (i44 < i45) {
                    c8123a3.f34373b = i45 - 1;
                } else {
                    int i46 = c8123a3.f34375d;
                    if (i44 < i45 + i46) {
                        c8123a3.f34375d = i46 - 1;
                        c8123aM1919h = c0582a.m1919h(c8123a3.f34374c, 4, c8123a2.f34373b, 1);
                    }
                    i16 = c8123a2.f34373b;
                    i17 = c8123a3.f34373b;
                    if (i16 <= i17) {
                        c8123a3.f34373b = i17 + 1;
                    } else {
                        i18 = i17 + c8123a3.f34375d;
                        if (i16 < i18) {
                            int i47 = i18 - i16;
                            c8123aM1919h2 = c0582a.m1919h(c8123a3.f34374c, 4, i16 + 1, i47);
                            c8123a3.f34375d -= i47;
                        }
                        arrayList.set(i28, c8123a2);
                        if (c8123a3.f34375d > 0) {
                            arrayList.set(size, c8123a3);
                        } else {
                            arrayList.remove(size);
                            c8123a3.f34374c = null;
                            c0078f.mo254c(c8123a3);
                        }
                        if (c8123aM1919h != null) {
                            arrayList.add(size, c8123aM1919h);
                        }
                        if (c8123aM1919h2 != null) {
                            arrayList.add(size, c8123aM1919h2);
                        }
                    }
                    c8123aM1919h2 = null;
                    arrayList.set(i28, c8123a2);
                    if (c8123a3.f34375d > 0) {
                        arrayList.set(size, c8123a3);
                    } else {
                        arrayList.remove(size);
                        c8123a3.f34374c = null;
                        c0078f.mo254c(c8123a3);
                    }
                    if (c8123aM1919h != null) {
                        arrayList.add(size, c8123aM1919h);
                    }
                    if (c8123aM1919h2 != null) {
                        arrayList.add(size, c8123aM1919h2);
                    }
                }
                c8123aM1919h = null;
                i16 = c8123a2.f34373b;
                i17 = c8123a3.f34373b;
                if (i16 <= i17) {
                    c8123a3.f34373b = i17 + 1;
                } else {
                    i18 = i17 + c8123a3.f34375d;
                    if (i16 < i18) {
                        int i48 = i18 - i16;
                        c8123aM1919h2 = c0582a.m1919h(c8123a3.f34374c, 4, i16 + 1, i48);
                        c8123a3.f34375d -= i48;
                    }
                    arrayList.set(i28, c8123a2);
                    if (c8123a3.f34375d > 0) {
                        arrayList.set(size, c8123a3);
                    } else {
                        arrayList.remove(size);
                        c8123a3.f34374c = null;
                        c0078f.mo254c(c8123a3);
                    }
                    if (c8123aM1919h != null) {
                        arrayList.add(size, c8123aM1919h);
                    }
                    if (c8123aM1919h2 != null) {
                        arrayList.add(size, c8123aM1919h2);
                    }
                }
                c8123aM1919h2 = null;
                arrayList.set(i28, c8123a2);
                if (c8123a3.f34375d > 0) {
                    arrayList.set(size, c8123a3);
                } else {
                    arrayList.remove(size);
                    c8123a3.f34374c = null;
                    c0078f.mo254c(c8123a3);
                }
                if (c8123aM1919h != null) {
                    arrayList.add(size, c8123aM1919h);
                }
                if (c8123aM1919h2 != null) {
                    arrayList.add(size, c8123aM1919h2);
                }
            }
        }
        int size2 = arrayList.size();
        int i49 = 0;
        while (i49 < size2) {
            C8123a c8123aM1919h4 = (C8123a) arrayList.get(i49);
            int i51 = c8123aM1919h4.f34372a;
            if (i51 != i11) {
                C0078f c0078f2 = this.f2903a;
                C0618v c0618v = this.f2906d;
                if (i51 != 2) {
                    if (i51 == 4) {
                        int i52 = c8123aM1919h4.f34373b;
                        int i53 = c8123aM1919h4.f34375d + i52;
                        int i54 = -1;
                        int i55 = i52;
                        int i56 = 0;
                        while (i52 < i53) {
                            if (c0618v.m2035b(i52) != null || m1912a(i52)) {
                                if (i54 == 0) {
                                    m1915d(m1919h(c8123aM1919h4.f34374c, 4, i55, i56));
                                    i55 = i52;
                                    i56 = 0;
                                }
                                i54 = i11;
                            } else {
                                if (i54 == i11) {
                                    m1920i(m1919h(c8123aM1919h4.f34374c, 4, i55, i56));
                                    i55 = i52;
                                    i56 = 0;
                                }
                                i54 = 0;
                            }
                            i56 += i11;
                            i52++;
                        }
                        if (i56 != c8123aM1919h4.f34375d) {
                            Object obj2 = c8123aM1919h4.f34374c;
                            c8123aM1919h4.f34374c = null;
                            c0078f2.mo254c(c8123aM1919h4);
                            c8123aM1919h4 = m1919h(obj2, 4, i55, i56);
                        }
                        if (i54 == 0) {
                            m1915d(c8123aM1919h4);
                        } else {
                            m1920i(c8123aM1919h4);
                        }
                    } else if (i51 == i12) {
                        m1920i(c8123aM1919h4);
                    }
                    i13 = i11;
                } else {
                    int i57 = c8123aM1919h4.f34373b;
                    int i58 = c8123aM1919h4.f34375d + i57;
                    int i59 = i57;
                    int i60 = -1;
                    int i61 = 0;
                    while (i59 < i58) {
                        if (c0618v.m2035b(i59) != null || m1912a(i59)) {
                            i14 = i11;
                            if (i60 == 0) {
                                m1915d(m1919h(null, 2, i57, i61));
                                i15 = i14;
                            } else {
                                i15 = 0;
                            }
                            i60 = i14;
                        } else {
                            i14 = i11;
                            if (i60 == i11) {
                                m1920i(m1919h(null, 2, i57, i61));
                                i15 = i14;
                            } else {
                                i15 = 0;
                            }
                            i60 = 0;
                        }
                        if (i15 != 0) {
                            i59 -= i61;
                            i58 -= i61;
                            i61 = i14;
                        } else {
                            i61++;
                        }
                        i59++;
                        i11 = i14;
                    }
                    i13 = i11;
                    if (i61 != c8123aM1919h4.f34375d) {
                        c8123aM1919h4.f34374c = null;
                        c0078f2.mo254c(c8123aM1919h4);
                        c8123aM1919h4 = m1919h(null, 2, i57, i61);
                    }
                    if (i60 == 0) {
                        m1915d(c8123aM1919h4);
                    } else {
                        m1920i(c8123aM1919h4);
                    }
                }
            } else {
                i13 = i11;
                m1920i(c8123aM1919h4);
            }
            i49++;
            i11 = i13;
            i12 = 8;
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: k */
    public final void m1922k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C8123a c8123a = (C8123a) arrayList.get(i11);
            c8123a.f34374c = null;
            this.f2903a.mo254c(c8123a);
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: l */
    public final int m1923l(int i11, int i12) {
        int i13;
        int i14;
        ArrayList arrayList = this.f2905c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C8123a c8123a = (C8123a) arrayList.get(size);
            int i15 = c8123a.f34372a;
            if (i15 == 8) {
                int i16 = c8123a.f34373b;
                int i17 = c8123a.f34375d;
                if (i16 < i17) {
                    i14 = i16;
                    i13 = i17;
                } else {
                    i13 = i16;
                    i14 = i17;
                }
                if (i11 < i14 || i11 > i13) {
                    if (i11 < i16) {
                        if (i12 == 1) {
                            c8123a.f34373b = i16 + 1;
                            c8123a.f34375d = i17 + 1;
                        } else if (i12 == 2) {
                            c8123a.f34373b = i16 - 1;
                            c8123a.f34375d = i17 - 1;
                        }
                    }
                } else if (i14 == i16) {
                    if (i12 == 1) {
                        c8123a.f34375d = i17 + 1;
                    } else if (i12 == 2) {
                        c8123a.f34375d = i17 - 1;
                    }
                    i11++;
                } else {
                    if (i12 == 1) {
                        c8123a.f34373b = i16 + 1;
                    } else if (i12 == 2) {
                        c8123a.f34373b = i16 - 1;
                    }
                    i11--;
                }
            } else {
                int i18 = c8123a.f34373b;
                if (i18 <= i11) {
                    if (i15 == 1) {
                        i11 -= c8123a.f34375d;
                    } else if (i15 == 2) {
                        i11 += c8123a.f34375d;
                    }
                } else if (i12 == 1) {
                    c8123a.f34373b = i18 + 1;
                } else if (i12 == 2) {
                    c8123a.f34373b = i18 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C8123a c8123a2 = (C8123a) arrayList.get(size2);
            int i19 = c8123a2.f34372a;
            C0078f c0078f = this.f2903a;
            if (i19 == 8) {
                int i21 = c8123a2.f34375d;
                if (i21 == c8123a2.f34373b || i21 < 0) {
                    arrayList.remove(size2);
                    c8123a2.f34374c = null;
                    c0078f.mo254c(c8123a2);
                }
            } else if (c8123a2.f34375d <= 0) {
                arrayList.remove(size2);
                c8123a2.f34374c = null;
                c0078f.mo254c(c8123a2);
            }
        }
        return i11;
    }
}
