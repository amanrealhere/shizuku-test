package p302m4;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: m4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7150b extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ AbstractC9534h f30431H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f30432e;

    /* JADX INFO: renamed from: f */
    public int f30433f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f30434s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7150b(Function2 function2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f30432e = i11;
        switch (i11) {
            case 1:
                this.f30431H = (AbstractC9534h) function2;
                super(2, continuation);
                break;
            default:
                this.f30431H = (AbstractC9534h) function2;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f30432e) {
            case 0:
                C7150b c7150b = new C7150b(this.f30431H, continuation, 0);
                c7150b.f30434s = obj;
                return c7150b;
            default:
                C7150b c7150b2 = new C7150b(this.f30431H, continuation, 1);
                c7150b2.f30434s = obj;
                return c7150b2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C7149a c7149a = (C7149a) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f30432e) {
            case 0:
                break;
        }
        return ((C7150b) create(c7149a, continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r5v10, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f30432e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f30433f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C7149a c7149a = (C7149a) this.f30434s;
                    this.f30433f = 1;
                    obj = this.f30431H.invoke(c7149a, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                C7149a c7149a2 = (C7149a) obj;
                AbstractC6405j.m14276d(c7149a2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
                ((AtomicBoolean) c7149a2.f30430b.f21320b).set(true);
                return c7149a2;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f30433f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C7149a c7149a3 = (C7149a) this.f30434s;
                    AbstractC11267qe.m20542b(obj);
                    return c7149a3;
                }
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a4 = new C7149a(AbstractC7313b0.m15646m(((C7149a) this.f30434s).m15492a()), false);
                this.f30434s = c7149a4;
                this.f30433f = 1;
                return this.f30431H.invoke(c7149a4, this) == enumC9174a2 ? enumC9174a2 : c7149a4;
        }
    }
}
