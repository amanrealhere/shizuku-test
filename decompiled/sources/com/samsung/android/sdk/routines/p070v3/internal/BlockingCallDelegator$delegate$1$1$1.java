package com.samsung.android.sdk.routines.p070v3.internal;

import android.os.Bundle;
import com.samsung.android.lib.episode.EpisodeConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Landroid/os/Bundle;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.sdk.routines.v3.internal.BlockingCallDelegator$delegate$1$1$1", m18691f = "BlockingCallDelegator.kt", m18692l = {EpisodeConstant.B_VERSION_CODE}, m18693m = "invokeSuspend")
public final class BlockingCallDelegator$delegate$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: a */
    public int f18051a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BlockingCallDelegator f18052b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f18053c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockingCallDelegator$delegate$1$1$1(BlockingCallDelegator blockingCallDelegator, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f18052b = blockingCallDelegator;
        this.f18053c = function1;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BlockingCallDelegator$delegate$1$1$1(this.f18052b, this.f18053c, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f18051a;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        Log.m8646i("BlockingCallDelegator", "delegate: START - wait 7 seconds for [" + this.f18052b.getTag() + ']');
        BlockingCallDelegator blockingCallDelegator = this.f18052b;
        Function1 function1 = this.f18053c;
        this.f18051a = 1;
        Object objAccess$getResultFromMethodCall = BlockingCallDelegator.access$getResultFromMethodCall(blockingCallDelegator, function1, this);
        return objAccess$getResultFromMethodCall == enumC9174a ? enumC9174a : objAccess$getResultFromMethodCall;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
        return ((BlockingCallDelegator$delegate$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
