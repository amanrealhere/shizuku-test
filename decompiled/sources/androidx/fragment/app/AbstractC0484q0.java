package androidx.fragment.app;

import android.os.Handler;

/* JADX INFO: renamed from: androidx.fragment.app.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0484q0 extends AbstractC0476o0 {

    /* JADX INFO: renamed from: a */
    public final AbstractActivityC0464l0 f2045a;

    /* JADX INFO: renamed from: b */
    public final AbstractActivityC0464l0 f2046b;

    /* JADX INFO: renamed from: c */
    public final Handler f2047c;

    /* JADX INFO: renamed from: d */
    public final C0445g1 f2048d;

    public AbstractC0484q0(AbstractActivityC0464l0 abstractActivityC0464l0) {
        Handler handler = new Handler();
        this.f2045a = abstractActivityC0464l0;
        this.f2046b = abstractActivityC0464l0;
        this.f2047c = handler;
        this.f2048d = new C0445g1();
    }
}
