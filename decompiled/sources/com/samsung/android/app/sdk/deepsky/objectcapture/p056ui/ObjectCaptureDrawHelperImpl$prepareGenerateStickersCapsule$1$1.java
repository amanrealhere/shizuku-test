package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.app.Activity;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, m14256d2 = {"<anonymous>", "Landroid/net/Uri;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureDrawHelperImpl$prepareGenerateStickersCapsule$1$1", m18691f = "ObjectCaptureDrawHelperImpl.kt", m18692l = {1316}, m18693m = "invokeSuspend")
public final class ObjectCaptureDrawHelperImpl$prepareGenerateStickersCapsule$1$1 extends AbstractC9534h implements Function1 {
    final /* synthetic */ Activity $activity;
    int label;
    final /* synthetic */ ObjectCaptureDrawHelperImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCaptureDrawHelperImpl$prepareGenerateStickersCapsule$1$1(ObjectCaptureDrawHelperImpl objectCaptureDrawHelperImpl, Activity activity, Continuation<? super ObjectCaptureDrawHelperImpl$prepareGenerateStickersCapsule$1$1> continuation) {
        super(1, continuation);
        this.this$0 = objectCaptureDrawHelperImpl;
        this.$activity = activity;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ObjectCaptureDrawHelperImpl$prepareGenerateStickersCapsule$1$1(this.this$0, this.$activity, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        ObjectCaptureDrawHelperImpl objectCaptureDrawHelperImpl = this.this$0;
        Activity activity = this.$activity;
        this.label = 1;
        Object objCreateSourceImageUriForDesignStudio = objectCaptureDrawHelperImpl.createSourceImageUriForDesignStudio(activity, this);
        return objCreateSourceImageUriForDesignStudio == enumC9174a ? enumC9174a : objCreateSourceImageUriForDesignStudio;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Uri> continuation) {
        return ((ObjectCaptureDrawHelperImpl$prepareGenerateStickersCapsule$1$1) create(continuation)).invokeSuspend(Unit.f28134a);
    }
}
