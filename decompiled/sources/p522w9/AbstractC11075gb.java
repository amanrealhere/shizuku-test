package p522w9;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6419x;
import p021ay.AbstractC0878d0;
import p021ay.C0928u;
import p203hy.C5531p;
import ru.EnumC9174a;

/* JADX INFO: renamed from: w9.gb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11075gb {
    /* JADX INFO: renamed from: a */
    public static final Object m20388a(C5531p c5531p, C5531p c5531p2, Function2 function2) {
        Object c0928u;
        Object objM2420e0;
        try {
            AbstractC6419x.m14300e(2, function2);
            c0928u = function2.invoke(c5531p2, c5531p);
        } catch (Throwable th2) {
            c0928u = new C0928u(th2, false);
        }
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (c0928u == enumC9174a || (objM2420e0 = c5531p.m2420e0(c0928u)) == AbstractC0878d0.f3910e) {
            return enumC9174a;
        }
        if (objM2420e0 instanceof C0928u) {
            throw ((C0928u) objM2420e0).f3985a;
        }
        return AbstractC0878d0.m2353K(objM2420e0);
    }
}
