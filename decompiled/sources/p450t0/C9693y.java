package p450t0;

import android.view.Choreographer;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0904m;
import p081d2.C3791r0;
import p081d2.ChoreographerFrameCallbackC3803u0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p334o2.C7774e;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p545x9.AbstractC11698d8;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: t0.y */
/* JADX INFO: loaded from: classes.dex */
public final class C9693y implements InterfaceC9667p0 {

    /* JADX INFO: renamed from: a */
    public static final C9693y f40013a = new C9693y();

    /* JADX INFO: renamed from: b */
    public static final Choreographer f40014b;

    static {
        C6237f c6237f = AbstractC0899k0.f3948a;
        f40014b = (Choreographer) AbstractC0878d0.m2349G(AbstractC5528m.f25392a.f19415f, new C3791r0(2, null, 3));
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

    @Override // p450t0.InterfaceC9667p0
    /* JADX INFO: renamed from: W */
    public final Object mo11162W(Function1 function1, AbstractC9529c abstractC9529c) {
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9529c));
        c0904m.m2459p();
        ChoreographerFrameCallbackC3803u0 choreographerFrameCallbackC3803u0 = new ChoreographerFrameCallbackC3803u0(c0904m, function1);
        f40014b.postFrameCallback(choreographerFrameCallbackC3803u0);
        c0904m.m2461s(new C7774e(3, choreographerFrameCallbackC3803u0));
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }
}
