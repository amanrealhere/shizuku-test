package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import bz.C1227a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p083d4.C3858a;
import p083d4.C3861b;
import p257k3.AbstractC6317a;
import p367p5.C8148m0;
import p367p5.C8150n0;
import p474u9.AbstractC10141h8;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0597h0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f2967a;

    /* JADX INFO: renamed from: b */
    public ArrayList f2968b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f2969c;

    /* JADX INFO: renamed from: d */
    public final List f2970d;

    /* JADX INFO: renamed from: e */
    public int f2971e;

    /* JADX INFO: renamed from: f */
    public int f2972f;

    /* JADX INFO: renamed from: g */
    public C0595g0 f2973g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ RecyclerView f2974h;

    public C0597h0(RecyclerView recyclerView) {
        this.f2974h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f2967a = arrayList;
        this.f2968b = null;
        this.f2969c = new ArrayList();
        this.f2970d = Collections.unmodifiableList(arrayList);
        this.f2971e = 2;
        this.f2972f = 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m1992a(RecyclerView.ViewHolder viewHolder, boolean z9) {
        RecyclerView.m1766o(viewHolder);
        View view = viewHolder.f2861a;
        RecyclerView recyclerView = this.f2974h;
        C8150n0 c8150n0 = recyclerView.f2787h3;
        if (c8150n0 != null) {
            C3861b c3861bMo15508a = c8150n0.mo15508a();
            AbstractC3898n0.m11322h(view, c3861bMo15508a instanceof C8148m0 ? (C3861b) ((C8148m0) c3861bMo15508a).f34459b.remove(view) : null);
        }
        if (z9) {
            ArrayList arrayList = recyclerView.f2798k2;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
            RecyclerView.Adapter adapter = recyclerView.f2790i2;
            if (adapter != null) {
                adapter.onViewRecycled(viewHolder);
            }
            if (recyclerView.f2760a3 != null) {
                recyclerView.f2697H.m2024d(viewHolder);
            }
            if (RecyclerView.f2674y5) {
                Log.d("SeslRecyclerView", "dispatchViewRecycled: " + viewHolder);
            }
        }
        viewHolder.f2879s = null;
        viewHolder.f2878r = null;
        C0595g0 c0595g0M1994c = m1994c();
        c0595g0M1994c.getClass();
        int i11 = viewHolder.f2866f;
        ArrayList arrayList2 = c0595g0M1994c.m1991a(i11).f2952a;
        if (((C0593f0) c0595g0M1994c.f2960a.get(i11)).f2953b <= arrayList2.size()) {
            AbstractC10141h8.m19387a(view);
        } else {
            if (RecyclerView.f2673x5 && arrayList2.contains(viewHolder)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            viewHolder.m1877m();
            arrayList2.add(viewHolder);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m1993b(int i11) {
        RecyclerView recyclerView = this.f2974h;
        if (i11 >= 0 && i11 < recyclerView.f2760a3.m2008b()) {
            return !recyclerView.f2760a3.f2993g ? i11 : recyclerView.f2779f.m1917f(i11, 0);
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "invalid position ", ". State item count is ");
        sbM19444j.append(recyclerView.f2760a3.m2008b());
        sbM19444j.append(recyclerView.m1780G());
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }

    /* JADX INFO: renamed from: c */
    public final C0595g0 m1994c() {
        if (this.f2973g == null) {
            C0595g0 c0595g0 = new C0595g0();
            c0595g0.f2960a = new SparseArray();
            c0595g0.f2961b = 0;
            c0595g0.f2962c = Collections.newSetFromMap(new IdentityHashMap());
            this.f2973g = c0595g0;
            m1996e();
        }
        return this.f2973g;
    }

    /* JADX INFO: renamed from: d */
    public final View m1995d(int i11) {
        return m2003l(i11, Long.MAX_VALUE).f2861a;
    }

    /* JADX INFO: renamed from: e */
    public final void m1996e() {
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        C0595g0 c0595g0 = this.f2973g;
        if (c0595g0 == null || (adapter = (recyclerView = this.f2974h).f2790i2) == null || !recyclerView.f2814o2) {
            return;
        }
        c0595g0.f2962c.add(adapter);
    }

    /* JADX INFO: renamed from: f */
    public final void m1997f(RecyclerView.Adapter adapter, boolean z9) {
        C0595g0 c0595g0 = this.f2973g;
        if (c0595g0 != null) {
            SparseArray sparseArray = c0595g0.f2960a;
            Set set = c0595g0.f2962c;
            set.remove(adapter);
            if (set.size() != 0 || z9) {
                return;
            }
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                C0593f0 c0593f0 = (C0593f0) sparseArray.get(sparseArray.keyAt(i11));
                if (c0593f0 != null) {
                    ArrayList arrayList = c0593f0.f2952a;
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        if (arrayList.get(i12) != null && ((RecyclerView.ViewHolder) arrayList.get(i12)).f2861a != null) {
                            AbstractC10141h8.m19387a(((RecyclerView.ViewHolder) arrayList.get(i12)).f2861a);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1998g() {
        ArrayList arrayList = this.f2969c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m1999h(size);
        }
        arrayList.clear();
        if (RecyclerView.f2668C5) {
            C0613q c0613q = this.f2974h.f2756Z2;
            int[] iArr = c0613q.f3052c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            c0613q.f3053d = 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m1999h(int i11) {
        if (RecyclerView.f2674y5) {
            AbstractC10177l0.m19454t(i11, "Recycling cached view at index ", "SeslRecyclerView");
        }
        ArrayList arrayList = this.f2969c;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) arrayList.get(i11);
        if (RecyclerView.f2674y5) {
            Log.d("SeslRecyclerView", "CachedViewHolder to be recycled: " + viewHolder);
        }
        m1992a(viewHolder, true);
        arrayList.remove(i11);
    }

    /* JADX INFO: renamed from: i */
    public final void m2000i(View view) {
        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
        boolean zM1874j = viewHolderM1758Z.m1874j();
        RecyclerView recyclerView = this.f2974h;
        if (zM1874j) {
            recyclerView.removeDetachedView(view, false);
        }
        if (viewHolderM1758Z.m1873i()) {
            viewHolderM1758Z.f2874n.m2004m(viewHolderM1758Z);
        } else if (viewHolderM1758Z.m1880p()) {
            viewHolderM1758Z.f2870j &= -33;
        }
        m2001j(viewHolderM1758Z);
        if (recyclerView.f2701I2 == null || viewHolderM1758Z.m1871g()) {
            return;
        }
        recyclerView.f2701I2.mo1932d(viewHolderM1758Z);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1 A[LOOP:2: B:64:0x00d6->B:68:0x00e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x00e4 A[EDGE_INSN: B:93:0x00e4->B:69:0x00e4 BREAK  A[LOOP:1: B:60:0x00c3->B:67:0x00de, LOOP_LABEL: LOOP:1: B:60:0x00c3->B:67:0x00de], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00e4 A[EDGE_INSN: B:95:0x00e4->B:69:0x00e4 BREAK  A[LOOP:1: B:60:0x00c3->B:67:0x00de], SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public final void m2001j(RecyclerView.ViewHolder viewHolder) {
        boolean z9;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        RecyclerView recyclerView = this.f2974h;
        C0613q c0613q = recyclerView.f2756Z2;
        boolean zM1873i = viewHolder.m1873i();
        View view = viewHolder.f2861a;
        boolean z12 = false;
        boolean z13 = true;
        if (zM1873i || view.getParent() != null) {
            StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb2.append(viewHolder.m1873i());
            sb2.append(" isAttached:");
            sb2.append(view.getParent() != null);
            sb2.append(recyclerView.m1780G());
            throw new IllegalArgumentException(sb2.toString());
        }
        if (viewHolder.m1874j()) {
            StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb3.append(viewHolder);
            throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, sb3));
        }
        if (viewHolder.m1879o()) {
            throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        if ((viewHolder.f2870j & 16) == 0) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (view.hasTransientState()) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        RecyclerView.Adapter adapter = recyclerView.f2790i2;
        boolean z14 = adapter != null && z9 && adapter.onFailedToRecycleView(viewHolder);
        boolean z15 = RecyclerView.f2673x5;
        ArrayList arrayList = this.f2969c;
        if (z15 && arrayList.contains(viewHolder)) {
            StringBuilder sb4 = new StringBuilder("cached view received recycle internal? ");
            sb4.append(viewHolder);
            throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, sb4));
        }
        if (z14 || viewHolder.m1871g()) {
            if (this.f2972f <= 0 || (viewHolder.f2870j & 526) != 0) {
                z11 = false;
            } else {
                int size = arrayList.size();
                if (size >= this.f2972f && size > 0) {
                    m1999h(0);
                    size--;
                }
                if (RecyclerView.f2668C5 && size > 0) {
                    int i15 = viewHolder.f2863c;
                    if (c0613q.f3052c != null) {
                        int i16 = c0613q.f3053d * 2;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= i16) {
                                i11 = size - 1;
                                loop1: while (i11 >= 0) {
                                    i12 = ((RecyclerView.ViewHolder) arrayList.get(i11)).f2863c;
                                    if (c0613q.f3052c != null) {
                                        break;
                                    }
                                    i13 = c0613q.f3053d * 2;
                                    i14 = 0;
                                    while (true) {
                                        if (i14 < i13) {
                                            break loop1;
                                        } else if (c0613q.f3052c[i14] == i12) {
                                            break;
                                        } else {
                                            i14 += 2;
                                        }
                                    }
                                    i11--;
                                }
                                size = i11 + 1;
                            } else if (c0613q.f3052c[i17] != i15) {
                                i17 += 2;
                            }
                        }
                    } else {
                        i11 = size - 1;
                        loop1: while (i11 >= 0) {
                            i12 = ((RecyclerView.ViewHolder) arrayList.get(i11)).f2863c;
                            if (c0613q.f3052c != null) {
                                break;
                                break;
                            }
                            i13 = c0613q.f3053d * 2;
                            i14 = 0;
                            while (true) {
                                if (i14 < i13) {
                                    break loop1;
                                    break loop1;
                                } else if (c0613q.f3052c[i14] == i12) {
                                    break;
                                } else {
                                    i14 += 2;
                                }
                            }
                            i11--;
                        }
                        size = i11 + 1;
                    }
                }
                arrayList.add(size, viewHolder);
                z11 = true;
            }
            if (z11) {
                z13 = false;
            } else {
                m1992a(viewHolder, true);
            }
            z12 = z11;
        } else {
            if (RecyclerView.f2674y5) {
                Log.d("SeslRecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + recyclerView.m1780G());
            }
            z13 = false;
        }
        recyclerView.f2697H.m2024d(viewHolder);
        if (z12 || z13 || !z9) {
            return;
        }
        AbstractC10141h8.m19387a(view);
        viewHolder.f2879s = null;
        viewHolder.f2878r = null;
    }

    /* JADX INFO: renamed from: k */
    public final void m2002k(View view) {
        AbstractC0585b0 abstractC0585b0;
        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view);
        int i11 = viewHolderM1758Z.f2870j & 12;
        RecyclerView recyclerView = this.f2974h;
        if (i11 == 0 && viewHolderM1758Z.m1875k() && (abstractC0585b0 = recyclerView.f2701I2) != null) {
            C0610o c0610o = (C0610o) abstractC0585b0;
            if (viewHolderM1758Z.m1867c().isEmpty() && c0610o.f3018d && !viewHolderM1758Z.m1870f()) {
                if (this.f2968b == null) {
                    this.f2968b = new ArrayList();
                }
                viewHolderM1758Z.f2874n = this;
                viewHolderM1758Z.f2875o = true;
                this.f2968b.add(viewHolderM1758Z);
                return;
            }
        }
        if (viewHolderM1758Z.m1870f() && !viewHolderM1758Z.m1872h() && !recyclerView.f2790i2.hasStableIds()) {
            throw new IllegalArgumentException(AbstractC6317a.m14165i(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        viewHolderM1758Z.f2874n = this;
        viewHolderM1758Z.f2875o = false;
        this.f2967a.add(viewHolderM1758Z);
    }

    /* JADX WARN: Code duplicated, block: B:201:0x03bf A[EDGE_INSN: B:201:0x03bf->B:202:0x03c0 BREAK  A[LOOP:3: B:186:0x0357->B:200:0x03bc]] */
    /* JADX WARN: Code duplicated, block: B:275:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:280:0x0514  */
    /* JADX WARN: Code duplicated, block: B:283:0x051c  */
    /* JADX WARN: Code duplicated, block: B:287:0x0533  */
    /* JADX WARN: Code duplicated, block: B:293:0x0549  */
    /* JADX WARN: Code duplicated, block: B:295:0x054c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0552  */
    /* JADX WARN: Code duplicated, block: B:298:0x0558  */
    /* JADX WARN: Code duplicated, block: B:301:0x055e  */
    /* JADX WARN: Code duplicated, block: B:304:0x0575  */
    /* JADX WARN: Code duplicated, block: B:306:0x0580  */
    /* JADX WARN: Code duplicated, block: B:307:0x0582  */
    /* JADX WARN: Code duplicated, block: B:309:0x0586  */
    /* JADX WARN: Code duplicated, block: B:310:0x058b  */
    /* JADX WARN: Code duplicated, block: B:315:0x059e  */
    /* JADX WARN: Code duplicated, block: B:318:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:322:0x05af  */
    /* JADX WARN: Code duplicated, block: B:323:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:325:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:326:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:329:0x05d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:331:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x007d A[EDGE_INSN: B:35:0x007d->B:36:0x007e BREAK  A[LOOP:0: B:14:0x0023->B:20:0x003d]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX INFO: renamed from: l */
    public final RecyclerView.ViewHolder m2003l(int i11, long j11) {
        int i12;
        RecyclerView.ViewHolder viewHolderCreateViewHolder;
        int i13;
        long j12;
        long j13;
        int i14;
        long nanoTime;
        long j14;
        AccessibilityManager accessibilityManager;
        int i15;
        int i16;
        int i17;
        C3861b c3861bMo15508a;
        C8148m0 c8148m0;
        View.AccessibilityDelegate accessibilityDelegateM11301a;
        C3861b c3861b;
        View view;
        ViewGroup.LayoutParams layoutParams;
        C0591e0 c0591e0;
        ?? r11;
        RecyclerView recyclerViewM1755Q;
        RecyclerView.ViewHolder viewHolder;
        int i18;
        View view2;
        ?? r12;
        int size;
        int iM1917f;
        RecyclerView recyclerView = this.f2974h;
        C0603k0 c0603k0 = recyclerView.f2760a3;
        if (i11 < 0 || i11 >= c0603k0.m2008b()) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("Invalid item position ", "(", "). Item count:", i11, i11);
            sbM8502s.append(c0603k0.m2008b());
            sbM8502s.append(recyclerView.m1780G());
            throw new IndexOutOfBoundsException(sbM8502s.toString());
        }
        if (c0603k0.f2993g) {
            ArrayList arrayList = this.f2968b;
            if (arrayList == null || (size = arrayList.size()) == 0) {
                viewHolderCreateViewHolder = null;
                break;
            }
            int i19 = 0;
            while (true) {
                if (i19 < size) {
                    viewHolderCreateViewHolder = (RecyclerView.ViewHolder) this.f2968b.get(i19);
                    if (!viewHolderCreateViewHolder.m1880p() && viewHolderCreateViewHolder.m1866b() == i11) {
                        viewHolderCreateViewHolder.m1865a(32);
                        break;
                    }
                    i19++;
                } else {
                    if (!recyclerView.f2790i2.hasStableIds() || (iM1917f = recyclerView.f2779f.m1917f(i11, 0)) <= 0 || iM1917f >= recyclerView.f2790i2.getItemCount()) {
                        viewHolderCreateViewHolder = null;
                        break;
                    }
                    long itemId = recyclerView.f2790i2.getItemId(iM1917f);
                    int i21 = 0;
                    while (true) {
                        if (i21 >= size) {
                            viewHolderCreateViewHolder = null;
                            break;
                        }
                        RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) this.f2968b.get(i21);
                        if (!viewHolder2.m1880p() && viewHolder2.f2865e == itemId) {
                            viewHolder2.m1865a(32);
                            viewHolderCreateViewHolder = viewHolder2;
                            break;
                        }
                        i21++;
                    }
                }
            }
            i12 = viewHolderCreateViewHolder != null ? 1 : 0;
        } else {
            i12 = 0;
            viewHolderCreateViewHolder = null;
        }
        ArrayList arrayList2 = this.f2967a;
        ArrayList arrayList3 = this.f2969c;
        if (viewHolderCreateViewHolder == null) {
            int size2 = arrayList2.size();
            int i22 = 0;
            while (true) {
                if (i22 >= size2) {
                    ArrayList arrayList4 = recyclerView.f2830s.f2926c;
                    int size3 = arrayList4.size();
                    int i23 = 0;
                    while (true) {
                        if (i23 >= size3) {
                            i13 = 1;
                            view2 = null;
                            break;
                        }
                        view2 = (View) arrayList4.get(i23);
                        RecyclerView.ViewHolder viewHolderM1758Z = RecyclerView.m1758Z(view2);
                        i13 = 1;
                        if (viewHolderM1758Z.m1866b() == i11 && !viewHolderM1758Z.m1870f() && !viewHolderM1758Z.m1872h()) {
                            break;
                        }
                        i23++;
                    }
                    if (view2 != null) {
                        RecyclerView.ViewHolder viewHolderM1758Z2 = RecyclerView.m1758Z(view2);
                        C0588d c0588d = recyclerView.f2830s;
                        C1227a c1227a = c0588d.f2925b;
                        int iIndexOfChild = c0588d.f2924a.f3073a.indexOfChild(view2);
                        if (iIndexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view2);
                        }
                        if (!c1227a.m2955d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view2);
                        }
                        c1227a.m2952a(iIndexOfChild);
                        c0588d.m1946k(view2);
                        C0588d c0588d2 = recyclerView.f2830s;
                        C1227a c1227a2 = c0588d2.f2925b;
                        int iIndexOfChild2 = c0588d2.f2924a.f3073a.indexOfChild(view2);
                        int iM2953b = (iIndexOfChild2 == -1 || c1227a2.m2955d(iIndexOfChild2)) ? -1 : iIndexOfChild2 - c1227a2.m2953b(iIndexOfChild2);
                        if (iM2953b == -1) {
                            StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb2.append(viewHolderM1758Z2);
                            throw new IllegalStateException(AbstractC6317a.m14165i(recyclerView, sb2));
                        }
                        recyclerView.f2830s.m1938c(iM2953b);
                        m2002k(view2);
                        viewHolderM1758Z2.m1865a(8224);
                        viewHolderCreateViewHolder = viewHolderM1758Z2;
                        break;
                    }
                    int size4 = arrayList3.size();
                    int i24 = 0;
                    while (true) {
                        if (i24 >= size4) {
                            viewHolderCreateViewHolder = null;
                            break;
                        }
                        RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) arrayList3.get(i24);
                        if (!viewHolder3.m1870f() && viewHolder3.m1866b() == i11 && !viewHolder3.m1868d()) {
                            arrayList3.remove(i24);
                            if (RecyclerView.f2674y5) {
                                Log.d("SeslRecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i11 + ") found match in cache: " + viewHolder3);
                            }
                            viewHolderCreateViewHolder = viewHolder3;
                            break;
                        }
                        i24++;
                    }
                } else {
                    RecyclerView.ViewHolder viewHolder4 = (RecyclerView.ViewHolder) arrayList2.get(i22);
                    if (!viewHolder4.m1880p() && viewHolder4.m1866b() == i11 && !viewHolder4.m1870f() && (c0603k0.f2993g || !viewHolder4.m1872h())) {
                        viewHolder4.m1865a(32);
                        viewHolderCreateViewHolder = viewHolder4;
                        i13 = 1;
                        break;
                    }
                    i22++;
                }
            }
            if (viewHolderCreateViewHolder != null) {
                if (!viewHolderCreateViewHolder.m1872h()) {
                    int i25 = viewHolderCreateViewHolder.f2863c;
                    if (i25 < 0 || i25 >= recyclerView.f2790i2.getItemCount()) {
                        StringBuilder sb3 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb3.append(viewHolderCreateViewHolder);
                        throw new IndexOutOfBoundsException(AbstractC6317a.m14165i(recyclerView, sb3));
                    }
                    r12 = ((c0603k0.f2993g || recyclerView.f2790i2.getItemViewType(viewHolderCreateViewHolder.f2863c) == viewHolderCreateViewHolder.f2866f) && (!recyclerView.f2790i2.hasStableIds() || viewHolderCreateViewHolder.f2865e == recyclerView.f2790i2.getItemId(viewHolderCreateViewHolder.f2863c))) ? i13 : 0;
                } else {
                    if (RecyclerView.f2673x5 && !c0603k0.f2993g) {
                        throw new IllegalStateException(AbstractC6317a.m14165i(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                    }
                    r12 = c0603k0.f2993g;
                }
                if (r12 == 0) {
                    viewHolderCreateViewHolder.m1865a(4);
                    if (viewHolderCreateViewHolder.m1873i()) {
                        recyclerView.removeDetachedView(viewHolderCreateViewHolder.f2861a, false);
                        viewHolderCreateViewHolder.f2874n.m2004m(viewHolderCreateViewHolder);
                    } else if (viewHolderCreateViewHolder.m1880p()) {
                        viewHolderCreateViewHolder.f2870j &= -33;
                    }
                    m2001j(viewHolderCreateViewHolder);
                    viewHolderCreateViewHolder = null;
                } else {
                    i12 = i13;
                }
            }
        } else {
            i13 = 1;
        }
        if (viewHolderCreateViewHolder == null) {
            int iM1917f2 = recyclerView.f2779f.m1917f(i11, 0);
            if (iM1917f2 >= 0) {
                j12 = 3;
                if (iM1917f2 < recyclerView.f2790i2.getItemCount()) {
                    int itemViewType = recyclerView.f2790i2.getItemViewType(iM1917f2);
                    if (recyclerView.f2790i2.hasStableIds()) {
                        long itemId2 = recyclerView.f2790i2.getItemId(iM1917f2);
                        int size5 = arrayList2.size() - 1;
                        while (true) {
                            if (size5 < 0) {
                                i18 = iM1917f2;
                                j13 = 4;
                                int size6 = arrayList3.size() - 1;
                                while (true) {
                                    if (size6 >= 0) {
                                        RecyclerView.ViewHolder viewHolder5 = (RecyclerView.ViewHolder) arrayList3.get(size6);
                                        if (viewHolder5.f2865e != itemId2 || viewHolder5.m1868d()) {
                                            size6--;
                                        } else {
                                            if (itemViewType == viewHolder5.f2866f) {
                                                arrayList3.remove(size6);
                                                viewHolderCreateViewHolder = viewHolder5;
                                                break;
                                            }
                                            m1999h(size6);
                                        }
                                    }
                                    viewHolderCreateViewHolder = null;
                                    break;
                                }
                            }
                            RecyclerView.ViewHolder viewHolder6 = (RecyclerView.ViewHolder) arrayList2.get(size5);
                            i18 = iM1917f2;
                            long j15 = viewHolder6.f2865e;
                            j13 = 4;
                            View view3 = viewHolder6.f2861a;
                            if (j15 == itemId2 && !viewHolder6.m1880p()) {
                                if (itemViewType == viewHolder6.f2866f) {
                                    viewHolder6.m1865a(32);
                                    if (viewHolder6.m1872h() && !c0603k0.f2993g) {
                                        viewHolder6.f2870j = (viewHolder6.f2870j & (-15)) | 2;
                                    }
                                    viewHolderCreateViewHolder = viewHolder6;
                                    break;
                                }
                                arrayList2.remove(size5);
                                recyclerView.removeDetachedView(view3, false);
                                RecyclerView.ViewHolder viewHolderM1758Z3 = RecyclerView.m1758Z(view3);
                                viewHolderM1758Z3.f2874n = null;
                                viewHolderM1758Z3.f2875o = false;
                                viewHolderM1758Z3.f2870j &= -33;
                                m2001j(viewHolderM1758Z3);
                            }
                            size5--;
                            iM1917f2 = i18;
                        }
                        if (viewHolderCreateViewHolder != null) {
                            viewHolderCreateViewHolder.f2863c = i18;
                            i12 = i13;
                        }
                    } else {
                        j13 = 4;
                    }
                    if (viewHolderCreateViewHolder == null) {
                        if (RecyclerView.f2674y5) {
                            Log.d("SeslRecyclerView", "tryGetViewHolderForPositionByDeadline(" + i11 + ") fetching from shared pool");
                        }
                        SparseArray sparseArray = m1994c().f2960a;
                        C0593f0 c0593f0 = (C0593f0) sparseArray.get(itemViewType);
                        if (c0593f0 == null) {
                            viewHolder = null;
                            break;
                        }
                        ArrayList arrayList5 = c0593f0.f2952a;
                        if (arrayList5.isEmpty()) {
                            viewHolder = null;
                            break;
                        }
                        int size7 = arrayList5.size() - 1;
                        while (true) {
                            if (size7 < 0) {
                                viewHolder = null;
                                break;
                            }
                            if (arrayList5.get(size7) != null) {
                                if (!((RecyclerView.ViewHolder) arrayList5.get(size7)).m1868d()) {
                                    viewHolder = (RecyclerView.ViewHolder) arrayList5.remove(size7);
                                    break;
                                }
                            } else {
                                StringBuilder sbM19444j = AbstractC10177l0.m19444j(size7, "ViewHolder object null when getRecycledView is in progress. pos= ", " size=");
                                sbM19444j.append(arrayList5.size());
                                sbM19444j.append(" max= ");
                                sbM19444j.append(c0593f0.f2953b);
                                sbM19444j.append(" holder= ");
                                int size8 = 0;
                                for (int i26 = 0; i26 < sparseArray.size(); i26++) {
                                    ArrayList arrayList6 = ((C0593f0) sparseArray.valueAt(i26)).f2952a;
                                    if (arrayList6 != null) {
                                        size8 += arrayList6.size();
                                    }
                                }
                                sbM19444j.append(size8);
                                sbM19444j.append(" scrapHeap= ");
                                sbM19444j.append(arrayList5);
                                Log.e("SeslRecyclerView", sbM19444j.toString());
                            }
                            size7--;
                        }
                        if (viewHolder != null) {
                            viewHolder.m1877m();
                            boolean z9 = RecyclerView.f2673x5;
                        }
                        viewHolderCreateViewHolder = viewHolder;
                    }
                    if (viewHolderCreateViewHolder == null) {
                        long nanoTime2 = recyclerView.getNanoTime();
                        if (j11 != Long.MAX_VALUE) {
                            long j16 = this.f2973g.m1991a(itemViewType).f2954c;
                            if (((j16 == 0 || j16 + nanoTime2 < j11) ? i13 : 0) == 0) {
                                return null;
                            }
                        }
                        viewHolderCreateViewHolder = recyclerView.f2790i2.createViewHolder(recyclerView, itemViewType);
                        if (RecyclerView.f2668C5 && (recyclerViewM1755Q = RecyclerView.m1755Q(viewHolderCreateViewHolder.f2861a)) != null) {
                            viewHolderCreateViewHolder.f2862b = new WeakReference(recyclerViewM1755Q);
                        }
                        long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                        C0593f0 c0593f0M1991a = this.f2973g.m1991a(itemViewType);
                        long j17 = c0593f0M1991a.f2954c;
                        if (j17 != 0) {
                            nanoTime3 = (nanoTime3 / j13) + ((j17 / j13) * 3);
                        }
                        c0593f0M1991a.f2954c = nanoTime3;
                        if (RecyclerView.f2674y5) {
                            Log.d("SeslRecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                        }
                    }
                }
            }
            StringBuilder sbM8502s2 = AbstractC2834b.m8502s("Inconsistency detected. Invalid item position ", "(offset:", ").state:", i11, iM1917f2);
            sbM8502s2.append(c0603k0.m2008b());
            sbM8502s2.append(recyclerView.m1780G());
            throw new IndexOutOfBoundsException(sbM8502s2.toString());
        }
        j12 = 3;
        j13 = 4;
        if (i12 != 0 && !c0603k0.f2993g) {
            int i27 = viewHolderCreateViewHolder.f2870j;
            if (((i27 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? i13 : 0) != 0) {
                viewHolderCreateViewHolder.f2870j = i27 & (-8193);
                if (c0603k0.f2996j) {
                    AbstractC0585b0.m1929b(viewHolderCreateViewHolder);
                    AbstractC0585b0 abstractC0585b0 = recyclerView.f2701I2;
                    viewHolderCreateViewHolder.m1867c();
                    abstractC0585b0.getClass();
                    C0583a0 c0583a0 = new C0583a0();
                    c0583a0.m1924a(viewHolderCreateViewHolder);
                    recyclerView.m1842v0(viewHolderCreateViewHolder, c0583a0);
                }
            }
        }
        if (!c0603k0.f2993g || !viewHolderCreateViewHolder.m1869e()) {
            if (viewHolderCreateViewHolder.m1869e()) {
                if (((viewHolderCreateViewHolder.f2870j & 2) != 0 ? i13 : 0) != 0 || viewHolderCreateViewHolder.m1870f()) {
                }
                view = viewHolderCreateViewHolder.f2861a;
                layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    c0591e0 = (C0591e0) recyclerView.generateDefaultLayoutParams();
                    view.setLayoutParams(c0591e0);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    c0591e0 = (C0591e0) layoutParams;
                } else {
                    c0591e0 = (C0591e0) recyclerView.generateLayoutParams(layoutParams);
                    view.setLayoutParams(c0591e0);
                }
                c0591e0.f2946a = viewHolderCreateViewHolder;
                if (i12 != 0 || i17 == 0) {
                    r11 = 0;
                } else {
                    r11 = i16;
                }
                c0591e0.f2949d = r11;
                return viewHolderCreateViewHolder;
            }
            if (RecyclerView.f2673x5 && viewHolderCreateViewHolder.m1872h()) {
                StringBuilder sb4 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                sb4.append(viewHolderCreateViewHolder);
                throw new IllegalStateException(AbstractC6317a.m14165i(recyclerView, sb4));
            }
            int iM1917f3 = recyclerView.f2779f.m1917f(i11, 0);
            viewHolderCreateViewHolder.f2879s = null;
            View view4 = viewHolderCreateViewHolder.f2861a;
            viewHolderCreateViewHolder.f2878r = recyclerView;
            int i28 = viewHolderCreateViewHolder.f2866f;
            long nanoTime4 = recyclerView.getNanoTime();
            if (j11 != Long.MAX_VALUE) {
                long j18 = this.f2973g.m1991a(i28).f2955d;
                if (j18 == 0 || j18 + nanoTime4 < j11) {
                    if (viewHolderCreateViewHolder.m1874j() || recyclerView.indexOfChild(view4) <= 0) {
                        i14 = 0;
                    } else {
                        recyclerView.attachViewToParent(view4, recyclerView.getChildCount(), view4.getLayoutParams());
                        i14 = i13;
                    }
                    recyclerView.f2790i2.bindViewHolder(viewHolderCreateViewHolder, iM1917f3);
                    if (i14 != 0) {
                        recyclerView.detachViewFromParent(view4);
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    C0593f0 c0593f0M1991a2 = this.f2973g.m1991a(viewHolderCreateViewHolder.f2866f);
                    j14 = c0593f0M1991a2.f2955d;
                    if (j14 != 0) {
                        nanoTime = (nanoTime / j13) + ((j14 / j13) * j12);
                    }
                    c0593f0M1991a2.f2955d = nanoTime;
                    accessibilityManager = recyclerView.f2851x2;
                    if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                        i15 = i13;
                    } else {
                        i15 = 0;
                    }
                    if (i15 != 0) {
                        if (view4.getImportantForAccessibility() == 0) {
                            i16 = i13;
                            view4.setImportantForAccessibility(i16);
                        } else {
                            i16 = i13;
                        }
                        if (recyclerView.f2787h3 == null) {
                            recyclerView.setAccessibilityDelegateCompat(new C8150n0(recyclerView));
                            Log.d("SeslRecyclerView", "attachAccessibilityDelegate: mAccessibilityDelegate is null, so re create");
                        }
                        c3861bMo15508a = recyclerView.f2787h3.mo15508a();
                        if (c3861bMo15508a instanceof C8148m0) {
                            c8148m0 = (C8148m0) c3861bMo15508a;
                            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                            accessibilityDelegateM11301a = AbstractC3892l0.m11301a(view4);
                            if (accessibilityDelegateM11301a == null) {
                                c3861b = null;
                            } else if (accessibilityDelegateM11301a instanceof C3858a) {
                                c3861b = ((C3858a) accessibilityDelegateM11301a).f20421a;
                            } else {
                                c3861b = new C3861b(accessibilityDelegateM11301a);
                            }
                            if (c3861b != null && c3861b != c8148m0) {
                                c8148m0.f34459b.put(view4, c3861b);
                            }
                        }
                        AbstractC3898n0.m11322h(view4, c3861bMo15508a);
                    } else {
                        i16 = i13;
                    }
                    if (c0603k0.f2993g) {
                        viewHolderCreateViewHolder.f2867g = i11;
                    }
                    i17 = i16;
                } else {
                    i16 = i13;
                    i17 = 0;
                }
            } else {
                if (viewHolderCreateViewHolder.m1874j()) {
                    i14 = 0;
                } else {
                    i14 = 0;
                }
                recyclerView.f2790i2.bindViewHolder(viewHolderCreateViewHolder, iM1917f3);
                if (i14 != 0) {
                    recyclerView.detachViewFromParent(view4);
                }
                nanoTime = recyclerView.getNanoTime() - nanoTime4;
                C0593f0 c0593f0M1991a3 = this.f2973g.m1991a(viewHolderCreateViewHolder.f2866f);
                j14 = c0593f0M1991a3.f2955d;
                if (j14 != 0) {
                    nanoTime = (nanoTime / j13) + ((j14 / j13) * j12);
                }
                c0593f0M1991a3.f2955d = nanoTime;
                accessibilityManager = recyclerView.f2851x2;
                if (accessibilityManager == null) {
                    i15 = 0;
                } else {
                    i15 = 0;
                }
                if (i15 != 0) {
                    if (view4.getImportantForAccessibility() == 0) {
                        i16 = i13;
                        view4.setImportantForAccessibility(i16);
                    } else {
                        i16 = i13;
                    }
                    if (recyclerView.f2787h3 == null) {
                        recyclerView.setAccessibilityDelegateCompat(new C8150n0(recyclerView));
                        Log.d("SeslRecyclerView", "attachAccessibilityDelegate: mAccessibilityDelegate is null, so re create");
                    }
                    c3861bMo15508a = recyclerView.f2787h3.mo15508a();
                    if (c3861bMo15508a instanceof C8148m0) {
                        c8148m0 = (C8148m0) c3861bMo15508a;
                        WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                        accessibilityDelegateM11301a = AbstractC3892l0.m11301a(view4);
                        if (accessibilityDelegateM11301a == null) {
                            c3861b = null;
                        } else if (accessibilityDelegateM11301a instanceof C3858a) {
                            c3861b = ((C3858a) accessibilityDelegateM11301a).f20421a;
                        } else {
                            c3861b = new C3861b(accessibilityDelegateM11301a);
                        }
                        if (c3861b != null) {
                            c8148m0.f34459b.put(view4, c3861b);
                        }
                    }
                    AbstractC3898n0.m11322h(view4, c3861bMo15508a);
                } else {
                    i16 = i13;
                }
                if (c0603k0.f2993g) {
                    viewHolderCreateViewHolder.f2867g = i11;
                }
                i17 = i16;
            }
            view = viewHolderCreateViewHolder.f2861a;
            layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                c0591e0 = (C0591e0) recyclerView.generateDefaultLayoutParams();
                view.setLayoutParams(c0591e0);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                c0591e0 = (C0591e0) recyclerView.generateLayoutParams(layoutParams);
                view.setLayoutParams(c0591e0);
            } else {
                c0591e0 = (C0591e0) layoutParams;
            }
            c0591e0.f2946a = viewHolderCreateViewHolder;
            if (i12 != 0) {
                r11 = 0;
            } else {
                r11 = 0;
            }
            c0591e0.f2949d = r11;
            return viewHolderCreateViewHolder;
        }
        viewHolderCreateViewHolder.f2867g = i11;
        i17 = 0;
        i16 = i13;
        view = viewHolderCreateViewHolder.f2861a;
        layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c0591e0 = (C0591e0) recyclerView.generateDefaultLayoutParams();
            view.setLayoutParams(c0591e0);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            c0591e0 = (C0591e0) recyclerView.generateLayoutParams(layoutParams);
            view.setLayoutParams(c0591e0);
        } else {
            c0591e0 = (C0591e0) layoutParams;
        }
        c0591e0.f2946a = viewHolderCreateViewHolder;
        if (i12 != 0) {
            r11 = 0;
        } else {
            r11 = 0;
        }
        c0591e0.f2949d = r11;
        return viewHolderCreateViewHolder;
    }

    /* JADX INFO: renamed from: m */
    public final void m2004m(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.f2875o) {
            this.f2968b.remove(viewHolder);
        } else {
            this.f2967a.remove(viewHolder);
        }
        viewHolder.f2874n = null;
        viewHolder.f2875o = false;
        viewHolder.f2870j &= -33;
    }

    /* JADX INFO: renamed from: n */
    public final void m2005n() {
        AbstractC0589d0 abstractC0589d0 = this.f2974h.f2794j2;
        this.f2972f = this.f2971e + (abstractC0589d0 != null ? abstractC0589d0.f2938j : 0);
        ArrayList arrayList = this.f2969c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f2972f; size--) {
            m1999h(size);
        }
    }
}
