package p160fy;

import cy.C3583d;
import ec.C4223b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p021ay.C0918q1;
import p106dy.EnumC4052c;
import p131ey.InterfaceC4387j;
import p203hy.AbstractC5516a;
import p405qu.C8703g;
import p522w9.AbstractC11075gb;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;

/* JADX INFO: renamed from: fy.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4913c {

    /* JADX INFO: renamed from: a */
    public static final Continuation[] f23363a = new Continuation[0];

    /* JADX INFO: renamed from: b */
    public static final C4223b f23364b = new C4223b("NULL", 1);

    /* JADX INFO: renamed from: c */
    public static final C4223b f23365c = new C4223b("UNINITIALIZED", 1);

    /* JADX INFO: renamed from: d */
    public static final C4223b f23366d = new C4223b("DONE", 1);

    /* JADX INFO: renamed from: a */
    public static final Object m12367a(Function2 function2, Continuation continuation) {
        C0918q1 c0918q1 = new C0918q1(continuation.getContext(), continuation, 1);
        Object objM20388a = AbstractC11075gb.m20388a(c0918q1, c0918q1, function2);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM20388a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4387j m12368b(InterfaceC4929s interfaceC4929s, C3583d c3583d, int i11, EnumC4052c enumC4052c, int i12) {
        CoroutineContext coroutineContext = c3583d;
        if ((i12 & 1) != 0) {
            coroutineContext = C8703g.f36530a;
        }
        if ((i12 & 2) != 0) {
            i11 = -3;
        }
        if ((i12 & 4) != 0) {
            enumC4052c = EnumC4052c.SUSPEND;
        }
        return interfaceC4929s.mo11819b(coroutineContext, i11, enumC4052c);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m12369c(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation frame) {
        Object objInvoke;
        Object objM13054l = AbstractC5516a.m13054l(coroutineContext, obj2);
        try {
            C4936z c4936z = new C4936z(frame, coroutineContext);
            if (function2 == null) {
                objInvoke = AbstractC11698d8.m20978c(function2, obj, c4936z);
            } else {
                AbstractC6419x.m14300e(2, function2);
                objInvoke = function2.invoke(obj, c4936z);
            }
            AbstractC5516a.m13049g(coroutineContext, objM13054l);
            if (objInvoke == EnumC9174a.COROUTINE_SUSPENDED) {
                AbstractC6405j.m14278f(frame, "frame");
            }
            return objInvoke;
        } catch (Throwable th2) {
            AbstractC5516a.m13049g(coroutineContext, objM13054l);
            throw th2;
        }
    }
}
