package p312n1;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p299m1.AbstractC7044d0;

/* JADX INFO: renamed from: n1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C7449l extends AbstractC7440c {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f31176d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7449l(long j11, String str, int i11, int i12) {
        super(i11, j11, str);
        this.f31176d = i12;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: a */
    public final float mo15966a(int i11) {
        switch (this.f31176d) {
            case 0:
                return i11 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: b */
    public final float mo15967b(int i11) {
        switch (this.f31176d) {
            case 0:
                return i11 == 0 ? 0.0f : -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: d */
    public final long mo15969d(float f11, float f12, float f13) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        switch (this.f31176d) {
            case 0:
                if (f11 < 0.0f) {
                    f11 = 0.0f;
                }
                if (f11 > 100.0f) {
                    f11 = 100.0f;
                }
                if (f12 < -128.0f) {
                    f12 = -128.0f;
                }
                if (f12 > 128.0f) {
                    f12 = 128.0f;
                }
                float f14 = (f11 + 16.0f) / 116.0f;
                float f15 = (f12 * 0.002f) + f14;
                float f16 = f15 > 0.20689656f ? f15 * f15 * f15 : (f15 - 0.13793103f) * 0.12841855f;
                float f17 = f14 > 0.20689656f ? f14 * f14 * f14 : (f14 - 0.13793103f) * 0.12841855f;
                float[] fArr = AbstractC7448k.f31175e;
                float f18 = f16 * fArr[0];
                float f19 = f17 * fArr[1];
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(f18);
                long jFloatToRawIntBits4 = Float.floatToRawIntBits(f19);
                jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
                jFloatToRawIntBits2 = SeslTokenColorPrimitives.basic_token_gray_white & jFloatToRawIntBits4;
                break;
            default:
                if (f11 < -2.0f) {
                    f11 = -2.0f;
                }
                if (f11 > 2.0f) {
                    f11 = 2.0f;
                }
                if (f12 < -2.0f) {
                    f12 = -2.0f;
                }
                float f21 = f12 <= 2.0f ? f12 : 2.0f;
                jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f11)) << 32;
                jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f21)) & SeslTokenColorPrimitives.basic_token_gray_white;
                break;
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: e */
    public final float mo15970e(float f11, float f12, float f13) {
        switch (this.f31176d) {
            case 0:
                if (f11 < 0.0f) {
                    f11 = 0.0f;
                }
                if (f11 > 100.0f) {
                    f11 = 100.0f;
                }
                if (f13 < -128.0f) {
                    f13 = -128.0f;
                }
                if (f13 > 128.0f) {
                    f13 = 128.0f;
                }
                float f14 = ((f11 + 16.0f) / 116.0f) - (f13 * 0.005f);
                return (f14 > 0.20689656f ? f14 * f14 * f14 : 0.12841855f * (f14 - 0.13793103f)) * AbstractC7448k.f31175e[2];
            default:
                if (f13 < -2.0f) {
                    f13 = -2.0f;
                }
                if (f13 > 2.0f) {
                    return 2.0f;
                }
                return f13;
        }
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: f */
    public final long mo15971f(float f11, float f12, float f13, float f14, AbstractC7440c abstractC7440c) {
        switch (this.f31176d) {
            case 0:
                float[] fArr = AbstractC7448k.f31175e;
                float f15 = f11 / fArr[0];
                float f16 = f12 / fArr[1];
                float f17 = f13 / fArr[2];
                float fCbrt = f15 > 0.008856452f ? (float) Math.cbrt(f15) : (f15 * 7.787037f) + 0.13793103f;
                float fCbrt2 = f16 > 0.008856452f ? (float) Math.cbrt(f16) : (f16 * 7.787037f) + 0.13793103f;
                float fCbrt3 = f17 > 0.008856452f ? (float) Math.cbrt(f17) : (f17 * 7.787037f) + 0.13793103f;
                float f18 = (116.0f * fCbrt2) - 16.0f;
                float f19 = (fCbrt - fCbrt2) * 500.0f;
                float f21 = (fCbrt2 - fCbrt3) * 200.0f;
                if (f18 < 0.0f) {
                    f18 = 0.0f;
                }
                if (f18 > 100.0f) {
                    f18 = 100.0f;
                }
                if (f19 < -128.0f) {
                    f19 = -128.0f;
                }
                if (f19 > 128.0f) {
                    f19 = 128.0f;
                }
                if (f21 < -128.0f) {
                    f21 = -128.0f;
                }
                return AbstractC7044d0.m15262a(f18, f19, f21 <= 128.0f ? f21 : 128.0f, f14, abstractC7440c);
            default:
                if (f11 < -2.0f) {
                    f11 = -2.0f;
                }
                if (f11 > 2.0f) {
                    f11 = 2.0f;
                }
                if (f12 < -2.0f) {
                    f12 = -2.0f;
                }
                if (f12 > 2.0f) {
                    f12 = 2.0f;
                }
                if (f13 < -2.0f) {
                    f13 = -2.0f;
                }
                return AbstractC7044d0.m15262a(f11, f12, f13 <= 2.0f ? f13 : 2.0f, f14, abstractC7440c);
        }
    }
}
