package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.graphics.Bitmap;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p106dy.AbstractC4065n;
import p106dy.InterfaceC4077z;
import p131ey.InterfaceC4390k;
import p131ey.InterfaceC4422v0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$getPipelinesAsStream$1$job$1", m18691f = "PipelineDelegate.kt", m18692l = {106}, m18693m = "invokeSuspend", m18694v = 1)
final class PipelineDelegate$getPipelinesAsStream$1$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Bitmap f16547H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ScreenAiOption f16548L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ScreenAiContext f16549M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ InterfaceC4422v0 f16550Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ InterfaceC4077z f16551X;

    /* JADX INFO: renamed from: e */
    public int f16552e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f16553f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PipelineDelegate f16554s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$getPipelinesAsStream$1$job$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$getPipelinesAsStream$1$job$1$1", m18691f = "PipelineDelegate.kt", m18692l = {98}, m18693m = "invokeSuspend", m18694v = 1)
    final class C26181 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ PipelineDelegate f16555H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ ScreenAiOption f16556L;

        /* JADX INFO: renamed from: M */
        public final /* synthetic */ InterfaceC4077z f16557M;

        /* JADX INFO: renamed from: e */
        public int f16558e;

        /* JADX INFO: renamed from: f */
        public /* synthetic */ Object f16559f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ InterfaceC4422v0 f16560s;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$getPipelinesAsStream$1$job$1$1$1, reason: invalid class name */
        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        final class AnonymousClass1<T> implements InterfaceC4390k {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PipelineDelegate f16561a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ScreenAiOption f16562b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC4077z f16563c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ CoroutineScope f16564d;

            public AnonymousClass1(PipelineDelegate pipelineDelegate, ScreenAiOption screenAiOption, InterfaceC4077z interfaceC4077z, CoroutineScope coroutineScope) {
                this.f16561a = pipelineDelegate;
                this.f16562b = screenAiOption;
                this.f16563c = interfaceC4077z;
                this.f16564d = coroutineScope;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p131ey.InterfaceC4390k
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object mo2071h(Snapshot snapshot, Continuation continuation) {
                PipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1 pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1;
                if (continuation instanceof PipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1) {
                    pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1 = (PipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1) continuation;
                    int i11 = pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1.f16565H;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1.f16565H = i11 - Integer.MIN_VALUE;
                    } else {
                        pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1 = new PipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1(this, continuation);
                    }
                } else {
                    pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1 = new PipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1(this, continuation);
                }
                Object obj = pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1.f16567f;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1.f16565H;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f16561a.f16516c.mo6511c("[" + this.f16562b.f16502a + "] flow send - " + snapshot, new Object[0]);
                    pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1.f16566e = snapshot;
                    pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1.f16565H = 1;
                    if (((AbstractC4065n) this.f16563c).f20954d.mo11474k(snapshot, pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    snapshot = pipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1.f16566e;
                    AbstractC11267qe.m20542b(obj);
                }
                if (snapshot.f16639b.m7864a()) {
                    AbstractC0878d0.m2368j(this.f16564d, null);
                }
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26181(InterfaceC4422v0 interfaceC4422v0, PipelineDelegate pipelineDelegate, ScreenAiOption screenAiOption, InterfaceC4077z interfaceC4077z, Continuation continuation) {
            super(2, continuation);
            this.f16560s = interfaceC4422v0;
            this.f16555H = pipelineDelegate;
            this.f16556L = screenAiOption;
            this.f16557M = interfaceC4077z;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C26181 c26181 = new C26181(this.f16560s, this.f16555H, this.f16556L, this.f16557M, continuation);
            c26181.f16559f = obj;
            return c26181;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C26181) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.f16559f;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f16558e;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f16555H, this.f16556L, this.f16557M, coroutineScope);
                this.f16559f = null;
                this.f16558e = 1;
                if (this.f16560s.mo2086c(anonymousClass1, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            throw new C0436e0(6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineDelegate$getPipelinesAsStream$1$job$1(PipelineDelegate pipelineDelegate, Bitmap bitmap, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext, InterfaceC4422v0 interfaceC4422v0, InterfaceC4077z interfaceC4077z, Continuation continuation) {
        super(2, continuation);
        this.f16554s = pipelineDelegate;
        this.f16547H = bitmap;
        this.f16548L = screenAiOption;
        this.f16549M = screenAiContext;
        this.f16550Q = interfaceC4422v0;
        this.f16551X = interfaceC4077z;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        PipelineDelegate$getPipelinesAsStream$1$job$1 pipelineDelegate$getPipelinesAsStream$1$job$1 = new PipelineDelegate$getPipelinesAsStream$1$job$1(this.f16554s, this.f16547H, this.f16548L, this.f16549M, this.f16550Q, this.f16551X, continuation);
        pipelineDelegate$getPipelinesAsStream$1$job$1.f16553f = obj;
        return pipelineDelegate$getPipelinesAsStream$1$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PipelineDelegate$getPipelinesAsStream$1$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.f16553f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f16552e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            InterfaceC4077z interfaceC4077z = this.f16551X;
            InterfaceC4422v0 interfaceC4422v0 = this.f16550Q;
            PipelineDelegate pipelineDelegate = this.f16554s;
            AbstractC0878d0.m2345C(coroutineScope, null, null, new C26181(interfaceC4422v0, pipelineDelegate, this.f16548L, interfaceC4077z, null), 3);
            this.f16553f = null;
            this.f16552e = 1;
            if (PipelineDelegate.m7852c(pipelineDelegate, this.f16547H, this.f16548L, this.f16549M, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
