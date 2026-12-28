package p076cs;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p500v9.C10736h;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: cs.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3535i implements InterfaceC8701e {

    /* JADX INFO: renamed from: b */
    public static final C10736h f19326b = new C10736h(3);

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f19327a;

    public C3535i(CoroutineContext callContext) {
        AbstractC6405j.m14278f(callContext, "callContext");
        this.f19327a = callContext;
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
        return f19326b;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
