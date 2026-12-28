package p044c4;

import af.C0254l;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p301m3.AbstractC7140c;
import p545x9.AbstractC11804m6;
import p545x9.AbstractC11831o9;

/* JADX INFO: renamed from: c4.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1543n implements InterfaceC1535f {

    /* JADX INFO: renamed from: A */
    public boolean f6255A;

    /* JADX INFO: renamed from: B */
    public boolean f6256B;

    /* JADX INFO: renamed from: C */
    public boolean f6257C;

    /* JADX INFO: renamed from: D */
    public float f6258D;

    /* JADX INFO: renamed from: E */
    public int f6259E;

    /* JADX INFO: renamed from: F */
    public int f6260F;

    /* JADX INFO: renamed from: G */
    public boolean f6261G;

    /* JADX INFO: renamed from: H */
    public boolean f6262H;

    /* JADX INFO: renamed from: I */
    public final C1540k f6263I;

    /* JADX INFO: renamed from: J */
    public final C1538i f6264J;

    /* JADX INFO: renamed from: K */
    public final C1538i f6265K;

    /* JADX INFO: renamed from: L */
    public final C1538i f6266L;

    /* JADX INFO: renamed from: M */
    public final C1538i f6267M;

    /* JADX INFO: renamed from: N */
    public final C1538i f6268N;

    /* JADX INFO: renamed from: a */
    public Paint f6269a = new Paint();

    /* JADX INFO: renamed from: b */
    public final Matrix f6270b = new Matrix();

    /* JADX INFO: renamed from: c */
    public final C1544o f6271c;

    /* JADX INFO: renamed from: d */
    public float f6272d;

    /* JADX INFO: renamed from: e */
    public boolean f6273e;

    /* JADX INFO: renamed from: f */
    public int f6274f;

    /* JADX INFO: renamed from: g */
    public int f6275g;

    /* JADX INFO: renamed from: h */
    public int f6276h;

    /* JADX INFO: renamed from: i */
    public int f6277i;

    /* JADX INFO: renamed from: j */
    public int f6278j;

    /* JADX INFO: renamed from: k */
    public Rect f6279k;

    /* JADX INFO: renamed from: l */
    public final Context f6280l;

    /* JADX INFO: renamed from: m */
    public View f6281m;

    /* JADX INFO: renamed from: n */
    public int f6282n;

    /* JADX INFO: renamed from: o */
    public int f6283o;

    /* JADX INFO: renamed from: p */
    public int f6284p;

    /* JADX INFO: renamed from: q */
    public int f6285q;

    /* JADX INFO: renamed from: r */
    public int f6286r;

    /* JADX INFO: renamed from: s */
    public boolean f6287s;

    /* JADX INFO: renamed from: t */
    public boolean f6288t;

    /* JADX INFO: renamed from: u */
    public boolean f6289u;

    /* JADX INFO: renamed from: v */
    public boolean f6290v;

    /* JADX INFO: renamed from: w */
    public boolean f6291w;

    /* JADX INFO: renamed from: x */
    public boolean f6292x;

    /* JADX INFO: renamed from: y */
    public boolean f6293y;

    /* JADX INFO: renamed from: z */
    public boolean f6294z;

    public C1543n(Context context) {
        C1544o c1544o = new C1544o();
        c1544o.f6301a = null;
        c1544o.f6302b = null;
        c1544o.f6303c = null;
        c1544o.f6304d = null;
        int color = 0;
        c1544o.f6305e = false;
        c1544o.f6306f = false;
        c1544o.f6307g = false;
        this.f6271c = c1544o;
        this.f6272d = -1.0f;
        this.f6273e = false;
        this.f6274f = 0;
        this.f6275g = 0;
        this.f6277i = -1;
        this.f6278j = -1;
        this.f6283o = 0;
        this.f6284p = 0;
        this.f6285q = -1;
        this.f6286r = 0;
        this.f6287s = false;
        this.f6288t = false;
        this.f6289u = false;
        this.f6290v = false;
        this.f6291w = false;
        this.f6292x = false;
        this.f6293y = false;
        this.f6294z = false;
        this.f6255A = false;
        this.f6256B = false;
        this.f6257C = true;
        this.f6258D = 1.0f;
        this.f6259E = -1;
        this.f6260F = -1;
        this.f6261G = false;
        this.f6262H = false;
        this.f6264J = new C1538i(this);
        this.f6265K = new C1538i(this);
        this.f6266L = new C1538i(this);
        this.f6267M = new C1538i(this);
        this.f6268N = new C1538i(this);
        this.f6280l = context;
        this.f6263I = new C1540k(context.getResources());
        if (Build.VERSION.SDK_INT >= 36) {
            m3428l(0, null);
        } else {
            try {
                color = context.getColor(context.getResources().getIdentifier((context.getResources().getConfiguration().uiMode & 48) == 32 ? "sesl_round_and_bgcolor_dark" : "sesl_round_and_bgcolor_light", WiggleAnimationConfig.KEY_COLORINT, context.getPackageName()));
            } catch (Resources.NotFoundException unused) {
            }
            m3428l(color, null);
        }
    }

    @Override // p044c4.InterfaceC1535f
    /* JADX INFO: renamed from: a */
    public final void mo3412a(int i11) {
        float f11 = this.f6272d;
        if (f11 > 0.0f) {
            i11 = (int) (f11 * i11);
        }
        this.f6274f = Math.max(0, i11);
    }

    /* JADX INFO: renamed from: b */
    public final void m3418b(int i11) {
        int i12 = i11 & CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
        this.f6282n = i12;
        C1544o c1544o = this.f6271c;
        RuntimeShader runtimeShader = c1544o.f6301a;
        if (runtimeShader != null) {
            C1544o.m3432b(runtimeShader, i12);
        }
        RuntimeShader runtimeShader2 = c1544o.f6302b;
        if (runtimeShader2 != null) {
            C1544o.m3432b(runtimeShader2, i12);
        }
        RuntimeShader runtimeShader3 = c1544o.f6303c;
        if (runtimeShader3 != null) {
            C1544o.m3432b(runtimeShader3, i12);
        }
        RuntimeShader runtimeShader4 = c1544o.f6304d;
        if (runtimeShader4 != null) {
            C1544o.m3432b(runtimeShader4, i12);
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m3419c() {
        boolean z9 = this.f6293y;
        C1540k c1540k = this.f6263I;
        if (z9 && this.f6255A) {
            return c1540k.f6248h;
        }
        return this.f6261G ? c1540k.f6249i : c1540k.f6247g;
    }

    /* JADX INFO: renamed from: d */
    public final void m3420d() {
        C1538i c1538i = this.f6265K;
        c1538i.m3415a();
        C1538i c1538i2 = this.f6266L;
        c1538i2.m3415a();
        C1538i c1538i3 = this.f6267M;
        c1538i3.m3415a();
        C1538i c1538i4 = this.f6268N;
        c1538i4.m3415a();
        c1538i.f6239b = 0;
        c1538i2.f6239b = 0;
        c1538i3.f6239b = 0;
        c1538i4.f6239b = 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m3421e() {
        if (!this.f6292x) {
            this.f6272d = -1.0f;
            return;
        }
        int i11 = this.f6286r;
        C1540k c1540k = this.f6263I;
        if (i11 > 0) {
            this.f6272d = c1540k.f6244d / c1540k.f6243c;
        } else {
            this.f6272d = c1540k.f6242b / c1540k.f6241a;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3422f() {
        int i11 = this.f6282n;
        float[] fArr = C1544o.f6295h;
        C1544o c1544o = this.f6271c;
        c1544o.f6301a = c1544o.m3434a(i11, fArr);
        c1544o.f6302b = c1544o.m3434a(i11, C1544o.f6297j);
        if (c1544o.f6305e) {
            c1544o.f6303c = c1544o.m3434a(this.f6282n, C1544o.f6296i);
        } else {
            c1544o.f6303c = null;
        }
        if (c1544o.f6306f) {
            c1544o.f6304d = c1544o.m3434a(this.f6282n, C1544o.f6298k);
        } else {
            c1544o.f6304d = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3423g() {
        try {
            return Settings.Global.getInt(this.f6280l.getContentResolver(), "sem_task_bar_available", 0) == 1;
        } catch (Exception e2) {
            Log.w("SeslFadingEdgeHelperImpl", "Failed to check task bar availability", e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3424h(Canvas canvas, int i11, int i12, int i13, int i14) {
        if (this.f6273e) {
            int iMax = 0;
            m3431o(false);
            m3430n(false);
            View view = this.f6281m;
            if (view != null && this.f6257C) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int i15 = iArr[1];
                int height = this.f6281m.getHeight() + i15;
                int height2 = this.f6281m.getRootView().getHeight();
                int iMax2 = height - height2;
                if (iMax2 > 0) {
                    Rect rect = new Rect();
                    this.f6281m.getLocalVisibleRect(rect);
                    iMax2 += Math.max(0, height2 - (i15 + rect.bottom));
                }
                iMax = Math.max(0, iMax2);
            }
            this.f6284p = iMax;
            int i16 = i14 - iMax;
            int i17 = this.f6288t ? this.f6266L.f6239b : this.f6265K.f6239b;
            if (i12 + i17 > i16 - i17) {
                i17 = (i16 - i12) / 2;
            }
            int i18 = this.f6289u ? this.f6268N.f6239b : this.f6267M.f6239b;
            if (i12 + i18 > i16 - i18) {
                i18 = (i16 - i12) / 2;
            }
            int i19 = this.f6264J.f6239b;
            if (i19 == 0) {
                i19 = this.f6282n;
            }
            if (i19 == 0) {
                this.f6276h = canvas.getSaveCount();
                this.f6277i = -1;
                this.f6278j = -1;
                if (!this.f6290v) {
                    this.f6277i = AbstractC11831o9.m21149a(canvas, i11, i12, i13, i17 + i12);
                }
                if (!this.f6291w) {
                    this.f6278j = AbstractC11831o9.m21149a(canvas, i11, i16 - i18, i13, i16);
                }
            }
            this.f6279k = new Rect(i11, i12, i13, i16);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m3425i(Canvas canvas, EnumC1539j enumC1539j, int i11, int i12, float f11, float f12) {
        RuntimeShader runtimeShader;
        Matrix matrix = this.f6270b;
        matrix.setScale(1.0f, i11);
        if (enumC1539j.m3417a() > 0.0f) {
            matrix.postRotate(enumC1539j.m3417a());
        }
        matrix.postTranslate(f11, f12);
        EnumC1539j enumC1539j2 = EnumC1539j.TOP;
        boolean z9 = false;
        boolean z11 = enumC1539j == enumC1539j2;
        if (!z11 ? !(!this.f6293y || !this.f6255A) : !(!this.f6292x || !this.f6294z)) {
            z9 = true;
        }
        C1544o c1544o = this.f6271c;
        if (z11) {
            if (!z9 || (runtimeShader = c1544o.f6303c) == null) {
                runtimeShader = c1544o.f6301a;
            }
        } else if (!z9 || (runtimeShader = c1544o.f6304d) == null) {
            runtimeShader = c1544o.f6302b;
        }
        if (runtimeShader != null) {
            runtimeShader.setLocalMatrix(matrix);
            this.f6269a.setShader(runtimeShader);
            int i13 = this.f6264J.f6239b;
            if (i13 == 0) {
                i13 = this.f6282n;
            }
            if (i13 == 0) {
                if (i12 > 0) {
                    Paint paint = this.f6269a;
                    Method methodM21105d = AbstractC11804m6.m21105d(Canvas.class, "restoreUnclippedLayer", Integer.TYPE, Paint.class);
                    if (methodM21105d != null) {
                        AbstractC11804m6.m21109h(canvas, methodM21105d, Integer.valueOf(i12), paint);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i11 > 0) {
                try {
                    if (enumC1539j == enumC1539j2) {
                        Rect rect = this.f6279k;
                        float f13 = rect.left;
                        int i14 = rect.top;
                        canvas.drawRect(f13, i14, rect.right, i14 + i11, this.f6269a);
                        return;
                    }
                    Rect rect2 = this.f6279k;
                    float f14 = rect2.left;
                    int i15 = rect2.bottom;
                    canvas.drawRect(f14, i15 - i11, rect2.right, i15, this.f6269a);
                } catch (Exception e2) {
                    Log.e("SeslFadingEdgeHelperImpl", "Unable to draw on Canvas.", e2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:9:0x0010  */
    /* JADX INFO: renamed from: j */
    public final void m3426j(Canvas canvas, InterfaceC1534e interfaceC1534e) {
        Rect rect;
        int iMin;
        int i11;
        int i12;
        int iMax = 0;
        if (!this.f6273e || (rect = this.f6279k) == null) {
            this.f6259E = 0;
            this.f6260F = 0;
            return;
        }
        if (this.f6281m == null) {
            iMin = 0;
        } else {
            int i13 = rect.top;
            int i14 = rect.bottom;
            int i15 = this.f6288t ? this.f6266L.f6239b : this.f6265K.f6239b;
            if (i13 + i15 > i14 - i15) {
                i15 = (i14 - i13) / 2;
            }
            int iMax2 = Math.max(i15, 0);
            if (iMax2 == 0) {
                iMin = 0;
            } else {
                int iMax3 = Math.max(interfaceC1534e.mo2043q(), 0);
                int iMax4 = Math.max(interfaceC1534e.mo2040b() - interfaceC1534e.mo2042f(), 0);
                int iMin2 = Math.min(Math.round(iMax3 * this.f6258D), iMax2);
                if (interfaceC1534e.mo3411l() && iMax4 > 0 && iMax4 < iMax2) {
                    iMin2 = Math.min(Math.round((iMin2 / iMax4) * iMax2), iMax2);
                }
                if (!this.f6256B) {
                    View view = this.f6281m;
                    if (view == null) {
                        i11 = 0;
                    } else {
                        int[] iArr = new int[2];
                        view.getLocationInWindow(iArr);
                        i11 = iArr[1];
                    }
                    if (i11 >= 0) {
                        iMin2 = Math.max(iMin2 - i11, 0);
                    }
                }
                iMin = Math.min(Math.max(this.f6274f, iMin2), i15);
            }
        }
        if (this.f6281m != null) {
            Rect rect2 = this.f6279k;
            int i16 = rect2.top;
            int i17 = rect2.bottom;
            int i18 = this.f6289u ? this.f6268N.f6239b : this.f6267M.f6239b;
            if (i16 + i18 > i17 - i18) {
                i18 = (i17 - i16) / 2;
            }
            int iMax5 = Math.max(i18, 0);
            if (iMax5 != 0) {
                int iMax6 = Math.max(interfaceC1534e.mo2043q(), 0);
                int iMax7 = Math.max(Math.max(interfaceC1534e.mo2040b() + this.f6284p, 0) - Math.max(interfaceC1534e.mo2042f(), 0), 0);
                int iMax8 = Math.max(iMax7 - iMax6, 0);
                if (interfaceC1534e.mo2039a()) {
                    float fMo2041e = interfaceC1534e.mo2041e();
                    if (this.f6284p != 0 || fMo2041e <= 0.0f) {
                        iMax8 = iMax5;
                    } else {
                        iMax8 = (int) ((1.0f - fMo2041e) * iMax5);
                    }
                } else if (this.f6284p > 0) {
                    iMax8 = iMax5;
                } else if (interfaceC1534e.mo3411l() && iMax7 > 0 && iMax7 < iMax5) {
                    iMax8 = Math.min(Math.round((iMax8 / iMax7) * iMax5), iMax5);
                }
                iMax = Math.max(this.f6275g, Math.min(iMax8, iMax5));
            }
        }
        int i19 = iMax;
        if (!this.f6291w) {
            Rect rect3 = this.f6279k;
            m3425i(canvas, EnumC1539j.BOTTOM, i19, this.f6278j, rect3.left, rect3.bottom);
        }
        if (this.f6290v) {
            i12 = iMin;
        } else {
            Rect rect4 = this.f6279k;
            i12 = iMin;
            m3425i(canvas, EnumC1539j.TOP, i12, this.f6277i, rect4.left, rect4.top);
        }
        this.f6259E = i12;
        this.f6260F = i19;
        int i21 = this.f6264J.f6239b;
        if (i21 == 0) {
            i21 = this.f6282n;
        }
        if (i21 == 0) {
            canvas.restoreToCount(this.f6276h);
        }
        this.f6279k = null;
    }

    /* JADX INFO: renamed from: k */
    public final void m3427k(boolean z9) {
        boolean z11;
        if (this.f6273e) {
            boolean z12 = false;
            if (!this.f6292x || this.f6294z == z9) {
                z11 = false;
            } else {
                this.f6294z = z9;
                m3421e();
                m3431o(false);
                z11 = true;
            }
            if (this.f6293y && this.f6255A != z9) {
                this.f6255A = z9;
                m3430n(false);
                z12 = true;
            }
            if (z11 || z12) {
                C1540k c1540k = this.f6263I;
                if (z11) {
                    this.f6265K.m3416b((this.f6292x && this.f6294z) ? c1540k.f6242b : c1540k.f6241a, true);
                    this.f6266L.m3416b((this.f6292x && this.f6294z) ? c1540k.f6244d : c1540k.f6243c, true);
                }
                if (z12) {
                    this.f6267M.m3416b((this.f6293y && this.f6255A) ? c1540k.f6246f : c1540k.f6245e, true);
                    this.f6268N.m3416b(m3419c(), true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3428l(final int i11, final Runnable runnable) {
        Paint paint = new Paint();
        this.f6269a = paint;
        if (Build.VERSION.SDK_INT < 37 || this.f6262H) {
            paint.setXfermode(new PorterDuffXfermode(i11 == 0 ? PorterDuff.Mode.DST_OUT : PorterDuff.Mode.SRC_OVER));
        } else {
            this.f6269a.setXfermode(AbstractC1536g.m3413a(i11 == 0 ? "vec4 main(half4 src, half4 dst) {    half alpha = (1-src.a)*dst.a;    half3 color =  (1-src.a)*dst.rgb;    return vec4(color.rgb, alpha);}" : "vec4 main(half4 src, half4 dst) {    half alpha = src.a + (1-src.a)*dst.a;    half3 color = src.rgb* src.a + (1-src.a)*dst.rgb;    return vec4(color.rgb, alpha);}"));
        }
        final C1538i c1538i = this.f6264J;
        if (runnable != null) {
            final int i12 = c1538i.f6239b;
            if (i12 == 0) {
                i12 = this.f6282n;
            }
            if (i12 != 0 && i11 != 0) {
                ValueAnimator valueAnimator = c1538i.f6238a;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    c1538i.f6238a.cancel();
                }
                c1538i.f6239b = i11;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                c1538i.f6238a = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(300L);
                c1538i.f6238a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: c4.h
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        C1538i c1538i2 = c1538i;
                        c1538i2.getClass();
                        c1538i2.f6240c.m3418b(AbstractC7140c.m15469c(valueAnimator2.getAnimatedFraction(), i12, i11));
                        runnable.run();
                    }
                });
                c1538i.f6238a.start();
                return;
            }
        }
        ValueAnimator valueAnimator2 = c1538i.f6238a;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            c1538i.f6238a.cancel();
        }
        c1538i.f6239b = i11;
        m3418b(i11);
    }

    /* JADX INFO: renamed from: m */
    public final void m3429m(boolean z9, boolean z11, boolean z12) {
        boolean z13 = this.f6273e && !(this.f6292x == z11 && this.f6293y == z12);
        this.f6273e = z9;
        this.f6292x = z11;
        this.f6293y = z12;
        this.f6294z = z11;
        this.f6255A = z12;
        C1544o c1544o = this.f6271c;
        c1544o.f6305e = z11;
        c1544o.f6306f = z12;
        C0254l c0254l = null;
        if (z9) {
            this.f6261G = m3423g();
            boolean z14 = this.f6292x;
            C1540k c1540k = this.f6263I;
            int i11 = (z14 && this.f6294z) ? c1540k.f6242b : c1540k.f6241a;
            int i12 = (z14 && this.f6294z) ? c1540k.f6244d : c1540k.f6243c;
            int i13 = (this.f6293y && this.f6255A) ? c1540k.f6246f : c1540k.f6245e;
            int iM3419c = m3419c();
            m3421e();
            this.f6265K.m3416b(i11, z13);
            this.f6266L.m3416b(i12, z13);
            this.f6267M.m3416b(i13, z13);
            this.f6268N.m3416b(iM3419c, z13);
            m3422f();
        } else {
            this.f6292x = false;
            this.f6293y = false;
            this.f6294z = false;
            this.f6255A = false;
            m3420d();
            c1544o.f6301a = null;
            c1544o.f6302b = null;
            c1544o.f6303c = null;
            c1544o.f6304d = null;
        }
        View view = this.f6281m;
        if (view != null) {
            if (this.f6273e && !this.f6287s) {
                c0254l = new C0254l(9, this);
            }
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11279i(view, c0254l);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX INFO: renamed from: n */
    public final void m3430n(boolean z9) {
        boolean z11;
        View view;
        char c11 = 0;
        if (this.f6287s || (view = this.f6281m) == null) {
            z11 = false;
        } else {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int height = this.f6281m.getHeight() + iArr[1];
            int i11 = this.f6285q;
            if (i11 <= 0 || height <= i11) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        if (z9 || this.f6289u != z11) {
            this.f6289u = z11;
            boolean z12 = this.f6261G;
            C1544o c1544o = this.f6271c;
            RuntimeShader runtimeShader = c1544o.f6302b;
            float[][] fArr = C1544o.f6299l;
            if (runtimeShader != null) {
                if (z11) {
                    c11 = z12 ? (char) 3 : (char) 2;
                }
                float[] fArr2 = fArr[c11];
                C1544o.m3433c(runtimeShader, Arrays.copyOf(fArr2, fArr2.length));
                c1544o.f6302b.setFloatUniform("startAlpha", z11 ? 0.04f : 0.2f);
            }
            RuntimeShader runtimeShader2 = c1544o.f6304d;
            if (runtimeShader2 != null) {
                float[] fArr3 = fArr[z11 ? (char) 4 : (char) 1];
                C1544o.m3433c(runtimeShader2, Arrays.copyOf(fArr3, fArr3.length));
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m3431o(boolean z9) {
        boolean z11 = this.f6286r > 0;
        if (z9 || this.f6288t != z11) {
            this.f6288t = z11;
            C1544o c1544o = this.f6271c;
            RuntimeShader runtimeShader = c1544o.f6301a;
            float[][] fArr = C1544o.f6300m;
            if (runtimeShader != null) {
                float[] fArr2 = fArr[z11 ? (char) 2 : (char) 0];
                C1544o.m3433c(runtimeShader, Arrays.copyOf(fArr2, fArr2.length));
            }
            RuntimeShader runtimeShader2 = c1544o.f6303c;
            if (runtimeShader2 != null) {
                float[] fArr3 = fArr[z11 ? (char) 3 : (char) 1];
                C1544o.m3433c(runtimeShader2, Arrays.copyOf(fArr3, fArr3.length));
            }
        }
    }
}
