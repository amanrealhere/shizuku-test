package com.samsung.android.app.smartcapture.smartselect.view.aspectratio;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import mh.RunnableC7272e;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class SelectableAspectRatioTextController extends AspectRatioTextController {

    /* JADX INFO: renamed from: j */
    public final int f16352j;

    /* JADX INFO: renamed from: k */
    public int f16353k;

    /* JADX INFO: renamed from: l */
    public final Handler f16354l;

    /* JADX INFO: renamed from: m */
    public int f16355m;

    /* JADX INFO: renamed from: n */
    public int f16356n;

    /* JADX INFO: renamed from: o */
    public final RunnableC7272e f16357o;

    public SelectableAspectRatioTextController(Context context) {
        super(context);
        this.f16355m = -1;
        this.f16356n = -1;
        this.f16357o = new RunnableC7272e(8, this);
        this.f16354l = new Handler();
        this.f16353k = 0;
        this.f16352j = this.f12869a.getResources().getDimensionPixelSize(R.dimen.aspect_ratio_text_view_touch_slop);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController
    /* JADX INFO: renamed from: d */
    public final void mo6214d(Point point, Point point2) {
        int i11 = this.f16353k;
        if (i11 == 1) {
            int iAbs = Math.abs(point.x - this.f16355m);
            int i12 = this.f16352j;
            if (iAbs > i12 || Math.abs(point.y - this.f16356n) > i12) {
                Handler handler = this.f16354l;
                RunnableC7272e runnableC7272e = this.f16357o;
                handler.removeCallbacks(runnableC7272e);
                handler.postDelayed(runnableC7272e, 1500);
            }
            this.f16355m = point.x;
            this.f16356n = point.y;
            return;
        }
        if (i11 == 2) {
            Context context = this.f12869a;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.aspect_ratio_text_view_top_margin);
            View view = this.f12870b;
            if (view == null) {
                return;
            }
            int width = view.getWidth();
            int i13 = point2.x;
            int iM19435a = AbstractC10177l0.m19435a(point.x, i13, 2, i13) - (width / 2);
            this.f12870b.setX(iM19435a);
            Rect rectM6314g = DeviceUtils.m6314g(context);
            int i14 = point.y;
            int i15 = point2.y;
            int i16 = i14 < i15 ? i14 : i15;
            int iAbs2 = Math.abs(i15 - i14);
            if (rectM6314g == null || i16 >= rectM6314g.bottom || iM19435a <= rectM6314g.left - width || iM19435a >= rectM6314g.right) {
                this.f12870b.setY(i16 + dimensionPixelSize);
            } else {
                View view2 = this.f12870b;
                view2.setY(((i16 + iAbs2) + (-view2.getHeight())) - dimensionPixelSize);
            }
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController
    /* JADX INFO: renamed from: f */
    public final void mo6216f(int i11, int i12) {
        if (this.f16353k != 2) {
            return;
        }
        super.mo6216f(i11, i12);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController
    /* JADX INFO: renamed from: g */
    public final void mo6217g() {
        this.f16353k = 1;
        this.f16354l.postDelayed(this.f16357o, 1500);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController
    /* JADX INFO: renamed from: h */
    public final void mo6218h() {
        this.f16354l.removeCallbacks(this.f16357o);
        this.f16353k = 0;
        super.mo6218h();
    }
}
