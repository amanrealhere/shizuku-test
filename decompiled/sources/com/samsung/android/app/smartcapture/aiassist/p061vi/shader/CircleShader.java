package com.samsung.android.app.smartcapture.aiassist.p061vi.shader;

import android.graphics.RuntimeShader;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/shader/CircleShader;", "Landroid/graphics/RuntimeShader;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CircleShader extends RuntimeShader {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/shader/CircleShader$Companion;", "", "<init>", "()V", "SHADER", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public CircleShader() {
        super("\n            uniform shader spotLightMapShader;\n            uniform shader imageGradientShader;\n            uniform vec2 uResolution;\n            uniform vec2 uStartPoint;\n            uniform vec2 uLightMapSize;\n            uniform float uScale;\n            uniform float uOpacity;\n\n          vec2 relativeUv(vec2 uv, vec2 pos, float scale) {\n                float asp = uResolution.x / uResolution.y;\n                if (asp > 1) {\n                    pos.y /= asp;\n                    uv.y /= asp;\n                } else {\n                    pos.x *= asp;\n                    uv.x *= asp;\n                }\n                pos /= scale;\n                uv /= scale;\n                uv -= pos - vec2(0.5); // translate\n                return uv;\n            }\n            \n            float lightmap(vec2 uv, vec2 pos, float scale, float intensity) {\n                uv = relativeUv(uv, pos, scale);\n                return length(spotLightMapShader.eval(uv * uLightMapSize).rgb) / sqrt(3) * intensity;\n            }\n               \n            vec4 main(vec2 fragCoord) {\n                vec2 uv = fragCoord / uResolution.xy;\n\n                vec2 center = uStartPoint / uResolution.xy;\n                float circle_layer = lightmap(uv, center, uScale, uOpacity);\n                vec4 gradient = imageGradientShader.eval(uv * uResolution.xy);\n                return gradient * circle_layer;\n            }\n        ");
    }
}
