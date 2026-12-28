package androidx.recyclerview.widget;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import p004a3.C0079g;
import p367p5.C8147m;

/* JADX INFO: renamed from: androidx.recyclerview.widget.r */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0614r implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal f3054e = new ThreadLocal();

    /* JADX INFO: renamed from: f */
    public static final C0079g f3055f = new C0079g(19);

    /* JADX INFO: renamed from: b */
    public long f3057b;

    /* JADX INFO: renamed from: c */
    public long f3058c;

    /* JADX INFO: renamed from: a */
    public final ArrayList f3056a = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f3059d = new ArrayList();

    /* JADX INFO: renamed from: c */
    public static RecyclerView.ViewHolder m2028c(RecyclerView recyclerView, int i11, long j11) {
        int iM1943h = recyclerView.f2830s.m1943h();
        for (int i12 = 0; i12 < iM1943h; i12++) {
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(recyclerView.f2830s.m1942g(i12));
            if (viewHolderM1758Z.f2863c == i11 && !viewHolderM1758Z.m1870f()) {
                return null;
            }
        }
        C0597h0 c0597h0 = recyclerView.f2771d;
        if (j11 == Long.MAX_VALUE) {
            try {
                if (Trace.isEnabled()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                recyclerView.m1829o0(false);
                Trace.endSection();
            }
        }
        recyclerView.m1828n0();
        RecyclerView.ViewHolder viewHolderM2003l = c0597h0.m2003l(i11, j11);
        if (viewHolderM2003l != null) {
            if (!viewHolderM2003l.m1869e() || viewHolderM2003l.m1870f()) {
                c0597h0.m1992a(viewHolderM2003l, false);
            } else {
                c0597h0.m2000i(viewHolderM2003l.f2861a);
            }
        }
        return viewHolderM2003l;
    }

    /* JADX INFO: renamed from: a */
    public final void m2029a(RecyclerView recyclerView, int i11, int i12) {
        if (recyclerView.f2814o2) {
            if (RecyclerView.f2673x5 && !this.f3056a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f3057b == 0) {
                this.f3057b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        C0613q c0613q = recyclerView.f2756Z2;
        c0613q.f3050a = i11;
        c0613q.f3051b = i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX INFO: renamed from: b */
    public final void m2030b(long j11) {
        C8147m c8147m;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C8147m c8147m2;
        ArrayList arrayList = this.f3056a;
        int size = arrayList.size();
        boolean z9 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i12);
            int windowVisibility = recyclerView3.getWindowVisibility();
            C0613q c0613q = recyclerView3.f2756Z2;
            if (windowVisibility == 0) {
                c0613q.m2027b(recyclerView3, false);
                i11 += c0613q.f3053d;
            }
        }
        ArrayList arrayList2 = this.f3059d;
        arrayList2.ensureCapacity(i11);
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i13);
            if (recyclerView4.getWindowVisibility() == 0) {
                C0613q c0613q2 = recyclerView4.f2756Z2;
                int iAbs = Math.abs(c0613q2.f3051b) + Math.abs(c0613q2.f3050a);
                for (?? r11 = z9; r11 < c0613q2.f3053d * 2; r11 += 2) {
                    if (i14 >= arrayList2.size()) {
                        c8147m2 = new C8147m();
                        arrayList2.add(c8147m2);
                    } else {
                        c8147m2 = (C8147m) arrayList2.get(i14);
                    }
                    int[] iArr = c0613q2.f3052c;
                    int i15 = iArr[r11 + 1];
                    if (i15 <= iAbs) {
                        z9 = true;
                    }
                    c8147m2.f34453a = z9;
                    c8147m2.f34454b = iAbs;
                    c8147m2.f34455c = i15;
                    c8147m2.f34456d = recyclerView4;
                    c8147m2.f34457e = iArr[r11];
                    i14++;
                    z9 = false;
                }
            }
            i13++;
            z9 = false;
        }
        Collections.sort(arrayList2, f3055f);
        for (int i16 = 0; i16 < arrayList2.size() && (recyclerView = (c8147m = (C8147m) arrayList2.get(i16)).f34456d) != null; i16++) {
            RecyclerView.ViewHolder viewHolderM2028c = m2028c(recyclerView, c8147m.f34457e, c8147m.f34453a ? Long.MAX_VALUE : j11);
            if (viewHolderM2028c != null && viewHolderM2028c.f2862b != null && viewHolderM2028c.m1869e() && !viewHolderM2028c.m1870f() && (recyclerView2 = (RecyclerView) viewHolderM2028c.f2862b.get()) != null) {
                if (recyclerView2.f2857z2 && recyclerView2.f2830s.m1943h() != 0) {
                    C0597h0 c0597h0 = recyclerView2.f2771d;
                    AbstractC0585b0 abstractC0585b0 = recyclerView2.f2701I2;
                    if (abstractC0585b0 != null) {
                        abstractC0585b0.mo1933e();
                    }
                    AbstractC0589d0 abstractC0589d0 = recyclerView2.f2794j2;
                    if (abstractC0589d0 != null) {
                        abstractC0589d0.m1983t0(c0597h0);
                    }
                    AbstractC0589d0 abstractC0589d1 = recyclerView2.f2794j2;
                    if (abstractC0589d1 != null) {
                        abstractC0589d1.m1984u0(c0597h0);
                    }
                    c0597h0.f2967a.clear();
                    c0597h0.m1998g();
                }
                C0613q c0613q3 = recyclerView2.f2756Z2;
                c0613q3.m2027b(recyclerView2, true);
                if (c0613q3.f3053d != 0) {
                    try {
                        Trace.beginSection(j11 == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                        C0603k0 c0603k0 = recyclerView2.f2760a3;
                        RecyclerView.Adapter adapter = recyclerView2.f2790i2;
                        c0603k0.f2990d = 1;
                        c0603k0.f2991e = adapter.getItemCount();
                        c0603k0.f2993g = false;
                        c0603k0.f2994h = false;
                        c0603k0.f2995i = false;
                        for (int i17 = 0; i17 < c0613q3.f3053d * 2; i17 += 2) {
                            m2028c(recyclerView2, c0613q3.f3052c[i17], j11);
                        }
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            }
            c8147m.f34453a = false;
            c8147m.f34454b = 0;
            c8147m.f34455c = 0;
            c8147m.f34456d = null;
            c8147m.f34457e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f3056a;
        try {
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i11);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m2030b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f3058c);
                }
            }
        } finally {
            this.f3057b = 0L;
            Trace.endSection();
        }
    }
}
