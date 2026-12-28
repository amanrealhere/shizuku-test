package p021ay;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import p160fy.C4923m;
import p203hy.C5531p;

/* JADX INFO: renamed from: ay.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0918q1 extends C5531p {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0918q1(CoroutineContext coroutineContext, Continuation continuation, int i11) {
        super(continuation, coroutineContext);
        this.f3970e = i11;
    }

    @Override // p021ay.C0891h1
    /* JADX INFO: renamed from: G */
    public final boolean mo2402G(Throwable th2) {
        switch (this.f3970e) {
            case 0:
                return false;
            default:
                if (th2 instanceof C4923m) {
                    return true;
                }
                return m2399A(th2);
        }
    }
}
