package p108e0;

import androidx.compose.foundation.gestures.AbstractC0287a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4153v0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ float f21206H;

    /* JADX INFO: renamed from: e */
    public int f21207e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4155w0 f21208f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f21209s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4153v0(C4155w0 c4155w0, float f11, float f12, Continuation continuation) {
        super(2, continuation);
        this.f21208f = c4155w0;
        this.f21209s = f11;
        this.f21206H = f12;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4153v0(this.f21208f, this.f21209s, this.f21206H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4153v0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f21207e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4104d1 c4104d1 = this.f21208f.f21217u2;
            long jM20526a = AbstractC11247pd.m20526a(this.f21209s, this.f21206H);
            this.f21207e = 1;
            if (AbstractC0287a.m740a(c4104d1, jM20526a, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
