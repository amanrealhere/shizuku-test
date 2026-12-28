package p367p5;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p546xa.C12004u;
import za.C13072c;

/* JADX INFO: renamed from: p5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8141j extends AbstractC8132e0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34419a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34420b;

    public /* synthetic */ C8141j(int i11, Object obj) {
        this.f34419a = i11;
        this.f34420b = obj;
    }

    @Override // p367p5.AbstractC8132e0
    /* JADX INFO: renamed from: b */
    public final void mo17262b(RecyclerView recyclerView, int i11, int i12) {
        switch (this.f34419a) {
            case 0:
                C8145l c8145l = (C8145l) this.f34420b;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int i13 = c8145l.f34427a;
                int iComputeVerticalScrollRange = c8145l.f34445s.computeVerticalScrollRange();
                int i14 = c8145l.f34444r;
                c8145l.f34446t = iComputeVerticalScrollRange - i14 > 0 && i14 >= i13;
                int iComputeHorizontalScrollRange = c8145l.f34445s.computeHorizontalScrollRange();
                int i15 = c8145l.f34443q;
                boolean z9 = iComputeHorizontalScrollRange - i15 > 0 && i15 >= i13;
                c8145l.f34447u = z9;
                boolean z11 = c8145l.f34446t;
                if (z11 || z9) {
                    if (z11) {
                        float f11 = i14;
                        c8145l.f34438l = (int) ((((f11 / 2.0f) + iComputeVerticalScrollOffset) * f11) / iComputeVerticalScrollRange);
                        c8145l.f34437k = Math.min(i14, (i14 * i14) / iComputeVerticalScrollRange);
                    }
                    if (c8145l.f34447u) {
                        float f12 = iComputeHorizontalScrollOffset;
                        float f13 = i15;
                        c8145l.f34441o = (int) ((((f13 / 2.0f) + f12) * f13) / iComputeHorizontalScrollRange);
                        c8145l.f34440n = Math.min(i15, (i15 * i15) / iComputeHorizontalScrollRange);
                    }
                    int i16 = c8145l.f34448v;
                    if (i16 == 0 || i16 == 1) {
                        c8145l.m17270g(1);
                    }
                } else if (c8145l.f34448v != 0) {
                    c8145l.m17270g(0);
                }
                break;
            default:
                C13072c c13072c = (C13072c) this.f34420b;
                if (!c13072c.f48246c) {
                    Iterator it = c13072c.f48245b.iterator();
                    while (it.hasNext()) {
                        C12004u c12004u = (C12004u) ((WeakReference) it.next()).get();
                        if (c12004u == null) {
                            it.remove();
                        } else {
                            c12004u.m21418c(i12);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
