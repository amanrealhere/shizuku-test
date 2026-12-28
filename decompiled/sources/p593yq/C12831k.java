package p593yq;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p233j4.C6054f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: yq.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C12831k extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f47448e;

    /* JADX INFO: renamed from: f */
    public int f47449f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6054f f47450s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12831k(C6054f c6054f, Continuation continuation, int i11) {
        super(2, continuation);
        this.f47448e = i11;
        this.f47450s = c6054f;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f47448e) {
            case 0:
                return new C12831k(this.f47450s, continuation, 0);
            default:
                return new C12831k(this.f47450s, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f47448e) {
            case 0:
                break;
        }
        return ((C12831k) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f47448e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f47449f;
                try {
                    if (i11 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C6054f c6054f = this.f47450s;
                        this.f47449f = 1;
                        if (c6054f.invoke(this) == enumC9174a) {
                            return enumC9174a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    break;
                } catch (Exception e2) {
                    AbstractC2834b.m8480A("Failed to restore transparency configuration: ", e2.getMessage(), "SpacRuntime", null);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f47449f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f47449f = 1;
                    if (this.f47450s.invoke(this) == enumC9174a2) {
                        return enumC9174a2;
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
