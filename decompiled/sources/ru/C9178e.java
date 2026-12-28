package ru;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p522w9.AbstractC11267qe;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ru.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9178e extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public int f38050e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function2 f38051f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Continuation f38052s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9178e(Continuation continuation, CoroutineContext coroutineContext, Function2 function2, Continuation continuation2) {
        super(continuation, coroutineContext);
        this.f38051f = function2;
        this.f38052s = continuation2;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f38050e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f38050e = 2;
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        this.f38050e = 1;
        AbstractC11267qe.m20542b(obj);
        Function2 function2 = this.f38051f;
        AbstractC6405j.m14276d(function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        AbstractC6419x.m14300e(2, function2);
        return function2.invoke(this.f38052s, this);
    }
}
