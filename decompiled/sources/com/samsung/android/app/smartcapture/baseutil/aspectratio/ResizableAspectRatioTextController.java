package com.samsung.android.app.smartcapture.baseutil.aspectratio;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;

/* JADX INFO: loaded from: classes.dex */
public class ResizableAspectRatioTextController extends AspectRatioTextController {

    /* JADX INFO: renamed from: j */
    public final Context f12878j;

    public ResizableAspectRatioTextController(Context context) {
        super(context);
        this.f12878j = context;
    }

    /* JADX INFO: renamed from: i */
    public void mo6219i(Rect rect, Resources resources, int i11, int i12) {
        Rect rectM6314g = DeviceUtils.m6314g(this.f12878j);
        if (rectM6314g != null && rect.top < rectM6314g.bottom && i11 > rectM6314g.left - i12 && i11 < rectM6314g.right) {
            View view = this.f12870b;
            view.setY((rect.bottom - view.getHeight()) - resources.getDimensionPixelSize(R.dimen.aspect_ratio_text_view_top_margin));
        } else {
            this.f12870b.setY(resources.getDimensionPixelSize(R.dimen.aspect_ratio_text_view_top_margin) + rect.top);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6220j(Rect rect, Rect rect2) {
        Resources resources = this.f12878j.getResources();
        View view = this.f12870b;
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int i11 = width / 2;
        int iCenterX = rect.centerX() - i11;
        int iCenterX2 = rect.centerX() + i11;
        int i12 = rect2.left;
        if (iCenterX <= i12) {
            iCenterX = i12;
        } else {
            int i13 = rect2.right;
            if (iCenterX2 >= i13) {
                iCenterX = i13 - width;
            }
        }
        this.f12870b.setX(iCenterX);
        mo6219i(rect, resources, iCenterX, width);
    }
}
