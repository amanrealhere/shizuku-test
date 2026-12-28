package com.samsung.android.app.sdk.deepsky.textextraction.capsule;

import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import cy.C3583d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl$addActionCapsule$1$1", m18691f = "CapsuleHelperImpl.kt", m18692l = {158, 159}, m18693m = "invokeSuspend")
public final class CapsuleHelperImpl$addActionCapsule$1$1 extends AbstractC9534h implements Function2 {
    int label;
    final /* synthetic */ CapsuleHelperImpl this$0;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl$addActionCapsule$1$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl$addActionCapsule$1$1$1", m18691f = "CapsuleHelperImpl.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C21641 extends AbstractC9534h implements Function2 {
        int label;
        final /* synthetic */ CapsuleHelperImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21641(CapsuleHelperImpl capsuleHelperImpl, Continuation<? super C21641> continuation) {
            super(2, continuation);
            this.this$0 = capsuleHelperImpl;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21641(this.this$0, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            LibLogger.m5344i("CapsuleHelper", "inflating action capsule");
            this.this$0.invalidateCapsuleLayout();
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21641) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleHelperImpl$addActionCapsule$1$1(CapsuleHelperImpl capsuleHelperImpl, Continuation<? super CapsuleHelperImpl$addActionCapsule$1$1> continuation) {
        super(2, continuation);
        this.this$0 = capsuleHelperImpl;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleHelperImpl$addActionCapsule$1$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (p021ay.AbstractC0878d0.m2355M(r6, r1, r5) == r0) goto L17;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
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
        Job job = this.this$0.drawingJob;
        if (job != null) {
            this.label = 1;
            if (AbstractC0878d0.m2370l(job, this) != enumC9174a) {
            }
        }
        return enumC9174a;
        C6237f c6237f = AbstractC0899k0.f3948a;
        C3583d c3583d = AbstractC5528m.f25392a;
        C21641 c21641 = new C21641(this.this$0, null);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleHelperImpl$addActionCapsule$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
