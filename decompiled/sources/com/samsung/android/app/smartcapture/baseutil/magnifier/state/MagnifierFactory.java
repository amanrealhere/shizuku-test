package com.samsung.android.app.smartcapture.baseutil.magnifier.state;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.magnifier.data.MagnifierPointerInfo;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class MagnifierFactory {

    /* JADX INFO: renamed from: a */
    public final MagnifierPointerInfo f13234a;

    /* JADX INFO: renamed from: b */
    public int f13235b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f13236c = false;

    public MagnifierFactory(MagnifierPointerInfo magnifierPointerInfo) {
        this.f13234a = magnifierPointerInfo;
    }

    /* JADX INFO: renamed from: e */
    public static MagnifierFactory m6533e(int i11, MagnifierPointerInfo magnifierPointerInfo) {
        AbstractC10177l0.m19454t(i11, "set magnifier state = ", "MagnifierFactory");
        if (i11 == 1) {
            return new HoverMagnifierFactory(magnifierPointerInfo);
        }
        if (i11 == 2) {
            return new SelectableMagnifierFactory(magnifierPointerInfo);
        }
        if (i11 == 3) {
            SelectableMagnifierLassoFactory selectableMagnifierLassoFactory = new SelectableMagnifierLassoFactory(magnifierPointerInfo);
            selectableMagnifierLassoFactory.f13239e = 0;
            selectableMagnifierLassoFactory.f13238d = 0;
            return selectableMagnifierLassoFactory;
        }
        if (i11 != 4) {
            return new NoneMagnifierFactory(magnifierPointerInfo);
        }
        ResizableMagnifierFactory resizableMagnifierFactory = new ResizableMagnifierFactory(magnifierPointerInfo);
        resizableMagnifierFactory.f13237d = 0;
        return resizableMagnifierFactory;
    }

    /* JADX INFO: renamed from: a */
    public int mo6534a() {
        return 1500;
    }

    /* JADX INFO: renamed from: b */
    public Point mo6535b(Context context, Point point) {
        Point point2 = this.f13234a.f13233b;
        Resources resources = context.getResources();
        Rect rectM6285J = DeviceUtils.m6285J(context, false);
        Point point3 = new Point();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.magnify_view_size);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.magnify_view_margin);
        int i11 = dimensionPixelSize + dimensionPixelSize2;
        int i12 = (point2.y - i11 <= rectM6285J.top || !mo6536d(point2, i11, point.y, rectM6285J)) ? 2 : 1;
        this.f13236c = this.f13235b != i12;
        this.f13235b = i12;
        if (i12 == 1) {
            point3.x = point2.x - (dimensionPixelSize / 2);
            point3.y = (point2.y - dimensionPixelSize) - dimensionPixelSize2;
            return point3;
        }
        point3.x = point2.x - (dimensionPixelSize / 2);
        point3.y = point2.y + dimensionPixelSize2;
        return point3;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo6532c();

    /* JADX INFO: renamed from: d */
    public boolean mo6536d(Point point, int i11, int i12, Rect rect) {
        return true;
    }
}
