package com.sec.spac.core.data.local;

import com.sec.spac.core.domain.model.tuf.TufConfiguration;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12151a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.sec.spac.core.data.local.TufLocalDataSource$persistConfiguration$2", m18691f = "TufLocalDataSource.kt", m18692l = {}, m18693m = "invokeSuspend")
final class TufLocalDataSource$persistConfiguration$2 extends AbstractC9534h implements Function2 {
    final /* synthetic */ TufConfiguration $configuration;
    int label;
    final /* synthetic */ C3298b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TufLocalDataSource$persistConfiguration$2(C3298b c3298b, TufConfiguration tufConfiguration, Continuation continuation) {
        super(2, continuation);
        this.$configuration = tufConfiguration;
        this.this$0 = c3298b;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new TufLocalDataSource$persistConfiguration$2(this.this$0, this.$configuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TufLocalDataSource$persistConfiguration$2 tufLocalDataSource$persistConfiguration$2 = (TufLocalDataSource$persistConfiguration$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        tufLocalDataSource$persistConfiguration$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        TufLocalDataSource$PersistedTufConfiguration tufLocalDataSource$PersistedTufConfiguration = new TufLocalDataSource$PersistedTufConfiguration(this.$configuration.getTufRepositoryUrl(), this.$configuration.getTufEndpoints(), this.$configuration.getTlogEndpoints(), this.$configuration.getRekorConfig(), this.$configuration.getDsseConfig(), this.$configuration.getPolicies());
        File parentFile = ((File) this.this$0.f18815f.getValue()).getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = (File) this.this$0.f18815f.getValue();
        String strM22577j = this.this$0.f18811b.m22577j(tufLocalDataSource$PersistedTufConfiguration);
        AbstractC6405j.m14277e(strM22577j, "toJson(...)");
        byte[] bytes = strM22577j.getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        C3298b.m10047m(file, bytes);
        return Unit.f28134a;
    }
}
