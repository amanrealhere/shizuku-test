package p405qu;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: qu.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8697a implements InterfaceC8701e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8702f f36526a;

    public AbstractC8697a(InterfaceC8702f interfaceC8702f) {
        this.f36526a = interfaceC8702f;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public /* bridge */ CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21365b(this, interfaceC8702f);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public /* bridge */ InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        return AbstractC11960z6.m21364a(this, interfaceC8702f);
    }

    @Override // p405qu.InterfaceC8701e
    public final InterfaceC8702f getKey() {
        return this.f36526a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final /* bridge */ CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
