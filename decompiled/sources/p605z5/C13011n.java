package p605z5;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p113e6.InterfaceC4197a;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: z5.n */
/* JADX INFO: loaded from: classes.dex */
public final class C13011n extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C13012o f48106e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f48107f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function1 f48108s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13011n(C13012o c13012o, String str, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.f48106e = c13012o;
        this.f48107f = str;
        this.f48108s = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new C13011n(this.f48106e, this.f48107f, this.f48108s, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C13011n) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        InterfaceC4197a interfaceC4197aMo2099d0 = this.f48106e.f48110b.mo2099d0(this.f48107f);
        try {
            Object objInvoke = this.f48108s.invoke(interfaceC4197aMo2099d0);
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return objInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }
}
