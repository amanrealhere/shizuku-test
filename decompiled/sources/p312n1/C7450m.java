package p312n1;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p299m1.AbstractC7044d0;
import p578y9.AbstractC12667uc;

/* JADX INFO: renamed from: n1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C7450m extends AbstractC7440c {

    /* JADX INFO: renamed from: d */
    public static final float[] f31177d;

    /* JADX INFO: renamed from: e */
    public static final float[] f31178e;

    /* JADX INFO: renamed from: f */
    public static final float[] f31179f;

    /* JADX INFO: renamed from: g */
    public static final float[] f31180g;

    static {
        float[] fArrM15984h = AbstractC7448k.m15984h(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, AbstractC7448k.m15979c(C7438a.f31131b.f31132a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f31177d = fArrM15984h;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f31178e = fArr;
        f31179f = AbstractC7448k.m15983g(fArrM15984h);
        f31180g = AbstractC7448k.m15983g(fArr);
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: a */
    public final float mo15966a(int i11) {
        return i11 == 0 ? 1.0f : 0.5f;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: b */
    public final float mo15967b(int i11) {
        return i11 == 0 ? 0.0f : -0.5f;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: d */
    public final long mo15969d(float f11, float f12, float f13) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (f12 < -0.5f) {
            f12 = -0.5f;
        }
        if (f12 > 0.5f) {
            f12 = 0.5f;
        }
        if (f13 < -0.5f) {
            f13 = -0.5f;
        }
        float f14 = f13 <= 0.5f ? f13 : 0.5f;
        float[] fArr = f31180g;
        float f15 = (fArr[6] * f14) + (fArr[3] * f12) + (fArr[0] * f11);
        float f16 = (fArr[7] * f14) + (fArr[4] * f12) + (fArr[1] * f11);
        float f17 = (fArr[8] * f14) + (fArr[5] * f12) + (fArr[2] * f11);
        float f18 = f15 * f15 * f15;
        float f19 = f16 * f16 * f16;
        float f21 = f17 * f17 * f17;
        float[] fArr2 = f31179f;
        return (((long) Float.floatToRawIntBits((fArr2[6] * f21) + ((fArr2[3] * f19) + (fArr2[0] * f18)))) << 32) | (SeslTokenColorPrimitives.basic_token_gray_white & ((long) Float.floatToRawIntBits((fArr2[7] * f21) + (fArr2[4] * f19) + (fArr2[1] * f18))));
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: e */
    public final float mo15970e(float f11, float f12, float f13) {
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (f12 < -0.5f) {
            f12 = -0.5f;
        }
        if (f12 > 0.5f) {
            f12 = 0.5f;
        }
        if (f13 < -0.5f) {
            f13 = -0.5f;
        }
        float f14 = f13 <= 0.5f ? f13 : 0.5f;
        float[] fArr = f31180g;
        float f15 = (fArr[6] * f14) + (fArr[3] * f12) + (fArr[0] * f11);
        float f16 = (fArr[7] * f14) + (fArr[4] * f12) + (fArr[1] * f11);
        float f17 = (fArr[8] * f14) + (fArr[5] * f12) + (fArr[2] * f11);
        float f18 = f15 * f15 * f15;
        float f19 = f16 * f16 * f16;
        float f21 = f17 * f17 * f17;
        float[] fArr2 = f31179f;
        return (fArr2[8] * f21) + (fArr2[5] * f19) + (fArr2[2] * f18);
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: f */
    public final long mo15971f(float f11, float f12, float f13, float f14, AbstractC7440c abstractC7440c) {
        float[] fArr = f31177d;
        float f15 = (fArr[6] * f13) + (fArr[3] * f12) + (fArr[0] * f11);
        float f16 = (fArr[7] * f13) + (fArr[4] * f12) + (fArr[1] * f11);
        float f17 = (fArr[8] * f13) + (fArr[5] * f12) + (fArr[2] * f11);
        float fM22181a = AbstractC12667uc.m22181a(f15);
        float fM22181a2 = AbstractC12667uc.m22181a(f16);
        float fM22181a3 = AbstractC12667uc.m22181a(f17);
        float[] fArr2 = f31178e;
        return AbstractC7044d0.m15262a((fArr2[6] * fM22181a3) + (fArr2[3] * fM22181a2) + (fArr2[0] * fM22181a), (fArr2[7] * fM22181a3) + (fArr2[4] * fM22181a2) + (fArr2[1] * fM22181a), (fArr2[8] * fM22181a3) + (fArr2[5] * fM22181a2) + (fArr2[2] * fM22181a), f14, abstractC7440c);
    }
}
