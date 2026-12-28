package p131ey;

import androidx.lifecycle.C0548l0;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import p021ay.AbstractC0878d0;
import p106dy.C4076y;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4051b0;
import p106dy.InterfaceC4077z;
import p160fy.AbstractC4915e;
import p160fy.C4935y;
import p474u9.AbstractC10326z6;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4372e extends AbstractC4915e {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f21780d = 1;

    /* JADX INFO: renamed from: e */
    public final Object f21781e;

    public C4372e(Iterable iterable, CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        super(coroutineContext, i11, enumC4052c);
        this.f21781e = iterable;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Iterable, java.lang.Object] */
    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: h */
    public Object mo11813h(InterfaceC4077z interfaceC4077z, Continuation continuation) {
        switch (this.f21780d) {
            case 0:
                Object objInvoke = ((AbstractC9534h) this.f21781e).invoke(interfaceC4077z, continuation);
                return objInvoke == EnumC9174a.COROUTINE_SUSPENDED ? objInvoke : Unit.f28134a;
            default:
                C4935y c4935y = new C4935y(interfaceC4077z);
                Iterator it = this.f21781e.iterator();
                while (it.hasNext()) {
                    AbstractC0878d0.m2345C(interfaceC4077z, null, null, new C0548l0((InterfaceC4387j) it.next(), c4935y, null, 19), 3);
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Iterable, java.lang.Object] */
    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: i */
    public AbstractC4915e mo11814i(CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        switch (this.f21780d) {
            case 0:
                return new C4372e((Function2) this.f21781e, coroutineContext, i11, enumC4052c);
            default:
                return new C4372e((Iterable) this.f21781e, coroutineContext, i11, enumC4052c);
        }
    }

    @Override // p160fy.AbstractC4915e
    /* JADX INFO: renamed from: k */
    public InterfaceC4051b0 mo11817k(CoroutineScope coroutineScope) {
        switch (this.f21780d) {
            case 1:
                Function2 c0548l0 = new C0548l0(this, (Continuation) null, 17);
                EnumC4052c enumC4052c = EnumC4052c.SUSPEND;
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                C4076y c4076y = new C4076y(AbstractC0878d0.m2346D(coroutineScope, this.f23367a), AbstractC10326z6.m19579a(this.f23368b, 4, enumC4052c), true, true);
                c4076y.m2331s0(coroutineStart, c4076y, c0548l0);
                return c4076y;
            default:
                return super.mo11817k(coroutineScope);
        }
    }

    @Override // p160fy.AbstractC4915e
    public String toString() {
        switch (this.f21780d) {
            case 0:
                return "block[" + ((AbstractC9534h) this.f21781e) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4372e(Function2 function2, CoroutineContext coroutineContext, int i11, EnumC4052c enumC4052c) {
        super(coroutineContext, i11, enumC4052c);
        this.f21781e = (AbstractC9534h) function2;
    }
}
