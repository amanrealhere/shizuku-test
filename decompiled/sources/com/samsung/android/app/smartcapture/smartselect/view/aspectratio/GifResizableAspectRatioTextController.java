package com.samsung.android.app.smartcapture.smartselect.view.aspectratio;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.ResizableAspectRatioTextController;

/* JADX INFO: loaded from: classes.dex */
public class GifResizableAspectRatioTextController extends ResizableAspectRatioTextController {
    @Override // com.samsung.android.app.smartcapture.baseutil.aspectratio.ResizableAspectRatioTextController
    /* JADX INFO: renamed from: i */
    public final void mo6219i(Rect rect, Resources resources, int i11, int i12) {
        View view = this.f12870b;
        view.setY((rect.bottom - view.getHeight()) - resources.getDimensionPixelSize(R.dimen.aspect_ratio_text_view_top_margin));
    }
}
