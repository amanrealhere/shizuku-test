package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p359ow.C8055d;
import p367p5.C8131e;
import p367p5.C8133f;

/* JADX INFO: renamed from: androidx.recyclerview.widget.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0612p {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3043a;

    /* JADX INFO: renamed from: b */
    public final int[] f3044b;

    /* JADX INFO: renamed from: c */
    public final int[] f3045c;

    /* JADX INFO: renamed from: d */
    public final C8055d f3046d;

    /* JADX INFO: renamed from: e */
    public final int f3047e;

    /* JADX INFO: renamed from: f */
    public final int f3048f;

    /* JADX INFO: renamed from: g */
    public final boolean f3049g;

    public C0612p(C8055d c8055d, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i11;
        int i12;
        this.f3043a = arrayList;
        this.f3044b = iArr;
        this.f3045c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f3046d = c8055d;
        int iM17121B = c8055d.m17121B();
        this.f3047e = iM17121B;
        int iM17144q = c8055d.m17144q();
        this.f3048f = iM17144q;
        this.f3049g = true;
        C8131e c8131e = arrayList.isEmpty() ? null : (C8131e) arrayList.get(0);
        if (c8131e == null || c8131e.f34393a != 0 || c8131e.f34394b != 0) {
            arrayList.add(0, new C8131e(0, 0, 0));
        }
        arrayList.add(new C8131e(iM17121B, iM17144q, 0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8131e c8131e2 = (C8131e) it.next();
            for (int i13 = 0; i13 < c8131e2.f34395c; i13++) {
                int i14 = c8131e2.f34393a + i13;
                int i15 = c8131e2.f34394b + i13;
                int i16 = c8055d.m17134d(i14, i15) ? 1 : 2;
                iArr[i14] = (i15 << 4) | i16;
                iArr2[i15] = (i14 << 4) | i16;
            }
        }
        if (this.f3049g) {
            Iterator it2 = arrayList.iterator();
            int i17 = 0;
            while (it2.hasNext()) {
                C8131e c8131e3 = (C8131e) it2.next();
                while (true) {
                    i11 = c8131e3.f34393a;
                    if (i17 < i11) {
                        if (iArr[i17] == 0) {
                            int size = arrayList.size();
                            int i18 = 0;
                            for (int i19 = 0; i19 < size; i19++) {
                                C8131e c8131e4 = (C8131e) arrayList.get(i19);
                                while (true) {
                                    i12 = c8131e4.f34394b;
                                    if (i18 < i12) {
                                        if (iArr2[i18] == 0 && c8055d.m17135f(i17, i18)) {
                                            int i21 = c8055d.m17134d(i17, i18) ? 8 : 4;
                                            iArr[i17] = (i18 << 4) | i21;
                                            iArr2[i18] = i21 | (i17 << 4);
                                            break;
                                        }
                                        i18++;
                                    }
                                }
                                i18 = c8131e4.f34395c + i12;
                            }
                        }
                        i17++;
                    }
                }
                i17 = c8131e3.f34395c + i11;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8133f m2025a(ArrayDeque arrayDeque, int i11, boolean z9) {
        C8133f c8133f;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                c8133f = null;
                break;
            }
            c8133f = (C8133f) it.next();
            if (c8133f.f34396a == i11 && c8133f.f34398c == z9) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            C8133f c8133f2 = (C8133f) it.next();
            if (z9) {
                c8133f2.f34397b--;
            } else {
                c8133f2.f34397b++;
            }
        }
        return c8133f;
    }
}
