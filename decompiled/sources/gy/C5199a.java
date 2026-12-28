package gy;

import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: gy.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5199a implements BiFunction {
    public volatile Continuation<Object> cont;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        Throwable cause;
        Throwable th2 = (Throwable) obj2;
        Continuation<Object> continuation = this.cont;
        if (continuation != null) {
            if (th2 == null) {
                continuation.resumeWith(obj);
            } else {
                CompletionException completionException = th2 instanceof CompletionException ? (CompletionException) th2 : null;
                if (completionException != null && (cause = completionException.getCause()) != null) {
                    th2 = cause;
                }
                continuation.resumeWith(AbstractC11267qe.m20541a(th2));
            }
        }
        return Unit.f28134a;
    }
}
