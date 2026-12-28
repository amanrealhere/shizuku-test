package com.samsung.android.app.smartcapture.aiassist.view;

import com.samsung.android.app.smartcapture.aiassist.controller.event.ActivityEvent;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4371d1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController$startBackgroundAnimation$1$1$1", m18691f = "OverlayViewController.kt", m18692l = {HeicXMPComposer.HEIC_SEF_XMP_PADDING}, m18693m = "invokeSuspend", m18694v = 1)
final class OverlayViewController$startBackgroundAnimation$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12748e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ OverlayViewController f12749f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayViewController$startBackgroundAnimation$1$1$1(OverlayViewController overlayViewController, Continuation continuation) {
        super(2, continuation);
        this.f12749f = overlayViewController;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new OverlayViewController$startBackgroundAnimation$1$1$1(this.f12749f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OverlayViewController$startBackgroundAnimation$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12748e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4371d1 c4371d1 = this.f12749f.f12744j;
            ActivityEvent.FinishAnimation finishAnimation = new ActivityEvent.FinishAnimation();
            this.f12748e = 1;
            if (c4371d1.mo2071h(finishAnimation, this) == enumC9174a) {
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
