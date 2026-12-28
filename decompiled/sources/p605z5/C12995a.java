package p605z5;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: z5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12995a implements InterfaceC8701e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8702f f48048a;

    /* JADX INFO: renamed from: b */
    public final C12998b0 f48049b;

    public C12995a(InterfaceC8702f interfaceC8702f, C12998b0 connectionWrapper) {
        AbstractC6405j.m14278f(connectionWrapper, "connectionWrapper");
        this.f48048a = interfaceC8702f;
        this.f48049b = connectionWrapper;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21365b(this, interfaceC8702f);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21364a(this, interfaceC8702f);
    }

    @Override // p405qu.InterfaceC8701e
    public final InterfaceC8702f getKey() {
        return this.f48048a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
