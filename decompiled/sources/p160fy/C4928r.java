package p160fy;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;

/* JADX INFO: renamed from: fy.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4928r implements CoroutineContext {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CoroutineContext f23411a;

    /* JADX INFO: renamed from: b */
    public final Throwable f23412b;

    public C4928r(Throwable th2, CoroutineContext coroutineContext) {
        this.f23411a = coroutineContext;
        this.f23412b = th2;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        return this.f23411a.mo2088F(interfaceC8702f);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return this.f23411a.mo2089P(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        return this.f23411a.mo2090U(interfaceC8702f);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return this.f23411a.mo2091j(coroutineContext);
    }
}
