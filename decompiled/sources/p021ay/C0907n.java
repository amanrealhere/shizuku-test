package p021ay;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: ay.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C0907n extends C0928u {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3960c = AtomicIntegerFieldUpdater.newUpdater(C0907n.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C0907n(C0904m c0904m, Throwable th2, boolean z9) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + c0904m + " was cancelled normally");
        }
        super(th2, z9);
        this._resumed$volatile = 0;
    }
}
