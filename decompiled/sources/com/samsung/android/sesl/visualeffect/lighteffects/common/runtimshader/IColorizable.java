package com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.PointF;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J$\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\nH\u0016¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/IColorizable;", "", "setTintTexture", "", "bitmap", "Landroid/graphics/Bitmap;", "setTintShader", "tintShader", "Landroid/graphics/Shader;", "tintFragSize", "Landroid/graphics/PointF;", "currentShader", "Landroid/graphics/RuntimeShader;", "setTintShaderUniforms", "tintShaderSize", "setTintFlipDirection", "flip", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface IColorizable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String DECLARE_TINT_SHADER = "\nuniform shader tintShader;\nuniform half2 uTintShaderSize;\n// TODO possible for any transforming with mat3 for trs, but currently just for flipping since there's no requirements at least now.\nuniform half2 uTintFlipDirection; \n\nhalf useTint() {\n    return step(0.01, abs(uTintShaderSize.x * uTintShaderSize.y)); \n}\n    \nhalf4 texTint(half2 uv) {\n    uv = mix(uv, half2(1 - uv.x, uv.y), step(0.5, uTintFlipDirection.x));\n    return tintShader.eval(uv * uTintShaderSize);\n}\n\n// get tint color aligned center\nhalf3 getTintColor(half2 uv, half2 resolution) {\n    half2 guv = uv;\n    half asp = resolution.x / resolution.y;\n    if (asp > 1) {\n        guv.y /= asp;\n        guv.y += 0.5 * (1 - 1 / asp);\n    } else {\n        guv.x *= asp;\n        guv.x += 0.5 * (1 - asp);\n    }\n    return clamp(texTint(guv).rgb, half3(0), half3(1));\n}\n\n// get tint color aligned center\nhalf4 getTintColorAlpha(half2 uv, half2 resolution) {\n    half2 guv = uv;\n    half asp = resolution.x / resolution.y;\n    if (asp > 1) {\n        guv.y /= asp;\n        guv.y += 0.5 * (1 - 1 / asp);\n    } else {\n        guv.x *= asp;\n        guv.x += 0.5 * (1 - asp);\n    }\n    half4 tint = texTint(guv);\n    return clamp(tint, half4(0), half4(1));\n}\n        ";

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/IColorizable$Companion;", "", "<init>", "()V", "DECLARE_TINT_SHADER", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String DECLARE_TINT_SHADER = "\nuniform shader tintShader;\nuniform half2 uTintShaderSize;\n// TODO possible for any transforming with mat3 for trs, but currently just for flipping since there's no requirements at least now.\nuniform half2 uTintFlipDirection; \n\nhalf useTint() {\n    return step(0.01, abs(uTintShaderSize.x * uTintShaderSize.y)); \n}\n    \nhalf4 texTint(half2 uv) {\n    uv = mix(uv, half2(1 - uv.x, uv.y), step(0.5, uTintFlipDirection.x));\n    return tintShader.eval(uv * uTintShaderSize);\n}\n\n// get tint color aligned center\nhalf3 getTintColor(half2 uv, half2 resolution) {\n    half2 guv = uv;\n    half asp = resolution.x / resolution.y;\n    if (asp > 1) {\n        guv.y /= asp;\n        guv.y += 0.5 * (1 - 1 / asp);\n    } else {\n        guv.x *= asp;\n        guv.x += 0.5 * (1 - asp);\n    }\n    return clamp(texTint(guv).rgb, half3(0), half3(1));\n}\n\n// get tint color aligned center\nhalf4 getTintColorAlpha(half2 uv, half2 resolution) {\n    half2 guv = uv;\n    half asp = resolution.x / resolution.y;\n    if (asp > 1) {\n        guv.y /= asp;\n        guv.y += 0.5 * (1 - 1 / asp);\n    } else {\n        guv.x *= asp;\n        guv.x += 0.5 * (1 - asp);\n    }\n    half4 tint = texTint(guv);\n    return clamp(tint, half4(0), half4(1));\n}\n        ";

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void setTintFlipDirection(IColorizable iColorizable, RuntimeShader currentShader, PointF flip) {
            AbstractC6405j.m14278f(currentShader, "currentShader");
            AbstractC6405j.m14278f(flip, "flip");
            currentShader.setFloatUniform("uTintFlipDirection", flip.x, flip.y);
        }

        public static void setTintShaderUniforms(IColorizable iColorizable, RuntimeShader currentShader, Shader shader, PointF pointF) {
            AbstractC6405j.m14278f(currentShader, "currentShader");
            if (shader == null) {
                currentShader.setFloatUniform("uTintShaderSize", 0.0f, 0.0f);
            } else {
                currentShader.setInputShader("tintShader", shader);
                currentShader.setFloatUniform("uTintShaderSize", pointF != null ? pointF.x : 0.0f, pointF != null ? pointF.y : 0.0f);
            }
        }

        public static void setTintTexture(IColorizable iColorizable, RuntimeShader currentShader, Bitmap bitmap) {
            AbstractC6405j.m14278f(currentShader, "currentShader");
            if (bitmap == null) {
                currentShader.setFloatUniform("uTintShaderSize", 0.0f, 0.0f);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.DECAL;
            currentShader.setInputShader("tintShader", new BitmapShader(bitmap, tileMode, tileMode));
            currentShader.setFloatUniform("uTintShaderSize", bitmap.getWidth(), bitmap.getHeight());
        }
    }

    void setTintFlipDirection(RuntimeShader currentShader, PointF flip);

    void setTintShader(Shader tintShader, PointF tintFragSize);

    void setTintShaderUniforms(RuntimeShader currentShader, Shader tintShader, PointF tintShaderSize);

    void setTintTexture(Bitmap bitmap);

    void setTintTexture(RuntimeShader currentShader, Bitmap bitmap);
}
