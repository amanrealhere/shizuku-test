package com.samsung.android.app.smartcapture.smartselect.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.view.CustomToast;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.CroppingMatrix;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.LassoConstants;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.LassoPathUtil;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.PointerState;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.VideoPlayerController;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.Arrays;
import mh.RunnableC7272e;
import p039c.RunnableC1247i;

/* JADX INFO: loaded from: classes.dex */
public class LassoSelectableCropView extends SelectableCropView {

    /* JADX INFO: renamed from: v3 */
    public static final /* synthetic */ int f16203v3 = 0;

    /* JADX INFO: renamed from: A2 */
    public Point f16204A2;

    /* JADX INFO: renamed from: B2 */
    public ScreenshotCaptureSound f16205B2;

    /* JADX INFO: renamed from: C2 */
    public Point f16206C2;

    /* JADX INFO: renamed from: D2 */
    public VideoPlayerController f16207D2;

    /* JADX INFO: renamed from: E2 */
    public Display f16208E2;

    /* JADX INFO: renamed from: F2 */
    public int f16209F2;

    /* JADX INFO: renamed from: G2 */
    public Paint f16210G2;

    /* JADX INFO: renamed from: H2 */
    public Paint f16211H2;

    /* JADX INFO: renamed from: I2 */
    public Paint f16212I2;

    /* JADX INFO: renamed from: J2 */
    public ArrayList f16213J2;

    /* JADX INFO: renamed from: K2 */
    public MotionEvent.PointerCoords f16214K2;

    /* JADX INFO: renamed from: L2 */
    public int f16215L2;

    /* JADX INFO: renamed from: M2 */
    public int f16216M2;

    /* JADX INFO: renamed from: N2 */
    public int f16217N2;

    /* JADX INFO: renamed from: O2 */
    public int f16218O2;

    /* JADX INFO: renamed from: P2 */
    public int f16219P2;

    /* JADX INFO: renamed from: Q2 */
    public int f16220Q2;

    /* JADX INFO: renamed from: R2 */
    public int f16221R2;

    /* JADX INFO: renamed from: S2 */
    public int f16222S2;

    /* JADX INFO: renamed from: T2 */
    public int f16223T2;

    /* JADX INFO: renamed from: U2 */
    public int f16224U2;

    /* JADX INFO: renamed from: V2 */
    public int f16225V2;

    /* JADX INFO: renamed from: W2 */
    public boolean f16226W2;

    /* JADX INFO: renamed from: X2 */
    public int f16227X2;

    /* JADX INFO: renamed from: Y2 */
    public int f16228Y2;

    /* JADX INFO: renamed from: Z2 */
    public int f16229Z2;

    /* JADX INFO: renamed from: a3 */
    public CroppingMatrix f16230a3;

    /* JADX INFO: renamed from: b3 */
    public int f16231b3;

    /* JADX INFO: renamed from: c3 */
    public int f16232c3;

    /* JADX INFO: renamed from: d3 */
    public boolean f16233d3;

    /* JADX INFO: renamed from: e3 */
    public boolean f16234e3;

    /* JADX INFO: renamed from: f3 */
    public boolean f16235f3;

    /* JADX INFO: renamed from: g3 */
    public boolean f16236g3;

    /* JADX INFO: renamed from: h3 */
    public boolean f16237h3;

    /* JADX INFO: renamed from: i3 */
    public boolean f16238i3;

    /* JADX INFO: renamed from: j3 */
    public float f16239j3;

    /* JADX INFO: renamed from: k3 */
    public float f16240k3;

    /* JADX INFO: renamed from: l3 */
    public float f16241l3;

    /* JADX INFO: renamed from: m3 */
    public float f16242m3;

    /* JADX INFO: renamed from: n3 */
    public float f16243n3;

    /* JADX INFO: renamed from: o3 */
    public float f16244o3;

    /* JADX INFO: renamed from: p3 */
    public Path f16245p3;

    /* JADX INFO: renamed from: q3 */
    public Path f16246q3;

    /* JADX INFO: renamed from: r3 */
    public Path f16247r3;

    /* JADX INFO: renamed from: s3 */
    public Context f16248s3;

    /* JADX INFO: renamed from: t3 */
    public ArrayList f16249t3;

    /* JADX INFO: renamed from: u3 */
    public long f16250u3;

