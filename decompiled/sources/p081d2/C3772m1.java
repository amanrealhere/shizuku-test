package p081d2;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p135f1.InterfaceC4521n;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p450t0.C9629d;
import p450t0.C9688w0;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: d2.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3772m1 implements InterfaceC4521n {

    /* JADX INFO: renamed from: a */
    public final C9688w0 f20117a = C9629d.m18746D(1.0f);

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
        return this.f20117a.m18963d();
    }
}
