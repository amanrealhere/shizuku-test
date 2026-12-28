package androidx.core.widget;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import java.util.WeakHashMap;
import p012ab.RunnableC0209u;
import p083d4.AbstractC3898n0;
import p491v.C10553l1;

/* JADX INFO: renamed from: androidx.core.widget.d */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0309d implements View.OnTouchListener {

    /* JADX INFO: renamed from: j2 */
    public static final int f1515j2 = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: H */
    public final int f1516H;

    /* JADX INFO: renamed from: L */
    public final float[] f1517L;

    /* JADX INFO: renamed from: M */
    public final float[] f1518M;

    /* JADX INFO: renamed from: Q */
    public final float[] f1519Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f1520V1;

    /* JADX INFO: renamed from: X */
    public boolean f1521X;

    /* JADX INFO: renamed from: Y */
    public boolean f1522Y;

    /* JADX INFO: renamed from: Z */
    public boolean f1523Z;

    /* JADX INFO: renamed from: a */
    public final C0303a f1524a;

    /* JADX INFO: renamed from: b */
    public final AccelerateInterpolator f1525b;

    /* JADX INFO: renamed from: c */
    public final C10553l1 f1526c;

    /* JADX INFO: renamed from: d */
    public RunnableC0209u f1527d;

    /* JADX INFO: renamed from: e */
    public final float[] f1528e;

    /* JADX INFO: renamed from: f */
    public final float[] f1529f;

    /* JADX INFO: renamed from: h2 */
    public boolean f1530h2;

    /* JADX INFO: renamed from: i2 */
    public final C10553l1 f1531i2;

    /* JADX INFO: renamed from: s */
    public final int f1532s;

    public ViewOnTouchListenerC0309d(C10553l1 c10553l1) {
        C0303a c0303a = new C0303a();
        c0303a.f1510e = Long.MIN_VALUE;
        c0303a.f1512g = -1L;
        c0303a.f1511f = 0L;
        this.f1524a = c0303a;
        this.f1525b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f1528e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1529f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f1517L = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f1518M = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1519Q = fArr5;
        this.f1526c = c10553l1;
        float f11 = Resources.getSystem().getDisplayMetrics().density;
        float f12 = ((int) ((1575.0f * f11) + 0.5f)) / 1000.0f;
        fArr5[0] = f12;
        fArr5[1] = f12;
        float f13 = ((int) ((f11 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f13;
        fArr4[1] = f13;
        this.f1532s = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f1516H = f1515j2;
        c0303a.f1506a = 500;
        c0303a.f1507b = 500;
        this.f1531i2 = c10553l1;
    }

    /* JADX INFO: renamed from: b */
    public static float m855b(float f11, float f12, float f13) {
        if (f11 > f13) {
            return f13;
        }
        return f11 < f12 ? f12 : f11;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX INFO: renamed from: a */
    public final float m856a(int i11, float f11, float f12, float f13) {
        float fM855b;
        float interpolation;
        float fM855b2 = m855b(this.f1528e[i11] * f12, 0.0f, this.f1529f[i11]);
        float fM857c = m857c(f12 - f11, fM855b2) - m857c(f11, fM855b2);
        AccelerateInterpolator accelerateInterpolator = this.f1525b;
        if (fM857c >= 0.0f) {
            if (fM857c > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fM857c);
            } else {
                fM855b = 0.0f;
            }
            if (fM855b == 0.0f) {
                return 0.0f;
            }
            float f14 = this.f1517L[i11];
            float f15 = this.f1518M[i11];
            float f16 = this.f1519Q[i11];
            float f17 = f14 * f13;
            return fM855b > 0.0f ? m855b(fM855b * f17, f15, f16) : -m855b((-fM855b) * f17, f15, f16);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fM857c);
        fM855b = m855b(interpolation, -1.0f, 1.0f);
        if (fM855b == 0.0f) {
            return 0.0f;
        }
        float f18 = this.f1517L[i11];
        float f19 = this.f1518M[i11];
        float f110 = this.f1519Q[i11];
        float f111 = f18 * f13;
        if (fM855b > 0.0f) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m857c(float f11, float f12) {
        if (f12 != 0.0f) {
            int i11 = this.f1532s;
            if (i11 == 0 || i11 == 1) {
                if (f11 < f12) {
                    if (f11 >= 0.0f) {
                        return 1.0f - (f11 / f12);
                    }
                    if (this.f1520V1 && i11 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i11 == 2 && f11 < 0.0f) {
                return f11 / (-f12);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m858d() {
        int i11 = 0;
        if (this.f1522Y) {
            this.f1520V1 = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C0303a c0303a = this.f1524a;
        int i12 = (int) (jCurrentAnimationTimeMillis - c0303a.f1510e);
        int i13 = c0303a.f1507b;
        if (i12 > i13) {
            i11 = i13;
        } else if (i12 >= 0) {
            i11 = i12;
        }
        c0303a.f1514i = i11;
        c0303a.f1513h = c0303a.m849a(jCurrentAnimationTimeMillis);
        c0303a.f1512g = jCurrentAnimationTimeMillis;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m859e() {
        C10553l1 c10553l1;
        int count;
        C0303a c0303a = this.f1524a;
        float f11 = c0303a.f1509d;
        int iAbs = (int) (f11 / Math.abs(f11));
        Math.abs(c0303a.f1508c);
        if (iAbs != 0 && (count = (c10553l1 = this.f1531i2).getCount()) != 0) {
            int childCount = c10553l1.getChildCount();
            int firstVisiblePosition = c10553l1.getFirstVisiblePosition();
            int i11 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && c10553l1.getChildAt(0).getTop() >= 0)) : !(i11 >= count && c10553l1.getChildAt(childCount - 1).getBottom() <= c10553l1.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i11;
        if (this.f1530h2) {
            int actionMasked = motionEvent.getActionMasked();
            int i12 = 2;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                m858d();
                return false;
            }
            this.f1523Z = true;
            this.f1521X = false;
            float x2 = motionEvent.getX();
            float width = view.getWidth();
            C10553l1 c10553l1 = this.f1526c;
            float fM856a = m856a(0, x2, width, c10553l1.getWidth());
            float fM856a2 = m856a(1, motionEvent.getY(), view.getHeight(), c10553l1.getHeight());
            C0303a c0303a = this.f1524a;
            c0303a.f1508c = fM856a;
            c0303a.f1509d = fM856a2;
            if (!this.f1520V1 && m859e()) {
                if (this.f1527d == null) {
                    this.f1527d = new RunnableC0209u(i12, this);
                }
                this.f1520V1 = true;
                this.f1522Y = true;
                if (this.f1521X || (i11 = this.f1516H) <= 0) {
                    this.f1527d.run();
                } else {
                    RunnableC0209u runnableC0209u = this.f1527d;
                    long j11 = i11;
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    c10553l1.postOnAnimationDelayed(runnableC0209u, j11);
                }
                this.f1521X = true;
            }
        }
        return false;
    }
}
