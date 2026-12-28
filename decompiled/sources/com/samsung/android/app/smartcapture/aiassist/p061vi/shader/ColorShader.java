package com.samsung.android.app.smartcapture.aiassist.p061vi.shader;

import android.graphics.RuntimeShader;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/shader/ColorShader;", "Landroid/graphics/RuntimeShader;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ColorShader extends RuntimeShader {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/shader/ColorShader$Companion;", "", "<init>", "()V", "SHADER", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ColorShader() {
        super("\n            uniform shader inputShader;\n            uniform shader gradientShader;\n            uniform vec2 uResolution;\n            uniform vec2 uStartPoint;\n            uniform float uDistance;\n            uniform float uTime;\n            uniform int uFinish;\n            \n            vec3 rgb_gradient(float x)\n            {\n                vec3 p = abs(fract(x + vec3(1.0, 2.0 / 3.0, 1.0 / 3.0)) * 6.0 - 3.0);\n                return clamp(p - 1.0, 0.0, 1.0);\n            }\n            \n            vec4 circle(vec2 uv, vec2 pos, float rad, vec3 color) {\n                float d = length(pos - uv) - rad;\n                float t = clamp(d, 0.0, 1.0);\n                return vec4(color, 1.0 - t);\n            }\n\n            vec3 rgb(float r, float g, float b) {\n                return vec3(r / 255.0, g / 255.0, b / 255.0);\n            }\n            mat2 rotate2d(float _angle){\n                return mat2(cos(_angle),-sin(_angle),\n                            sin(_angle),cos(_angle));\n            }\n            \n            vec4 main(vec2 fragCoord) {\n              vec2 uv = fragCoord / uResolution.xy;\n              vec2 center = uStartPoint;\n              vec4 background = vec4(0.0);\n              vec3 color = vec3(1.0);\n              vec4 cir = circle(uv, center, uDistance, color);\n              vec4 layer_circle = mix(background,cir, cir.a);\n              \n            vec4 gradient = gradientShader.eval(uv * uResolution.xy);\n\n            if(uFinish == 1){\n                return gradient; \n            }\n            return gradient * layer_circle.a;\n            }\n        ");
    }
}
