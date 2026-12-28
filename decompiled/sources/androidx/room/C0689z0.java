package androidx.room;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p405qu.InterfaceC8700d;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: androidx.room.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0689z0 implements InterfaceC8701e {

    /* JADX INFO: renamed from: b */
    public static final C0687y0 f3325b = new C0687y0();

    /* JADX INFO: renamed from: a */
    public final InterfaceC8700d f3326a;

    public C0689z0(InterfaceC8700d interfaceC8700d) {
        this.f3326a = interfaceC8700d;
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
        return f3325b;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
