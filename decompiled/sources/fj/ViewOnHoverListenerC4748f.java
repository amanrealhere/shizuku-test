package fj;

import android.provider.Settings;
import android.view.MotionEvent;
import android.view.View;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: fj.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnHoverListenerC4748f implements View.OnHoverListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23114a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23115b;

    public /* synthetic */ ViewOnHoverListenerC4748f(int i11, Object obj) {
        this.f23114a = i11;
        this.f23115b = obj;
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        int i11 = this.f23114a;
        Object obj = this.f23115b;
        switch (i11) {
            case 0:
                PinHoverController pinHoverController = (PinHoverController) obj;
                ThumbnailView thumbnailView = pinHoverController.f13573b;
                PinHoverController.HoverHandler hoverHandler = pinHoverController.f13579h;
                if (Settings.System.getInt(thumbnailView.getContext().getContentResolver(), "pen_hovering", 1) != 1) {
                    return false;
                }
                AbstractC6405j.m14275c(motionEvent);
                int action = motionEvent.getAction();
                if (action == 9) {
                    pinHoverController.f13581j = true;
                    hoverHandler.sendEmptyMessage(1);
                    AbstractC6405j.m14275c(view);
                    pinHoverController.m6961c(view, 20010);
                    return true;
                }
                if (action != 10) {
                    return true;
                }
                pinHoverController.f13581j = false;
                hoverHandler.sendEmptyMessage(2);
                AbstractC6405j.m14275c(view);
                pinHoverController.m6961c(view, 20001);
                return true;
            case 1:
                PinHoverController pinHoverController2 = (PinHoverController) obj;
                String str = PinHoverController.f13571r;
                AbstractC6405j.m14275c(motionEvent);
                int action2 = motionEvent.getAction();
                if (action2 == 9) {
                    pinHoverController2.f13581j = true;
                    pinHoverController2.f13579h.sendEmptyMessage(0);
                    AbstractC6405j.m14275c(view);
                    pinHoverController2.m6961c(view, 20010);
                } else if (action2 == 10) {
                    pinHoverController2.f13581j = false;
                    pinHoverController2.f13579h.sendEmptyMessage(2);
                    AbstractC6405j.m14275c(view);
                    pinHoverController2.m6961c(view, 20001);
                }
                return true;
            case 2:
                PinHoverController pinHoverController3 = (PinHoverController) obj;
                PinHoverController.HoverHandler hoverHandler2 = pinHoverController3.f13579h;
                String str2 = PinHoverController.f13571r;
                AbstractC6405j.m14275c(motionEvent);
                int action3 = motionEvent.getAction();
                if (action3 == 9) {
                    hoverHandler2.sendEmptyMessage(0);
                    AbstractC6405j.m14275c(view);
                    pinHoverController3.m6961c(view, 20010);
                } else if (action3 == 10) {
                    if (!pinHoverController3.f13581j) {
                        hoverHandler2.sendEmptyMessage(2);
                    }
                    AbstractC6405j.m14275c(view);
                    pinHoverController3.m6961c(view, 20001);
                }
                return true;
            default:
                ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) obj;
                boolean z9 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.getClass();
                int action4 = motionEvent.getAction();
                if (action4 == 7 || action4 == 9) {
                    screenWriterActivity.f15324f.m7556A(motionEvent);
                }
                return false;
        }
    }
}
