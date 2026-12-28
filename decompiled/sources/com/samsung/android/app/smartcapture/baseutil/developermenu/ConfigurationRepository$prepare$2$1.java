package com.samsung.android.app.smartcapture.baseutil.developermenu;

import cg.C1701c;
import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository$prepare$2$1", m18691f = "ConfigurationRepository.kt", m18692l = {34}, m18693m = "invokeSuspend", m18694v = 1)
final class ConfigurationRepository$prepare$2$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12943e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ConfigurationRepository f12944f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1701c f12945s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationRepository$prepare$2$1(ConfigurationRepository configurationRepository, C1701c c1701c, Continuation continuation) {
        super(2, continuation);
        this.f12944f = configurationRepository;
        this.f12945s = c1701c;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConfigurationRepository$prepare$2$1(this.f12944f, this.f12945s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConfigurationRepository$prepare$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Unit unit = Unit.f28134a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12943e;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                ConfigurationRepository configurationRepository = this.f12944f;
                this.f12943e = 1;
                if (ConfigurationRepository.m6264a(configurationRepository, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            ConfigurationRepository.f12934e.m2418d0(unit);
            Configuration configurationM6272d = ConfigurationRepository.f12933d;
            if (configurationM6272d == null) {
                ConfigurationSerializer.f12961a.getClass();
                configurationM6272d = ConfigurationSerializer.m6272d();
            }
            ConfigurationRepository.f12931b.mo6511c("[prepare] DONE", new Object[0]);
            SmartCaptureApplication.init$lambda$0(configurationM6272d);
            return unit;
        } catch (Throwable th2) {
            ConfigurationRepository.f12934e.m2418d0(unit);
            throw th2;
        }
    }
}
