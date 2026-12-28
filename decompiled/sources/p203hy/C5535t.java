package p203hy;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p021ay.InterfaceC0924s1;
import p405qu.C8703g;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p545x9.AbstractC11960z6;

/* JADX INFO: renamed from: hy.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5535t implements InterfaceC0924s1 {

    /* JADX INFO: renamed from: a */
    public final Object f25399a;

    /* JADX INFO: renamed from: b */
    public final ThreadLocal f25400b;

    /* JADX INFO: renamed from: c */
    public final C5536u f25401c;

    public C5535t(Object obj, ThreadLocal threadLocal) {
        this.f25399a = obj;
        this.f25400b = threadLocal;
        this.f25401c = new C5536u(threadLocal);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        return this.f25401c.equals(interfaceC8702f) ? C8703g.f36530a : this;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        if (this.f25401c.equals(interfaceC8702f)) {
            return this;
        }
        return null;
    }

    @Override // p021ay.InterfaceC0924s1
    /* JADX INFO: renamed from: a0 */
    public final Object mo2468a0(CoroutineContext coroutineContext) {
        ThreadLocal threadLocal = this.f25400b;
        Object obj = threadLocal.get();
        threadLocal.set(this.f25399a);
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m13079b(Object obj) {
        this.f25400b.set(obj);
    }

    @Override // p405qu.InterfaceC8701e
    public final InterfaceC8702f getKey() {
        return this.f25401c;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f25399a + ", threadLocal = " + this.f25400b + ')';
    }
}
