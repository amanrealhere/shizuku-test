package p233j4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j4.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6070m0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27071e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6076p0 f27072f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6070m0(C6076p0 c6076p0, Continuation continuation, int i11) {
        super(2, continuation);
        this.f27071e = i11;
        this.f27072f = c6076p0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f27071e) {
            case 0:
                return new C6070m0(this.f27072f, continuation, 0);
            default:
                return new C6070m0(this.f27072f, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f27071e) {
            case 0:
                break;
        }
        return ((C6070m0) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f27071e;
        C6076p0 c6076p0 = this.f27072f;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C6092x0 c6092x0 = (C6092x0) ((InterfaceC6094y0) c6076p0.f27104i.getValue());
                return new Integer(c6092x0.f27158b.nativeGetCounterValue(c6092x0.f27159c));
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C6092x0 c6092x1 = (C6092x0) ((InterfaceC6094y0) c6076p0.f27104i.getValue());
                return new Integer(c6092x1.f27158b.nativeIncrementAndGetCounterValue(c6092x1.f27159c));
        }
    }
}
