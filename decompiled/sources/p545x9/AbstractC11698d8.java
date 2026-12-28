package p545x9;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p405qu.C8703g;
import ru.C9177d;
import ru.C9178e;
import ru.C9179f;
import ru.C9180g;
import su.AbstractC9527a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: x9.d8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11698d8 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Continuation m20976a(Continuation continuation, Continuation continuation2, Function2 function2) {
        AbstractC6405j.m14278f(function2, "<this>");
        if (function2 instanceof AbstractC9527a) {
            return ((AbstractC9527a) function2).create(continuation, continuation2);
        }
        CoroutineContext context = continuation2.getContext();
        return context == C8703g.f36530a ? new C9177d(continuation2, continuation, function2) : new C9178e(continuation2, context, function2, continuation);
    }

    /* JADX INFO: renamed from: b */
    public static Continuation m20977b(Continuation continuation) {
        Continuation<Object> continuationIntercepted;
        AbstractC6405j.m14278f(continuation, "<this>");
        AbstractC9529c abstractC9529c = continuation instanceof AbstractC9529c ? (AbstractC9529c) continuation : null;
        return (abstractC9529c == null || (continuationIntercepted = abstractC9529c.intercepted()) == null) ? continuation : continuationIntercepted;
    }

    /* JADX INFO: renamed from: c */
    public static Object m20978c(Function2 function2, Object obj, Continuation continuation) {
        AbstractC6405j.m14278f(function2, "<this>");
        CoroutineContext context = continuation.getContext();
        Object c9179f = context == C8703g.f36530a ? new C9179f(continuation) : new C9180g(continuation, context);
        AbstractC6419x.m14300e(2, function2);
        return function2.invoke(obj, c9179f);
    }
}
