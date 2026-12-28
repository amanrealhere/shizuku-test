package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimator;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.PaintUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import p195hi.C5422b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/DimLayerRenderer;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DimLayerRenderer {

    /* JADX INFO: renamed from: a */
    public final WeakReference f12573a;

    /* JADX INFO: renamed from: b */
    public final Paint f12574b;

    /* JADX INFO: renamed from: c */
    public float f12575c;

    /* JADX INFO: renamed from: d */
    public final SingleStateValueAnimator f12576d;

    public DimLayerRenderer(OverlayView overlayView) {
        this.f12573a = new WeakReference(overlayView);
        Paint paint = new Paint(1);
        PaintUtil paintUtil = PaintUtil.f12664a;
        OverlayConfigs.f12500a.getClass();
        float f11 = OverlayConfigs.f12502c;
        paintUtil.getClass();
        paint.setColor(Color.argb(PaintUtil.m6138a(f11), 0, 0, 0));
        paint.setStyle(Paint.Style.FILL);
        paint.setPathEffect(new CornerPathEffect(OverlayConfigs.f12506g));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
        this.f12574b = paint;
        this.f12576d = new SingleStateValueAnimator(this.f12575c, new C5422b(0, this));
    }

    /* JADX INFO: renamed from: a */
    public final void m6124a(float f11) {
        this.f12575c = f11;
        PaintUtil.f12664a.getClass();
        this.f12574b.setAlpha(PaintUtil.m6138a(f11));
        View view = (View) this.f12573a.get();
        if (view != null) {
            view.invalidate();
        }
    }
}
