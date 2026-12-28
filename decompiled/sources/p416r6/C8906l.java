package p416r6;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0597h0;
import androidx.recyclerview.widget.C0603k0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import p111e4.C4178d;
import p111e4.C4179e;

/* JADX INFO: renamed from: r6.l */
/* JADX INFO: loaded from: classes.dex */
public final class C8906l extends LinearLayoutManager {

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ ViewPager2 f37091E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8906l(ViewPager2 viewPager2) {
        super(1);
        this.f37091E = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: M0 */
    public final void mo1712M0(C0603k0 c0603k0, int[] iArr) {
        ViewPager2 viewPager2 = this.f37091E;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.mo1712M0(c0603k0, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: c0 */
    public final void mo1679c0(C0597h0 c0597h0, C0603k0 c0603k0, C4179e c4179e) {
        super.mo1679c0(c0597h0, c0603k0, c4179e);
        this.f37091E.f3407o2.getClass();
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: e0 */
    public final void mo1680e0(C0597h0 c0597h0, C0603k0 c0603k0, View view, C4179e c4179e) {
        int iM1953N;
        int iM1953N2;
        ViewPager2 viewPager2 = this.f37091E.f3407o2.f37095d;
        if (viewPager2.getOrientation() == 1) {
            viewPager2.f3411s.getClass();
            iM1953N = AbstractC0589d0.m1953N(view);
        } else {
            iM1953N = 0;
        }
        if (viewPager2.getOrientation() == 0) {
            viewPager2.f3411s.getClass();
            iM1953N2 = AbstractC0589d0.m1953N(view);
        } else {
            iM1953N2 = 0;
        }
        c4179e.m11584g(C4178d.m11576b(iM1953N, 1, iM1953N2, 1, false));
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: r0 */
    public final boolean mo1981r0(C0597h0 c0597h0, C0603k0 c0603k0, int i11, Bundle bundle) {
        this.f37091E.f3407o2.getClass();
        return super.mo1981r0(c0597h0, c0603k0, i11, bundle);
    }

    @Override // androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: w0 */
    public final boolean mo1988w0(RecyclerView recyclerView, View view, Rect rect, boolean z9, boolean z11) {
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0589d0
    /* JADX INFO: renamed from: y0 */
    public final int mo1706y0(int i11, C0597h0 c0597h0, C0603k0 c0603k0) {
        ViewPager2 viewPager2 = this.f37091E;
        if (viewPager2.f3412s2) {
            ViewPager2.m2124a(viewPager2);
        }
        return super.mo1706y0(i11, c0597h0, c0603k0);
    }
}
