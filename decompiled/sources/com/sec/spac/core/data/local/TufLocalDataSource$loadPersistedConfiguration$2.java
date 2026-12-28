package com.sec.spac.core.data.local;

import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import lu.C6864m;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$loadPersistedConfiguration$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$loadPersistedConfiguration$2 extends AbstractC9534h implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$loadPersistedConfiguration$2(C3298b c3298b, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        TufLocalDataSource$loadPersistedConfiguration$2 tufLocalDataSource$loadPersistedConfiguration$2 = new TufLocalDataSource$loadPersistedConfiguration$2(this.this$0, continuation);
        tufLocalDataSource$loadPersistedConfiguration$2.L$0 = obj;
        return tufLocalDataSource$loadPersistedConfiguration$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TufLocalDataSource$loadPersistedConfiguration$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objM20541a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        if (!((File) this.this$0.f18815f.getValue()).exists()) {
            return null;
        }
        C3298b c3298b = this.this$0;
        try {
            TufLocalDataSource$PersistedTufConfiguration tufLocalDataSource$PersistedTufConfiguration = (TufLocalDataSource$PersistedTufConfiguration) c3298b.f18811b.m22571d(AbstractC12102j.m21535e((File) c3298b.f18815f.getValue()), TufLocalDataSource$PersistedTufConfiguration.class);
            Policies policiesM10043a = C3298b.m10043a(c3298b, tufLocalDataSource$PersistedTufConfiguration.getPolicies());
            objM20541a = new TufConfiguration(tufLocalDataSource$PersistedTufConfiguration.getTufRepositoryUrl(), tufLocalDataSource$PersistedTufConfiguration.getTufEndpoints(), tufLocalDataSource$PersistedTufConfiguration.getTlogEndpoints(), tufLocalDataSource$PersistedTufConfiguration.getRekorConfig(), tufLocalDataSource$PersistedTufConfiguration.getDsseConfig(), policiesM10043a, policiesM10043a.getRevocationList());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            return null;
        }
        return objM20541a;
    }
}
