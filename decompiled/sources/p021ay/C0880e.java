package p021ay;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.Deferred;

/* JADX INFO: renamed from: ay.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C0880e {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3917b = AtomicIntegerFieldUpdater.newUpdater(C0880e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a */
    public final Deferred[] f3918a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C0880e(Deferred[] deferredArr) {
        this.f3918a = deferredArr;
        this.notCompletedCount$volatile = deferredArr.length;
    }
}
