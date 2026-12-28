package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import mu.AbstractC7337t;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, m14256d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ley/j;", "kotlinx-coroutines-core"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PipelineStage$process$$inlined$map$1 implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PipelineStage$process$$inlined$filter$1 f16613a;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$$inlined$map$1$2 */
    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class C26222<T> implements InterfaceC4390k {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4390k f16614a;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$$inlined$map$1$2$1, reason: invalid class name */
        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$$inlined$map$1$2", m18691f = "PipelineStage.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
        public final class AnonymousClass1 extends AbstractC9529c {

            /* JADX INFO: renamed from: e */
            public /* synthetic */ Object f16615e;

            /* JADX INFO: renamed from: f */
            public int f16616f;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                this.f16615e = obj;
                this.f16616f |= Integer.MIN_VALUE;
                return C26222.this.mo2071h(null, this);
            }
        }

        public C26222(InterfaceC4390k interfaceC4390k) {
            this.f16614a = interfaceC4390k;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p131ey.InterfaceC4390k
        /* JADX INFO: renamed from: h */
        public final Object mo2071h(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                int i11 = anonymousClass1.f16616f;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.f16616f = i11 - Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.f16615e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i12 = anonymousClass1.f16616f;
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj2);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = ((List) obj).iterator();
                while (it.hasNext()) {
                    AbstractC7337t.m15788r(arrayList, ((Snapshot) it.next()).data);
                }
                anonymousClass1.f16616f = 1;
                if (this.f16614a.mo2071h(arrayList, anonymousClass1) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj2);
            }
            return Unit.f28134a;
        }
    }

    public PipelineStage$process$$inlined$map$1(PipelineStage$process$$inlined$filter$1 pipelineStage$process$$inlined$filter$1) {
        this.f16613a = pipelineStage$process$$inlined$filter$1;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        Object objMo2086c = this.f16613a.mo2086c(new C26222(interfaceC4390k), continuation);
        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
    }
}
