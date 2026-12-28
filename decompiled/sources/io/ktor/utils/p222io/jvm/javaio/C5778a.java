package io.ktor.utils.p222io.jvm.javaio;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import np.C7629w;
import p233j4.C6089w;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5778a extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f26157e;

    /* JADX INFO: renamed from: f */
    public int f26158f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f26159s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5778a(Object obj, Continuation continuation, int i11) {
        super(1, continuation);
        this.f26157e = i11;
        this.f26159s = obj;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        switch (this.f26157e) {
            case 0:
                return new C5778a((AbstractC5780c) this.f26159s, continuation, 0);
            case 1:
                return new C5778a((C6089w) this.f26159s, continuation, 1);
            default:
                return new C5778a((C7629w) this.f26159s, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f26157e) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C5778a) create(continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f26157e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f26158f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    AbstractC5780c abstractC5780c = (AbstractC5780c) this.f26159s;
                    this.f26158f = 1;
                    if (abstractC5780c.mo13374b(this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f26158f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C6089w c6089w = (C6089w) this.f26159s;
                this.f26158f = 1;
                Object objInvoke = c6089w.invoke(this);
                return objInvoke == enumC9174a2 ? enumC9174a2 : objInvoke;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f26158f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C7629w c7629w = (C7629w) this.f26159s;
                    this.f26158f = 1;
                    if (c7629w.m16150f(false, false, this) == enumC9174a3) {
                        return enumC9174a3;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
        }
    }
}
