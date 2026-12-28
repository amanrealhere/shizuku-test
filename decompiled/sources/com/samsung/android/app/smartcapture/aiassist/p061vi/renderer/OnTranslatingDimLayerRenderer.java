package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/OnTranslatingDimLayerRenderer;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OnTranslatingDimLayerRenderer {

    /* JADX INFO: renamed from: a */
    public final Paint f12588a;

    public OnTranslatingDimLayerRenderer(OverlayView overlayView) {
        Context context;
        Resources resources;
        WeakReference weakReference = new WeakReference(overlayView);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        OverlayConfigs.f12500a.getClass();
        paint.setPathEffect(new CornerPathEffect(OverlayConfigs.f12506g));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
        View view = (View) weakReference.get();
        if (view != null && (context = view.getContext()) != null && (resources = context.getResources()) != null) {
            paint.setColor(resources.getColor(R.color.ai_select_dim_translate_background));
        }
        this.f12588a = paint;
    }
}
