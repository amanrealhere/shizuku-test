package p040c0;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1267b extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C1271d f5258H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f5259L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C1300r0 f5260M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ long f5261Q;

    /* JADX INFO: renamed from: e */
    public C1291n f5262e;

    /* JADX INFO: renamed from: f */
    public Ref$BooleanRef f5263f;

    /* JADX INFO: renamed from: s */
    public int f5264s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1267b(C1271d c1271d, Object obj, C1300r0 c1300r0, long j11, Continuation continuation) {
        super(1, continuation);
        this.f5258H = c1271d;
        this.f5259L = obj;
        this.f5260M = c1300r0;
        this.f5261Q = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new C1267b(this.f5258H, this.f5259L, this.f5260M, this.f5261Q, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1267b) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        C1291n c1291n;
        Ref$BooleanRef ref$BooleanRef;
        C1300r0 c1300r0 = this.f5260M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f5264s;
        C1271d c1271d = this.f5258H;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                c1271d.f5271c.f5334c = (AbstractC1301s) c1271d.f5269a.f5393a.invoke(this.f5259L);
                c1271d.f5273e.setValue(c1300r0.f5384c);
                c1271d.f5272d.setValue(Boolean.TRUE);
                C1291n c1291n2 = c1271d.f5271c;
                C1291n c1291n3 = new C1291n(c1291n2.f5332a, c1291n2.f5333b.getValue(), AbstractC1273e.m3007e(c1291n2.f5334c), c1291n2.f5335d, Long.MIN_VALUE, c1291n2.f5337f);
                Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                long j11 = this.f5261Q;
                C1265a c1265a = new C1265a(c1271d, c1291n3, ref$BooleanRef2, 0);
                this.f5262e = c1291n3;
                this.f5263f = ref$BooleanRef2;
                this.f5264s = 1;
                if (AbstractC1273e.m3004b(c1291n3, c1300r0, j11, c1265a, this) == enumC9174a) {
                    return enumC9174a;
                }
                c1291n = c1291n3;
                ref$BooleanRef = ref$BooleanRef2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$BooleanRef = this.f5263f;
                c1291n = this.f5262e;
                AbstractC11267qe.m20542b(obj);
            }
            EnumC1283j enumC1283j = ref$BooleanRef.f28135a ? EnumC1283j.BoundReached : EnumC1283j.Finished;
            C1271d.m2999b(c1271d);
            return new C1285k(c1291n, enumC1283j);
        } catch (CancellationException e2) {
            C1271d.m2999b(c1271d);
            throw e2;
        }
    }
}
