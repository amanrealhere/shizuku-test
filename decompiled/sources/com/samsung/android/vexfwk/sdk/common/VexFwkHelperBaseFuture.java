package com.samsung.android.vexfwk.sdk.common;

import android.util.Log;
import androidx.room.C0624a0;
import com.google.common.util.concurrent.AbstractFuture;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.C0884f0;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u0000 \u0014*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\r\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture;", "T", "Lcom/google/common/util/concurrent/AbstractFuture;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "job", "Lkotlinx/coroutines/Job;", "onCompletedCallback", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "getOnCompletedCallback", "()Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "execute", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "", Contract.COMMAND_ID_CANCEL, "", "mayInterruptIfRunning", "Companion", "OnCompletedCallback", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkHelperBaseFuture<T> extends AbstractFuture {
    private static final String TAG = "VexFwkHelperBaseFuture";
    private final Job job;
    private final OnCompletedCallback onCompletedCallback;

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bä\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "", "onCompleted", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnCompletedCallback {
        void onCompleted();
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture$cancel$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture$cancel$1", m18691f = "VexFwkHelperBaseFuture.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32111 extends AbstractC9534h implements Function2 {
        int label;
        final /* synthetic */ VexFwkHelperBaseFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32111(VexFwkHelperBaseFuture<T> vexFwkHelperBaseFuture, Continuation<? super C32111> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperBaseFuture;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C32111(this.this$0, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            ((VexFwkHelperBaseFuture) this.this$0).job.mo2419e(null);
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C32111) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public VexFwkHelperBaseFuture(CoroutineScope coroutineScope) {
        AbstractC6405j.m14278f(coroutineScope, "coroutineScope");
        C0884f0 c0884f0M2365g = AbstractC0878d0.m2365g(coroutineScope, null, CoroutineStart.LAZY, new VexFwkHelperBaseFuture$job$1(this, null), 1);
        this.job = c0884f0M2365g;
        c0884f0M2365g.mo2405J(new C0624a0(15, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(VexFwkHelperBaseFuture this$0, Throwable th2) {
        AbstractC6405j.m14278f(this$0, "this$0");
        OnCompletedCallback onCompletedCallback = this$0.getOnCompletedCallback();
        if (onCompletedCallback != null) {
            onCompletedCallback.onCompleted();
        }
        boolean zIsDone = this$0.isDone();
        Unit unit = Unit.f28134a;
        if (zIsDone) {
            return unit;
        }
        if (th2 != null) {
            Log.e(TAG, "Error occurred during executing future", th2);
            this$0.setException(th2);
            return unit;
        }
        Log.e(TAG, "Future is completed without any result");
        this$0.setException(new IllegalStateException("Future is completed without any result"));
        return unit;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        AbstractC0878d0.m2349G(C8703g.f36530a, new C32111(this, null));
        return super.cancel(mayInterruptIfRunning);
    }

    public abstract Object execute(Continuation<? super T> continuation);

    public OnCompletedCallback getOnCompletedCallback() {
        return this.onCompletedCallback;
    }

    public final void start() {
        this.job.start();
    }
}
