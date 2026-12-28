package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.sdk.cover.ScoverState;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/ColorBackgroundRenderer;", "", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ColorBackgroundRenderer {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f15191g = 0;

    /* JADX INFO: renamed from: a */
    public final View f15192a;

    /* JADX INFO: renamed from: b */
    public final ColorBackgroundShader f15193b;

    /* JADX INFO: renamed from: c */
    public final Paint f15194c;

    /* JADX INFO: renamed from: d */
    public final boolean f15195d;

    /* JADX INFO: renamed from: e */
    public final Paint f15196e;

    /* JADX INFO: renamed from: f */
    public final Paint f15197f;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/ColorBackgroundRenderer$Companion;", "", "<init>", "()V", "RADIUS", "", "SHADOW_RADIUS", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public ColorBackgroundRenderer(View view, float f11) {
        this.f15192a = view;
        ColorBackgroundShader colorBackgroundShader = new ColorBackgroundShader();
        this.f15193b = colorBackgroundShader;
        Paint paint = new Paint(1);
        paint.setShadowLayer(m7444a(5.0f), 0.0f, 0.0f, -1);
        AbstractC6405j.m14277e(RenderEffect.createRuntimeShaderEffect(colorBackgroundShader, "inputShader"), "createRuntimeShaderEffect(...)");
        paint.setShader(colorBackgroundShader);
        this.f15194c = paint;
        this.f15195d = DeviceUtils.m6321j0(view.getContext());
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#262626"));
        int i11 = (int) (0.3f * ScoverState.TYPE_NFC_SMART_COVER);
        paint2.setAlpha(i11);
        this.f15196e = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.parseColor("#000000"));
        paint3.setAlpha(i11);
        this.f15197f = paint3;
        Resources resources = view.getResources();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.skyblue_fill, options);
        AbstractC6405j.m14275c(bitmapDecodeResource);
        Shader.TileMode tileMode = Shader.TileMode.DECAL;
        colorBackgroundShader.setInputBuffer("spotTopLightMapShader", new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        colorBackgroundShader.setFloatUniform("uTopLightMapSize", bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        colorBackgroundShader.setInputBuffer("spotLeftLightMapShader", new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        colorBackgroundShader.setFloatUniform("uLeftLightMapSize", bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        colorBackgroundShader.setInputBuffer("spotRightLightMapShader", new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        colorBackgroundShader.setFloatUniform("uRightLightMapSize", bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        colorBackgroundShader.setFloatUniform("uAlpha", f11);
    }

    /* JADX INFO: renamed from: a */
    public static float m7444a(float f11) {
        return f11 * Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: b */
    public final void m7445b(Canvas canvas, ColorConfig config) {
        AbstractC6405j.m14278f(config, "config");
        int width = canvas.getWidth();
        float height = canvas.getHeight();
        ColorBackgroundShader colorBackgroundShader = this.f15193b;
        colorBackgroundShader.setFloatUniform("uResolution", width, height);
        View view = this.f15192a;
        Color colorValueOf = Color.valueOf(view.getContext().getColor(R.color.capture_ai_action_background));
        colorBackgroundShader.setFloatUniform("uBaseColor", colorValueOf.red(), colorValueOf.green(), colorValueOf.blue(), colorValueOf.alpha());
        Color colorValueOf2 = Color.valueOf(view.getContext().getColor(R.color.screenshot_toolbar_top_circle_color));
        colorBackgroundShader.setFloatUniform("uTopColor", colorValueOf2.red(), colorValueOf2.green(), colorValueOf2.blue(), colorValueOf2.alpha());
        PointF pointF = config.f15198a;
        colorBackgroundShader.setFloatUniform("uTopSpotPosition", pointF.x, pointF.y);
        colorBackgroundShader.setFloatUniform("uTopSpotScales", config.f15199b);
        Color colorValueOf3 = Color.valueOf(view.getContext().getColor(R.color.screenshot_toolbar_left_circle_color));
        colorBackgroundShader.setFloatUniform("uLeftColor", colorValueOf3.red(), colorValueOf3.green(), colorValueOf3.blue(), colorValueOf3.alpha());
        PointF pointF2 = config.f15200c;
        colorBackgroundShader.setFloatUniform("uLeftSpotPosition", pointF2.x, pointF2.y);
        colorBackgroundShader.setFloatUniform("uLeftSpotScales", config.f15201d);
        Color colorValueOf4 = Color.valueOf(view.getContext().getColor(R.color.screenshot_toolbar_right_circle_color));
        colorBackgroundShader.setFloatUniform("uRightColor", colorValueOf4.red(), colorValueOf4.green(), colorValueOf4.blue(), colorValueOf4.alpha());
        PointF pointF3 = config.f15202e;
        colorBackgroundShader.setFloatUniform("uRightSpotPosition", pointF3.x, pointF3.y);
        colorBackgroundShader.setFloatUniform("uRightSpotScales", config.f15203f);
        if (canvas.isHardwareAccelerated()) {
            canvas.drawRoundRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), m7444a(24.0f), m7444a(24.0f), this.f15194c);
            if (this.f15195d) {
                canvas.drawRoundRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), m7444a(24.0f), m7444a(24.0f), this.f15196e);
                canvas.drawRoundRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), m7444a(24.0f), m7444a(24.0f), this.f15197f);
            }
        }
    }
}
