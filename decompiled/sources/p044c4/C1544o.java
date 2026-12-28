package p044c4;

import android.graphics.Color;
import android.graphics.RuntimeShader;
import android.os.Build;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;

/* JADX INFO: renamed from: c4.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1544o {

    /* JADX INFO: renamed from: h */
    public static final float[] f6295h;

    /* JADX INFO: renamed from: i */
    public static final float[] f6296i;

    /* JADX INFO: renamed from: j */
    public static final float[] f6297j;

    /* JADX INFO: renamed from: k */
    public static final float[] f6298k;

    /* JADX INFO: renamed from: l */
    public static final float[][] f6299l;

    /* JADX INFO: renamed from: m */
    public static final float[][] f6300m;

    /* JADX INFO: renamed from: a */
    public RuntimeShader f6301a;

    /* JADX INFO: renamed from: b */
    public RuntimeShader f6302b;

    /* JADX INFO: renamed from: c */
    public RuntimeShader f6303c;

    /* JADX INFO: renamed from: d */
    public RuntimeShader f6304d;

    /* JADX INFO: renamed from: e */
    public boolean f6305e;

    /* JADX INFO: renamed from: f */
    public boolean f6306f;

    /* JADX INFO: renamed from: g */
    public boolean f6307g;

    static {
        float[] fArr = {0.38f, 0.0f, 0.54f, 1.0f};
        f6295h = fArr;
        float[] fArr2 = {0.62f, 0.0f, 0.74f, 1.0f};
        f6296i = fArr2;
        float[] fArr3 = {0.35f, 0.0f, 0.4f, 1.0f};
        f6297j = fArr3;
        float[] fArr4 = {0.35f, 0.0f, 0.6f, 1.0f};
        f6298k = fArr4;
        f6299l = new float[][]{fArr3, fArr4, new float[]{0.46f, 0.0f, 0.58f, 1.0f}, new float[]{0.8f, 0.0f, 0.35f, 1.0f}, new float[]{0.35f, 0.0f, 0.6f, 1.0f}};
        f6300m = new float[][]{fArr, fArr2, new float[]{0.42f, 0.0f, 0.58f, 1.0f}, new float[]{0.7f, 0.0f, 0.8f, 1.0f}};
    }

    /* JADX INFO: renamed from: b */
    public static void m3432b(RuntimeShader runtimeShader, int i11) {
        runtimeShader.setFloatUniform(WiggleAnimationConfig.KEY_COLORINT, Color.red(i11) / 255.0f, Color.green(i11) / 255.0f, Color.blue(i11) / 255.0f, 1.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m3433c(RuntimeShader runtimeShader, float[] fArr) {
        runtimeShader.setFloatUniform("easing", fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    /* JADX INFO: renamed from: a */
    public final RuntimeShader m3434a(int i11, float[] fArr) {
        int i12 = Build.VERSION.SDK_INT;
        RuntimeShader runtimeShader = new RuntimeShader("uniform float2 resolution;uniform vec4 color;uniform float startAlpha;uniform vec4 easing;uniform float ditherStrength;uniform int customXfer;float cubicBezier(float t, float x1, float y1, float x2, float y2) {    if (t <= 0.0) return 0.0;    if (t >= 1.0) return 1.0;    float s = t;    float u2, s2, s3;    for (int i = 0; i < 6; i++) {        float u = 1.0 - s;        u2 = u * u;        s2 = s * s;        float x_current = 3.0 * u2 * s * x1 + 3.0 * u * s2 * x2 + s2 * s;        float dx_ds = 3.0 * u2 * x1 + 6.0 * u * s * (x2 - x1) + 3.0 * s2 * (1.0 - x2);        if (abs(dx_ds) < 0.0001) break;        s = s - (x_current - t) / dx_ds;        s = clamp(s, 0.0, 1.0);        if (abs(x_current - t) < 0.0001) break;    }    float u = 1.0 - s;    u2 = u * u;    s2 = s * s;    s3 = s2 * s;    return 3.0 * u2 * s * y1 + 3.0 * u * s2 * y2 + s3;}float random(vec2 st) {    return fract(sin(dot(st.xy, vec2(12.9898,78.233))) * 43758.5453123);}float n2rand_faster(vec2 n, float k) {     float nrnd0 = random( n );     float orig = k * (nrnd0 * 2.0 - 1.0);     nrnd0 = orig * inversesqrt(abs(orig));     nrnd0 = max(-k, nrnd0);     nrnd0 = k * (nrnd0 - sign(orig));     return nrnd0;}vec3 randomDither(vec2 uv, vec3 col) {    float bitError = ditherStrength/255.0;    float r = n2rand_faster(uv, 1.0);    return col + vec3(r * bitError);}float randomDither2(vec2 uv, float alpha) {    float bitError = ditherStrength/255.0;    float r = n2rand_faster(uv, 1.0);    return alpha + (r * bitError);}vec4 main(vec2 fragCoord) {    float t = clamp(fragCoord.y / resolution.y, 0.0, 1.0);    t = clamp(t * (1.0 - startAlpha) + startAlpha, 0.0, 1.0);    float eased;    eased = 1.0 - cubicBezier(t, easing.x, easing.y, easing.z, easing.w);    float alpha = clamp(eased, 0.0, 1.0);    if (ditherStrength > 0.0) {        alpha = randomDither2(abs(fragCoord), alpha);    }    if (customXfer == 0) {        return vec4(color.rgb * alpha, alpha);    } else {        return vec4(color.rgb, alpha);    }}");
        int i13 = 0;
        if (!this.f6307g && i12 >= 37) {
            i13 = 1;
        }
        runtimeShader.setIntUniform("customXfer", i13);
        runtimeShader.setFloatUniform("resolution", 1.0f, 1.0f);
        runtimeShader.setFloatUniform("startAlpha", 0.04f);
        m3433c(runtimeShader, fArr);
        m3432b(runtimeShader, i11);
        runtimeShader.setFloatUniform("ditherStrength", 3.0f);
        return runtimeShader;
    }
}
