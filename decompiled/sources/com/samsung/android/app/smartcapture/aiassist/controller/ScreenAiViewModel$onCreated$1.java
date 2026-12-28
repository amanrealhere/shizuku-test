package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4384i;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p233j4.InterfaceC6057g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$onCreated$1", m18691f = "ScreenAiViewModel.kt", m18692l = {111, 113}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiViewModel$onCreated$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10639e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f10640f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScreenAiViewModel f10641s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$onCreated$1(Context context, ScreenAiViewModel screenAiViewModel, Continuation continuation) {
        super(2, continuation);
        this.f10640f = context;
        this.f10641s = screenAiViewModel;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenAiViewModel$onCreated$1(this.f10640f, this.f10641s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiViewModel$onCreated$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        if (r5.mo2086c(r1, r4) == r0) goto L20;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10639e;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
        }
        AbstractC11267qe.m20542b(obj);
        Log.m6504d("ScreenAiViewModel", "onCreated");
        ConfigurationRepository configurationRepository = ConfigurationRepository.f12930a;
        this.f10639e = 1;
        if (configurationRepository.m6270b(this) != enumC9174a) {
        }
        return enumC9174a;
        ScreenAiEngine.f16395a.getClass();
        ScreenAiEngine.m7819d(this.f10640f);
        ConfigurationRepository.f12930a.getClass();
        InterfaceC6057g interfaceC6057g = ConfigurationRepository.f12932c;
        if (interfaceC6057g == null || (data = interfaceC6057g.getData()) == null) {
            InterfaceC4387j data = C4384i.f21809a;
        }
        final ScreenAiViewModel screenAiViewModel = this.f10641s;
        InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$onCreated$1.1
            @Override // p131ey.InterfaceC4390k
            /* JADX INFO: renamed from: h */
            public final Object mo2071h(Object obj2, Continuation continuation) {
                Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ((Configuration) obj2).m6774O();
                AbstractC6405j.m14277e(aiSelectConfigurationM6774O, "getAiSelectConfiguration(...)");
                ScreenAiViewModel screenAiViewModel2 = screenAiViewModel;
                screenAiViewModel2.getClass();
                screenAiViewModel2.f10562d = aiSelectConfigurationM6774O;
                return Unit.f28134a;
            }
        };
        this.f10639e = 2;
    }
}
