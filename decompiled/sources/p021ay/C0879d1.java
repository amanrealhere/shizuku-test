package p021ay;

import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: ay.d1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0879d1 extends C0904m {

    /* JADX INFO: renamed from: L */
    public final C0891h1 f3916L;

    public C0879d1(C0891h1 c0891h1, Continuation continuation) {
        super(1, continuation);
        this.f3916L = c0891h1;
    }

    @Override // p021ay.C0904m
    /* JADX INFO: renamed from: n */
    public final Throwable mo2385n(C0891h1 c0891h1) {
        Throwable thM2389d;
        C0891h1 c0891h2 = this.f3916L;
        c0891h2.getClass();
        Object obj = C0891h1.f3940a.get(c0891h2);
        if (!(obj instanceof C0885f1) || (thM2389d = ((C0885f1) obj).m2389d()) == null) {
            return obj instanceof C0928u ? ((C0928u) obj).f3985a : c0891h1.mo2432t();
        }
        return thM2389d;
    }

    @Override // p021ay.C0904m
    /* JADX INFO: renamed from: y */
    public final String mo2386y() {
        return "AwaitContinuation";
    }
}
