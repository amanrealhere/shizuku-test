package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import androidx.appcompat.widget.SeslProgressBar;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import p527wj.RunnableC11458c;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Landroidx/appcompat/widget/SeslProgressBar;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController$setTranslateLoadingVisible$1", m18691f = "CapsuleController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class CapsuleController$setTranslateLoadingVisible$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ CapsuleController f10801e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f10802f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleController$setTranslateLoadingVisible$1(CapsuleController capsuleController, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f10801e = capsuleController;
        this.f10802f = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new CapsuleController$setTranslateLoadingVisible$1(this.f10801e, this.f10802f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CapsuleController$setTranslateLoadingVisible$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        CapsuleController capsuleController = this.f10801e;
        OverlayViewController overlayViewController = capsuleController.f10771b;
        SeslProgressBar seslProgressBar = (SeslProgressBar) capsuleController.f10773d.findViewById(R.id.progress_translate);
        if (seslProgressBar == null) {
            return null;
        }
        boolean z9 = this.f10802f;
        seslProgressBar.setVisibility(z9 ? 0 : 8);
        if (z9) {
            seslProgressBar.bringToFront();
            seslProgressBar.post(new RunnableC11458c(4, capsuleController, seslProgressBar));
            if (overlayViewController != null) {
                OverlayView overlayView = overlayViewController.f12735a;
                overlayView.f12717h2 = true;
                overlayView.f12718i2 = true;
                overlayView.invalidate();
                return seslProgressBar;
            }
        } else if (overlayViewController != null) {
            OverlayView overlayView2 = overlayViewController.f12735a;
            overlayView2.f12717h2 = false;
            overlayView2.f12718i2 = false;
            overlayView2.invalidate();
        }
        return seslProgressBar;
    }
}
