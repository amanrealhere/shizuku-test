package com.samsung.android.app.smartcapture.smartselect.factory;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.LassoIntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.LassoSelectableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.CroppingMatrix;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.LassoConstants;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.PointerState;
import com.samsung.android.app.smartcapture.smartselect.view.lasso.VideoPlayerController;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class LassoClipperFactory extends SelectableActionFactory implements ClipperFactoryHelper {
    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: c */
    public final IntentBuilder mo7650c(Context context) {
        Bundle bundleM7647g = m7647g();
        LassoIntentBuilder lassoIntentBuilder = new LassoIntentBuilder();
        lassoIntentBuilder.f15844i = context;
        lassoIntentBuilder.f15845j = bundleM7647g;
        return lassoIntentBuilder;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: d */
    public final CropView mo7651d(Context context, SmartClipMainService smartClipMainService, CropViewSelectListener cropViewSelectListener) {
        LassoSelectableCropView lassoSelectableCropView = new LassoSelectableCropView(context, smartClipMainService, cropViewSelectListener);
        lassoSelectableCropView.f16204A2 = new Point();
        lassoSelectableCropView.f16206C2 = new Point();
        lassoSelectableCropView.f16207D2 = new VideoPlayerController();
        lassoSelectableCropView.f16209F2 = LassoConstants.f16365a;
        ArrayList arrayList = new ArrayList();
        lassoSelectableCropView.f16213J2 = arrayList;
        lassoSelectableCropView.f16214K2 = new MotionEvent.PointerCoords();
        lassoSelectableCropView.f16230a3 = null;
        lassoSelectableCropView.f16231b3 = 0;
        lassoSelectableCropView.f16232c3 = 0;
        lassoSelectableCropView.f16245p3 = null;
        lassoSelectableCropView.f16246q3 = null;
        lassoSelectableCropView.f16247r3 = null;
        lassoSelectableCropView.f16248s3 = null;
        lassoSelectableCropView.f16249t3 = new ArrayList();
        lassoSelectableCropView.f16250u3 = 0L;
        lassoSelectableCropView.f16248s3 = context;
        Log.d("LassoSelectableCropView", " LassoSelectableCropView()");
        lassoSelectableCropView.f16251z2 = new Handler();
        Point point = new Point();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        lassoSelectableCropView.f16208E2 = defaultDisplay;
        defaultDisplay.getSize(point);
        Log.d("LassoSelectableCropView", "mMedianValueForGesturePosX : " + lassoSelectableCropView.f16231b3 + " Y : " + lassoSelectableCropView.f16232c3);
        lassoSelectableCropView.f16209F2 = lassoSelectableCropView.getResources().getDimensionPixelSize(R.dimen.estimate_stroke_width);
        StringBuilder sb2 = new StringBuilder("init : Stroke width=");
        sb2.append(lassoSelectableCropView.f16209F2);
        Log.d("LassoSelectableCropView", sb2.toString());
        lassoSelectableCropView.f16231b3 = 0;
        lassoSelectableCropView.f16232c3 = 0;
        lassoSelectableCropView.setFocusableInTouchMode(true);
        Point point2 = new Point();
        lassoSelectableCropView.f16208E2.getSize(point2);
        lassoSelectableCropView.f16227X2 = point2.x;
        lassoSelectableCropView.f16228Y2 = point2.y;
        lassoSelectableCropView.m7778w();
        boolean z9 = lassoSelectableCropView.f16226W2;
        if (z9) {
            lassoSelectableCropView.f16227X2 = point.x;
            lassoSelectableCropView.f16228Y2 = point.y;
        } else {
            lassoSelectableCropView.f16227X2 = point.y;
            lassoSelectableCropView.f16228Y2 = point.x;
        }
        lassoSelectableCropView.f16230a3 = new CroppingMatrix(lassoSelectableCropView.f16228Y2, lassoSelectableCropView.f16227X2, z9);
        lassoSelectableCropView.f16219P2 = 0;
        lassoSelectableCropView.f16234e3 = false;
        lassoSelectableCropView.f16235f3 = false;
        lassoSelectableCropView.f16236g3 = false;
        lassoSelectableCropView.f16238i3 = true;
        lassoSelectableCropView.f16239j3 = 0.0f;
        lassoSelectableCropView.f16240k3 = 0.0f;
        int i11 = LassoConstants.f16369e;
        lassoSelectableCropView.f16220Q2 = i11;
        lassoSelectableCropView.f16221R2 = i11;
        float f11 = i11;
        lassoSelectableCropView.f16241l3 = f11;
        lassoSelectableCropView.f16242m3 = f11;
        lassoSelectableCropView.f16243n3 = f11;
        lassoSelectableCropView.f16244o3 = f11;
        lassoSelectableCropView.f16222S2 = i11;
        lassoSelectableCropView.f16223T2 = i11;
        lassoSelectableCropView.f16224U2 = i11;
        lassoSelectableCropView.f16225V2 = i11;
        lassoSelectableCropView.f16218O2 = 0;
        lassoSelectableCropView.f16245p3 = new Path();
        lassoSelectableCropView.f16246q3 = new Path();
        lassoSelectableCropView.f16247r3 = new Path();
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{lassoSelectableCropView.getResources().getDimensionPixelSize(R.dimen.dashed_line_opaque_length), lassoSelectableCropView.getResources().getDimensionPixelSize(R.dimen.dashed_line_transparent_length)}, 0.0f);
        Paint paint = new Paint();
        lassoSelectableCropView.f16210G2 = paint;
        paint.setAntiAlias(true);
        lassoSelectableCropView.f16210G2.setColor(-1);
        Paint paint2 = lassoSelectableCropView.f16210G2;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        lassoSelectableCropView.f16210G2.setStrokeWidth(lassoSelectableCropView.f16209F2);
        lassoSelectableCropView.f16210G2.setPathEffect(dashPathEffect);
        Paint paint3 = new Paint();
        lassoSelectableCropView.f16211H2 = paint3;
        paint3.setAntiAlias(true);
        lassoSelectableCropView.f16211H2.setColor(-16777216);
        lassoSelectableCropView.f16211H2.setStyle(style);
        lassoSelectableCropView.f16211H2.setStrokeWidth(lassoSelectableCropView.f16209F2);
        Paint paint4 = new Paint();
        lassoSelectableCropView.f16212I2 = paint4;
        paint4.setAntiAlias(true);
        lassoSelectableCropView.f16212I2.setARGB(ScoverState.TYPE_NFC_SMART_COVER, ScoverState.TYPE_NFC_SMART_COVER, ScoverState.TYPE_NFC_SMART_COVER, ScoverState.TYPE_NFC_SMART_COVER);
        lassoSelectableCropView.f16212I2.setStyle(style);
        lassoSelectableCropView.f16212I2.setStrokeWidth(lassoSelectableCropView.f16209F2 + 1);
        lassoSelectableCropView.f16212I2.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
        arrayList.add(new PointerState());
        lassoSelectableCropView.f16217N2 = 0;
        lassoSelectableCropView.f16237h3 = false;
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        lassoSelectableCropView.f16205B2 = screenshotCaptureSound;
        screenshotCaptureSound.m6689a(0);
        return lassoSelectableCropView;
    }
}