    /* JADX INFO: renamed from: z2 */
    public Handler f16251z2;

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: c */
    public final void mo7767c() {
        m7777v(this.f16213J2.size());
        super.mo7767c();
    }

    public ArrayList<Point> getPointList() {
        return this.f16249t3;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: j */
    public final boolean mo7768j(View view, MotionEvent motionEvent) {
        Point point = this.f16206C2;
        Context context = this.f16248s3;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 1) {
            return false;
        }
        boolean zM6301Z = DeviceUtils.m6301Z(context);
        int x2 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            Log.d("LassoSelectableCropView", "onTouchEvent :ACTION_DOWN");
            this.f16314t2 = true;
            if (this.f16312s.getVisibility() == 0) {
                m7798m();
                m7796g();
            }
            this.f16310q2 = NavigationBarUtils.m6737c(context);
            this.f16313s2 = NavigationBarUtils.m6739e(context);
            m7770o(motionEvent, zM6301Z);
            this.f16146c.mo6523d(3);
            this.f16146c.mo6527h(x2, y6);
            return true;
        }
        if (action == 1) {
            Log.d("LassoSelectableCropView", "onTouchEvent :ACTION_UP");
            this.f16146c.mo6528i();
            m7776u(motionEvent, zM6301Z, view);
            return true;
        }
        if (action == 2) {
            point.set((int) motionEvent.getX(), (int) motionEvent.getY());
            setCurrentDragPosition(point);
            setDragStartPos(point);
            return true;
        }
        if (action == 3) {
            Log.d("LassoSelectableCropView", "onTouchEvent :ACTION_CANCEL");
            this.f16310q2 = false;
            this.f16313s2 = false;
            m7770o(motionEvent, zM6301Z);
            this.f16146c.mo6528i();
            return true;
        }
        if (action == 5) {
            Log.d("LassoSelectableCropView", "onTouchEvent :ACTION_POINTER_DOWN");
            m7770o(motionEvent, zM6301Z);
            return true;
        }
        if (action != 6) {
            Log.d("LassoSelectableCropView", "onTouchEvent :default");
            return true;
        }
        Log.d("LassoSelectableCropView", "onTouchEvent :ACTION_POINTER_UP");
        m7776u(motionEvent, zM6301Z, view);
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: l */
    public final void mo7769l(View view, int i11) {
        this.f16315u2.postDelayed(new RunnableC1247i(this, R.drawable.airview_pointer_lasso, view, 6), 2L);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7770o(MotionEvent motionEvent, boolean z9) {
        int i11;
        if (z9) {
            Log.d("LassoSelectableCropView", "addSPenEvent : isKeyguardOn is true, GlanceView is false");
            return true;
        }
        this.f16207D2.f16379a = 0;
        synchronized (this.f16213J2) {
            try {
                int action = motionEvent.getAction();
                int size = this.f16213J2.size();
                if (motionEvent.getToolType(0) == 2 && action != 9 && action != 7 && action != 10) {
                    if (action == 0 || (action & ScoverState.TYPE_NFC_SMART_COVER) == 5) {
                        Log.d("LassoSelectableCropView", "addSPenEvent : addSPenEvent event down start");
                        m7779x();
                        int i12 = (65280 & action) >> 8;
                        if (action == 0) {
                            for (int i13 = 0; i13 < size; i13++) {
                                PointerState pointerState = (PointerState) this.f16213J2.get(i13);
                                pointerState.f16376c = 0;
                                pointerState.f16377d = false;
                            }
                            this.f16233d3 = true;
                            this.f16215L2 = 0;
                            this.f16216M2 = 0;
                            this.f16250u3 = System.currentTimeMillis();
                        }
                        int i14 = this.f16215L2 + 1;
                        this.f16215L2 = i14;
                        if (this.f16216M2 < i14) {
                            this.f16216M2 = i14;
                        }
                        int pointerId = motionEvent.getPointerId(i12);
                        while (size <= pointerId) {
                            this.f16213J2.add(new PointerState());
                            size++;
                        }
                        int i15 = this.f16217N2;
                        if (i15 < 0 || !((PointerState) this.f16213J2.get(i15)).f16377d) {
                            this.f16217N2 = pointerId;
                        }
                        PointerState pointerState2 = (PointerState) this.f16213J2.get(pointerId);
                        pointerState2.getClass();
                        pointerState2.f16377d = true;
                        this.f16207D2.f16379a = 1;
                        Log.i("VideoPlayerController", "call setBroadcastTypeAsPause()");
                    }
                    if (this.f16229Z2 < LassoConstants.f16373i) {
                        int pointerCount = motionEvent.getPointerCount();
                        int historySize = motionEvent.getHistorySize();
                        for (int i16 = 0; i16 < historySize; i16++) {
                            m7772q(motionEvent, pointerCount, i16, true);
                        }
                        m7772q(motionEvent, pointerCount, -1, false);
                        if (this.f16229Z2 >= LassoConstants.f16373i) {
                            CustomToast.m6728a(this.f16294L, this.f16248s3.getResources().getString(R.string.path_too_complicated), 0);
                            m7777v(size);
                            m7799n();
                            return false;
                        }
                    }
                }
                int i17 = size;
                if (this.f16237h3) {
                    Log.i("LassoSelectableCropView", "addSPenEvent : mDisplayRoateChanged is true");
                    this.f16235f3 = false;
                    this.f16237h3 = false;
                    m7777v(i17);
                }
                Log.d("LassoSelectableCropView", "MotionEvent, action = " + action);
                if ((action == 1 || (action & ScoverState.TYPE_NFC_SMART_COVER) == 6) && this.f16229Z2 < LassoConstants.f16373i) {
                    this.f16229Z2 = 0;
                    Log.i("LassoSelectableCropView", "addSPenEvent : release");
                    int size2 = this.f16213J2.size();
                    this.f16231b3 = ((int) (this.f16241l3 + this.f16243n3)) / 2;
                    this.f16232c3 = ((int) (this.f16242m3 + this.f16244o3)) / 2;
                    this.f16249t3.clear();
                    if (System.currentTimeMillis() - this.f16250u3 < LassoConstants.f16372h && !this.f16235f3) {
                        m7777v(i17);
                        return false;
                    }
                    for (int i18 = 0; i18 < size2; i18++) {
                        PointerState pointerState3 = (PointerState) this.f16213J2.get(i18);
                        int i19 = pointerState3.f16376c;
                        int i21 = 0;
                        while (i21 < i19) {
                            float f11 = pointerState3.f16374a[i21];
                            float f12 = pointerState3.f16375b[i21];
                            if (this.f16234e3) {
                                i11 = i19;
                                m7774s(this.f16239j3, this.f16240k3, f11, f12, this.f16219P2);
                                this.f16219P2++;
                                this.f16239j3 = f11;
                                this.f16240k3 = f12;
                            } else {
                                this.f16239j3 = f11;
                                this.f16240k3 = f12;
                                this.f16234e3 = true;
                                i11 = i19;
                            }
                            i21++;
                            i19 = i11;
                        }
                        int i22 = (int) this.f16239j3;
                        int i23 = (int) this.f16240k3;
                        int i24 = this.f16219P2;
                        int i25 = LassoConstants.f16366b + LassoConstants.f16367c;
                        if (this.f16236g3) {
                            int i26 = this.f16220Q2;
                            int i27 = i25 * LassoConstants.f16371g;
                            if (i26 - i27 <= i22 && i26 + i27 >= i22) {
                                int i28 = this.f16221R2;
                                if (i28 - i27 <= i23 && i27 + i28 >= i23) {
                                    this.f16235f3 = true;
                                    int i29 = this.f16223T2;
                                    int i31 = LassoConstants.f16369e;
                                    if (i29 == i31 || this.f16224U2 == i31) {
                                        this.f16224U2 = i24;
                                    } else {
                                        this.f16225V2 = i24;
                                    }
                                    this.f16218O2++;
                                }
                            }
                        }
                    }
                    int i32 = this.f16218O2;
                    if (i32 == 1 || i32 == 2) {
                        Log.i("LassoSelectableCropView", "addSPenEvent : mNumClosedCurves : " + this.f16218O2);
                        Log.i("LassoSelectableCropView", "addSPenEvent : mCropPointList size is " + this.f16249t3.size());
                        this.f16249t3.clear();
                        this.f16238i3 = m7773r(this.f16223T2, this.f16224U2);
                    }
                    if (!this.f16235f3) {
                        float fAbs = Math.abs(this.f16241l3 - this.f16243n3);
                        float f13 = LassoConstants.f16370f;
                        if (fAbs < f13 || Math.abs(this.f16242m3 - this.f16244o3) < f13) {
                            Log.i("LassoSelectableCropView", "so close pointer return");
                        }
                    }
                    if (!this.f16238i3) {
                        Log.i("LassoSelectableCropView", "addSPenEvent : mIsUsablePath is false and mIsUsableSecondPath is false");
                        this.f16235f3 = false;
                        Log.d("LassoSelectableCropView", "setPointGroupClear");
                        int i33 = LassoConstants.f16369e;
                        this.f16223T2 = i33;
                        this.f16224U2 = i33;
                        this.f16225V2 = i33;
                        this.f16218O2 = 0;
                        this.f16238i3 = true;
                    }
                    if (DeviceUtils.m6329n0(this.f16248s3, "isScreenCaptureEnabled") && !DeviceUtils.m6277B(this.f16248s3).getPackageName().equals("com.sec.android.app.videoplayer")) {
                        Log.d("LassoSelectableCropView", "Screen capture is not possible due to MDM!");
                        this.f16235f3 = false;
                        Log.d("LassoSelectableCropView", "setPointGroupClear");
                        int i34 = LassoConstants.f16369e;
                        this.f16223T2 = i34;
                        this.f16224U2 = i34;
                        this.f16225V2 = i34;
                        this.f16218O2 = 0;
                        this.f16238i3 = true;
                    }
                    Resources resources = this.f16248s3.getResources();
                    int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.penable_lasso_min_crop_size);
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.penable_lasso_min_crop_size);
                    Rect rectM7814a = LassoPathUtil.m7814a(this.f16238i3, this.f16245p3, this.f16246q3);
                    if (rectM7814a.width() >= dimensionPixelSize && rectM7814a.height() >= dimensionPixelSize2) {
                        if (!this.f16235f3) {
                            CustomToast.m6728a(this.f16294L, getResources().getString(R.string.toast_not_closed_shape), 0);
                            this.f16207D2.f16379a = 2;
                            Log.i("VideoPlayerController", "call setBroadcastTypeAsPlay()");
                            m7777v(i17);
                            m7799n();
                            return false;
                        }
                        Log.i("LassoSelectableCropView", "addSPenEvent : mIsClosedCurve is true");
                        this.f16205B2.m6693e();
                        this.f16235f3 = false;
                    }
                    CustomToast.m6728a(this.f16294L, this.f16248s3.getResources().getString(R.string.toast_min_area), 0);
                    this.f16207D2.f16379a = 2;
                    Log.i("VideoPlayerController", "call setBroadcastTypeAsPlay()");
                    m7777v(i17);
                    m7799n();
                    return false;
                }
                if (action == 1 && this.f16229Z2 > LassoConstants.f16373i) {
                    this.f16229Z2 = 0;
                    return false;
                }
                if (action == 3) {
                    Log.i("LassoSelectableCropView", "addSPenEvent : action_cancel");
                    m7777v(i17);
                    ((SmartClipMainService) getSmartSelectEnv()).m7628u();
                }
                if (action == 10) {
                    Log.d("LassoSelectableCropView", "addSPenEvent : action is MotionEvent.ACTION_HOVER_EXIT");
                    m7777v(i17);
                }
                postInvalidate();
                VideoPlayerController videoPlayerController = this.f16207D2;
                Context context = this.f16248s3;
                int i35 = videoPlayerController.f16379a;
                if (i35 == 1) {
                    context.sendBroadcast(new Intent("com.samsung.android.video.VIDEOPLAYER_PAUSE"));
                    Log.i("TAG", "mContext.sendBroadcast : VIDEOPLAYER_PAUSE");
                    return true;
                }
                if (i35 != 2) {
                    return true;
                }
                context.sendBroadcast(new Intent("com.samsung.android.video.VIDEOPLAYER_PLAY"));
                Log.i("TAG", "mContext.sendBroadcast : VIDEOPLAYER_PLAY");
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Log.d("LassoSelectableCropView", "onAttachedToWindow");
        new FrameLayout.LayoutParams(-2, -2).gravity = 17;
        super.onAttachedToWindow();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f11 = this.f16241l3;
        float f12 = LassoConstants.f16369e;
        if (f11 != f12) {
            float f13 = this.f16242m3;
            if (f13 != f12) {
                canvas.drawCircle(f11, f13, LassoConstants.f16366b, this.f16212I2);
            }
        }
        canvas.drawPath(new Path(this.f16247r3), this.f16211H2);
        canvas.drawPath(this.f16247r3, this.f16210G2);
        Point point = this.f16296Q;
        if (point != null) {
            this.f16146c.mo6530k(point.x, point.y);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m7771p(int i11, int i12) {
        int i13 = LassoConstants.f16369e;
        if (i11 == i13) {
            return false;
        }
        int i14 = LassoConstants.f16368d;
        if (i11 >= i12 - i14) {
            return false;
        }
        if (this.f16225V2 + i14 < i12) {
            this.f16235f3 = true;
            if (this.f16223T2 == i13 || this.f16224U2 == i13) {
                this.f16223T2 = i11;
                this.f16224U2 = i12;
                this.f16225V2 = i12;
            } else {
                this.f16225V2 = i12;
            }
            this.f16218O2++;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX INFO: renamed from: q */
    public final void m7772q(MotionEvent motionEvent, int i11, int i12, boolean z9) {
        float[] fArr;
        int length;
        int i13;
        float f11;
        float f12;
        int i14;
        ArrayList arrayList = this.f16213J2;
        for (int i15 = 0; i15 < i11; i15++) {
            int pointerId = motionEvent.getPointerId(i15);
            Point point = null;
            PointerState pointerState = this.f16233d3 ? (PointerState) arrayList.get(pointerId) : null;
            MotionEvent.PointerCoords pointerCoords = pointerState != null ? pointerState.f16378e : this.f16214K2;
            if (z9) {
                motionEvent.getHistoricalPointerCoords(i15, i12, pointerCoords);
            } else {
                motionEvent.getPointerCoords(i15, pointerCoords);
            }
            if ((this.f16310q2 || this.f16311r2) && !this.f16313s2) {
                Point pointM7794d = m7794d(new Point((int) pointerCoords.x, (int) pointerCoords.y));
                pointerCoords.x = pointM7794d.x;
                pointerCoords.y = pointM7794d.y;
            }
            if (pointerState != null) {
                PointerState pointerState2 = (PointerState) arrayList.get(pointerId);
                if (pointerState2 != null && (i14 = pointerState2.f16376c) > 0) {
                    point = new Point();
                    int i16 = i14 - 1;
                    point.x = (int) pointerState2.f16374a[i16];
                    point.y = (int) pointerState2.f16375b[i16];
                }
                if (point != null) {
                    int i17 = (int) pointerCoords.x;
                    int i18 = point.x;
                    int i19 = (int) pointerCoords.y;
                    int i21 = point.y;
                    if (Math.abs(i17 - i18) > 1 || Math.abs(i19 - i21) > 1) {
                        float f13 = pointerCoords.x;
                        float f14 = pointerCoords.y;
                        fArr = pointerState.f16374a;
                        length = fArr.length;
                        i13 = pointerState.f16376c;
                        if (i13 == length) {
                            int i22 = length * 2;
                            float[] fArr2 = new float[i22];
                            System.arraycopy(fArr, 0, fArr2, 0, i13);
                            pointerState.f16374a = fArr2;
                            float[] fArr3 = new float[i22];
                            System.arraycopy(pointerState.f16375b, 0, fArr3, 0, pointerState.f16376c);
                            pointerState.f16375b = fArr3;
                        }
                        float[] fArr4 = pointerState.f16374a;
                        int i23 = pointerState.f16376c;
                        fArr4[i23] = f13;
                        pointerState.f16375b[i23] = f14;
                        pointerState.f16376c = i23 + 1;
                        this.f16229Z2++;
                        f11 = this.f16241l3;
                        f12 = LassoConstants.f16369e;
                        if (f11 != f12 || this.f16242m3 == f12) {
                            float f15 = pointerCoords.x;
                            this.f16241l3 = f15;
                            float f16 = pointerCoords.y;
                            this.f16242m3 = f16;
                            this.f16243n3 = f15;
                            this.f16244o3 = f16;
                            this.f16247r3.reset();
                            this.f16247r3.moveTo(this.f16241l3, this.f16242m3);
                        }
                        Path path = this.f16247r3;
                        float f17 = this.f16243n3;
                        float f18 = this.f16244o3;
                        path.quadTo(f17, f18, (pointerCoords.x + f17) / 2.0f, (pointerCoords.y + f18) / 2.0f);
                        this.f16243n3 = pointerCoords.x;
                        this.f16244o3 = pointerCoords.y;
                    }
                } else {
                    float f19 = pointerCoords.x;
                    float f110 = pointerCoords.y;
                    fArr = pointerState.f16374a;
                    length = fArr.length;
                    i13 = pointerState.f16376c;
                    if (i13 == length) {
                        int i24 = length * 2;
                        float[] fArr5 = new float[i24];
                        System.arraycopy(fArr, 0, fArr5, 0, i13);
                        pointerState.f16374a = fArr5;
                        float[] fArr6 = new float[i24];
                        System.arraycopy(pointerState.f16375b, 0, fArr6, 0, pointerState.f16376c);
                        pointerState.f16375b = fArr6;
                    }
                    float[] fArr7 = pointerState.f16374a;
                    int i25 = pointerState.f16376c;
                    fArr7[i25] = f19;
                    pointerState.f16375b[i25] = f110;
                    pointerState.f16376c = i25 + 1;
                    this.f16229Z2++;
                    f11 = this.f16241l3;
                    f12 = LassoConstants.f16369e;
                    if (f11 != f12) {
                        float f111 = pointerCoords.x;
                        this.f16241l3 = f111;
                        float f112 = pointerCoords.y;
                        this.f16242m3 = f112;
                        this.f16243n3 = f111;
                        this.f16244o3 = f112;
                        this.f16247r3.reset();
                        this.f16247r3.moveTo(this.f16241l3, this.f16242m3);
                    } else {
                        float f113 = pointerCoords.x;
                        this.f16241l3 = f113;
                        float f114 = pointerCoords.y;
                        this.f16242m3 = f114;
                        this.f16243n3 = f113;
                        this.f16244o3 = f114;
                        this.f16247r3.reset();
                        this.f16247r3.moveTo(this.f16241l3, this.f16242m3);
                    }
                    Path path2 = this.f16247r3;
                    float f115 = this.f16243n3;
                    float f116 = this.f16244o3;
                    path2.quadTo(f115, f116, (pointerCoords.x + f115) / 2.0f, (pointerCoords.y + f116) / 2.0f);
                    this.f16243n3 = pointerCoords.x;
                    this.f16244o3 = pointerCoords.y;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m7773r(int i11, int i12) {
        int i13 = i11;
        int i14 = i12;
        Log.i("LassoSelectableCropView", "makePathForClosedCurve : isFirstCurve : true");
        Log.i("LassoSelectableCropView", "makePathForClosedCurve : intersectionPointPrev : " + i13 + ", intersectionPointLast " + i14);
        Path path = this.f16245p3;
        ArrayList arrayList = this.f16213J2;
        int size = arrayList.size();
        float f11 = 0.0f;
        float f12 = 0.0f;
        int i15 = 0;
        int i16 = 0;
        boolean z9 = true;
        while (i15 < size) {
            PointerState pointerState = (PointerState) arrayList.get(i15);
            int i17 = pointerState.f16376c;
            int i18 = 0;
            while (i18 < i17) {
                float f13 = pointerState.f16374a[i18];
                float f14 = pointerState.f16375b[i18];
                if (i13 <= i16 && i14 + 1 >= i16) {
                    if (z9) {
                        path.reset();
                        path.moveTo(f13, f14);
                        z9 = false;
                    } else {
                        path.quadTo(f11, f12, (f13 + f11) / 2.0f, (f14 + f12) / 2.0f);
                    }
                    Point point = new Point();
                    point.set((int) f13, (int) f14);
                    this.f16249t3.add(point);
                    f11 = f13;
                    f12 = f14;
                }
                i16++;
                i18++;
                i13 = i11;
                i14 = i12;
            }
            i15++;
            i13 = i11;
            i14 = i12;
        }
        RectF rectF = new RectF();
        path.computeBounds(rectF, false);
        float f15 = rectF.right - rectF.left;
        float f16 = LassoConstants.f16368d * 2;
        return f15 >= f16 || rectF.top - rectF.bottom >= f16;
    }

    /* JADX INFO: renamed from: s */
    public final void m7774s(float f11, float f12, float f13, float f14, int i11) {
        Point point = this.f16204A2;
        int i12 = this.f16220Q2;
        int i13 = LassoConstants.f16369e;
        if (i12 == i13 || this.f16221R2 == i13) {
            this.f16220Q2 = (int) f11;
            this.f16221R2 = (int) f12;
            this.f16245p3.reset();
            this.f16245p3.moveTo(f11, f12);
        }
        float f15 = (f13 + f11) / 2.0f;
        float f16 = (f14 + f12) / 2.0f;
        this.f16245p3.quadTo(f11, f12, f15, f16);
        Point point2 = new Point();
        point2.set((int) f15, (int) f16);
        int i14 = point.x;
        int i15 = point2.x;
        int i16 = point.y;
        int i17 = point2.y;
        if (Math.abs(i14 - i15) > 1 || Math.abs(i16 - i17) > 1) {
            this.f16249t3.add(point2);
            point.x = point2.x;
            point.y = point2.y;
        }
        if (f11 == f13 && f12 == f14) {
            return;
        }
        float f17 = f11 - f13 != 0.0f ? (f14 - f12) / (f13 - f11) : 0.0f;
        float f18 = f12 - (f11 * f17);
        if (f11 <= f13) {
            for (float f19 = f11; f19 <= f13; f19 += 1.0f) {
                m7775t(f19, f17, f18, i11, false);
            }
            return;
        }
        for (float f21 = f11; f21 >= f13; f21 -= 1.0f) {
            m7775t(f21, f17, f18, i11, true);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        m7777v(this.f16213J2.size());
        super.setVisibility(i11);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX INFO: renamed from: t */
    public final void m7775t(float f11, float f12, float f13, int i11, boolean z9) {
        int i12;
        int i13;
        int i14;
        int i15;
        float f14 = (f12 * f11) + f13;
        int i16 = (int) f11;
        int i17 = (int) f14;
        int iM7811a = LassoConstants.f16369e;
        int i18 = 1;
        for (int i19 = 1; i19 < 6; i19++) {
            int i21 = i17 + i19;
            if (i21 >= 0 && i16 >= 0 && i21 < this.f16228Y2 && i16 < this.f16227X2) {
                iM7811a = this.f16230a3.m7811a(i21, i16);
            }
            if (m7771p(iM7811a, i11)) {
                break;
            }
            int i22 = i17 - i19;
            if (i22 >= 0 && i16 >= 0 && i22 < this.f16228Y2 && i16 < this.f16227X2) {
                iM7811a = this.f16230a3.m7811a(i22, i16);
            }
            if (m7771p(iM7811a, i11)) {
                break;
            }
        }
        int i23 = LassoConstants.f16366b + LassoConstants.f16367c;
        int i24 = this.f16220Q2;
        int i25 = i23 * 6;
        if (i24 - i25 > i16 || i24 + i25 < i16) {
            this.f16236g3 = true;
        } else {
            int i26 = this.f16221R2;
            if (i26 - i25 > i17 || i26 + i25 < i17) {
                this.f16236g3 = true;
            }
        }
        if (this.f16222S2 == LassoConstants.f16369e) {
            this.f16222S2 = i17;
        }
        if (f14 - this.f16222S2 > 1.0f) {
            int i27 = 1;
            while (true) {
                float f15 = i27;
                int i28 = this.f16222S2;
                if (f15 > f14 - i28) {
                    break;
                }
                if (z9) {
                    int i29 = i28 + i27;
                    if (i29 >= 0 && (i15 = i16 + 1) >= 0 && i29 < this.f16228Y2 && i15 < this.f16227X2) {
                        this.f16230a3.m7812b(i29, i15, i11);
                    }
                } else {
                    int i31 = i28 + i27;
                    if (i31 >= 0 && (i14 = i16 - 1) >= 0 && i31 < this.f16228Y2 && i14 < this.f16227X2) {
                        this.f16230a3.m7812b(i31, i14, i11);
                    }
                }
                i27++;
            }
        }
        if (f14 - this.f16222S2 < -1.0f) {
            while (true) {
                float f16 = i18;
                int i32 = this.f16222S2;
                if (f16 > i32 - f14) {
                    break;
                }
                if (z9) {
                    int i33 = i32 - i18;
                    if (i33 >= 0 && (i13 = i16 + 1) >= 0 && i33 < this.f16228Y2 && i13 < this.f16227X2) {
                        this.f16230a3.m7812b(i33, i13, i11);
                    }
                } else {
                    int i34 = i32 - i18;
                    if (i34 >= 0 && (i12 = i16 - 1) >= 0 && i34 < this.f16228Y2 && i12 < this.f16227X2) {
                        this.f16230a3.m7812b(i34, i12, i11);
                    }
                }
                i18++;
            }
        }
        this.f16222S2 = i17;
        if (i17 < 0 || i16 < 0 || i17 >= this.f16228Y2 || i16 >= this.f16227X2) {
            return;
        }
        this.f16230a3.m7812b(i17, i16, i11);
    }

    /* JADX INFO: renamed from: u */
    public final void m7776u(MotionEvent motionEvent, boolean z9, View view) {
        if (m7770o(motionEvent, z9)) {
            setSelectableAreaContainerTouchEvent(false);
            setHovered(false);
            setEnabled(false);
            m7797k(view);
            this.f16299e = LassoPathUtil.m7814a(this.f16238i3, this.f16245p3, this.f16246q3);
            this.f16249t3 = getPointList();
            this.f16251z2.postDelayed(new RunnableC7272e(5, this), 100L);
        } else {
            m7799n();
        }
        this.f16310q2 = false;
        this.f16313s2 = false;
        SmartCaptureSamsungAnalyticsUtils.m6196b("300", "3003", DeviceUtils.m6277B(getContext()).getPackageName());
    }

    /* JADX INFO: renamed from: v */
    public final void m7777v(int i11) {
        Log.i("LassoSelectableCropView", "resetVariable : reset");
        for (int i12 = 0; i12 < i11; i12++) {
            PointerState pointerState = (PointerState) this.f16213J2.get(i12);
            pointerState.f16376c = 0;
            pointerState.f16377d = false;
        }
        this.f16233d3 = false;
        this.f16215L2 = 0;
        this.f16216M2 = 0;
        this.f16234e3 = false;
        this.f16236g3 = false;
        this.f16239j3 = 0.0f;
        this.f16240k3 = 0.0f;
        int i13 = LassoConstants.f16369e;
        float f11 = i13;
        this.f16243n3 = f11;
        this.f16244o3 = f11;
        this.f16219P2 = 0;
        this.f16220Q2 = i13;
        this.f16221R2 = i13;
        this.f16222S2 = i13;
        this.f16247r3.reset();
        if (this.f16241l3 != f11 && this.f16242m3 != f11) {
            Arrays.fill(this.f16230a3.f16359a, i13);
        }
        this.f16241l3 = f11;
        this.f16242m3 = f11;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m7778w() {
        boolean z9;
        CroppingMatrix croppingMatrix;
        float rotation = this.f16208E2.getRotation();
        Log.i("LassoSelectableCropView", "mCurrentDisplayWidth: " + this.f16227X2 + ", mCurrentDisplayHeight: " + this.f16228Y2 + ", Rotation : " + rotation);
        boolean z11 = this.f16226W2;
        if (rotation == 0.0f || rotation == 2.0f) {
            Log.i("LassoSelectableCropView", "setDisplayDegrees : is portrait view");
            z9 = true;
        } else {
            Log.i("LassoSelectableCropView", "setDisplayDegrees : is landscape view");
            z9 = false;
        }
        this.f16226W2 = z9;
        boolean z12 = z11 != z9;
        if (z12 && (croppingMatrix = this.f16230a3) != null) {
            croppingMatrix.f16362d = z9 ? croppingMatrix.f16360b : croppingMatrix.f16361c;
            Arrays.fill(croppingMatrix.f16359a, LassoConstants.f16369e);
        }
        return z12;
    }

    /* JADX INFO: renamed from: x */
    public final void m7779x() {
        Log.i("LassoSelectableCropView", "updateRotation");
        if (((PointerState) this.f16213J2.get(0)).f16376c <= 1) {
            this.f16237h3 = false;
            Log.i("LassoSelectableCropView", "setDisplayDegrees : mDisplayRoateChanged is false");
            return;
        }
        Point point = new Point();
        this.f16208E2.getSize(point);
        this.f16227X2 = point.x;
        this.f16228Y2 = point.y;
        if (m7778w()) {
            this.f16237h3 = true;
            Log.i("LassoSelectableCropView", "setDisplayDegrees : mDisplayRoateChanged is true");
        } else {
            this.f16237h3 = false;
            Log.i("LassoSelectableCropView", "setDisplayDegrees : mDisplayRoateChanged is false");
        }
    }
}
