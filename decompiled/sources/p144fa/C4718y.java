package p144fa;

import android.view.View;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;

/* JADX INFO: renamed from: fa.y */
/* JADX INFO: loaded from: classes.dex */
public final class C4718y {

    /* JADX INFO: renamed from: a */
    public final View f23030a;

    /* JADX INFO: renamed from: b */
    public int f23031b;

    /* JADX INFO: renamed from: c */
    public int f23032c;

    /* JADX INFO: renamed from: d */
    public int f23033d;

    public C4718y(View view) {
        this.f23030a = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m12198a() {
        int i11 = this.f23033d;
        View view = this.f23030a;
        int top = i11 - (view.getTop() - this.f23031b);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f23032c));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12199b(int i11) {
        if (this.f23033d == i11) {
            return false;
        }
        this.f23033d = i11;
        m12198a();
        return true;
    }
}
