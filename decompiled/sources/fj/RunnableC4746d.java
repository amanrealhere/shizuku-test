package fj;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow;
import com.samsung.android.app.smartcapture.pinscreen.controller.GuideTourHelper;
import com.samsung.android.app.smartcapture.pinscreen.util.OnGuidePopVisibilityChangeListener;
import com.samsung.android.app.smartcapture.pinscreen.view.PinGuideTourLayout;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p264kj.ViewOnTouchListenerC6363a;

/* JADX INFO: renamed from: fj.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4746d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23111a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FloatingWindow f23112b;

    public /* synthetic */ RunnableC4746d(FloatingWindow floatingWindow, int i11) {
        this.f23111a = i11;
        this.f23112b = floatingWindow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f23111a;
        FloatingWindow floatingWindow = this.f23112b;
        switch (i11) {
            case 0:
                floatingWindow.f13540b.addContentView(floatingWindow.m6949e(), new ViewGroup.LayoutParams(-1, -1));
                return;
            default:
                int dimensionPixelSize = floatingWindow.f13543e.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
                int width = floatingWindow.m6949e().getThumbImageContainerView().getWidth();
                int i12 = floatingWindow.m6948d().x + width + floatingWindow.f13559u;
                int height = floatingWindow.m6949e().getThumbImageContainerView().getHeight() + floatingWindow.m6948d().y + dimensionPixelSize;
                OnGuidePopVisibilityChangeListener onGuidePopVisibilityChangeListener = floatingWindow.f13556r;
                if (onGuidePopVisibilityChangeListener == null) {
                    AbstractC6405j.m14283k("onGuidePopVisibilityChangeListener");
                    throw null;
                }
                Point point = new Point(i12, height);
                GuideTourHelper guideTourHelper = (GuideTourHelper) onGuidePopVisibilityChangeListener;
                PinGuideTourLayout pinGuideTourLayout = guideTourHelper.f13570c;
                boolean z9 = guideTourHelper.f13568a.getSharedPreferences("pin_guided_tour_popup", 0).getBoolean("doNotShowAgainPopup", false);
                guideTourHelper.f13569b.mo6511c(AbstractC0073a.m164p("shouldShowGuidedTourPopup doNotShowAgain: ", z9), new Object[0]);
                if (z9) {
                    return;
                }
                pinGuideTourLayout.m7003a();
                pinGuideTourLayout.f13852c.mo6511c("initGuidePopUpView", new Object[0]);
                Context context = pinGuideTourLayout.f13850a;
                Object systemService = context.getSystemService("layout_inflater");
                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                pinGuideTourLayout.f13854e = ((LayoutInflater) systemService).inflate(R.layout.pin_guide_layout, (ViewGroup) null);
                Window window = pinGuideTourLayout.f13851b;
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.flags |= 16;
                attributes.setTitle("SmartSelect/PinGuide");
                window.addContentView(pinGuideTourLayout.f13854e, attributes);
                View view = pinGuideTourLayout.f13854e;
                AbstractC6405j.m14275c(view);
                ViewStub viewStub = (ViewStub) view.findViewById(R.id.pin_guide_stub);
                if (viewStub != null) {
                    pinGuideTourLayout.f13853d = viewStub.inflate();
                }
                View view2 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view2);
                view2.setOnTouchListener(new ViewOnTouchListenerC6363a(0));
                Point pointM6332p = DeviceUtils.m6332p(context, context.getDisplay());
                Resources resources = context.getResources();
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.pin_guided_tour_popup_min_width);
                int integer = (resources.getInteger(R.integer.scroll_capture_guide_popup_percent) * pointM6332p.x) / 100;
                View view3 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view3);
                TextView textView = (TextView) view3.findViewById(R.id.pin_guided_tour_popup_content_text);
                float f11 = Settings.System.getFloat(context.getContentResolver(), "font_scale", 1.0f);
                float dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.pin_guided_tour_popup_content_text_size);
                if (f11 > 1.2f) {
                    textView.setTextSize(0, (dimensionPixelSize3 * 1.2f) / f11);
                } else {
                    textView.setTextSize(0, dimensionPixelSize3);
                }
                View view4 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view4);
                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                textView.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), 0);
                int measuredWidth = textView.getMeasuredWidth();
                if (measuredWidth < dimensionPixelSize2) {
                    layoutParams.width = dimensionPixelSize2;
                } else {
                    layoutParams.width = (int) Math.min(measuredWidth, integer);
                }
                View view5 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view5);
                view5.setLayoutParams(layoutParams);
                boolean zM6311e0 = DeviceUtils.m6311e0(context);
                if (width < resources.getDimensionPixelSize(R.dimen.pin_guided_tour_popup_side_bubble_width)) {
                    View view6 = pinGuideTourLayout.f13853d;
                    AbstractC6405j.m14275c(view6);
                    view6.findViewById(R.id.pin_guided_tour_popup_side_bubble).getLayoutParams().width = zM6311e0 ? layoutParams.width - (width / 2) : width / 2;
                }
                int i13 = -resources.getDimensionPixelSize(R.dimen.pin_ui_floating_right_margin);
                if (!zM6311e0) {
                    int dimensionPixelSize4 = pointM6332p.x - resources.getDimensionPixelSize(R.dimen.pin_ui_floating_right_margin);
                    int i14 = point.x;
                    i13 = i14 < dimensionPixelSize4 ? i14 - layoutParams.width : dimensionPixelSize4 - layoutParams.width;
                }
                int dimensionPixelSize5 = (resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height) + point.y) - resources.getDimensionPixelSize(R.dimen.pin_ui_floating_top_margin);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                View view7 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view7);
                view7.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                View view8 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view8);
                int measuredHeight = view8.getMeasuredHeight();
                int iM6735a = (NavigationBarUtils.m6737c(context) && !NavigationBarUtils.m6739e(context) && NavigationBarUtils.m6736b(context) == 0) ? NavigationBarUtils.m6735a(context) : 0;
                int i15 = dimensionPixelSize5 + measuredHeight;
                int i16 = pointM6332p.y;
                if (i15 > i16 - iM6735a) {
                    dimensionPixelSize5 = (i16 - measuredHeight) - iM6735a;
                }
                View view9 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view9);
                view9.setX(i13);
                View view10 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view10);
                view10.setY(dimensionPixelSize5);
                View view11 = pinGuideTourLayout.f13853d;
                AbstractC6405j.m14275c(view11);
                view11.setVisibility(0);
                return;
        }
    }
}
