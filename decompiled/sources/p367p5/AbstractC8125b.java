package p367p5;

import android.view.View;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0603k0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import h00.AbstractC5233d0;
import java.util.concurrent.ExecutorService;
import p004a3.C0079g;

/* JADX INFO: renamed from: p5.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8125b {

    /* JADX INFO: renamed from: b */
    public static ExecutorService f34377b;

    /* JADX INFO: renamed from: a */
    public static final Object f34376a = new Object();

    /* JADX INFO: renamed from: c */
    public static final C0079g f34378c = new C0079g(18);

    /* JADX INFO: renamed from: a */
    public static void m17255a(float f11, int i11, float[] fArr) {
        if ((i11 & 1) != 0) {
            fArr[0] = Math.max(fArr[0], f11);
        }
        if ((i11 & 2) != 0) {
            fArr[1] = Math.max(fArr[1], f11);
        }
        if ((i11 & 4) != 0) {
            fArr[2] = Math.max(fArr[2], f11);
        }
        if ((i11 & 8) != 0) {
            fArr[3] = Math.max(fArr[3], f11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m17256d(C0603k0 c0603k0, AbstractC5233d0 abstractC5233d0, View view, View view2, AbstractC0589d0 abstractC0589d0, boolean z9) {
        if (abstractC0589d0.m1987w() == 0 || c0603k0.m2008b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z9) {
            return Math.abs(AbstractC0589d0.m1953N(view) - AbstractC0589d0.m1953N(view2)) + 1;
        }
        return Math.min(abstractC5233d0.mo12700q(), abstractC5233d0.mo12690g(view2) - abstractC5233d0.mo12693j(view));
    }

    /* JADX INFO: renamed from: e */
    public static int m17257e(C0603k0 c0603k0, AbstractC5233d0 abstractC5233d0, View view, View view2, AbstractC0589d0 abstractC0589d0, boolean z9, boolean z11) {
        if (abstractC0589d0.m1987w() == 0 || c0603k0.m2008b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (c0603k0.m2008b() - Math.max(AbstractC0589d0.m1953N(view), AbstractC0589d0.m1953N(view2))) - 1) : Math.max(0, Math.min(AbstractC0589d0.m1953N(view), AbstractC0589d0.m1953N(view2)));
        if (z9) {
            return Math.round((iMax * (Math.abs(abstractC5233d0.mo12690g(view2) - abstractC5233d0.mo12693j(view)) / (Math.abs(AbstractC0589d0.m1953N(view) - AbstractC0589d0.m1953N(view2)) + 1))) + (abstractC5233d0.mo12699p() - abstractC5233d0.mo12693j(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: f */
    public static int m17258f(C0603k0 c0603k0, AbstractC5233d0 abstractC5233d0, View view, View view2, AbstractC0589d0 abstractC0589d0, boolean z9) {
        if (abstractC0589d0.m1987w() == 0 || c0603k0.m2008b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z9) {
            return c0603k0.m2008b();
        }
        return (int) (((abstractC5233d0.mo12690g(view2) - abstractC5233d0.mo12693j(view)) / (Math.abs(AbstractC0589d0.m1953N(view) - AbstractC0589d0.m1953N(view2)) + 1)) * c0603k0.m2008b());
    }

    /* JADX INFO: renamed from: g */
    public static int m17259g(RecyclerView recyclerView, int i11, boolean z9) {
        int iM1756W = RecyclerView.m1756W(recyclerView.getChildAt(i11));
        if (iM1756W != -1) {
            AbstractC0589d0 layoutManager = recyclerView.getLayoutManager();
            int i12 = z9 != ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).f2659t) ? iM1756W + 1 : iM1756W - 1;
            int childCount = recyclerView.getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                if (i13 != i11 && RecyclerView.m1756W(recyclerView.getChildAt(i13)) == i12) {
                    return i13;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo6019b(Object obj, Object obj2);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo6020c(Object obj, Object obj2);
}
