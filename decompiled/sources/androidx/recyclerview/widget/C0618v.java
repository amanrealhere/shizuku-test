package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Collections;
import p367p5.C8123a;

/* JADX INFO: renamed from: androidx.recyclerview.widget.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0618v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f3074a;

    public C0618v(RecyclerView recyclerView) {
        this.f3074a = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public final void m2034a(C8123a c8123a) {
        int i11 = c8123a.f34372a;
        RecyclerView recyclerView = this.f3074a;
        if (i11 == 1) {
            recyclerView.f2794j2.mo1681f0(c8123a.f34373b, c8123a.f34375d);
            return;
        }
        if (i11 == 2) {
            recyclerView.f2794j2.mo1687i0(c8123a.f34373b, c8123a.f34375d);
        } else if (i11 == 4) {
            recyclerView.f2794j2.mo1688k0(recyclerView, c8123a.f34373b, c8123a.f34375d);
        } else {
            if (i11 != 8) {
                return;
            }
            recyclerView.f2794j2.mo1685h0(c8123a.f34373b, c8123a.f34375d);
        }
    }

    /* JADX INFO: renamed from: b */
    public final RecyclerView.ViewHolder m2035b(int i11) {
        RecyclerView recyclerView = this.f3074a;
        RecyclerView.ViewHolder viewHolderM1802S = recyclerView.m1802S(i11, true);
        if (viewHolderM1802S != null) {
            C0588d c0588d = recyclerView.f2830s;
            if (!c0588d.f2926c.contains(viewHolderM1802S.f2861a)) {
                return viewHolderM1802S;
            }
            if (RecyclerView.f2674y5) {
                Log.d("SeslRecyclerView", "assuming view holder cannot be find because it is hidden");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m2036c(int i11, int i12, Object obj) {
        int i13;
        int i14;
        RecyclerView recyclerView = this.f3074a;
        int iM1943h = recyclerView.f2830s.m1943h();
        int i15 = i12 + i11;
        for (int i16 = 0; i16 < iM1943h; i16++) {
            View viewM1942g = recyclerView.f2830s.m1942g(i16);
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(viewM1942g);
            if (viewHolderM1758Z != null && !viewHolderM1758Z.m1879o() && (i14 = viewHolderM1758Z.f2863c) >= i11 && i14 < i15) {
                viewHolderM1758Z.m1865a(2);
                if (obj == null) {
                    viewHolderM1758Z.m1865a(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
                } else if ((1024 & viewHolderM1758Z.f2870j) == 0) {
                    if (viewHolderM1758Z.f2871k == null) {
                        ArrayList arrayList = new ArrayList();
                        viewHolderM1758Z.f2871k = arrayList;
                        viewHolderM1758Z.f2872l = Collections.unmodifiableList(arrayList);
                    }
                    viewHolderM1758Z.f2871k.add(obj);
                }
                ((C0591e0) viewM1942g.getLayoutParams()).f2948c = true;
            }
        }
        C0597h0 c0597h0 = recyclerView.f2771d;
        ArrayList arrayList2 = c0597h0.f2969c;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) arrayList2.get(size);
            if (viewHolder != null && (i13 = viewHolder.f2863c) >= i11 && i13 < i15) {
                viewHolder.m1865a(2);
                c0597h0.m1999h(size);
            }
        }
        recyclerView.f2776e3 = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m2037d(int i11, int i12) {
        RecyclerView recyclerView = this.f3074a;
        int iM1943h = recyclerView.f2830s.m1943h();
        for (int i13 = 0; i13 < iM1943h; i13++) {
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(recyclerView.f2830s.m1942g(i13));
            if (viewHolderM1758Z != null && !viewHolderM1758Z.m1879o() && viewHolderM1758Z.f2863c >= i11) {
                if (RecyclerView.f2674y5) {
                    Log.d("SeslRecyclerView", "offsetPositionRecordsForInsert attached child " + i13 + " holder " + viewHolderM1758Z + " now at position " + (viewHolderM1758Z.f2863c + i12));
                }
                viewHolderM1758Z.m1876l(i12, false);
                recyclerView.f2760a3.f2992f = true;
            }
        }
        ArrayList arrayList = recyclerView.f2771d.f2969c;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) arrayList.get(i14);
            if (viewHolder != null && viewHolder.f2863c >= i11) {
                if (RecyclerView.f2674y5) {
                    Log.d("SeslRecyclerView", "offsetPositionRecordsForInsert cached " + i14 + " holder " + viewHolder + " now at position " + (viewHolder.f2863c + i12));
                }
                viewHolder.m1876l(i12, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f2772d3 = true;
    }

    /* JADX INFO: renamed from: e */
    public final void m2038e(int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        RecyclerView recyclerView = this.f3074a;
        int iM1943h = recyclerView.f2830s.m1943h();
        int i21 = -1;
        if (i11 < i12) {
            i14 = i11;
            i13 = i12;
            i15 = -1;
        } else {
            i13 = i11;
            i14 = i12;
            i15 = 1;
        }
        for (int i22 = 0; i22 < iM1943h; i22++) {
            RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(recyclerView.f2830s.m1942g(i22));
            if (viewHolderM1758Z != null && (i19 = viewHolderM1758Z.f2863c) >= i14 && i19 <= i13) {
                if (RecyclerView.f2674y5) {
                    Log.d("SeslRecyclerView", "offsetPositionRecordsForMove attached child " + i22 + " holder " + viewHolderM1758Z);
                }
                if (viewHolderM1758Z.f2863c == i11) {
                    viewHolderM1758Z.m1876l(i12 - i11, false);
                } else {
                    viewHolderM1758Z.m1876l(i15, false);
                }
                recyclerView.f2760a3.f2992f = true;
            }
        }
        ArrayList arrayList = recyclerView.f2771d.f2969c;
        if (i11 < i12) {
            i17 = i11;
            i16 = i12;
        } else {
            i16 = i11;
            i17 = i12;
            i21 = 1;
        }
        int size = arrayList.size();
        for (int i23 = 0; i23 < size; i23++) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) arrayList.get(i23);
            if (viewHolder != null && (i18 = viewHolder.f2863c) >= i17 && i18 <= i16) {
                if (i18 == i11) {
                    viewHolder.m1876l(i12 - i11, false);
                } else {
                    viewHolder.m1876l(i21, false);
                }
                if (RecyclerView.f2674y5) {
                    Log.d("SeslRecyclerView", "offsetPositionRecordsForMove cached child " + i23 + " holder " + viewHolder);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f2772d3 = true;
    }
}
