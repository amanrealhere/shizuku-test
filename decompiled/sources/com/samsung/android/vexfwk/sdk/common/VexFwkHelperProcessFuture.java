package com.samsung.android.vexfwk.sdk.common;

import af.C0254l;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSession;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import my.C7414b;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 0*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u000201B\u0083\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012N\u0010\n\u001aJ\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005j$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005\u0012\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJj\u0010\u0015\u001a\\\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012L\u0012J\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005j$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00050\u0010H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0004¢\u0006\u0004\b!\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\\\u0010\n\u001aJ\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005j$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R0\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u001a\u0010,\u001a\u00020+8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00062"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcessFuture;", "T", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lkotlin/coroutines/Continuation;", "", "", "processInitializer", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "sessionSupplier", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Pair;", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcessFuture$Task;", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "buildProcess", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "task", "executeTask", "(Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcessFuture$Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "()V", "execute", "", "mayInterruptIfRunning", Contract.COMMAND_ID_CANCEL, "(Z)Z", "finalize", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/jvm/functions/Function2;", "Lkotlinx/coroutines/sync/Mutex;", "taskMutex", "Lkotlinx/coroutines/sync/Mutex;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcessTask;", "currentTask", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcessTask;", "previousTask", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "onCompletedCallback", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "getOnCompletedCallback", "()Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "Companion", "Task", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHelperProcessFuture<T> extends VexFwkHelperBaseFuture<T> {
    private static final String TAG = "VexFwkHelperProcessFuture";
    private final CoroutineScope coroutineScope;
    private VexFwkHelperProcessTask currentTask;
    private final VexFwkHelperBaseFuture.OnCompletedCallback onCompletedCallback;
    private VexFwkHelperProcessTask previousTask;
    private final Function2 processInitializer;
    private final Function2 sessionSupplier;
    private final Mutex taskMutex;

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001Bó\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012R\u0010\b\u001aN\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j&\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012F\u0010\u000b\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t\u0012F\u0010\r\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012Rc\u0010\b\u001aN\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j&\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015RW\u0010\u000b\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018RW\u0010\r\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcessFuture$Task;", "", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "usecase", "Lkotlin/Function3;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "Lkotlin/coroutines/Continuation;", "", "onRequestSetup", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "onRequestProgressed", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "onRequestCompleted", "<init>", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "getUsecase", "()Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "Lkotlin/jvm/functions/Function3;", "getOnRequestSetup", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function2;", "getOnRequestProgressed", "()Lkotlin/jvm/functions/Function2;", "getOnRequestCompleted", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Task {
        private final Function2 onRequestCompleted;
        private final Function2 onRequestProgressed;
        private final Function3 onRequestSetup;
        private final VexFwkUsecase usecase;

        public Task(VexFwkUsecase usecase, Function3 onRequestSetup, Function2 function2, Function2 function3) {
            AbstractC6405j.m14278f(usecase, "usecase");
            AbstractC6405j.m14278f(onRequestSetup, "onRequestSetup");
            this.usecase = usecase;
            this.onRequestSetup = onRequestSetup;
            this.onRequestProgressed = function2;
            this.onRequestCompleted = function3;
        }

        public final Function2 getOnRequestCompleted() {
            return this.onRequestCompleted;
        }

        public final Function2 getOnRequestProgressed() {
            return this.onRequestProgressed;
        }

        public final Function3 getOnRequestSetup() {
            return this.onRequestSetup;
        }

        public final VexFwkUsecase getUsecase() {
            return this.usecase;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture$buildProcess$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture", m18691f = "VexFwkHelperProcessFuture.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER, 49}, m18693m = "buildProcess")
    public static final class C32191 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperProcessFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32191(VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture, Continuation<? super C32191> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperProcessFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.buildProcess(this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture$cancel$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture$cancel$1", m18691f = "VexFwkHelperProcessFuture.kt", m18692l = {167}, m18693m = "invokeSuspend")
    public static final class C32201 extends AbstractC9534h implements Function2 {
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VexFwkHelperProcessFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32201(VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture, Continuation<? super C32201> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperProcessFuture;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C32201(this.this$0, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture;
            Unit unit;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Mutex mutex2 = ((VexFwkHelperProcessFuture) this.this$0).taskMutex;
                VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture2 = this.this$0;
                this.L$0 = mutex2;
                this.L$1 = vexFwkHelperProcessFuture2;
                this.label = 1;
                if (mutex2.mo14314a(this) == enumC9174a) {
                    return enumC9174a;
                }
                mutex = mutex2;
                vexFwkHelperProcessFuture = vexFwkHelperProcessFuture2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vexFwkHelperProcessFuture = (VexFwkHelperProcessFuture) this.L$1;
                mutex = (Mutex) this.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            try {
                VexFwkHelperProcessTask vexFwkHelperProcessTask = ((VexFwkHelperProcessFuture) vexFwkHelperProcessFuture).currentTask;
                if (vexFwkHelperProcessTask != null) {
                    vexFwkHelperProcessTask.cancel();
                    unit = Unit.f28134a;
                } else {
                    unit = null;
                }
                return unit;
            } finally {
                mutex.mo14315d(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C32201) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture$execute$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture", m18691f = "VexFwkHelperProcessFuture.kt", m18692l = {115, 119, 128}, m18693m = "execute")
    public static final class C32211 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperProcessFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32211(VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture, Continuation<? super C32211> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperProcessFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.execute(this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture$executeTask$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture", m18691f = "VexFwkHelperProcessFuture.kt", m18692l = {80, 167, Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER, 178, 111}, m18693m = "executeTask")
    public static final class C32221 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperProcessFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32221(VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture, Continuation<? super C32221> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperProcessFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.executeTask(null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture$release$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture$release$1", m18691f = "VexFwkHelperProcessFuture.kt", m18692l = {167}, m18693m = "invokeSuspend")
    public static final class C32231 extends AbstractC9534h implements Function2 {
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VexFwkHelperProcessFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32231(VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture, Continuation<? super C32231> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperProcessFuture;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C32231(this.this$0, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Mutex mutex2 = ((VexFwkHelperProcessFuture) this.this$0).taskMutex;
                VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture2 = this.this$0;
                this.L$0 = mutex2;
                this.L$1 = vexFwkHelperProcessFuture2;
                this.label = 1;
                if (mutex2.mo14314a(this) == enumC9174a) {
                    return enumC9174a;
                }
                mutex = mutex2;
                vexFwkHelperProcessFuture = vexFwkHelperProcessFuture2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vexFwkHelperProcessFuture = (VexFwkHelperProcessFuture) this.L$1;
                mutex = (Mutex) this.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            try {
                VexFwkHelperProcessTask vexFwkHelperProcessTask = ((VexFwkHelperProcessFuture) vexFwkHelperProcessFuture).currentTask;
                if (vexFwkHelperProcessTask != null) {
                    vexFwkHelperProcessTask.close();
                }
                ((VexFwkHelperProcessFuture) vexFwkHelperProcessFuture).currentTask = null;
                VexFwkHelperProcessTask vexFwkHelperProcessTask2 = ((VexFwkHelperProcessFuture) vexFwkHelperProcessFuture).previousTask;
                if (vexFwkHelperProcessTask2 != null) {
                    vexFwkHelperProcessTask2.close();
                }
                ((VexFwkHelperProcessFuture) vexFwkHelperProcessFuture).previousTask = null;
                return Unit.f28134a;
            } finally {
                mutex.mo14315d(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C32231) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkHelperProcessFuture(CoroutineScope coroutineScope, Function2 processInitializer, Function2 sessionSupplier) {
        super(coroutineScope);
        AbstractC6405j.m14278f(coroutineScope, "coroutineScope");
        AbstractC6405j.m14278f(processInitializer, "processInitializer");
        AbstractC6405j.m14278f(sessionSupplier, "sessionSupplier");
        this.coroutineScope = coroutineScope;
        this.processInitializer = processInitializer;
        this.sessionSupplier = sessionSupplier;
        this.taskMutex = new C7414b();
        this.onCompletedCallback = new C0254l(18, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b7 -> B:29:0x00b9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object buildProcess(kotlin.coroutines.Continuation<? super kotlin.Pair> r15) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture.buildProcess(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:60:0x0112 A[PHI: r4 r8
      0x0112: PHI (r4v6 com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessTask) = 
      (r4v5 com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessTask)
      (r4v14 com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessTask)
     binds: [B:58:0x010f, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r8v4 com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture<T>) = 
      (r8v3 com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture<T>)
      (r8v7 com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture<T>)
     binds: [B:58:0x010f, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0123  */
    /* JADX WARN: Code duplicated, block: B:66:0x0128 A[Catch: all -> 0x012c, TryCatch #5 {all -> 0x012c, blocks: (B:64:0x0124, B:66:0x0128, B:69:0x012e), top: B:94:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0146, code lost:
    
        if (r4.processRequest(r2) == r3) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeTask(Task task, Continuation<? super Unit> continuation) {
        C32221 c32221;
        Task task2;
        Object objM20541a;
        Object objM20541a2;
        VexFwkHelperProcessTask vexFwkHelperProcessTask;
        VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture;
        Mutex mutex;
        VexFwkHelperProcessTask vexFwkHelperProcessTask2;
        VexFwkSessionRequest request;
        Mutex mutex2;
        VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture2;
        VexFwkHelperProcessTask vexFwkHelperProcessTask3;
        VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture3 = this;
        if (continuation instanceof C32221) {
            c32221 = (C32221) continuation;
            int i11 = c32221.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c32221.label = i11 - Integer.MIN_VALUE;
            } else {
                c32221 = new C32221(vexFwkHelperProcessFuture3, continuation);
            }
        } else {
            c32221 = new C32221(vexFwkHelperProcessFuture3, continuation);
        }
        Object objInvoke = c32221.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c32221.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInvoke);
            try {
                Function2 function2 = vexFwkHelperProcessFuture3.sessionSupplier;
                VexFwkUsecase usecase = task.getUsecase();
                c32221.L$0 = vexFwkHelperProcessFuture3;
                task2 = task;
                try {
                    c32221.L$1 = task2;
                    c32221.label = 1;
                    objInvoke = function2.invoke(usecase, c32221);
                    if (objInvoke != enumC9174a) {
                        objM20541a = (VexFwkSession) objInvoke;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objM20541a = AbstractC11267qe.m20541a(th);
                }
            } catch (Throwable th3) {
                th = th3;
                task2 = task;
                objM20541a = AbstractC11267qe.m20541a(th);
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            Task task3 = (Task) c32221.L$1;
            VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture4 = (VexFwkHelperProcessFuture) c32221.L$0;
            try {
                AbstractC11267qe.m20542b(objInvoke);
                task2 = task3;
                vexFwkHelperProcessFuture3 = vexFwkHelperProcessFuture4;
                objM20541a = (VexFwkSession) objInvoke;
            } catch (Throwable th4) {
                th = th4;
                task2 = task3;
                vexFwkHelperProcessFuture3 = vexFwkHelperProcessFuture4;
                objM20541a = AbstractC11267qe.m20541a(th);
            }
        } else {
            if (i12 == 2) {
                mutex = (Mutex) c32221.L$2;
                vexFwkHelperProcessTask = (VexFwkHelperProcessTask) c32221.L$1;
                vexFwkHelperProcessFuture = (VexFwkHelperProcessFuture) c32221.L$0;
                AbstractC11267qe.m20542b(objInvoke);
                try {
                    vexFwkHelperProcessFuture.previousTask = vexFwkHelperProcessFuture.currentTask;
                    vexFwkHelperProcessFuture.currentTask = vexFwkHelperProcessTask;
                    mutex.mo14315d(null);
                    AbstractC0878d0.m2374p(c32221.getContext());
                    vexFwkHelperProcessTask2 = vexFwkHelperProcessFuture.previousTask;
                    if (vexFwkHelperProcessTask2 != null) {
                        request = vexFwkHelperProcessTask2.getRequest();
                    } else {
                        request = null;
                    }
                    c32221.L$0 = vexFwkHelperProcessFuture;
                    c32221.L$1 = vexFwkHelperProcessTask;
                    c32221.L$2 = null;
                    c32221.label = 3;
                    if (vexFwkHelperProcessTask.setupRequest(request, c32221) != enumC9174a) {
                        mutex2 = vexFwkHelperProcessFuture.taskMutex;
                        c32221.L$0 = vexFwkHelperProcessFuture;
                        c32221.L$1 = vexFwkHelperProcessTask;
                        c32221.L$2 = mutex2;
                        c32221.label = 4;
                        if (mutex2.mo14314a(c32221) != enumC9174a) {
                            vexFwkHelperProcessFuture2 = vexFwkHelperProcessFuture;
                            vexFwkHelperProcessTask3 = vexFwkHelperProcessFuture2.previousTask;
                            if (vexFwkHelperProcessTask3 != null) {
                                vexFwkHelperProcessTask3.close();
                            }
                            vexFwkHelperProcessFuture2.previousTask = null;
                            mutex2.mo14315d(null);
                            AbstractC0878d0.m2374p(c32221.getContext());
                            c32221.L$0 = null;
                            c32221.L$1 = null;
                            c32221.L$2 = null;
                            c32221.label = 5;
                        }
                    }
                    return enumC9174a;
                } catch (Throwable th5) {
                    mutex.mo14315d(null);
                    throw th5;
                }
            }
            if (i12 == 3) {
                VexFwkHelperProcessTask vexFwkHelperProcessTask4 = (VexFwkHelperProcessTask) c32221.L$1;
                VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture5 = (VexFwkHelperProcessFuture) c32221.L$0;
                AbstractC11267qe.m20542b(objInvoke);
                vexFwkHelperProcessFuture = vexFwkHelperProcessFuture5;
                vexFwkHelperProcessTask = vexFwkHelperProcessTask4;
                mutex2 = vexFwkHelperProcessFuture.taskMutex;
                c32221.L$0 = vexFwkHelperProcessFuture;
                c32221.L$1 = vexFwkHelperProcessTask;
                c32221.L$2 = mutex2;
                c32221.label = 4;
                if (mutex2.mo14314a(c32221) != enumC9174a) {
                    vexFwkHelperProcessFuture2 = vexFwkHelperProcessFuture;
                    vexFwkHelperProcessTask3 = vexFwkHelperProcessFuture2.previousTask;
                    if (vexFwkHelperProcessTask3 != null) {
                        vexFwkHelperProcessTask3.close();
                    }
                    vexFwkHelperProcessFuture2.previousTask = null;
                    mutex2.mo14315d(null);
                    AbstractC0878d0.m2374p(c32221.getContext());
                    c32221.L$0 = null;
                    c32221.L$1 = null;
                    c32221.L$2 = null;
                    c32221.label = 5;
                }
                return enumC9174a;
            }
            if (i12 == 4) {
                mutex2 = (Mutex) c32221.L$2;
                vexFwkHelperProcessTask = (VexFwkHelperProcessTask) c32221.L$1;
                vexFwkHelperProcessFuture2 = (VexFwkHelperProcessFuture) c32221.L$0;
                AbstractC11267qe.m20542b(objInvoke);
                try {
                    vexFwkHelperProcessTask3 = vexFwkHelperProcessFuture2.previousTask;
                    if (vexFwkHelperProcessTask3 != null) {
                        vexFwkHelperProcessTask3.close();
                    }
                    vexFwkHelperProcessFuture2.previousTask = null;
                    mutex2.mo14315d(null);
                    AbstractC0878d0.m2374p(c32221.getContext());
                    c32221.L$0 = null;
                    c32221.L$1 = null;
                    c32221.L$2 = null;
                    c32221.label = 5;
                } catch (Throwable th6) {
                    mutex2.mo14315d(null);
                    throw th6;
                }
            } else {
                if (i12 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(objInvoke);
            }
        }
        return Unit.f28134a;
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            throw new IllegalStateException("Failed to get session from supplier.", thM14262a);
        }
        try {
            objM20541a2 = new VexFwkHelperProcessTask((VexFwkSession) objM20541a, task2.getOnRequestSetup(), task2.getOnRequestProgressed(), task2.getOnRequestCompleted(), vexFwkHelperProcessFuture3.coroutineScope);
        } catch (Throwable th7) {
            objM20541a2 = AbstractC11267qe.m20541a(th7);
        }
        Throwable thM14262a2 = Result.m14262a(objM20541a2);
        if (thM14262a2 != null) {
            throw new IllegalStateException("Failed to create task.", thM14262a2);
        }
        vexFwkHelperProcessTask = (VexFwkHelperProcessTask) objM20541a2;
        Mutex mutex3 = vexFwkHelperProcessFuture3.taskMutex;
        c32221.L$0 = vexFwkHelperProcessFuture3;
        c32221.L$1 = vexFwkHelperProcessTask;
        c32221.L$2 = mutex3;
        c32221.label = 2;
        if (mutex3.mo14314a(c32221) != enumC9174a) {
            vexFwkHelperProcessFuture = vexFwkHelperProcessFuture3;
            mutex = mutex3;
            vexFwkHelperProcessFuture.previousTask = vexFwkHelperProcessFuture.currentTask;
            vexFwkHelperProcessFuture.currentTask = vexFwkHelperProcessTask;
            mutex.mo14315d(null);
            AbstractC0878d0.m2374p(c32221.getContext());
            vexFwkHelperProcessTask2 = vexFwkHelperProcessFuture.previousTask;
            if (vexFwkHelperProcessTask2 != null) {
                request = vexFwkHelperProcessTask2.getRequest();
            } else {
                request = null;
            }
            c32221.L$0 = vexFwkHelperProcessFuture;
            c32221.L$1 = vexFwkHelperProcessTask;
            c32221.L$2 = null;
            c32221.label = 3;
            if (vexFwkHelperProcessTask.setupRequest(request, c32221) != enumC9174a) {
                mutex2 = vexFwkHelperProcessFuture.taskMutex;
                c32221.L$0 = vexFwkHelperProcessFuture;
                c32221.L$1 = vexFwkHelperProcessTask;
                c32221.L$2 = mutex2;
                c32221.label = 4;
                if (mutex2.mo14314a(c32221) != enumC9174a) {
                    vexFwkHelperProcessFuture2 = vexFwkHelperProcessFuture;
                    vexFwkHelperProcessTask3 = vexFwkHelperProcessFuture2.previousTask;
                    if (vexFwkHelperProcessTask3 != null) {
                        vexFwkHelperProcessTask3.close();
                    }
                    vexFwkHelperProcessFuture2.previousTask = null;
                    mutex2.mo14315d(null);
                    AbstractC0878d0.m2374p(c32221.getContext());
                    c32221.L$0 = null;
                    c32221.L$1 = null;
                    c32221.L$2 = null;
                    c32221.label = 5;
                }
            }
        }
        return enumC9174a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCompletedCallback$lambda$0(VexFwkHelperProcessFuture this$0) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        this$0.release();
    }

    private final void release() throws Throwable {
        AbstractC0878d0.m2349G(C8703g.f36530a, new C32231(this, null));
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture, com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) throws Throwable {
        Log.i(TAG, "canceling process future... mayInterruptIfRunning=" + mayInterruptIfRunning);
        boolean zCancel = super.cancel(false);
        AbstractC0878d0.m2349G(C8703g.f36530a, new C32201(this, null));
        return zCancel;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[LOOP:0: B:23:0x006c->B:42:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r8 == r1) goto L35;
     */
    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(Continuation<? super T> continuation) {
        C32211 c32211;
        VexFwkHelperProcessFuture<T> vexFwkHelperProcessFuture;
        Iterator<T> it;
        Function2 function2;
        VexFwkHelperProcessTask vexFwkHelperProcessTask;
        Result resultM22729getResultxLWZpok;
        Object objInvoke;
        Task task;
        if (continuation instanceof C32211) {
            c32211 = (C32211) continuation;
            int i11 = c32211.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c32211.label = i11 - Integer.MIN_VALUE;
            } else {
                c32211 = new C32211(this, continuation);
            }
        } else {
            c32211 = new C32211(this, continuation);
        }
        Object objBuildProcess = c32211.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c32211.label;
        if (i12 != 0) {
            if (i12 == 1) {
                this = (VexFwkHelperProcessFuture) c32211.L$0;
                AbstractC11267qe.m20542b(objBuildProcess);
            } else {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objBuildProcess);
                    return objBuildProcess;
                }
                it = (Iterator) c32211.L$2;
                function2 = (Function2) c32211.L$1;
                vexFwkHelperProcessFuture = (VexFwkHelperProcessFuture) c32211.L$0;
                AbstractC11267qe.m20542b(objBuildProcess);
            }
            while (it.hasNext()) {
                task = (Task) it.next();
                AbstractC0878d0.m2374p(c32211.getContext());
                c32211.L$0 = vexFwkHelperProcessFuture;
                c32211.L$1 = function2;
                c32211.L$2 = it;
                c32211.label = 2;
                if (vexFwkHelperProcessFuture.executeTask(task, c32211) == enumC9174a) {
                    return enumC9174a;
                }
            }
            AbstractC0878d0.m2374p(c32211.getContext());
            vexFwkHelperProcessTask = vexFwkHelperProcessFuture.currentTask;
            if (vexFwkHelperProcessTask != null) {
                resultM22729getResultxLWZpok = vexFwkHelperProcessTask.getResult();
            } else {
                resultM22729getResultxLWZpok = null;
            }
            if (resultM22729getResultxLWZpok != null) {
                throw new IllegalStateException("currentTask.result should not be null after all tasks are executed.");
            }
            Result result = new Result(resultM22729getResultxLWZpok.f28133a);
            c32211.L$0 = null;
            c32211.L$1 = null;
            c32211.L$2 = null;
            c32211.label = 3;
            objInvoke = function2.invoke(result, c32211);
            if (objInvoke == enumC9174a) {
                return enumC9174a;
            }
            return objInvoke;
        }
        AbstractC11267qe.m20542b(objBuildProcess);
        c32211.L$0 = this;
        c32211.label = 1;
        objBuildProcess = buildProcess(c32211);
        Pair pair = (Pair) objBuildProcess;
        List list = (List) pair.f28131a;
        Function2 function3 = (Function2) pair.f28132b;
        vexFwkHelperProcessFuture = this;
        it = list.iterator();
        function2 = function3;
        while (it.hasNext()) {
            task = (Task) it.next();
            AbstractC0878d0.m2374p(c32211.getContext());
            c32211.L$0 = vexFwkHelperProcessFuture;
            c32211.L$1 = function2;
            c32211.L$2 = it;
            c32211.label = 2;
            if (vexFwkHelperProcessFuture.executeTask(task, c32211) == enumC9174a) {
                return enumC9174a;
            }
        }
        AbstractC0878d0.m2374p(c32211.getContext());
        vexFwkHelperProcessTask = vexFwkHelperProcessFuture.currentTask;
        if (vexFwkHelperProcessTask != null) {
            resultM22729getResultxLWZpok = vexFwkHelperProcessTask.getResult();
        } else {
            resultM22729getResultxLWZpok = null;
        }
        if (resultM22729getResultxLWZpok != null) {
            throw new IllegalStateException("currentTask.result should not be null after all tasks are executed.");
        }
        Result result2 = new Result(resultM22729getResultxLWZpok.f28133a);
        c32211.L$0 = null;
        c32211.L$1 = null;
        c32211.L$2 = null;
        c32211.label = 3;
        objInvoke = function2.invoke(result2, c32211);
        if (objInvoke == enumC9174a) {
            return enumC9174a;
        }
        return objInvoke;
    }

    public final void finalize() throws Throwable {
        release();
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture
    public VexFwkHelperBaseFuture.OnCompletedCallback getOnCompletedCallback() {
        return this.onCompletedCallback;
    }
}
