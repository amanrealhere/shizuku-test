package p046c6;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import p605z5.C13007j;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1561a extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f6372e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f6373f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function1 f6374s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1561a(Function1 function1, int i11, Continuation continuation) {
        super(2, continuation);
        this.f6372e = i11;
        this.f6374s = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f6372e) {
            case 0:
                C1561a c1561a = new C1561a(this.f6374s, 0, continuation);
                c1561a.f6373f = obj;
                return c1561a;
            default:
                C1561a c1561a2 = new C1561a(this.f6374s, 1, continuation);
                c1561a2.f6373f = obj;
                return c1561a2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13007j c13007j = (C13007j) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f6372e) {
            case 0:
                break;
        }
        return ((C1561a) create(c13007j, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f6372e;
        Function1 function1 = this.f6374s;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C13007j c13007j = (C13007j) this.f6373f;
                AbstractC6405j.m14276d(c13007j, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return function1.invoke(c13007j.mo22519d());
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C13007j c13007j2 = (C13007j) this.f6373f;
                AbstractC6405j.m14276d(c13007j2, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return function1.invoke(c13007j2.mo22519d());
        }
    }
}
