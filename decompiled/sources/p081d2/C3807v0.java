package p081d2;

import android.view.Choreographer;
import androidx.fragment.app.C0468m0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0904m;
import p077ct.C3542c;
import p405qu.InterfaceC8701e;
import p405qu.InterfaceC8702f;
import p450t0.C9623b1;
import p450t0.InterfaceC9667p0;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: d2.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3807v0 implements InterfaceC9667p0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20290a;

    /* JADX INFO: renamed from: b */
    public final Object f20291b;

    /* JADX INFO: renamed from: c */
    public final Object f20292c;

    public C3807v0(Choreographer choreographer, C3799t0 c3799t0) {
        this.f20290a = 0;
        this.f20291b = choreographer;
        this.f20292c = c3799t0;
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: F */
    public final CoroutineContext mo2088F(InterfaceC8702f interfaceC8702f) {
        switch (this.f20290a) {
            case 0:
                break;
        }
        return AbstractC11960z6.m21365b(this, interfaceC8702f);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: P */
    public final Object mo2089P(Object obj, Function2 function2) {
        switch (this.f20290a) {
            case 0:
                break;
        }
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: U */
    public final InterfaceC8701e mo2090U(InterfaceC8702f interfaceC8702f) {
        switch (this.f20290a) {
            case 0:
                break;
        }
        return AbstractC11960z6.m21364a(this, interfaceC8702f);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    @Override // p450t0.InterfaceC9667p0
    /* JADX INFO: renamed from: W */
    public final Object mo11162W(Function1 function1, AbstractC9529c abstractC9529c) {
        C9623b1 c9623b1;
        boolean z9;
        Object objM2458o;
        switch (this.f20290a) {
            case 0:
                C3799t0 c3799t0 = (C3799t0) this.f20292c;
                C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9529c));
                c0904m.m2459p();
                ChoreographerFrameCallbackC3803u0 choreographerFrameCallbackC3803u0 = new ChoreographerFrameCallbackC3803u0(c0904m, this, function1);
                if (AbstractC6405j.m14274b(c3799t0.f20274c, (Choreographer) this.f20291b)) {
                    synchronized (c3799t0.f20276e) {
                        c3799t0.f20278s.add(choreographerFrameCallbackC3803u0);
                        if (!c3799t0.f20271M) {
                            c3799t0.f20271M = true;
                            c3799t0.f20274c.postFrameCallback(c3799t0.f20272Q);
                        }
                        break;
                    }
                    c0904m.m2461s(new C3542c(7, c3799t0, choreographerFrameCallbackC3803u0));
                } else {
                    ((Choreographer) this.f20291b).postFrameCallback(choreographerFrameCallbackC3803u0);
                    c0904m.m2461s(new C3542c(8, this, choreographerFrameCallbackC3803u0));
                }
                Object objM2458o2 = c0904m.m2458o();
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                return objM2458o2;
            default:
                if (abstractC9529c instanceof C9623b1) {
                    c9623b1 = (C9623b1) abstractC9529c;
                    int i11 = c9623b1.f39752L;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c9623b1.f39752L = i11 - Integer.MIN_VALUE;
                    } else {
                        c9623b1 = new C9623b1(this, abstractC9529c);
                    }
                } else {
                    c9623b1 = new C9623b1(this, abstractC9529c);
                }
                Object obj = c9623b1.f39755s;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c9623b1.f39752L;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C0468m0 c0468m0 = (C0468m0) this.f20292c;
                    c9623b1.f39753e = this;
                    c9623b1.f39754f = function1;
                    c9623b1.f39752L = 1;
                    synchronized (c0468m0.f1981c) {
                        z9 = c0468m0.f1980b;
                    }
                    if (z9) {
                        objM2458o = Unit.f28134a;
                    } else {
                        C0904m c0904m2 = new C0904m(1, AbstractC11698d8.m20977b(c9623b1));
                        c0904m2.m2459p();
                        synchronized (c0468m0.f1981c) {
                            ((ArrayList) c0468m0.f1982d).add(c0904m2);
                        }
                        c0904m2.m2461s(new C3542c(25, c0468m0, c0904m2));
                        objM2458o = c0904m2.m2458o();
                        if (objM2458o != enumC9174a2) {
                            objM2458o = Unit.f28134a;
                        }
                    }
                    if (objM2458o != enumC9174a2) {
                    }
                    return enumC9174a2;
                }
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                function1 = c9623b1.f39754f;
                this = c9623b1.f39753e;
                AbstractC11267qe.m20542b(obj);
                InterfaceC9667p0 interfaceC9667p0 = (InterfaceC9667p0) this.f20291b;
                c9623b1.f39753e = null;
                c9623b1.f39754f = null;
                c9623b1.f39752L = 2;
                Object objMo11162W = interfaceC9667p0.mo11162W(function1, c9623b1);
                if (objMo11162W != enumC9174a2) {
                    return objMo11162W;
                }
                return enumC9174a2;
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    /* JADX INFO: renamed from: j */
    public final CoroutineContext mo2091j(CoroutineContext coroutineContext) {
        switch (this.f20290a) {
            case 0:
                break;
        }
        return AbstractC11960z6.m21366c(coroutineContext, this);
    }

    public C3807v0(InterfaceC9667p0 interfaceC9667p0) {
        this.f20290a = 1;
        this.f20291b = interfaceC9667p0;
        this.f20292c = new C0468m0(5);
    }
}
