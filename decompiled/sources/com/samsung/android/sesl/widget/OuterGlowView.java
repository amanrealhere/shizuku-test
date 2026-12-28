package com.samsung.android.sesl.widget;

import android.content.Context;
import android.graphics.RuntimeShader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import com.samsung.android.sesl.C3073R;
import com.samsung.android.sesl.outerGlow.AGSLShaderView;
import com.samsung.android.sesl.outerGlow.ShaderLayer;
import com.samsung.android.sesl.outerGlow.data.AnimationParams;
import com.samsung.android.sesl.outerGlow.data.BlurParams;
import com.samsung.android.sesl.outerGlow.data.ColorParams;
import com.samsung.android.sesl.outerGlow.data.ImageAdjustmentParams;
import com.samsung.android.sesl.outerGlow.data.OuterGlowParams;
import com.samsung.android.sesl.outerGlow.data.OuterGlowType;
import com.samsung.android.sesl.outerGlow.data.ViewParams;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0014\u001a\u00020\u0007J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0017\u001a\u00020\u0016H\u0007J0\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0015J(\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0015J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&H\u0007J\u000e\u0010'\u001a\u00020\u00162\u0006\u0010%\u001a\u00020(J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010%\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020\u00162\u0006\u0010%\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010%\u001a\u00020.H\u0007J@\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\fJ\u000e\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u000208R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, m14256d2 = {"Lcom/samsung/android/sesl/widget/OuterGlowView;", "Lcom/samsung/android/sesl/outerGlow/AGSLShaderView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "contentPaddingHorizontal", "", "contentPaddingVertical", "cornerRadius", "lineThickness", "shaderResourceId", "squirclePower", "type", "Lcom/samsung/android/sesl/outerGlow/data/OuterGlowType;", "getShaderResourceId", ScpmApiContract.Method.INITIALIZE, "", "invalidateSize", "onLayout", "changed", "", "left", "top", "right", "bottom", "onSizeChanged", "w", "h", "oldw", "oldh", "updateAnimationParams", ActionHandler.PARAMS, "Lcom/samsung/android/sesl/outerGlow/data/AnimationParams;", "updateBlurParams", "Lcom/samsung/android/sesl/outerGlow/data/BlurParams;", "updateColorParams", "Lcom/samsung/android/sesl/outerGlow/data/ColorParams;", "updateImageAdjustmentParams", "Lcom/samsung/android/sesl/outerGlow/data/ImageAdjustmentParams;", "updateParams", "Lcom/samsung/android/sesl/outerGlow/data/OuterGlowParams;", "updateSizeInDp", "viewWidthInDp", "viewHeightInDp", "contentPaddingHorizontalInDp", "contentPaddingVerticalInDp", "cornerRadiusInDp", "lineThicknessInDp", "updateSizeParams", "param", "Lcom/samsung/android/sesl/outerGlow/data/ViewParams;", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class OuterGlowView extends AGSLShaderView {
    private String TAG;
    private float contentPaddingHorizontal;
    private float contentPaddingVertical;
    private float cornerRadius;
    private float lineThickness;
    private int shaderResourceId;
    private float squirclePower;
    private OuterGlowType type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OuterGlowView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public final int getShaderResourceId() {
        return this.shaderResourceId;
    }

    public final void initialize(Context context, OuterGlowType type) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(type, "type");
        this.type = type;
        if (type == OuterGlowType.RoundRect) {
            initWithRaw(context, C3073R.raw.agsl_now_bar_roundrect);
        } else if (type == OuterGlowType.Squircle) {
            initWithRaw(context, C3073R.raw.agsl_now_bar_squircle);
        }
    }

    public final void invalidateSize() {
        RuntimeShader shader;
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            Log.w(this.TAG, "invalidateSize: Invalid view size (" + width + "x" + height + ")");
            return;
        }
        float f11 = 2;
        float f12 = width - (this.contentPaddingHorizontal * f11);
        float f13 = height - (f11 * this.contentPaddingVertical);
        float f14 = f12 / width;
        float f15 = f13 / height;
        float f16 = this.lineThickness / height;
        float f17 = this.cornerRadius / height;
        int size = getRuntimeShaderList().size();
        float f18 = f12 + f13;
        float fM20595b = AbstractC11346v1.m20595b((((f18 - 200.0f) / 800.0f) * 35.0f) + 10.0f, 10.0f, 45.0f);
        if (size <= 0 || (shader = getRuntimeShaderList().get(0).getShader()) == null) {
            return;
        }
        try {
            shader.setFloatUniform("uRectWidth", f14);
            shader.setFloatUniform("uRectHeight", f15);
            shader.setFloatUniform("uThickness", f16);
            OuterGlowType outerGlowType = this.type;
            if (outerGlowType == OuterGlowType.RoundRect) {
                shader.setFloatUniform("uCornerRadius", f17);
            } else if (outerGlowType == OuterGlowType.Squircle) {
                shader.setFloatUniform("uSquirclePower", this.squirclePower);
            }
            shader.setFloatUniform("uSegments", fM20595b);
            Log.i("invalidateSize", "contentWidth:" + f12 + ",contentHeight:" + f13 + ", sum:" + f18 + ", segments:" + fM20595b);
            String str = this.TAG;
            StringBuilder sb2 = new StringBuilder("Size uniforms updated: width=");
            sb2.append(f14);
            sb2.append(", height=");
            sb2.append(f15);
            sb2.append(", thickness=");
            sb2.append(f16);
            Log.d(str, sb2.toString());
        } catch (Exception e2) {
            Log.e(this.TAG, "Failed to update size uniforms", e2);
        }
    }

    @Override // com.samsung.android.sesl.outerGlow.AGSLShaderView, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        invalidateSize();
        super.onLayout(changed, left, top, right, bottom);
    }

    @Override // com.samsung.android.sesl.outerGlow.AGSLShaderView, android.view.View
    public void onSizeChanged(int w3, int h11, int oldw, int oldh) {
        invalidateSize();
        super.onSizeChanged(w3, h11, oldw, oldh);
    }

    public final void updateAnimationParams(AnimationParams params) {
        AbstractC6405j.m14278f(params, "params");
        if (getRuntimeShaderList().isEmpty()) {
            Log.w(this.TAG, "updateAnimationParams: Shader not initialized");
            return;
        }
        RuntimeShader shader = getRuntimeShaderList().get(0).getShader();
        if (shader != null) {
            try {
                shader.setFloatUniform("uSpeed", params.getSpeed());
                shader.setFloatUniform("uTailLength", params.getTailLength());
                shader.setFloatUniform("uHeadThin", params.getHeadThin());
                shader.setFloatUniform("uTailThin", params.getTailThin());
                shader.setFloatUniform("uFeather", params.getFeather());
                shader.setFloatUniform("uTailFadePow", params.getTailFadePower());
            } catch (Exception e2) {
                Log.e(this.TAG, "Failed to update animation params", e2);
            }
        }
    }

    public final void updateBlurParams(BlurParams params) {
        AbstractC6405j.m14278f(params, "params");
        if (getRuntimeShaderList().size() < 2) {
            Log.w(this.TAG, "updateBlurParams: Blur layer not available");
            return;
        }
        ShaderLayer data = getRuntimeShaderList().get(1).getData();
        if (data != null) {
            try {
                data.setRadiusX(params.getBlurRadius());
                data.setRadiusY(params.getBlurRadius());
            } catch (Exception e2) {
                Log.e(this.TAG, "Failed to update blur params", e2);
            }
        }
    }

    public final void updateColorParams(ColorParams params) {
        AbstractC6405j.m14278f(params, "params");
        if (getRuntimeShaderList().isEmpty()) {
            Log.w(this.TAG, "updateColorParams: Shader not initialized");
            return;
        }
        RuntimeShader shader = getRuntimeShaderList().get(0).getShader();
        if (shader != null) {
            try {
                shader.setFloatUniform("uColor1", params.getColor1());
                shader.setFloatUniform("uColor2", params.getColor2());
                shader.setFloatUniform("uColor1Weight", params.getColor1Weight());
                shader.setFloatUniform("uColor2Weight", params.getColor2Weight());
                shader.setFloatUniform("u2Color1", params.getColor2Set1());
                shader.setFloatUniform("u2Color2", params.getColor2Set2());
                shader.setFloatUniform("u2Color1Weight", params.getColor2Set1Weight());
                shader.setFloatUniform("u2Color2Weight", params.getColor2Set2Weight());
            } catch (Exception e2) {
                Log.e(this.TAG, "Failed to update color params", e2);
            }
        }
    }

    public final void updateImageAdjustmentParams(ImageAdjustmentParams params) {
        AbstractC6405j.m14278f(params, "params");
        if (getRuntimeShaderList().isEmpty()) {
            Log.w(this.TAG, "updateImageAdjustmentParams: Shader not initialized");
            return;
        }
        RuntimeShader shader = getRuntimeShaderList().get(0).getShader();
        if (shader != null) {
            try {
                shader.setFloatUniform("uSaturation", params.getSaturation());
                shader.setFloatUniform("uBrightness", params.getBrightness());
                shader.setFloatUniform("uContrast", params.getContrast());
                Log.d(this.TAG, "Image adjustment params updated: sat=" + params.getSaturation() + ", bright=" + params.getBrightness() + ", contrast=" + params.getContrast());
            } catch (Exception e2) {
                Log.w(this.TAG, "Image adjustment uniforms may not be supported by this shader", e2);
            }
        }
    }

    public final void updateParams(OuterGlowParams params) {
        AbstractC6405j.m14278f(params, "params");
        Log.d(this.TAG, "========== updateParams Called ==========");
        String str = this.TAG;
        int viewWidth = params.getViewParams().getViewWidth();
        int viewHeight = params.getViewParams().getViewHeight();
        int contentPaddingHorizontal = params.getViewParams().getContentPaddingHorizontal();
        int contentPaddingVertical = params.getViewParams().getContentPaddingVertical();
        int imageContentPaddingHorizontal = params.getViewParams().getImageContentPaddingHorizontal();
        int imageContentPaddingVertical = params.getViewParams().getImageContentPaddingVertical();
        int cornerRadius = params.getViewParams().getCornerRadius();
        int lineThickness = params.getViewParams().getLineThickness();
        float squirclePower = params.getViewParams().getSquirclePower();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("View Params: width=", ", height=", ", paddingH=", viewWidth, viewHeight);
        AbstractC6317a.m14178v(sbM8502s, contentPaddingHorizontal, ", paddingV=", contentPaddingVertical, ", imagePaddingH=");
        AbstractC6317a.m14178v(sbM8502s, imageContentPaddingHorizontal, ", imagePaddingV=", imageContentPaddingVertical, ", cornerRadius=");
        AbstractC6317a.m14178v(sbM8502s, cornerRadius, ", lineThickness=", lineThickness, ", squirclePower=");
        sbM8502s.append(squirclePower);
        Log.d(str, sbM8502s.toString());
        String str2 = this.TAG;
        float speed = params.getAnimationParams().getSpeed();
        float tailLength = params.getAnimationParams().getTailLength();
        float headThin = params.getAnimationParams().getHeadThin();
        float tailThin = params.getAnimationParams().getTailThin();
        float feather = params.getAnimationParams().getFeather();
        float tailFadePower = params.getAnimationParams().getTailFadePower();
        float segments = params.getAnimationParams().getSegments();
        StringBuilder sbM172x = AbstractC0073a.m172x("Animation Params: speed=", ", tailLength=", ", headThin=", speed, tailLength);
        AbstractC2834b.m8481B(sbM172x, headThin, ", tailThin=", tailThin, ", feather=");
        AbstractC2834b.m8481B(sbM172x, feather, ", tailFadePower=", tailFadePower, ", segments=");
        sbM172x.append(segments);
        Log.d(str2, sbM172x.toString());
        Log.d(this.TAG, "Blur Params: blurRadius=" + params.getBlurParams().getBlurRadius());
        Log.d(this.TAG, "=======================================");
        updateSizeParams(params.getViewParams());
        updateAnimationParams(params.getAnimationParams());
        updateColorParams(params.getColorParams());
        updateBlurParams(params.getBlurParams());
        ImageAdjustmentParams imageAdjustmentParams = params.getImageAdjustmentParams();
        if (imageAdjustmentParams != null) {
            updateImageAdjustmentParams(imageAdjustmentParams);
        }
    }

    public final void updateSizeInDp(int viewWidthInDp, int viewHeightInDp, int contentPaddingHorizontalInDp, int contentPaddingVerticalInDp, int cornerRadiusInDp, int lineThicknessInDp, float squirclePower) {
        float f11 = getResources().getDisplayMetrics().density;
        this.contentPaddingHorizontal = contentPaddingHorizontalInDp * f11;
        this.contentPaddingVertical = contentPaddingVerticalInDp * f11;
        this.lineThickness = lineThicknessInDp * f11;
        OuterGlowType outerGlowType = this.type;
        if (outerGlowType == OuterGlowType.RoundRect) {
            this.cornerRadius = cornerRadiusInDp * f11;
        } else if (outerGlowType == OuterGlowType.Squircle) {
            this.squirclePower = squirclePower;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = (int) (viewWidthInDp * f11);
        layoutParams.height = (int) (viewHeightInDp * f11);
        setLayoutParams(layoutParams);
    }

    public final void updateSizeParams(ViewParams param) {
        AbstractC6405j.m14278f(param, "param");
        updateSizeInDp(param.getViewWidth(), param.getViewHeight(), param.getContentPaddingHorizontal(), param.getContentPaddingVertical(), param.getCornerRadius(), param.getLineThickness(), param.getSquirclePower());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OuterGlowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public /* synthetic */ OuterGlowView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OuterGlowView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.TAG = "OuterGlowView";
        this.contentPaddingHorizontal = 10.0f;
        this.contentPaddingVertical = 10.0f;
        this.lineThickness = 4.0f;
        this.cornerRadius = 1.0f;
        this.squirclePower = 3.0f;
        this.type = OuterGlowType.RoundRect;
    }
}
