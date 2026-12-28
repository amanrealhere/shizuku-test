package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.recyclerview.widget.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0613q {

    /* JADX INFO: renamed from: a */
    public int f3050a;

    /* JADX INFO: renamed from: b */
    public int f3051b;

    /* JADX INFO: renamed from: c */
    public int[] f3052c;

    /* JADX INFO: renamed from: d */
    public int f3053d;

    /* JADX INFO: renamed from: a */
    public final void m2026a(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i13 = this.f3053d;
        int i14 = i13 * 2;
        int[] iArr = this.f3052c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f3052c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i14 >= iArr.length) {
            int[] iArr3 = new int[i13 * 4];
            this.f3052c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f3052c;
        iArr4[i14] = i11;
        iArr4[i14 + 1] = i12;
        this.f3053d++;
    }

    /* JADX INFO: renamed from: b */
    public final void m2027b(RecyclerView recyclerView, boolean z9) {
        this.f3053d = 0;
        int[] iArr = this.f3052c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC0589d0 abstractC0589d0 = recyclerView.f2794j2;
        if (recyclerView.f2790i2 == null || abstractC0589d0 == null || !abstractC0589d0.f2937i) {
            return;
        }
        if (z9) {
            if (!recyclerView.f2779f.m1918g()) {
                abstractC0589d0.mo1739j(recyclerView.f2790i2.getItemCount(), this);
            }
        } else if (!recyclerView.m1810d0()) {
            abstractC0589d0.mo1737i(this.f3050a, this.f3051b, recyclerView.f2760a3, this);
        }
        int i11 = this.f3053d;
        if (i11 > abstractC0589d0.f2938j) {
            abstractC0589d0.f2938j = i11;
            abstractC0589d0.f2939k = z9;
            recyclerView.f2771d.m2005n();
        }
    }
}
