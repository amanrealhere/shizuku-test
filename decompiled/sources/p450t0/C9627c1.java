package p450t0;

import java.util.ArrayList;
import lu.C6866o;
import p003a2.C0069z0;
import p522w9.AbstractC11248pe;
import p600z.C12949p;

/* JADX INFO: renamed from: t0.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9627c1 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f39758a;

    /* JADX INFO: renamed from: b */
    public final int f39759b;

    /* JADX INFO: renamed from: c */
    public int f39760c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f39761d;

    /* JADX INFO: renamed from: e */
    public final C12949p f39762e;

    /* JADX INFO: renamed from: f */
    public final C6866o f39763f;

    public C9627c1(int i11, ArrayList arrayList) {
        this.f39758a = arrayList;
        this.f39759b = i11;
        if (i11 < 0) {
            C9629d.m18756N("Invalid start index");
            throw null;
        }
        this.f39761d = new ArrayList();
        C12949p c12949p = new C12949p();
        int size = arrayList.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            C9655l0 c9655l0 = (C9655l0) this.f39758a.get(i13);
            int i14 = c9655l0.f39861c;
            int i15 = c9655l0.f39862d;
            c12949p.m22456g(i14, new C9637f0(i13, i12, i15));
            i12 += i15;
        }
        this.f39762e = c12949p;
        this.f39763f = AbstractC11248pe.m20529b(new C0069z0(24, this));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18742a(int i11, int i12) {
        int i13;
        C12949p c12949p = this.f39762e;
        C9637f0 c9637f0 = (C9637f0) c12949p.m22453d(i11);
        if (c9637f0 == null) {
            return false;
        }
        int i14 = c9637f0.f39777b;
        int i15 = i12 - c9637f0.f39778c;
        c9637f0.f39778c = i12;
        if (i15 == 0) {
            return true;
        }
        Object[] objArr = c12949p.f47881c;
        long[] jArr = c12949p.f47879a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i16 = 0;
        while (true) {
            long j11 = jArr[i16];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i17 = 8 - ((~(i16 - length)) >>> 31);
                for (int i18 = 0; i18 < i17; i18++) {
                    if ((255 & j11) < 128) {
                        C9637f0 c9637f1 = (C9637f0) objArr[(i16 << 3) + i18];
                        if (c9637f1.f39777b >= i14 && !c9637f1.equals(c9637f0) && (i13 = c9637f1.f39777b + i15) >= 0) {
                            c9637f1.f39777b = i13;
                        }
                    }
                    j11 >>= 8;
                }
                if (i17 != 8) {
                    return true;
                }
            }
            if (i16 == length) {
                return true;
            }
            i16++;
        }
    }
}
