package p021ay;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: ay.u */
/* JADX INFO: loaded from: classes2.dex */
public class C0928u {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3984b = AtomicIntegerFieldUpdater.newUpdater(C0928u.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a */
    public final Throwable f3985a;

    public C0928u(Throwable th2, boolean z9) {
        this.f3985a = th2;
        this._handled$volatile = z9 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f3985a + ']';
    }
}
