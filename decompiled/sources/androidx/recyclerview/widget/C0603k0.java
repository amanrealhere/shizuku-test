package androidx.recyclerview.widget;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: androidx.recyclerview.widget.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0603k0 {

    /* JADX INFO: renamed from: a */
    public int f2987a;

    /* JADX INFO: renamed from: b */
    public int f2988b;

    /* JADX INFO: renamed from: c */
    public int f2989c;

    /* JADX INFO: renamed from: d */
    public int f2990d;

    /* JADX INFO: renamed from: e */
    public int f2991e;

    /* JADX INFO: renamed from: f */
    public boolean f2992f;

    /* JADX INFO: renamed from: g */
    public boolean f2993g;

    /* JADX INFO: renamed from: h */
    public boolean f2994h;

    /* JADX INFO: renamed from: i */
    public boolean f2995i;

    /* JADX INFO: renamed from: j */
    public boolean f2996j;

    /* JADX INFO: renamed from: k */
    public boolean f2997k;

    /* JADX INFO: renamed from: l */
    public int f2998l;

    /* JADX INFO: renamed from: m */
    public long f2999m;

    /* JADX INFO: renamed from: n */
    public int f3000n;

    /* JADX INFO: renamed from: a */
    public final void m2007a(int i11) {
        if ((this.f2990d & i11) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i11) + " but it is " + Integer.toBinaryString(this.f2990d));
    }

    /* JADX INFO: renamed from: b */
    public final int m2008b() {
        return this.f2993g ? this.f2988b - this.f2989c : this.f2991e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
        sb2.append(this.f2987a);
        sb2.append(", mData=null, mItemCount=");
        sb2.append(this.f2991e);
        sb2.append(", mIsMeasuring=");
        sb2.append(this.f2995i);
        sb2.append(", mPreviousLayoutItemCount=");
        sb2.append(this.f2988b);
        sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb2.append(this.f2989c);
        sb2.append(", mStructureChanged=");
        sb2.append(this.f2992f);
        sb2.append(", mInPreLayout=");
        sb2.append(this.f2993g);
        sb2.append(", mRunSimpleAnimations=");
        sb2.append(this.f2996j);
        sb2.append(", mRunPredictiveAnimations=");
        return AbstractC2834b.m8497n(sb2, this.f2997k, '}');
    }
}
