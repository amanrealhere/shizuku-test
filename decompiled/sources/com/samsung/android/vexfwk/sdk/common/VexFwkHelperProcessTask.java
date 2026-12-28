package com.samsung.android.vexfwk.sdk.common;

import android.util.Log;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.vexfwk.VexFwkStatus;
import com.samsung.android.vexfwk.extensions.CoroutinesKt;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkResultCode;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSession;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionPartialResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p028b5.C1029k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u00012Bû\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012R\u0010\b\u001aN\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j&\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012F\u0010\u000b\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t\u0012F\u0010\r\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cRc\u0010\b\u001aN\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j&\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fRW\u0010\u000b\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"RW\u0010\r\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010'\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcessTask;", "", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "session", "Lkotlin/Function3;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "Lkotlin/coroutines/Continuation;", "", "onRequestSetup", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "onRequestProgressed", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "onRequestCompleted", "Lkotlinx/coroutines/CoroutineScope;", "taskScope", "<init>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/CoroutineScope;)V", "oldRequest", "setupRequest", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processRequest", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Contract.COMMAND_ID_CANCEL, "()V", ExtensionConst.VALUE_SCS_OP_CLOSE, "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "getSession", "()Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "Lkotlin/jvm/functions/Function3;", "getOnRequestSetup", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function2;", "getOnRequestProgressed", "()Lkotlin/jvm/functions/Function2;", "getOnRequestCompleted", "Lkotlinx/coroutines/CoroutineScope;", "getTaskScope", "()Lkotlinx/coroutines/CoroutineScope;", "request", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "getRequest", "()Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "Lkotlin/Result;", "result", "Lkotlin/Result;", "getResult-xLWZpok", "()Lkotlin/Result;", "setResult", "(Lkotlin/Result;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHelperProcessTask {
    private static final String TAG = "VexFwkHelperProcessTask";
    private final Function2 onRequestCompleted;
    private final Function2 onRequestProgressed;
    private final Function3 onRequestSetup;
    private final VexFwkSessionRequest request;
    private Result result;
    private final VexFwkSession session;
    private final CoroutineScope taskScope;

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VexFwkResultCode.values().length];
            try {
                iArr[VexFwkResultCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VexFwkHelperProcessTask(VexFwkSession session, Function3 onRequestSetup, Function2 function2, Function2 function3, CoroutineScope taskScope) {
        AbstractC6405j.m14278f(session, "session");
        AbstractC6405j.m14278f(onRequestSetup, "onRequestSetup");
        AbstractC6405j.m14278f(taskScope, "taskScope");
        this.session = session;
        this.onRequestSetup = onRequestSetup;
        this.onRequestProgressed = function2;
        this.onRequestCompleted = function3;
        this.taskScope = taskScope;
        VexFwkSessionRequest vexFwkSessionRequest = new VexFwkSessionRequest();
        this.request = vexFwkSessionRequest;
        if (function2 == null && function3 == null) {
            return;
        }
        vexFwkSessionRequest.setCallback(new IVexFwkSessionCallback() { // from class: com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessTask.1
            @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
            public void onRequestCompleted(VexFwkSessionTotalResult totalResult) {
                AbstractC6405j.m14278f(totalResult, "totalResult");
                Function2 onRequestCompleted = VexFwkHelperProcessTask.this.getOnRequestCompleted();
                if (onRequestCompleted != null) {
                    CoroutinesKt.asyncAndAwait(VexFwkHelperProcessTask.this.getTaskScope(), new VexFwkHelperProcessTask$1$onRequestCompleted$1$1(onRequestCompleted, totalResult, null));
                }
            }

            @Override // com.samsung.android.vexfwk.sdk.common.runtime.IVexFwkSessionCallback
            public void onRequestProgressed(VexFwkSessionPartialResult partialResult) {
                AbstractC6405j.m14278f(partialResult, "partialResult");
                Function2 onRequestProgressed = VexFwkHelperProcessTask.this.getOnRequestProgressed();
                if (onRequestProgressed != null) {
                    CoroutinesKt.asyncAndAwait(VexFwkHelperProcessTask.this.getTaskScope(), new VexFwkHelperProcessTask$1$onRequestProgressed$1$1(onRequestProgressed, partialResult, null));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer processRequest$lambda$0() {
        Log.i(TAG, "No result status in metadata. defaulting to OK.");
        return Integer.valueOf(VexFwkStatus.C3192OK.INSTANCE.getCode());
    }

    public final void cancel() {
        this.session.cancelRequest(this.request);
    }

    public final void close() {
        this.request.close();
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

    public final VexFwkSessionRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: getResult-xLWZpok, reason: not valid java name and from getter */
    public final Result getResult() {
        return this.result;
    }

    public final VexFwkSession getSession() {
        return this.session;
    }

    public final CoroutineScope getTaskScope() {
        return this.taskScope;
    }

    public final Object processRequest(Continuation<? super Unit> continuation) {
        Object objM20541a;
        VexFwkResultCode vexFwkResultCodeProcessRequest = this.session.processRequest(this.request);
        if (WhenMappings.$EnumSwitchMapping$0[vexFwkResultCodeProcessRequest.ordinal()] == 1) {
            AbstractC0878d0.m2374p(continuation.getContext());
            VexFwkSessionTotalResult totalResult = this.request.getTotalResult();
            VexFwkStatus vexFwkStatusFromCode = VexFwkStatus.INSTANCE.fromCode(((Number) totalResult.getResultMetadata().getOrElse(VexFwkMetadataKey.RESULT_STATUS.INSTANCE, new C1029k(22))).intValue());
            objM20541a = totalResult;
            if (!(vexFwkStatusFromCode instanceof VexFwkStatus.C3192OK)) {
                if (!(vexFwkStatusFromCode instanceof VexFwkStatus.ERR)) {
                    throw new C0436e0(7);
                }
                objM20541a = AbstractC11267qe.m20541a(new RuntimeException("Failed to process request. status=" + vexFwkStatusFromCode));
            }
        } else {
            objM20541a = AbstractC11267qe.m20541a(new RuntimeException("Failed to process request. result code=" + vexFwkResultCodeProcessRequest));
        }
        this.result = new Result(objM20541a);
        return Unit.f28134a;
    }

    public final void setResult(Result result) {
        this.result = result;
    }

    public final Object setupRequest(VexFwkSessionRequest vexFwkSessionRequest, Continuation<? super Unit> continuation) {
        AbstractC0878d0.m2374p(continuation.getContext());
        Object objInvoke = this.onRequestSetup.invoke(vexFwkSessionRequest, this.request, continuation);
        return objInvoke == EnumC9174a.COROUTINE_SUSPENDED ? objInvoke : Unit.f28134a;
    }
}
