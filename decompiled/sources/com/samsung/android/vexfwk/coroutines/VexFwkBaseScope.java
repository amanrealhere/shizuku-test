package com.samsung.android.vexfwk.coroutines;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\r2\u0018\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\u000bj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/vexfwk/coroutines/VexFwkBaseScope;", "", "Lkotlinx/coroutines/Job;", "rootJob", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlinx/coroutines/CoroutineScope;", "get", "()Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function1;", "", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "invokeOnComplete", "(Lkotlin/jvm/functions/Function1;)V", Contract.COMMAND_ID_CANCEL, "()V", ExtensionConst.VALUE_SCS_OP_CLOSE, "cancelAndClose", "Lkotlinx/coroutines/Job;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkBaseScope {
    private static final String TAG = AbstractC6416u.f28156a.mo14287b(VexFwkBaseScope.class).mo14268k();
    private final CoroutineScope coroutineScope;
    private final Job rootJob;

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.coroutines.VexFwkBaseScope$cancel$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.coroutines.VexFwkBaseScope$cancel$1", m18691f = "VexFwkBaseScope.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C31931 extends AbstractC9534h implements Function2 {
        int label;

        public C31931(Continuation<? super C31931> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VexFwkBaseScope.this.new C31931(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkBaseScope.this.rootJob.mo2419e(null);
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31931) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.coroutines.VexFwkBaseScope$close$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.coroutines.VexFwkBaseScope$close$1", m18691f = "VexFwkBaseScope.kt", m18692l = {38}, m18693m = "invokeSuspend")
    public static final class C31941 extends AbstractC9534h implements Function2 {
        Object L$0;
        int label;

        public C31941(Continuation<? super C31941> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VexFwkBaseScope.this.new C31941(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                it = VexFwkBaseScope.this.rootJob.getChildren().iterator();
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            while (it.hasNext()) {
                Job job = (Job) it.next();
                this.L$0 = it;
                this.label = 1;
                if (job.mo2426l(this) == enumC9174a) {
                    return enumC9174a;
                }
            }
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31941) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public VexFwkBaseScope(Job rootJob, CoroutineContext coroutineContext) {
        AbstractC6405j.m14278f(rootJob, "rootJob");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.rootJob = rootJob;
        this.coroutineScope = AbstractC0878d0.m2361c(coroutineContext.mo2091j(rootJob));
    }

    public final void cancel() throws Throwable {
        AbstractC0878d0.m2349G(C8703g.f36530a, new C31931(null));
    }

    public final void cancelAndClose() throws Throwable {
        cancel();
        close();
    }

    public void close() throws Throwable {
        AbstractC0878d0.m2349G(C8703g.f36530a, new C31941(null));
    }

    /* JADX INFO: renamed from: get, reason: from getter */
    public final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final void invokeOnComplete(Function1 handler) {
        AbstractC6405j.m14278f(handler, "handler");
        this.rootJob.mo2405J(handler);
    }
}
