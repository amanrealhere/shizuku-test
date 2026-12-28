package com.samsung.android.app.smartcapture.screenrecorder.partial;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.ResizableAspectRatioTextController;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialAspectRatioTextController;", "Lcom/samsung/android/app/smartcapture/baseutil/aspectratio/ResizableAspectRatioTextController;", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PartialAspectRatioTextController extends ResizableAspectRatioTextController {
    @Override // com.samsung.android.app.smartcapture.baseutil.aspectratio.ResizableAspectRatioTextController
    /* JADX INFO: renamed from: i */
    public final void mo6219i(Rect cropRect, Resources resources, int i11, int i12) {
        AbstractC6405j.m14278f(cropRect, "cropRect");
        AbstractC6405j.m14278f(resources, "resources");
        View view = this.f12870b;
        view.setY((cropRect.bottom - view.getHeight()) - resources.getDimensionPixelSize(R.dimen.aspect_ratio_text_view_top_margin));
    }
}
