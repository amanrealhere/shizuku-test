package com.samsung.android.app.smartcapture.screenshot.textextraction;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import cy.C3583d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$multimodalInferenceJob$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$multimodalInferenceJob$1", m18691f = "ScreenAiDelegate.kt", m18692l = {85, LlmServiceConst.Error.Code.DEVICE_INIT_ERROR}, m18693m = "invokeSuspend", m18694v = 1)
final class C2503xeb11860d extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ScreenAiOption f15133H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long f15134L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Consumer f15135M;

    /* JADX INFO: renamed from: e */
    public int f15136e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f15137f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ LinkedHashMap f15138s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$multimodalInferenceJob$1$1, reason: invalid class name */
    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    final class AnonymousClass1<T> implements InterfaceC4390k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f15139a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CoroutineScope f15140b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Consumer f15141c;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$multimodalInferenceJob$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$multimodalInferenceJob$1$1$1", m18691f = "ScreenAiDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
        final class C132321 extends AbstractC9534h implements Function2 {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Consumer f15142e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Snapshot f15143f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C132321(Consumer consumer, Snapshot snapshot, Continuation continuation) {
                super(2, continuation);
                this.f15142e = consumer;
                this.f15143f = snapshot;
            }

            @Override // su.AbstractC9527a
            public final Continuation create(Object obj, Continuation continuation) {
                return new C132321(this.f15142e, this.f15143f, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C132321 c132321 = (C132321) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                c132321.invokeSuspend(unit);
                return unit;
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                List<OnScreenEntity> list = this.f15143f.data;
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                for (OnScreenEntity onScreenEntity : list) {
                    AbstractC6405j.m14276d(onScreenEntity, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.MultimodalEntity");
                    arrayList.add((MultimodalEntity) onScreenEntity);
                }
                this.f15142e.accept(arrayList);
                return Unit.f28134a;
            }
        }

        public AnonymousClass1(long j11, CoroutineScope coroutineScope, Consumer consumer) {
            this.f15139a = j11;
            this.f15140b = coroutineScope;
            this.f15141c = consumer;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p131ey.InterfaceC4390k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo2071h(Snapshot snapshot, Continuation continuation) {
            C2504xafa46c2a c2504xafa46c2a;
            if (continuation instanceof C2504xafa46c2a) {
                c2504xafa46c2a = (C2504xafa46c2a) continuation;
                int i11 = c2504xafa46c2a.f15146s;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c2504xafa46c2a.f15146s = i11 - Integer.MIN_VALUE;
                } else {
                    c2504xafa46c2a = new C2504xafa46c2a(this, continuation);
                }
            } else {
                c2504xafa46c2a = new C2504xafa46c2a(this, continuation);
            }
            Object obj = c2504xafa46c2a.f15144e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c2504xafa46c2a.f15146s;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (snapshot.f16639b.m7864a()) {
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    C3583d c3583d = AbstractC5528m.f25392a;
                    C132321 c132321 = new C132321(this.f15141c, snapshot, null);
                    c2504xafa46c2a.f15146s = 1;
                    if (AbstractC0878d0.m2355M(c3583d, c132321, c2504xafa46c2a) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                return Unit.f28134a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            Log.m6504d("ScreenAiDelegate", "[ScreenShot][Latency] MultimodalInference: " + (System.currentTimeMillis() - this.f15139a) + " ms");
            AbstractC0878d0.m2368j(this.f15140b, AbstractC0878d0.m2359a("multimodalInference finish", null));
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2503xeb11860d(LinkedHashMap linkedHashMap, ScreenAiOption screenAiOption, long j11, Consumer consumer, Continuation continuation) {
        super(2, continuation);
        this.f15138s = linkedHashMap;
        this.f15133H = screenAiOption;
        this.f15134L = j11;
        this.f15135M = consumer;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C2503xeb11860d c2503xeb11860d = new C2503xeb11860d(this.f15138s, this.f15133H, this.f15134L, this.f15135M, continuation);
        c2503xeb11860d.f15137f = obj;
        return c2503xeb11860d;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2503xeb11860d) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r8.mo2086c(r3, r7) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (p021ay.AbstractC0878d0.m2355M(r8, r0, r7) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return r1;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f15137f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f15136e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            InterfaceC4387j interfaceC4387j = (InterfaceC4387j) this.f15138s.get(this.f15133H);
            Consumer consumer = this.f15135M;
            if (interfaceC4387j != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f15134L, coroutineScope, consumer);
                this.f15137f = coroutineScope;
                this.f15136e = 1;
            } else {
                Log.m6504d("ScreenAiDelegate", "multimodal inference failed");
                C6237f c6237f = AbstractC0899k0.f3948a;
                C3583d c3583d = AbstractC5528m.f25392a;
                C2505x5ba6d528 c2505x5ba6d528 = new C2505x5ba6d528(consumer, null);
                this.f15137f = null;
                this.f15136e = 2;
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
