package com.samsung.android.sdk.routines.p070v3.internal;

import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.data.ActionResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0904m;
import p021ay.C0930u1;
import p021ay.InterfaceC0898k;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/BlockingCallDelegator;", "", "", "tag", "<init>", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lcom/samsung/android/sdk/routines/v3/internal/ResumeCallback;", "", "methodCall", "Landroid/os/Bundle;", "delegate", "(Lkotlin/jvm/functions/Function1;)Landroid/os/Bundle;", "a", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BlockingCallDelegator {
    public static final long ASYNC_RESPONSE_TIMEOUT = 7000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String tag;

    /* JADX INFO: renamed from: b */
    public boolean f18043b;

    /* JADX INFO: renamed from: c */
    public final long f18044c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0898k f18045d;

    /* JADX INFO: renamed from: e */
    public final BlockingCallDelegator$resumeCallback$1 f18046e;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/BlockingCallDelegator$Companion;", "", "", "ASYNC_RESPONSE_TIMEOUT", "J", "getASYNC_RESPONSE_TIMEOUT$annotations", "()V", "", "TAG", "Ljava/lang/String;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ void getASYNC_RESPONSE_TIMEOUT$annotations() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.BlockingCallDelegator$delegate$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Landroid/os/Bundle;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.sdk.routines.v3.internal.BlockingCallDelegator$delegate$1", m18691f = "BlockingCallDelegator.kt", m18692l = {31}, m18693m = "invokeSuspend")
    public static final class C29181 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: a */
        public int f18047a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f18048b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Function1 f18050d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29181(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.f18050d = function1;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C29181 c29181 = BlockingCallDelegator.this.new C29181(this.f18050d, continuation);
            c29181.f18048b = obj;
            return c29181;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Object objM20541a;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f18047a;
            try {
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    BlockingCallDelegator$delegate$1$1$1 blockingCallDelegator$delegate$1$1$1 = new BlockingCallDelegator$delegate$1$1$1(BlockingCallDelegator.this, this.f18050d, null);
                    this.f18047a = 1;
                    obj = AbstractC0878d0.m2356N(BlockingCallDelegator.ASYNC_RESPONSE_TIMEOUT, blockingCallDelegator$delegate$1$1$1, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                objM20541a = (Bundle) obj;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            BlockingCallDelegator blockingCallDelegator = BlockingCallDelegator.this;
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a == null || !(thM14262a instanceof C0930u1)) {
                AbstractC11267qe.m20542b(objM20541a);
                return objM20541a;
            }
            Log.m8644e("BlockingCallDelegator", "delegate: " + thM14262a.getMessage());
            return BlockingCallDelegator.access$getTimeoutBundle(blockingCallDelegator);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
            return ((C29181) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.samsung.android.sdk.routines.v3.internal.BlockingCallDelegator$resumeCallback$1] */
    public BlockingCallDelegator(String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        this.tag = tag;
        this.f18044c = System.currentTimeMillis();
        this.f18046e = new ResumeCallback() { // from class: com.samsung.android.sdk.routines.v3.internal.BlockingCallDelegator$resumeCallback$1
            /* JADX WARN: Code duplicated, block: B:11:0x0025  */
            @Override // com.samsung.android.sdk.routines.p070v3.internal.ResumeCallback
            public void resume(Bundle result) {
                boolean z9;
                AbstractC6405j.m14278f(result, "result");
                if (this.f18056a.f18045d == null) {
                    z9 = false;
                } else {
                    InterfaceC0898k interfaceC0898k = this.f18056a.f18045d;
                    if (interfaceC0898k == null) {
                        AbstractC6405j.m14283k("continuation");
                        throw null;
                    }
                    if (interfaceC0898k.mo2440a()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                if (this.f18056a.f18043b || !z9) {
                    Log.m8644e("BlockingCallDelegator", "resumeCallback: ignored - isResumed(" + this.f18056a.f18043b + "), continuationValid(" + z9 + ')');
                    return;
                }
                this.f18056a.f18043b = true;
                Log.m8646i("BlockingCallDelegator", "resumeCallback: success - (" + BlockingCallDelegator.access$duration(this.f18056a) + " msec)");
                InterfaceC0898k interfaceC0898k2 = this.f18056a.f18045d;
                if (interfaceC0898k2 != null) {
                    interfaceC0898k2.resumeWith(result);
                } else {
                    AbstractC6405j.m14283k("continuation");
                    throw null;
                }
            }
        };
    }

    public static final long access$duration(BlockingCallDelegator blockingCallDelegator) {
        blockingCallDelegator.getClass();
        return System.currentTimeMillis() - blockingCallDelegator.f18044c;
    }

    public static final Object access$getResultFromMethodCall(BlockingCallDelegator blockingCallDelegator, Function1 function1, Continuation continuation) {
        blockingCallDelegator.getClass();
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        blockingCallDelegator.f18045d = c0904m;
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new BlockingCallDelegator$getResultFromMethodCall$2$1(function1, blockingCallDelegator, null), 3);
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    public static final Bundle access$getTimeoutBundle(BlockingCallDelegator blockingCallDelegator) {
        blockingCallDelegator.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt(ExtraKey.RESULT_INT.getValue(), ActionResult.ResultCode.FAIL_TIMEOUT.value);
        return bundle;
    }

    public final Bundle delegate(Function1 methodCall) {
        AbstractC6405j.m14278f(methodCall, "methodCall");
        C6237f c6237f = AbstractC0899k0.f3948a;
        return (Bundle) AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C29181(methodCall, null));
    }

    public final String getTag() {
        return this.tag;
    }
}
