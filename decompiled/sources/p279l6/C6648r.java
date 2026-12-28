package p279l6;

import ac.C0222h;
import android.view.animation.AnimationUtils;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.RunnableC0467m;
import java.util.Arrays;
import p163g0.C4946c;
import p315n4.C7476g;

/* JADX INFO: renamed from: l6.r */
/* JADX INFO: loaded from: classes.dex */
public final class C6648r extends AbstractC6652v implements InterfaceC6656z, DynamicAnimation.OnAnimationUpdateListener {

    /* JADX INFO: renamed from: a */
    public long f28988a = -1;

    /* JADX INFO: renamed from: b */
    public boolean f28989b;

    /* JADX INFO: renamed from: c */
    public boolean f28990c;

    /* JADX INFO: renamed from: d */
    public SpringAnimation f28991d;

    /* JADX INFO: renamed from: e */
    public final C0222h f28992e;

    /* JADX INFO: renamed from: f */
    public RunnableC0467m f28993f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6623b0 f28994g;

    public C6648r(C6623b0 c6623b0) {
        this.f28994g = c6623b0;
        C0222h c0222h = new C0222h((char) 0, 10);
        long[] jArr = new long[20];
        c0222h.f677c = jArr;
        c0222h.f678d = new float[20];
        c0222h.f676b = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f28992e = c0222h;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    /* JADX INFO: renamed from: e */
    public final void mo464e(DynamicAnimation dynamicAnimation, float f11, float f12) {
        C6623b0 c6623b0 = this.f28994g;
        long jMax = Math.max(-1L, Math.min(c6623b0.f29026p2 + 1, Math.round(f11)));
        c6623b0.mo14691N(jMax, this.f28988a);
        this.f28988a = jMax;
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: g */
    public final void mo5670g(AbstractC6651u abstractC6651u) {
        this.f28990c = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m14725h() {
        int i11;
        if (this.f28991d != null) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f11 = this.f28988a;
        C0222h c0222h = this.f28992e;
        int i12 = c0222h.f676b;
        float[] fArr = (float[]) c0222h.f678d;
        long[] jArr = (long[]) c0222h.f677c;
        char c11 = 20;
        int i13 = (i12 + 1) % 20;
        c0222h.f676b = i13;
        jArr[i13] = jCurrentAnimationTimeMillis;
        fArr[i13] = f11;
        this.f28991d = new SpringAnimation(new C4946c(4));
        C7476g c7476g = new C7476g();
        c7476g.m16001a(1.0f);
        c7476g.m16002b(200.0f);
        SpringAnimation springAnimation = this.f28991d;
        springAnimation.f1774u = c7476g;
        springAnimation.m1240h(this.f28988a);
        this.f28991d.m1235b(this);
        SpringAnimation springAnimation2 = this.f28991d;
        int i14 = c0222h.f676b;
        long j11 = Long.MIN_VALUE;
        float fSqrt = 0.0f;
        if (i14 != 0 || jArr[i14] != Long.MIN_VALUE) {
            long j12 = jArr[i14];
            int i15 = 0;
            long j13 = j12;
            while (true) {
                long j14 = jArr[i14];
                if (j14 == j11) {
                    break;
                }
                float f12 = j12 - j14;
                float fAbs = Math.abs(j14 - j13);
                if (f12 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                if (i14 == 0) {
                    i14 = 20;
                }
                i14--;
                i15++;
                if (i15 >= 20) {
                    break;
                }
                j13 = j14;
                j11 = Long.MIN_VALUE;
            }
            if (i15 >= 2) {
                float f13 = 1000.0f;
                if (i15 == 2) {
                    int i16 = c0222h.f676b;
                    int i17 = i16 == 0 ? 19 : i16 - 1;
                    float f14 = jArr[i16] - jArr[i17];
                    if (f14 != 0.0f) {
                        fSqrt = ((fArr[i16] - fArr[i17]) / f14) * 1000.0f;
                    }
                } else {
                    int i18 = c0222h.f676b;
                    int i19 = ((i18 - i15) + 21) % 20;
                    int i21 = (i18 + 21) % 20;
                    long j15 = jArr[i19];
                    float f15 = fArr[i19];
                    int i22 = i19 + 1;
                    int i23 = i22 % 20;
                    float f16 = 0.0f;
                    while (i23 != i21) {
                        long j16 = jArr[i23];
                        char c12 = c11;
                        float f17 = f13;
                        float f18 = j16 - j15;
                        if (f18 == fSqrt) {
                            i11 = i22;
                        } else {
                            float f19 = fArr[i23];
                            int i24 = i22;
                            float f21 = (f19 - f15) / f18;
                            float fAbs2 = (Math.abs(f21) * (f21 - ((float) (Math.sqrt(2.0f * Math.abs(f16)) * ((double) Math.signum(f16)))))) + f16;
                            i11 = i24;
                            if (i23 == i11) {
                                fAbs2 *= 0.5f;
                            }
                            f16 = fAbs2;
                            f15 = f19;
                            j15 = j16;
                        }
                        i23 = (i23 + 1) % 20;
                        i22 = i11;
                        c11 = c12;
                        f13 = f17;
                        fSqrt = 0.0f;
                    }
                    fSqrt = ((float) (Math.sqrt(Math.abs(f16) * 2.0f) * ((double) Math.signum(f16)))) * f13;
                }
            }
        }
        springAnimation2.f1762a = fSqrt;
        SpringAnimation springAnimation3 = this.f28991d;
        springAnimation3.f1768g = this.f28994g.f29026p2 + 1;
        springAnimation3.f1769h = -1.0f;
        springAnimation3.m1238f(4.0f);
        this.f28991d.m1234a(new C6647q(0, this));
    }
}
