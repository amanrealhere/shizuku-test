package com.samsung.android.app.smartcapture.baseutil.developermenu;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/datastore/Configuration;", "configuration"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository$updateAiSelectConfiguration$1$1$result$1", m18691f = "ConfigurationRepository.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ConfigurationRepository$updateAiSelectConfiguration$1$1$result$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f12949e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function1 f12950f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationRepository$updateAiSelectConfiguration$1$1$result$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f12950f = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ConfigurationRepository$updateAiSelectConfiguration$1$1$result$1 configurationRepository$updateAiSelectConfiguration$1$1$result$1 = new ConfigurationRepository$updateAiSelectConfiguration$1$1$result$1(this.f12950f, continuation);
        configurationRepository$updateAiSelectConfiguration$1$1$result$1.f12949e = obj;
        return configurationRepository$updateAiSelectConfiguration$1$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConfigurationRepository$updateAiSelectConfiguration$1$1$result$1) create((Configuration) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Configuration configuration = (Configuration) this.f12949e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Configuration.Builder builder = (Configuration.Builder) configuration.mo3883d();
        builder.m6846C((Configuration.AiSelectConfiguration) ((Configuration.AiSelectConfiguration.Builder) this.f12950f.invoke((Configuration.AiSelectConfiguration.Builder) configuration.m6774O().mo3883d())).build());
        return builder.build();
    }
}
