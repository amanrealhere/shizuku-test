package com.samsung.android.app.smartcapture.baseutil.magnifier.state;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;

/* JADX INFO: loaded from: classes.dex */
public class SelectableMagnifierLassoFactory extends SelectableMagnifierFactory {

    /* JADX INFO: renamed from: d */
    public int f13238d;

    /* JADX INFO: renamed from: e */
    public int f13239e;

    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory
    /* JADX INFO: renamed from: b */
    public final Point mo6535b(Context context, Point point) {
        Point point2 = this.f13234a.f13233b;
        Resources resources = context.getResources();
        Rect rectM6285J = DeviceUtils.m6285J(context, false);
        Point point3 = new Point();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.magnify_view_size);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.magnify_view_margin);
        int i11 = (point2.y - dimensionPixelSize <= rectM6285J.top || (!mo6536d(point2, dimensionPixelSize, point.y, rectM6285J) && (this.f13238d != 1 || point2.y - dimensionPixelSize <= rectM6285J.top))) ? 2 : 1;
        if (i11 == 1) {
            this.f13238d = 1;
            point3.x = point2.x - (dimensionPixelSize / 2);
            point3.y = (point2.y - dimensionPixelSize) - dimensionPixelSize2;
        } else {
            this.f13238d = 2;
            point3.x = point2.x - (dimensionPixelSize / 2);
            point3.y = point2.y + dimensionPixelSize2;
        }
        this.f13236c = this.f13239e != i11;
        this.f13239e = i11;
        return point3;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.state.SelectableMagnifierFactory, com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory
    /* JADX INFO: renamed from: c */
    public final int mo6532c() {
        return 3;
    }
}
