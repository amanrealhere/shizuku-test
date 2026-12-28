package com.samsung.android.app.smartcapture.solution.scheduling;

import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p004a3.AbstractC0073a;
import p236j7.C6115i;
import p522w9.AbstractC11267qe;
import p606z6.C13061t;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.scheduling.OnDemandScreenshotWorker$startRemoteWork$1", m18691f = "OnDemandScreenshotWorker.kt", m18692l = {30}, m18693m = "invokeSuspend", m18694v = 1)
final class OnDemandScreenshotWorker$startRemoteWork$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f16946e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ OnDemandScreenshotWorker f16947f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6115i f16948s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDemandScreenshotWorker$startRemoteWork$1(OnDemandScreenshotWorker onDemandScreenshotWorker, C6115i c6115i, Continuation continuation) {
        super(2, continuation);
        this.f16947f = onDemandScreenshotWorker;
        this.f16948s = c6115i;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new OnDemandScreenshotWorker$startRemoteWork$1(this.f16947f, this.f16948s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnDemandScreenshotWorker$startRemoteWork$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16946e;
        C6115i c6115i = this.f16948s;
        OnDemandScreenshotWorker onDemandScreenshotWorker = this.f16947f;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                ConfigurationRepository configurationRepository = ConfigurationRepository.f12930a;
                this.f16946e = 1;
                if (configurationRepository.m6270b(this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            c6115i.m13893g(onDemandScreenshotWorker.m8032f());
        } catch (Throwable th2) {
            onDemandScreenshotWorker.f16945f.mo6510b(AbstractC0073a.m163o("exception is caught, ", th2), new Object[0]);
            c6115i.m13893g(new C13061t());
        }
        return Unit.f28134a;
    }
}
