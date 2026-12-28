package p182h2;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p135f1.InterfaceC4521n;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: h2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5278e implements InterfaceC4521n {

    /* JADX INFO: renamed from: a */
    public static final C5278e f24504a = new C5278e();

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

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }

    @Override // p135f1.InterfaceC4521n
    /* JADX INFO: renamed from: y */
    public final float mo11107y() {
        return 0.0f;
    }
}
