package com.samsung.android.vexfwk.extensions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a<\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u0002H\u00012\"\u0010\u0002\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\u0086@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m14256d2 = {"suspendAlso", "T", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class ScopedFunctionsKt {

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.extensions.ScopedFunctionsKt$suspendAlso$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.extensions.ScopedFunctionsKt", m18691f = "ScopedFunctions.kt", m18692l = {3}, m18693m = "suspendAlso")
    public static final class C31971<T> extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C31971(Continuation<? super C31971> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScopedFunctionsKt.suspendAlso(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object suspendAlso(T t5, Function2 function2, Continuation<? super T> continuation) {
        C31971 c31971;
        if (continuation instanceof C31971) {
            c31971 = (C31971) continuation;
            int i11 = c31971.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c31971.label = i11 - Integer.MIN_VALUE;
            } else {
                c31971 = new C31971(continuation);
            }
        } else {
            c31971 = new C31971(continuation);
        }
        Object obj = c31971.result;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c31971.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c31971.L$0 = t5;
            c31971.label = 1;
            return function2.invoke(t5, c31971) == obj2 ? obj2 : t5;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj3 = c31971.L$0;
        AbstractC11267qe.m20542b(obj);
        return obj3;
    }
}
