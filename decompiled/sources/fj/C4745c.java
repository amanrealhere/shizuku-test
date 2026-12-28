package fj;

import android.R;
import android.content.Context;
import android.os.Message;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow$onFloatingViewTouchListener$1;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController$handlePinRequest$onUiActionListener$1;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController$getPinResizeHoverListener$1;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: fj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4745c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23109a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FloatingWindow f23110b;

    public /* synthetic */ C4745c(FloatingWindow floatingWindow, int i11) {
        this.f23109a = i11;
        this.f23110b = floatingWindow;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f23109a;
        Unit unit = Unit.f28134a;
        FloatingWindow floatingWindow = this.f23110b;
        switch (i11) {
            case 0:
                Context context = floatingWindow.f13539a;
                FloatingWindow$onFloatingViewTouchListener$1 floatingWindow$onFloatingViewTouchListener$1 = floatingWindow.f13536B;
                ThumbnailView thumbnailView = new ThumbnailView(context);
                thumbnailView.setFloatingViewOnTouchListener(floatingWindow$onFloatingViewTouchListener$1);
                thumbnailView.thumbImageView.setImageDrawable(null);
                thumbnailView.thumbImageView.invalidate();
                thumbnailView.setWindowColor(R.color.transparent);
                thumbnailView.setVisibility(0);
                return thumbnailView;
            case 1:
                PinHoverController pinHoverController = floatingWindow.f13552n;
                AbstractC6405j.m14275c(pinHoverController);
                pinHoverController.m6959a(false);
                floatingWindow.m6949e().getThumbImageContainerView().setVisibility(0);
                floatingWindow.f13547i.setVisibility(8);
                return unit;
            case 2:
                int i12 = FloatingWindow.f13534E;
                Message message = new Message();
                message.what = 1001;
                floatingWindow.f13535A.sendMessage(message);
                PinData pinData = floatingWindow.f13541c;
                PinScreenController$handlePinRequest$onUiActionListener$1 pinScreenController$handlePinRequest$onUiActionListener$1 = pinData.f13779l;
                String uniqueId = pinData.f13777j;
                pinScreenController$handlePinRequest$onUiActionListener$1.getClass();
                AbstractC6405j.m14278f(uniqueId, "uniqueId");
                pinScreenController$handlePinRequest$onUiActionListener$1.f13610a.f13605e.invoke();
                ThumbnailView thumbnailViewM6949e = floatingWindow.m6949e();
                PinUiController$getPinResizeHoverListener$1 pinUiController$getPinResizeHoverListener$1 = floatingWindow.f13558t;
                if (pinUiController$getPinResizeHoverListener$1 != null) {
                    thumbnailViewM6949e.setOnHoverListener(pinUiController$getPinResizeHoverListener$1);
                    return unit;
                }
                AbstractC6405j.m14283k("pinResizeHoverListener");
                throw null;
            default:
                int i13 = FloatingWindow.f13534E;
                Message message2 = new Message();
                message2.what = 1001;
                floatingWindow.f13535A.sendMessage(message2);
                return unit;
        }
    }
}
