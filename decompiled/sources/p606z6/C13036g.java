package p606z6;

import androidx.work.CoroutineWorker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: z6.g */
/* JADX INFO: loaded from: classes.dex */
public final class C13036g extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f48177e;

    /* JADX INFO: renamed from: f */
    public int f48178f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ CoroutineWorker f48179s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C13036g(CoroutineWorker coroutineWorker, Continuation continuation, int i11) {
        super(2, continuation);
        this.f48177e = i11;
        this.f48179s = coroutineWorker;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f48177e) {
            case 0:
                return new C13036g(this.f48179s, continuation, 0);
            default:
                return new C13036g(this.f48179s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f48177e) {
            case 0:
                C13036g c13036g = (C13036g) create(coroutineScope, continuation);
                Unit unit = Unit.f28134a;
                c13036g.invokeSuspend(unit);
                return unit;
            default:
                return ((C13036g) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f48177e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f48178f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f48178f = 1;
                    throw new IllegalStateException("Not implemented");
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f48178f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                this.f48178f = 1;
                Object objMo2135e = this.f48179s.mo2135e(this);
                return objMo2135e == enumC9174a2 ? enumC9174a2 : objMo2135e;
        }
    }
}
