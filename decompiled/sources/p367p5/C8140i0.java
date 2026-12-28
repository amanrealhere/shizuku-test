package p367p5;

import android.util.Log;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: p5.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8140i0 {

    /* JADX INFO: renamed from: a */
    public int f34412a;

    /* JADX INFO: renamed from: b */
    public int f34413b;

    /* JADX INFO: renamed from: c */
    public int f34414c;

    /* JADX INFO: renamed from: d */
    public int f34415d;

    /* JADX INFO: renamed from: e */
    public Interpolator f34416e;

    /* JADX INFO: renamed from: f */
    public boolean f34417f;

    /* JADX INFO: renamed from: g */
    public int f34418g;

    /* JADX INFO: renamed from: a */
    public final void m17266a(RecyclerView recyclerView) {
        int i11 = this.f34415d;
        if (i11 >= 0) {
            this.f34415d = -1;
            recyclerView.m1816h0(i11);
            this.f34417f = false;
            return;
        }
        if (!this.f34417f) {
            this.f34418g = 0;
            return;
        }
        Interpolator interpolator = this.f34416e;
        if (interpolator != null && this.f34414c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i12 = this.f34414c;
        if (i12 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f2750X2.m2011c(this.f34412a, this.f34413b, i12, interpolator);
        int i13 = this.f34418g + 1;
        this.f34418g = i13;
        if (i13 > 10) {
            Log.e("SeslRecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f34417f = false;
    }
}
