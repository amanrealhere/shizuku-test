package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/ToolbarBackgroundRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarBackgroundRenderer {

    /* JADX INFO: renamed from: a */
    public final float f11099a;

    /* JADX INFO: renamed from: b */
    public final ToolbarBackgroundShader f11100b;

    /* JADX INFO: renamed from: c */
    public final Paint f11101c;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/ToolbarBackgroundRenderer$Companion;", "", "<init>", "()V", "RADIUS", "", "SHADOW_RADIUS", "DEFAULT_ALPHA", "END_ALPHA", "ANIMATION_DURATION", "", "ANIMATION_DELAY", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ToolbarBackgroundRenderer(ToolbarBackground toolbarBackground) {
        int color = toolbarBackground.getContext().getColor(R.color.smart_select_toolbar_background_start);
        toolbarBackground.getContext().getColor(R.color.smart_select_toolbar_background_end);
        int color2 = toolbarBackground.getContext().getColor(R.color.smart_select_toolbar_top_circle_color);
        int color3 = toolbarBackground.getContext().getColor(R.color.smart_select_toolbar_left_circle_color);
        int color4 = toolbarBackground.getContext().getColor(R.color.smart_select_toolbar_right_circle_color);
        this.f11099a = 24.0f * Resources.getSystem().getDisplayMetrics().density;
        ToolbarBackgroundShader toolbarBackgroundShader = new ToolbarBackgroundShader();
        this.f11100b = toolbarBackgroundShader;
        Paint paint = new Paint(1);
        paint.setShadowLayer(5.0f * Resources.getSystem().getDisplayMetrics().density, 0.0f, 0.0f, -1);
        AbstractC6405j.m14277e(RenderEffect.createRuntimeShaderEffect(toolbarBackgroundShader, "inputShader"), "createRuntimeShaderEffect(...)");
        paint.setShader(toolbarBackgroundShader);
        this.f11101c = paint;
        Resources resources = toolbarBackground.getResources();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.skyblue_fill, options);
        AbstractC6405j.m14275c(bitmapDecodeResource);
        Shader.TileMode tileMode = Shader.TileMode.DECAL;
        toolbarBackgroundShader.setInputBuffer("spotTopLightMapShader", new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        toolbarBackgroundShader.setFloatUniform("uTopLightMapSize", bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        toolbarBackgroundShader.setInputBuffer("spotLeftLightMapShader", new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        toolbarBackgroundShader.setFloatUniform("uLeftLightMapSize", bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        toolbarBackgroundShader.setInputBuffer("spotRightLightMapShader", new BitmapShader(bitmapDecodeResource, tileMode, tileMode));
        toolbarBackgroundShader.setFloatUniform("uRightLightMapSize", bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
        Color colorValueOf = Color.valueOf(color);
        toolbarBackgroundShader.setFloatUniform("uBaseColor", colorValueOf.red(), colorValueOf.green(), colorValueOf.blue(), colorValueOf.alpha());
        Color colorValueOf2 = Color.valueOf(color2);
        toolbarBackgroundShader.setFloatUniform("uTopColor", colorValueOf2.red(), colorValueOf2.green(), colorValueOf2.blue(), colorValueOf2.alpha());
        Color colorValueOf3 = Color.valueOf(color3);
        toolbarBackgroundShader.setFloatUniform("uLeftColor", colorValueOf3.red(), colorValueOf3.green(), colorValueOf3.blue(), colorValueOf3.alpha());
        Color colorValueOf4 = Color.valueOf(color4);
        toolbarBackgroundShader.setFloatUniform("uRightColor", colorValueOf4.red(), colorValueOf4.green(), colorValueOf4.blue(), colorValueOf4.alpha());
        toolbarBackgroundShader.setFloatUniform("uAlpha", 0.35f);
    }
}
