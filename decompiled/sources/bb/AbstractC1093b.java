package bb;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.dynamicanimation.animation.SpringAnimation;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.C0214z;
import p012ab.InterfaceC0188a;
import p090db.C3986a;

/* JADX INFO: renamed from: bb.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1093b implements InterfaceC0188a {

    /* JADX INFO: renamed from: H */
    public int f4881H;

    /* JADX INFO: renamed from: L */
    public Integer f4882L;

    /* JADX INFO: renamed from: M */
    public int f4883M;

    /* JADX INFO: renamed from: Q */
    public Integer f4884Q;

    /* JADX INFO: renamed from: V1 */
    public int f4885V1;

    /* JADX INFO: renamed from: X */
    public int f4886X;

    /* JADX INFO: renamed from: Y */
    public float f4887Y;

    /* JADX INFO: renamed from: Z */
    public float f4888Z;

    /* JADX INFO: renamed from: a */
    public final int f4889a;

    /* JADX INFO: renamed from: b */
    public final C3986a f4890b;

    /* JADX INFO: renamed from: c */
    public Integer f4891c;

    /* JADX INFO: renamed from: d */
    public int f4892d;

    /* JADX INFO: renamed from: e */
    public int f4893e;

    /* JADX INFO: renamed from: f */
    public Integer f4894f;

    /* JADX INFO: renamed from: h2 */
    public int f4895h2;

    /* JADX INFO: renamed from: i2 */
    public int f4896i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f4897j2;

    /* JADX INFO: renamed from: s */
    public int f4898s;

    public AbstractC1093b(int i11, C3986a callbackNotifier) {
        AbstractC6405j.m14278f(callbackNotifier, "callbackNotifier");
        this.f4889a = i11;
        this.f4890b = callbackNotifier;
        this.f4892d = -1;
        this.f4893e = -1;
        this.f4898s = -1;
        this.f4881H = -1;
        this.f4883M = -1;
        this.f4886X = -1;
        this.f4887Y = -1.0f;
        this.f4888Z = -1.0f;
        this.f4885V1 = -1;
        this.f4895h2 = -1;
        this.f4896i2 = -1;
    }

    /* JADX INFO: renamed from: A */
    public void mo2722A(Integer num) {
        this.f4891c = num;
    }

    /* JADX INFO: renamed from: B */
    public void mo2723B(Integer num) {
        this.f4882L = num;
    }

    /* JADX INFO: renamed from: C */
    public void mo2743C(boolean z9, C0214z c0214z) {
        if (this.f4897j2 == z9) {
            return;
        }
        this.f4897j2 = z9;
        this.f4890b.mo458f(this.f4889a, z9);
    }

    /* JADX INFO: renamed from: D */
    public abstract boolean mo2724D(C0214z c0214z, MotionEvent motionEvent);

    /* JADX INFO: renamed from: E */
    public abstract void mo2725E(View view);

    /* JADX INFO: renamed from: F */
    public void mo2726F(View divider, int i11) {
        AbstractC6405j.m14278f(divider, "divider");
        divider.setVisibility(8);
    }

    /* JADX INFO: renamed from: G */
    public abstract void mo2727G(View view);

    /* JADX INFO: renamed from: H */
    public boolean mo2728H(C0214z c0214z) {
        return false;
    }

    /* JADX INFO: renamed from: I */
    public abstract void mo2729I(C0214z c0214z, MotionEvent motionEvent);

    /* JADX INFO: renamed from: a */
    public abstract int mo2730a();

    /* JADX INFO: renamed from: b */
    public Integer mo2744b() {
        return this.f4884Q;
    }

    /* JADX INFO: renamed from: c */
    public Integer mo2731c() {
        return this.f4894f;
    }

    /* JADX INFO: renamed from: d */
    public Integer mo2732d() {
        return this.f4891c;
    }

    /* JADX INFO: renamed from: e */
    public Integer mo2733e() {
        return this.f4882L;
    }

    /* JADX INFO: renamed from: f */
    public AnimatorSet mo2745f(Context context, C0214z c0214z) {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public SpringAnimation mo2734g(Context context, C0214z c0214z) {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final int m2746h() {
        Integer numMo2731c = mo2731c();
        return numMo2731c != null ? numMo2731c.intValue() : this.f4898s;
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo2735i();

    /* JADX INFO: renamed from: j */
    public final int m2747j() {
        Integer numMo2732d = mo2732d();
        return numMo2732d != null ? numMo2732d.intValue() : this.f4892d;
    }

    /* JADX INFO: renamed from: k */
    public Rect mo2736k(Rect from, boolean z9) {
        AbstractC6405j.m14278f(from, "from");
        return new Rect();
    }

    /* JADX INFO: renamed from: l */
    public final int m2748l() {
        int i11 = this.f4885V1;
        int i12 = this.f4896i2;
        return (i12 < 0 || i11 >= i12) ? i11 : i12;
    }

    /* JADX INFO: renamed from: m */
    public int mo2749m() {
        Integer numMo2744b = mo2744b();
        int iIntValue = numMo2744b != null ? numMo2744b.intValue() : this.f4886X;
        int i11 = this.f4893e;
        if (i11 >= 0 && iIntValue < i11) {
            iIntValue = i11;
        }
        int i12 = this.f4881H;
        return (i12 < 0 || i12 >= iIntValue) ? iIntValue : i12;
    }

    /* JADX INFO: renamed from: n */
    public int mo2737n() {
        Integer numMo2733e = mo2733e();
        int iIntValue = numMo2733e != null ? numMo2733e.intValue() : this.f4883M;
        if (m2747j() >= 0 && iIntValue < m2747j()) {
            iIntValue = m2747j();
        }
        int iM2746h = m2746h();
        return (iM2746h < 0 || iM2746h >= iIntValue) ? iIntValue : m2746h();
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo2738o();

    /* JADX INFO: renamed from: p */
    public AnimatorSet mo2750p(Context context, C0214z target) {
        AbstractC6405j.m14278f(target, "target");
        return null;
    }

    /* JADX INFO: renamed from: q */
    public SpringAnimation mo2739q(Context context, C0214z target) {
        AbstractC6405j.m14278f(target, "target");
        return null;
    }

    /* JADX INFO: renamed from: r */
    public abstract Rect mo2740r(View view, boolean z9);

    /* JADX INFO: renamed from: s */
    public void mo2751s(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
        mo2725E(parent);
    }

    /* JADX INFO: renamed from: t */
    public boolean mo2741t(Rect newRect) {
        AbstractC6405j.m14278f(newRect, "newRect");
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean mo2752u() {
        return this instanceof C1092a;
    }

    /* JADX INFO: renamed from: v */
    public boolean mo2753v(Context context) {
        return true;
    }

    /* JADX INFO: renamed from: w */
    public void mo2754w(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
    }

    /* JADX INFO: renamed from: x */
    public void mo2755x(View parent) {
        AbstractC6405j.m14278f(parent, "parent");
    }

    /* JADX INFO: renamed from: y */
    public void mo2756y(Integer num) {
        this.f4884Q = num;
    }

    /* JADX INFO: renamed from: z */
    public void mo2742z(Integer num) {
        this.f4894f = num;
    }
}
