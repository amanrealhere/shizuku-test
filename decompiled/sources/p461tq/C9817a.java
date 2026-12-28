package p461tq;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p302m4.C7149a;
import p302m4.C7154f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9817a extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f40276e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f40277f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C7154f f40278s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9817a(C7154f c7154f, Continuation continuation, int i11) {
        super(2, continuation);
        this.f40276e = i11;
        this.f40278s = c7154f;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40276e) {
            case 0:
                C9817a c9817a = new C9817a(this.f40278s, continuation, 0);
                c9817a.f40277f = obj;
                return c9817a;
            default:
                C9817a c9817a2 = new C9817a(this.f40278s, continuation, 1);
                c9817a2.f40277f = obj;
                return c9817a2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C7149a c7149a = (C7149a) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40276e) {
            case 0:
                C9817a c9817a = (C9817a) create(c7149a, continuation);
                Unit unit = Unit.f28134a;
                c9817a.invokeSuspend(unit);
                return unit;
            default:
                C9817a c9817a2 = (C9817a) create(c7149a, continuation);
                Unit unit2 = Unit.f28134a;
                c9817a2.invokeSuspend(unit2);
                return unit2;
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f40276e;
        Unit unit = Unit.f28134a;
        C7154f c7154f = this.f40278s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C7149a) this.f40277f).m15495d(c7154f);
                break;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                ((C7149a) this.f40277f).m15495d(c7154f);
                break;
        }
        return unit;
    }
}
