package p021ay;

import ec.C4223b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.Deferred;

/* JADX INFO: renamed from: ay.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0874c extends AbstractC0876c1 {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3900H = AtomicReferenceFieldUpdater.newUpdater(C0874c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: e */
    public final C0904m f3901e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0905m0 f3902f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0880e f3903s;

    public C0874c(C0880e c0880e, C0904m c0904m) {
        this.f3903s = c0880e;
        this.f3901e = c0904m;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: j */
    public final boolean mo2336j() {
        return false;
    }

    @Override // p021ay.AbstractC0876c1
    /* JADX INFO: renamed from: k */
    public final void mo2337k(Throwable th2) {
        C0904m c0904m = this.f3901e;
        if (th2 != null) {
            c0904m.getClass();
            C4223b c4223bM2451E = c0904m.m2451E(new C0928u(th2, false), null);
            if (c4223bM2451E != null) {
                c0904m.mo2444z(c4223bM2451E);
                C0877d c0877d = (C0877d) f3900H.get(this);
                if (c0877d != null) {
                    c0877d.m2342b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0880e.f3917b;
        C0880e c0880e = this.f3903s;
        if (atomicIntegerFieldUpdater.decrementAndGet(c0880e) == 0) {
            Deferred[] deferredArr = c0880e.f3918a;
            ArrayList arrayList = new ArrayList(deferredArr.length);
            for (Deferred deferred : deferredArr) {
                arrayList.add(deferred.m14307h());
            }
            c0904m.resumeWith(arrayList);
        }
    }
}
