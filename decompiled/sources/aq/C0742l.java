package aq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0903l1;
import p203hy.C5518c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: aq.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C0742l extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3572e;

    /* JADX INFO: renamed from: f */
    public int f3573f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0745o f3574s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0742l(C0745o c0745o, Continuation continuation, int i11) {
        super(2, continuation);
        this.f3572e = i11;
        this.f3574s = c0745o;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f3572e) {
            case 0:
                return new C0742l(this.f3574s, continuation, 0);
            case 1:
                return new C0742l(this.f3574s, continuation, 1);
            default:
                return new C0742l(this.f3574s, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f3572e) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0742l) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f3572e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f3573f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f3573f = 1;
                    if (C0745o.m2269n(this.f3574s, this) == enumC9174a) {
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
                C0745o c0745o = this.f3574s;
                C5518c c5518c = c0745o.f3620z;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f3573f;
                Continuation continuation = null;
                try {
                    if (i12 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C0903l1 c0903l1 = C0903l1.f3953b;
                        C0742l c0742l = new C0742l(c0745o, continuation, 0);
                        this.f3573f = 1;
                        if (AbstractC0878d0.m2355M(c0903l1, c0742l, this) == enumC9174a2) {
                            return enumC9174a2;
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    AbstractC0878d0.m2368j(c5518c, null);
                    return Unit.f28134a;
                } catch (Throwable th2) {
                    AbstractC0878d0.m2368j(c5518c, null);
                    throw th2;
                }
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f3573f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f3573f = 1;
                    if (C0745o.m2269n(this.f3574s, this) == enumC9174a3) {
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
