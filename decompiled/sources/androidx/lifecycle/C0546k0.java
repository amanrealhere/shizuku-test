package androidx.lifecycle;

import android.os.Handler;
import p015ak.RunnableC0272g;

/* JADX INFO: renamed from: androidx.lifecycle.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0546k0 implements LifecycleOwner {

    /* JADX INFO: renamed from: H */
    public static final C0546k0 f2156H = new C0546k0();

    /* JADX INFO: renamed from: a */
    public int f2157a;

    /* JADX INFO: renamed from: b */
    public int f2158b;

    /* JADX INFO: renamed from: e */
    public Handler f2161e;

    /* JADX INFO: renamed from: c */
    public boolean f2159c = true;

    /* JADX INFO: renamed from: d */
    public boolean f2160d = true;

    /* JADX INFO: renamed from: f */
    public final C0573y f2162f = new C0573y(this);

    /* JADX INFO: renamed from: s */
    public final RunnableC0272g f2163s = new RunnableC0272g(1, this);

    @Override // androidx.lifecycle.LifecycleOwner
    public final AbstractC0557q getLifecycle() {
        return this.f2162f;
    }
}
