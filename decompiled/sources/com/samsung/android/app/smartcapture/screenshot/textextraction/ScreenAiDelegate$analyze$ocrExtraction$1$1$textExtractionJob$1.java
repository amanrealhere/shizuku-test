package com.samsung.android.app.smartcapture.screenshot.textextraction;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.Snapshot;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1", m18691f = "ScreenAiDelegate.kt", m18692l = {109, 126}, m18693m = "invokeSuspend", m18694v = 1)
final class ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ScreenAiOption f15148H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long f15149L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Consumer f15150M;

    /* JADX INFO: renamed from: e */
    public int f15151e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f15152f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ LinkedHashMap f15153s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    final class C25061<T> implements InterfaceC4390k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f15154a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CoroutineScope f15155b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Consumer f15156c;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1$1$1", m18691f = "ScreenAiDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
        final class AnonymousClass1 extends AbstractC9534h implements Function2 {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Consumer f15157e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ Snapshot f15158f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Consumer consumer, Snapshot snapshot, Continuation continuation) {
                super(2, continuation);
                this.f15157e = consumer;
                this.f15158f = snapshot;
            }

            @Override // su.AbstractC9527a
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f15157e, this.f15158f, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                List<OnScreenEntity> list = this.f15158f.data;
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                for (OnScreenEntity onScreenEntity : list) {
                    AbstractC6405j.m14276d(onScreenEntity, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.TextEntity");
                    arrayList.add((TextEntity) onScreenEntity);
                }
                this.f15157e.accept(arrayList);
                return Unit.f28134a;
            }
        }

        public C25061(long j11, CoroutineScope coroutineScope, Consumer consumer) {
            this.f15154a = j11;
            this.f15155b = coroutineScope;
            this.f15156c = consumer;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p131ey.InterfaceC4390k
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo2071h(Snapshot snapshot, Continuation continuation) {
            C2507xaf3f5f49 c2507xaf3f5f49;
            if (continuation instanceof C2507xaf3f5f49) {
                c2507xaf3f5f49 = (C2507xaf3f5f49) continuation;
                int i11 = c2507xaf3f5f49.f15161s;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c2507xaf3f5f49.f15161s = i11 - Integer.MIN_VALUE;
                } else {
                    c2507xaf3f5f49 = new C2507xaf3f5f49(this, continuation);
                }
            } else {
                c2507xaf3f5f49 = new C2507xaf3f5f49(this, continuation);
            }
            Object obj = c2507xaf3f5f49.f15159e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = c2507xaf3f5f49.f15161s;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (snapshot.f16639b.m7864a()) {
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    C3583d c3583d = AbstractC5528m.f25392a;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f15156c, snapshot, null);
                    c2507xaf3f5f49.f15161s = 1;
                    if (AbstractC0878d0.m2355M(c3583d, anonymousClass1, c2507xaf3f5f49) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                return Unit.f28134a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            Log.m6504d("ScreenAiDelegate", "[ScreenShot][Latency] TextExtraction: " + (System.currentTimeMillis() - this.f15154a) + " ms");
            AbstractC0878d0.m2368j(this.f15155b, AbstractC0878d0.m2359a("textExtraction finish", null));
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1(LinkedHashMap linkedHashMap, ScreenAiOption screenAiOption, long j11, Consumer consumer, Continuation continuation) {
        super(2, continuation);
        this.f15153s = linkedHashMap;
        this.f15148H = screenAiOption;
        this.f15149L = j11;
        this.f15150M = consumer;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1 screenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1 = new ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1(this.f15153s, this.f15148H, this.f15149L, this.f15150M, continuation);
        screenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1.f15152f = obj;
        return screenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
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
        CoroutineScope coroutineScope = (CoroutineScope) this.f15152f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f15151e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            InterfaceC4387j interfaceC4387j = (InterfaceC4387j) this.f15153s.get(this.f15148H);
            Consumer consumer = this.f15150M;
            if (interfaceC4387j != null) {
                C25061 c25061 = new C25061(this.f15149L, coroutineScope, consumer);
                this.f15152f = coroutineScope;
                this.f15151e = 1;
            } else {
                Log.m6504d("ScreenAiDelegate", "OcrResult failed");
                C6237f c6237f = AbstractC0899k0.f3948a;
                C3583d c3583d = AbstractC5528m.f25392a;
                C2508xfffa2aa9 c2508xfffa2aa9 = new C2508xfffa2aa9(consumer, null);
                this.f15152f = null;
                this.f15151e = 2;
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
