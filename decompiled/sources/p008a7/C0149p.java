package p008a7;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p213i7.AbstractC5654h;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: a7.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0149p extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean f412e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f413f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0149p(Context context, Continuation continuation) {
        super(2, continuation);
        this.f413f = context;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C0149p c0149p = new C0149p(this.f413f, continuation);
        c0149p.f412e = ((Boolean) obj).booleanValue();
        return c0149p;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        C0149p c0149p = (C0149p) create(bool, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        c0149p.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        AbstractC5654h.m13183a(this.f413f, RescheduleReceiver.class, this.f412e);
        return Unit.f28134a;
    }
}
