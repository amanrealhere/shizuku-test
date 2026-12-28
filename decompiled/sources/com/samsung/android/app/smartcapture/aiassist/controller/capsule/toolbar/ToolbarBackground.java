package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/ToolbarBackground;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarBackground extends View {

    /* JADX INFO: renamed from: a */
    public final ToolbarBackgroundRenderer f11097a;

    /* JADX INFO: renamed from: b */
    public final ColorConfig f11098b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarBackground(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.f11097a = new ToolbarBackgroundRenderer(this);
        DeviceUtils.m6321j0(context);
        this.f11098b = new ColorConfig(new PointF(0.48f, 0.0f), new PointF(0.2f, 1.53f), new PointF(0.8f, 1.53f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        AbstractC6405j.m14278f(canvas, "canvas");
        ToolbarBackgroundRenderer toolbarBackgroundRenderer = this.f11097a;
        toolbarBackgroundRenderer.getClass();
        ColorConfig config = this.f11098b;
        AbstractC6405j.m14278f(config, "config");
        ToolbarBackgroundShader toolbarBackgroundShader = toolbarBackgroundRenderer.f11100b;
        toolbarBackgroundShader.setFloatUniform("uResolution", canvas.getWidth(), canvas.getHeight());
        PointF pointF = config.f11094a;
        toolbarBackgroundShader.setFloatUniform("uTopSpotPosition", pointF.x, pointF.y);
        toolbarBackgroundShader.setFloatUniform("uTopSpotScales", 1.5f);
        PointF pointF2 = config.f11095b;
        toolbarBackgroundShader.setFloatUniform("uLeftSpotPosition", pointF2.x, pointF2.y);
        toolbarBackgroundShader.setFloatUniform("uLeftSpotScales", 1.4f);
        PointF pointF3 = config.f11096c;
        toolbarBackgroundShader.setFloatUniform("uRightSpotPosition", pointF3.x, pointF3.y);
        toolbarBackgroundShader.setFloatUniform("uRightSpotScales", 1.0f);
        if (canvas.isHardwareAccelerated()) {
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            float f11 = toolbarBackgroundRenderer.f11099a;
            canvas2 = canvas;
            canvas2.drawRoundRect(0.0f, 0.0f, width, height, f11, f11, toolbarBackgroundRenderer.f11101c);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }

    public /* synthetic */ ToolbarBackground(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
