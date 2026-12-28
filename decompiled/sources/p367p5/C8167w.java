package p367p5;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import p416r6.C8910p;

/* JADX INFO: renamed from: p5.w */
/* JADX INFO: loaded from: classes.dex */
public final class C8167w extends C8159s {

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C8910p f34535r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8167w(C8910p c8910p, Context context) {
        super(context);
        this.f34535r = c8910p;
    }

    @Override // p367p5.C8159s
    /* JADX INFO: renamed from: d */
    public final float mo17278d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // p367p5.C8159s
    /* JADX INFO: renamed from: e */
    public final int mo17279e(int i11) {
        return Math.min(100, super.mo17279e(i11));
    }

    @Override // p367p5.C8159s
    /* JADX INFO: renamed from: h */
    public final void mo17281h(View view, C8140i0 c8140i0) {
        C8910p c8910p = this.f34535r;
        int[] iArrMo2013a = c8910p.mo2013a(c8910p.f3024a.getLayoutManager(), view);
        int i11 = iArrMo2013a[0];
        int i12 = iArrMo2013a[1];
        int iCeil = (int) Math.ceil(((double) mo17279e(Math.max(Math.abs(i11), Math.abs(i12)))) / 0.3356d);
        if (iCeil > 0) {
            c8140i0.f34412a = i11;
            c8140i0.f34413b = i12;
            c8140i0.f34414c = iCeil;
            c8140i0.f34416e = this.f34505k;
            c8140i0.f34417f = true;
        }
    }
}
