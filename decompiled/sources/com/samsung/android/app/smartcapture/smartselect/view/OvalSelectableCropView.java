package com.samsung.android.app.smartcapture.smartselect.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.baseutil.magnifier.PreventMagnifierController;
import com.samsung.android.app.smartcapture.smartselect.view.aspectratio.SelectableOvalAspectRatioTextController;
import p039c.RunnableC1247i;

/* JADX INFO: loaded from: classes.dex */
public class OvalSelectableCropView extends SelectableCropView {
    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: h */
    public final void mo7782h() {
        this.f16146c = new PreventMagnifierController(getContext());
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: i */
    public final void mo7783i() {
        SelectableOvalAspectRatioTextController selectableOvalAspectRatioTextController = new SelectableOvalAspectRatioTextController(getContext());
        this.f16317w2 = selectableOvalAspectRatioTextController;
        selectableOvalAspectRatioTextController.mo6213c(this);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView
    /* JADX INFO: renamed from: l */
    public final void mo7769l(View view, int i11) {
        this.f16315u2.postDelayed(new RunnableC1247i(this, R.drawable.airview_pointer_oval, view, 6), 2L);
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
        canvas.drawOval(rectF, paint);
        Point point3 = this.f16297V1;
        Point point4 = this.f16296Q;
        Paint paint2 = this.f16302i2;
        RectF rectF2 = new RectF(point3.x, point3.y, point4.x, point4.y);
        rectF2.sort();
        canvas.drawOval(rectF2, paint2);
        MagnifierViewController magnifierViewController = this.f16146c;
        Point point5 = this.f16296Q;
        magnifierViewController.mo6530k(point5.x, point5.y);
    }
}
