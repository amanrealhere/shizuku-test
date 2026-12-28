package p450t0;

import androidx.room.C0637e1;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p545x9.AbstractC11960z6;
import su.AbstractC9529c;

/* JADX INFO: renamed from: t0.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9662n1 implements InterfaceC9667p0 {

    /* JADX INFO: renamed from: a */
    public static final C9662n1 f39877a = new C9662n1();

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

    @Override // p450t0.InterfaceC9667p0
    /* JADX INFO: renamed from: W */
    public final Object mo11162W(Function1 function1, AbstractC9529c abstractC9529c) {
        C6237f c6237f = AbstractC0899k0.f3948a;
        return AbstractC0878d0.m2355M(AbstractC5528m.f25392a, new C0637e1(function1, null, 7), abstractC9529c);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
