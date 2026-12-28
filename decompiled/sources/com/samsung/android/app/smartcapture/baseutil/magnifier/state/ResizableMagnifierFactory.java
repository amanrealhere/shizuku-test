package com.samsung.android.app.smartcapture.baseutil.magnifier.state;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;

/* JADX INFO: loaded from: classes.dex */
public class ResizableMagnifierFactory extends MagnifierFactory {

    /* JADX INFO: renamed from: d */
    public int f13237d;

    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory
    /* JADX INFO: renamed from: a */
    public final int mo6534a() {
        return 0;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory
    /* JADX INFO: renamed from: b */
    public final Point mo6535b(Context context, Point point) {
        Point point2 = this.f13234a.f13233b;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.magnify_view_cropable_margin_left);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.magnify_view_size);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.magnify_view_cropable_margin_top);
        Rect rectM6285J = DeviceUtils.m6285J(context, false);
        Point point3 = new Point();
        int i11 = point2.x < rectM6285J.width() / 2 ? 2 : 1;
        this.f13236c = this.f13237d != i11;
        this.f13237d = i11;
        int iM6316h = DeviceUtils.m6316h(context);
        if (i11 == 2) {
            int iWidth = (rectM6285J.width() - dimensionPixelSize) - dimensionPixelSize2;
            point3.x = iWidth;
            if (iM6316h == 0) {
                point3.x = iWidth - NavigationBarUtils.m6735a(context);
            }
        } else if (iM6316h == 0) {
            Rect rectM6314g = DeviceUtils.m6314g(context);
            if (rectM6314g == null || DeviceUtils.m6343u0()) {
                point3.x = dimensionPixelSize;
            } else {
                point3.x = dimensionPixelSize + rectM6314g.right;
            }
        } else if (iM6316h == 8) {
            point3.x = NavigationBarUtils.m6735a(context) + dimensionPixelSize;
        } else {
            point3.x = dimensionPixelSize;
        }
        point3.y = dimensionPixelSize3;
        return point3;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.state.MagnifierFactory
    /* JADX INFO: renamed from: c */
    public final int mo6532c() {
        return 4;
    }
}
