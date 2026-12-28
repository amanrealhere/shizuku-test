package p079d0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p134f0.C4462i;
import p134f0.C4464k;
import p134f0.C4465l;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3631c extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4464k f19595H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19596e;

    /* JADX INFO: renamed from: f */
    public int f19597f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3669s f19598s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3631c(C3669s c3669s, C4464k c4464k, Continuation continuation, int i11) {
        super(2, continuation);
        this.f19596e = i11;
        this.f19598s = c3669s;
        this.f19595H = c4464k;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19596e) {
            case 0:
                return new C3631c(this.f19598s, this.f19595H, continuation, 0);
            default:
                return new C3631c(this.f19598s, this.f19595H, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19596e) {
            case 0:
                break;
        }
        return ((C3631c) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19596e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f19597f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C4462i c4462i = this.f19598s.f19720h2;
                    if (c4462i != null) {
                        this.f19597f = 1;
                        if (c4462i.m11867a(this.f19595H, this) == enumC9174a) {
                            return enumC9174a;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f19597f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C4462i c4462i2 = this.f19598s.f19720h2;
                    if (c4462i2 != null) {
                        C4465l c4465l = new C4465l(this.f19595H);
                        this.f19597f = 1;
                        if (c4462i2.m11867a(c4465l, this) == enumC9174a2) {
                            return enumC9174a2;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
        }
    }
}
