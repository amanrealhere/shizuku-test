package com.samsung.android.app.smartcapture.smartselect.view;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.baseutil.view.CustomToast;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.RectangleSelectableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.aspectratio.SelectableAspectRatioTextController;
import java.util.ArrayList;
import p039c.RunnableC1247i;
import p323nk.RunnableC7560g;

/* JADX INFO: loaded from: classes.dex */
public class RectangleSelectableCropView extends SelectableCropView {

    /* JADX INFO: renamed from: z2 */
    public static final /* synthetic */ int f16255z2 = 0;

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: i */
    public final void mo7783i() {
        SelectableAspectRatioTextController selectableAspectRatioTextController = new SelectableAspectRatioTextController(getContext());
        this.f16317w2 = selectableAspectRatioTextController;
        selectableAspectRatioTextController.mo6213c(this);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: j */
    public final boolean mo7768j(View view, MotionEvent motionEvent) {
        Context context = getContext();
        boolean z9 = false;
        z9 = false;
        final int i11 = 1;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) != 1) {
            int x2 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            Handler handler = this.f16315u2;
            if (action == 2) {
                if ((this.f16310q2 || this.f16311r2) && !this.f16313s2) {
                    Point pointM7794d = m7794d(new Point(x2, y6));
                    x2 = pointM7794d.x;
                    y6 = pointM7794d.y;
                }
                Rect rect = this.f16299e;
                rect.right = x2;
                rect.bottom = y6;
                setCurrentDragPosition(new Point(x2, y6));
                m7795f();
                RunnableC7560g runnableC7560g = this.f16316v2;
                handler.removeCallbacks(runnableC7560g);
                handler.post(runnableC7560g);
                return false;
            }
            if (motionEvent.getAction() == 0) {
                Log.m6501a("RectangleSelectableCropView", "onSelectableAreaViewTouch() MotionEvent.ACTION_DOWN");
                this.f16314t2 = true;
                setExcludeSystemGestureRectsAsWindowBounds(context);
                if (this.f16312s.getVisibility() == 0) {
                    m7798m();
                    m7796g();
                }
                Rect rect2 = this.f16299e;
                rect2.left = x2;
                rect2.top = y6;
                setDragStartPos(new Point(x2, y6));
                context.sendBroadcast(new Intent("com.samsung.android.video.VIDEOPLAYER_PAUSE"));
                Log.m6501a("RectangleSelectableCropView", "context.sendBroadcast : VIDEOPLAYER_PAUSE");
                this.f16310q2 = NavigationBarUtils.m6737c(context);
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver != null && Settings.Global.getInt(contentResolver, "task_bar", 0) == 1) {
                    z9 = true;
                }
                this.f16311r2 = z9;
                this.f16313s2 = NavigationBarUtils.m6739e(context);
                this.f16146c.mo6523d(2);
                this.f16146c.mo6527h(x2, y6);
                this.f16317w2.mo6217g();
                return true;
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                Log.m6501a("RectangleSelectableCropView", "onSelectableAreaViewTouch() MotionEvent.ACTION_UP");
                ViewHelper.m6764k(this, new ArrayList());
                setSelectableAreaContainerTouchEvent(false);
                this.f16146c.mo6528i();
                this.f16317w2.mo6218h();
                this.f16299e.sort();
                if (this.f16299e.width() < this.f16305l2 || this.f16299e.height() < this.f16306m2) {
                    CustomToast.m6728a(this.f16294L, getResources().getString(R.string.toast_min_area), 0);
                    Point pointM6342u = DeviceUtils.m6342u(context);
                    this.f16299e.set(pointM6342u.x, pointM6342u.y, 0, 0);
                    Handler handler2 = new Handler();
                    final int i12 = z9 ? 1 : 0;
                    handler2.postDelayed(new Runnable(this) { // from class: nk.e

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ RectangleSelectableCropView f31654b;

                        {
                            this.f31654b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i13 = i12;
                            RectangleSelectableCropView rectangleSelectableCropView = this.f31654b;
                            switch (i13) {
                                case 0:
                                    int i14 = RectangleSelectableCropView.f16255z2;
                                    rectangleSelectableCropView.mo7767c();
                                    rectangleSelectableCropView.m7799n();
                                    break;
                                default:
                                    int i15 = RectangleSelectableCropView.f16255z2;
                                    CropViewSelectListener cropViewSelectListener = rectangleSelectableCropView.f16298d;
                                    Rect rect3 = rectangleSelectableCropView.f16299e;
                                    cropViewSelectListener.mo7636a(rect3, CropView.m7754a(rect3), rectangleSelectableCropView.getResources().getInteger(R.integer.gif_down_scale_high_rate));
                                    break;
                            }
                        }
                    }, NavigationBarUtils.m6738d(getContext()) ? 2000L : 0L);
                    return false;
                }
                setHovered(false);
                setEnabled(false);
                this.f16310q2 = false;
                this.f16313s2 = false;
                handler.postDelayed(new Runnable(this) { // from class: nk.e

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ RectangleSelectableCropView f31654b;

                    {
                        this.f31654b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i13 = i11;
                        RectangleSelectableCropView rectangleSelectableCropView = this.f31654b;
                        switch (i13) {
                            case 0:
                                int i14 = RectangleSelectableCropView.f16255z2;
                                rectangleSelectableCropView.mo7767c();
                                rectangleSelectableCropView.m7799n();
                                break;
                            default:
                                int i15 = RectangleSelectableCropView.f16255z2;
                                CropViewSelectListener cropViewSelectListener = rectangleSelectableCropView.f16298d;
                                Rect rect3 = rectangleSelectableCropView.f16299e;
                                cropViewSelectListener.mo7636a(rect3, CropView.m7754a(rect3), rectangleSelectableCropView.getResources().getInteger(R.integer.gif_down_scale_high_rate));
                                break;
                        }
                    }
                }, 100L);
                this.f16295M.m6693e();
                SmartCaptureSamsungAnalyticsUtils.m6196b("300", "3003", DeviceUtils.m6277B(context).getPackageName());
                return false;
            }
        }
        return false;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: l */
    public final void mo7769l(View view, int i11) {
        this.f16315u2.postDelayed(new RunnableC1247i(this, R.drawable.airview_pointer_rectangle, view, 6), 2L);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f16297V1 == null || this.f16296Q == null) {
            return;
        }
        super.onDraw(canvas);
        Point point = new Point(this.f16297V1);
        Point point2 = new Point(this.f16296Q);
        int i11 = this.f16304k2;
        point.offset(i11, i11);
        int i12 = this.f16304k2;
        point2.offset(i12, i12);
        Paint paint = this.f16303j2;
        RectF rectF = new RectF(point.x, point.y, point2.x, point2.y);
        rectF.sort();
        canvas.drawRect(rectF, paint);
        Point point3 = this.f16297V1;
        Point point4 = this.f16296Q;
        Paint paint2 = this.f16302i2;
        RectF rectF2 = new RectF(point3.x, point3.y, point4.x, point4.y);
        rectF2.sort();
        canvas.drawRect(rectF2, paint2);
        MagnifierViewController magnifierViewController = this.f16146c;
        Point point5 = this.f16296Q;
        magnifierViewController.mo6530k(point5.x, point5.y);
    }
}
