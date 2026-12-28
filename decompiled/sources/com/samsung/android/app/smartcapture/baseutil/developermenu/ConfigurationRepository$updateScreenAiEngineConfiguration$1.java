package com.samsung.android.app.smartcapture.baseutil.developermenu;

import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p233j4.InterfaceC6057g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository$updateScreenAiEngineConfiguration$1", m18691f = "ConfigurationRepository.kt", m18692l = {OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC}, m18693m = "invokeSuspend", m18694v = 1)
final class ConfigurationRepository$updateScreenAiEngineConfiguration$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12956e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f12957f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function1 f12958s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationRepository$updateScreenAiEngineConfiguration$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f12958s = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ConfigurationRepository$updateScreenAiEngineConfiguration$1 configurationRepository$updateScreenAiEngineConfiguration$1 = new ConfigurationRepository$updateScreenAiEngineConfiguration$1(this.f12958s, continuation);
        configurationRepository$updateScreenAiEngineConfiguration$1.f12957f = obj;
        return configurationRepository$updateScreenAiEngineConfiguration$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConfigurationRepository$updateScreenAiEngineConfiguration$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0010, B:17:0x0038, B:19:0x003d, B:12:0x0023, B:14:0x0028), top: B:26:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objM20541a;
        Throwable thM14262a;
        Configuration configuration;
        Unit unit = Unit.f28134a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12956e;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Function1 function1 = this.f12958s;
                InterfaceC6057g interfaceC6057g = ConfigurationRepository.f12932c;
                configuration = null;
                if (interfaceC6057g != null) {
                    C2335x5a52d5c1 c2335x5a52d5c1 = new C2335x5a52d5c1(function1, null);
                    this.f12957f = null;
                    this.f12956e = 1;
                    obj = interfaceC6057g.mo13861a(c2335x5a52d5c1, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                }
                if (configuration != null) {
                    ConfigurationRepository configurationRepository = ConfigurationRepository.f12930a;
                    ConfigurationRepository.f12933d = configuration;
                    ConfigurationRepository.f12931b.mo6511c("[updateScreenAiEngineConfiguration] disk write DONE", new Object[0]);
                }
                objM20541a = unit;
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    ConfigurationRepository.f12931b.mo6510b(AbstractC2834b.m8492i("[updateScreenAiEngineConfiguration] disk write FAILED: ", thM14262a.getMessage()), new Object[0]);
                }
                return unit;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            configuration = (Configuration) obj;
            if (configuration != null) {
                ConfigurationRepository configurationRepository2 = ConfigurationRepository.f12930a;
                ConfigurationRepository.f12933d = configuration;
                ConfigurationRepository.f12931b.mo6511c("[updateScreenAiEngineConfiguration] disk write DONE", new Object[0]);
            }
            objM20541a = unit;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            ConfigurationRepository.f12931b.mo6510b(AbstractC2834b.m8492i("[updateScreenAiEngineConfiguration] disk write FAILED: ", thM14262a.getMessage()), new Object[0]);
        }
        return unit;
    }
}
