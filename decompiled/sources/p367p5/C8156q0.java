package p367p5;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* JADX INFO: renamed from: p5.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8156q0 {

    /* JADX INFO: renamed from: a */
    public int f34484a;

    /* JADX INFO: renamed from: b */
    public int f34485b;

    /* JADX INFO: renamed from: c */
    public boolean f34486c;

    /* JADX INFO: renamed from: d */
    public boolean f34487d;

    /* JADX INFO: renamed from: e */
    public boolean f34488e;

    /* JADX INFO: renamed from: f */
    public int[] f34489f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ StaggeredGridLayoutManager f34490g;

    public C8156q0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f34490g = staggeredGridLayoutManager;
        m17276a();
    }

    /* JADX INFO: renamed from: a */
    public final void m17276a() {
        this.f34484a = -1;
        this.f34485b = Integer.MIN_VALUE;
        this.f34486c = false;
        this.f34487d = false;
        this.f34488e = false;
        int[] iArr = this.f34489f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
