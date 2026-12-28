package p474u9;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0904m;
import p021ay.C0940y;
import p106dy.AbstractC4065n;
import p106dy.C4074w;
import p106dy.C4075x;
import p106dy.C4076y;
import p106dy.EnumC4052c;
import p106dy.InterfaceC4077z;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: u9.b7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10074b7 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final Object m19329a(InterfaceC4077z interfaceC4077z, Function0 function0, AbstractC9529c abstractC9529c) {
        C4074w c4074w;
        if (abstractC9529c instanceof C4074w) {
            c4074w = (C4074w) abstractC9529c;
            int i11 = c4074w.f20964s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4074w.f20964s = i11 - Integer.MIN_VALUE;
            } else {
                c4074w = new C4074w(abstractC9529c);
            }
        } else {
            c4074w = new C4074w(abstractC9529c);
        }
        Object obj = c4074w.f20963f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4074w.f20964s;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (c4074w.getContext().mo2090U(C0940y.f3999b) != interfaceC4077z) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                c4074w.f20962e = function0;
                c4074w.f20964s = 1;
                C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(c4074w));
                c0904m.m2459p();
                ((AbstractC4065n) interfaceC4077z).m11508t0(new C4075x(0, c0904m));
                if (c0904m.m2458o() == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = c4074w.f20962e;
                AbstractC11267qe.m20542b(obj);
            }
            function0.invoke();
            return Unit.f28134a;
        } catch (Throwable th2) {
            function0.invoke();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4076y m19330b(CoroutineScope coroutineScope, C0868a0 c0868a0, Function2 function2, int i11) {
        CoroutineContext coroutineContext = c0868a0;
        if ((i11 & 1) != 0) {
            coroutineContext = C8703g.f36530a;
        }
        EnumC4052c enumC4052c = EnumC4052c.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        C4076y c4076y = new C4076y(AbstractC0878d0.m2346D(coroutineScope, coroutineContext), AbstractC10326z6.m19579a(0, 4, enumC4052c), true, true);
        c4076y.m2331s0(coroutineStart, c4076y, function2);
        return c4076y;
    }
}
