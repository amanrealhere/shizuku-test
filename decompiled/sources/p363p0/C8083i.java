package p363p0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: p0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C8083i extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f34174e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f34175f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C8084j f34176s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8083i(C8084j c8084j, Continuation continuation, int i11) {
        super(2, continuation);
        this.f34174e = i11;
        this.f34176s = c8084j;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f34174e) {
            case 0:
                C8083i c8083i = new C8083i(this.f34176s, continuation, 0);
                c8083i.f34175f = obj;
                return c8083i;
            default:
                C8083i c8083i2 = new C8083i(this.f34176s, continuation, 1);
                c8083i2.f34175f = obj;
                return c8083i2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f34174e) {
            case 0:
                break;
        }
        return ((C8083i) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f34174e;
        Continuation continuation = null;
        C8084j c8084j = this.f34176s;
        int i12 = 3;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f34175f;
                AbstractC0878d0.m2345C(coroutineScope, null, null, new C8082h(c8084j, continuation, 0), 3);
                AbstractC0878d0.m2345C(coroutineScope, null, null, new C8082h(c8084j, continuation, 1), 3);
                return AbstractC0878d0.m2345C(coroutineScope, null, null, new C8082h(c8084j, continuation, 2), 3);
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return AbstractC0878d0.m2345C((CoroutineScope) this.f34175f, null, null, new C8082h(c8084j, continuation, i12), 3);
        }
    }
}
