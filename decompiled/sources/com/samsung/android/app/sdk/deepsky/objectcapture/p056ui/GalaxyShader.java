package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rJ\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/GalaxyShader;", "Landroid/graphics/RuntimeShader;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "createShaderEffect", "Landroid/graphics/RenderEffect;", "updateResolution", "", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "updateTime", ImageConst.KEY_PARAM_TIME, "updateMousePoint", "x", "y", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class GalaxyShader extends RuntimeShader {
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalaxyShader(Context context) {
        super(AnimationUtils.INSTANCE.readRawString(context, C2139R.raw.agsl_shader_galaxy));
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    public final RenderEffect createShaderEffect() {
        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(this, "image");
        AbstractC6405j.m14277e(renderEffectCreateRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
        return renderEffectCreateRuntimeShaderEffect;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void updateMousePoint(float x2, float y6) {
        setFloatUniform("iMouse", x2, y6);
    }

    public final void updateResolution(float width, float height) {
        setFloatUniform("iResolution", width, height);
    }

    public final void updateTime(float time) {
        setFloatUniform("iTime", time);
    }
}
