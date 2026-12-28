package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import bz.C1227a;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import p367p5.AbstractC8126b0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0585b0 {

    /* JADX INFO: renamed from: a */
    public C0587c0 f2912a;

    /* JADX INFO: renamed from: b */
    public ArrayList f2913b;

    /* JADX INFO: renamed from: c */
    public RecyclerView f2914c;

    /* JADX INFO: renamed from: b */
    public static void m1929b(RecyclerView.ViewHolder viewHolder) {
        RecyclerView recyclerView;
        int i11 = viewHolder.f2870j;
        if (viewHolder.m1870f() || (i11 & 4) != 0 || (recyclerView = viewHolder.f2878r) == null) {
            return;
        }
        recyclerView.m1805U(viewHolder);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo1930a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, C0583a0 c0583a0, C0583a0 c0583a1);

    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x008b, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public final void m1931c(RecyclerView.ViewHolder viewHolder) {
        C0587c0 c0587c0 = this.f2912a;
        if (c0587c0 != null) {
            RecyclerView recyclerView = c0587c0.f2923a;
            boolean z9 = true;
            viewHolder.m1878n(true);
            View view = viewHolder.f2861a;
            if (viewHolder.f2868h != null && viewHolder.f2869i == null) {
                viewHolder.f2868h = null;
            }
            viewHolder.f2869i = null;
            for (AbstractC8126b0 abstractC8126b0 : recyclerView.f2802l2) {
            }
            if ((viewHolder.f2870j & 16) != 0) {
                return;
            }
            C0597h0 c0597h0 = recyclerView.f2771d;
            recyclerView.m1792M0();
            C0588d c0588d = recyclerView.f2830s;
            C1227a c1227a = c0588d.f2925b;
            C0617u c0617u = c0588d.f2924a;
            int i11 = c0588d.f2927d;
            if (i11 != 1) {
                if (i11 == 2) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                try {
                    c0588d.f2927d = 2;
                    int iIndexOfChild = c0617u.f3073a.indexOfChild(view);
                    if (iIndexOfChild == -1) {
                        c0588d.m1946k(view);
                    } else if (c1227a.m2955d(iIndexOfChild)) {
                        c1227a.m2958g(iIndexOfChild);
                        c0588d.m1946k(view);
                        c0617u.m2033a(iIndexOfChild);
                    } else {
                        c0588d.f2927d = 0;
                    }
                    c0588d.f2927d = 0;
                    if (z9) {
                        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
                        c0597h0.m2004m(viewHolderM1758Z);
                        c0597h0.m2001j(viewHolderM1758Z);
                        if (RecyclerView.f2674y5) {
                            Log.d("SeslRecyclerView", "after removing animated view: " + view + ArcCommonLog.TAG_COMMA + recyclerView);
                        }
                    }
                    recyclerView.m1798P0(!z9);
                    if (z9 && viewHolder.m1874j()) {
                        recyclerView.removeDetachedView(view, false);
                        return;
                    }
                } catch (Throwable th2) {
                    c0588d.f2927d = 0;
                    throw th2;
                }
            }
            if (c0588d.f2928e != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
            z9 = false;
            if (z9) {
                RecyclerView.ViewHolder viewHolderM1758Z2 = RecyclerView.m1758Z(view);
                c0597h0.m2004m(viewHolderM1758Z2);
                c0597h0.m2001j(viewHolderM1758Z2);
                if (RecyclerView.f2674y5) {
                    Log.d("SeslRecyclerView", "after removing animated view: " + view + ArcCommonLog.TAG_COMMA + recyclerView);
                }
            }
            recyclerView.m1798P0(!z9);
            if (z9) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo1932d(RecyclerView.ViewHolder viewHolder);

    /* JADX INFO: renamed from: e */
    public abstract void mo1933e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo1934f();
}
