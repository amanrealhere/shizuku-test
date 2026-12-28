package com.sec.spac.core.data.local;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p099dq.AbstractC4012c;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$clearStagedUpdates$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$clearStagedUpdates$2 extends AbstractC9534h implements Function2 {
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$clearStagedUpdates$2(C3298b c3298b, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$clearStagedUpdates$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TufLocalDataSource$clearStagedUpdates$2 tufLocalDataSource$clearStagedUpdates$2 = (TufLocalDataSource$clearStagedUpdates$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        tufLocalDataSource$clearStagedUpdates$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        AbstractC12102j.m21532b(C3298b.m10050w(this.this$0));
        AbstractC12102j.m21532b(C3298b.m10051z(this.this$0));
        C3298b.m10050w(this.this$0).mkdirs();
        C3298b.m10051z(this.this$0).mkdirs();
        AbstractC4012c.m11453e("TufLocalDataSource", "Cleared staged TUF updates");
        return Unit.f28134a;
    }
}
