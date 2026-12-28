package androidx.core.widget;

import a10.C0009b;
import af.C0254l;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityManager;
import androidx.dynamicanimation.animation.SpringAnimation;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.RunnableC0209u;
import p083d4.AbstractC3904q;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12614rd;
import tm.C9809a;

/* JADX INFO: renamed from: androidx.core.widget.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C0310d0 extends AbstractC0330q {

    /* JADX INFO: renamed from: d */
    public final C9809a f1537d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0308c0 f1538e;

    /* JADX INFO: renamed from: f */
    public final C0335v f1539f;

    /* JADX INFO: renamed from: g */
    public boolean f1540g;

    /* JADX INFO: renamed from: h */
    public boolean f1541h;

    /* JADX INFO: renamed from: i */
    public Drawable f1542i;

    /* JADX INFO: renamed from: j */
    public C0318h0 f1543j;

    /* JADX INFO: renamed from: k */
    public final Rect f1544k;

    /* JADX INFO: renamed from: l */
    public EnumC0306b0 f1545l;

    /* JADX INFO: renamed from: m */
    public EnumC0306b0 f1546m;

    /* JADX INFO: renamed from: n */
    public final C0334u f1547n;

    /* JADX INFO: renamed from: o */
    public C0254l f1548o;

    /* JADX INFO: renamed from: p */
    public boolean f1549p;

    /* JADX INFO: renamed from: q */
    public boolean f1550q;

    /* JADX INFO: renamed from: r */
    public int f1551r;

    /* JADX INFO: renamed from: s */
    public boolean f1552s;

    /* JADX INFO: renamed from: t */
    public float f1553t;

    /* JADX INFO: renamed from: u */
    public int f1554u;

    /* JADX INFO: renamed from: v */
    public final RunnableC0336w f1555v;

    /* JADX INFO: renamed from: w */
    public final RunnableC0336w f1556w;

    /* JADX INFO: renamed from: x */
    public final RunnableC0209u f1557x;

    /* JADX INFO: renamed from: y */
    public static final Pattern f1535y = Pattern.compile("(?i).*com.samsung.accessibility/com.samsung.android.app.talkback.TalkBackService.*");

    /* JADX INFO: renamed from: z */
    public static final Pattern f1536z = Pattern.compile("(?i).*com.samsung.android.accessibility.talkback/com.samsung.android.marvin.talkback.TalkBackService.*");

    /* JADX INFO: renamed from: A */
    public static final Pattern f1533A = Pattern.compile("(?i).*com.google.android.marvin.talkback.TalkBackService.*");

    /* JADX INFO: renamed from: B */
    public static final Pattern f1534B = Pattern.compile("(?i).*com.samsung.accessibility/com.samsung.accessibility.universalswitch.UniversalSwitchService.*");

    public C0310d0(InterfaceC0308c0 interfaceC0308c0, C0335v c0335v) {
        this.f1582a = false;
        this.f1537d = new C9809a(2, this);
        this.f1540g = false;
        this.f1541h = false;
        this.f1544k = new Rect();
        EnumC0306b0 enumC0306b0 = EnumC0306b0.NONE;
        this.f1545l = enumC0306b0;
        this.f1546m = enumC0306b0;
        C0334u c0334u = new C0334u();
        c0334u.f1588a = 0;
        this.f1547n = c0334u;
        this.f1549p = false;
        this.f1550q = false;
        this.f1551r = 0;
        this.f1552s = false;
        this.f1553t = 0.0f;
        this.f1554u = -1;
        this.f1555v = new RunnableC0336w(this, 0);
        this.f1556w = new RunnableC0336w(this, 1);
        this.f1557x = new RunnableC0209u(5, this);
        this.f1538e = interfaceC0308c0;
        this.f1539f = c0335v;
    }

    /* JADX INFO: renamed from: a */
    public final void m860a() {
        C0318h0 c0318h0 = this.f1543j;
        Rect rect = this.f1544k;
        c0318h0.layout(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: b */
    public final void m861b(EnumC0306b0 enumC0306b0) {
        if (m870k()) {
            if (!m871l()) {
                this.f1547n.m882a(2);
                enumC0306b0 = EnumC0306b0.NONE;
            } else if (enumC0306b0 == EnumC0306b0.SHOWN && !((NestedScrollView) ((C0009b) this.f1538e).f33b).canScrollUp()) {
                enumC0306b0 = EnumC0306b0.NONE;
            }
            m862c(enumC0306b0);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m862c(EnumC0306b0 enumC0306b0) {
        EnumC0306b0 enumC0306b1;
        EnumC0306b0 enumC0306b2;
        ((C0009b) this.f1538e).m28M(this.f1557x);
        EnumC0306b0 enumC0306b3 = EnumC0306b0.NONE;
        RunnableC0336w runnableC0336w = this.f1556w;
        if (enumC0306b0 != enumC0306b3) {
            ((C0009b) this.f1538e).m28M(runnableC0336w);
        }
        EnumC0306b0 enumC0306b4 = EnumC0306b0.SHOWN;
        RunnableC0336w runnableC0336w2 = this.f1555v;
        if (enumC0306b0 != enumC0306b4) {
            ((C0009b) this.f1538e).m28M(runnableC0336w2);
        }
        C0334u c0334u = this.f1547n;
        if (c0334u.f1588a == 0 && enumC0306b0 == enumC0306b3 && this.f1546m != enumC0306b3) {
            ((C0009b) this.f1538e).m24I(runnableC0336w);
        }
        if (enumC0306b0 != EnumC0306b0.PRESSED) {
            this.f1543j.setPressed(false);
        }
        if (enumC0306b0 == enumC0306b3 && (enumC0306b1 = this.f1546m) != enumC0306b3 && enumC0306b1 != (enumC0306b2 = EnumC0306b0.HIDING)) {
            enumC0306b0 = enumC0306b2;
        }
        this.f1545l = enumC0306b0;
        enumC0306b0.mo850a(this);
        m877r(enumC0306b0);
        if (c0334u.f1588a == 2) {
            c0334u.m882a(0);
        }
        m860a();
        C0335v c0335v = this.f1539f;
        if (enumC0306b0 == enumC0306b4 && (this.f1546m == enumC0306b3 || this.f1543j.getAlpha() == 0.0f || c0334u.f1588a == 1 || c0335v.f1603j)) {
            ((C0009b) this.f1538e).m24I(runnableC0336w2);
        }
        c0335v.f1603j = false;
        this.f1546m = this.f1545l;
    }

    /* JADX INFO: renamed from: d */
    public final void m863d(int i11) {
        if (mo869j()) {
            RunnableC0209u runnableC0209u = this.f1557x;
            if (i11 == 0) {
                this.f1538e.getClass();
                ((C0009b) this.f1538e).m28M(runnableC0209u);
                ((C0009b) this.f1538e).m25J(runnableC0209u, mo867h());
                return;
            }
            if (i11 == 1) {
                ((C0009b) this.f1538e).m28M(runnableC0209u);
                ((C0009b) this.f1538e).m25J(runnableC0209u, mo867h());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m864e() {
        ((C0009b) this.f1538e).m28M(this.f1557x);
        ((C0009b) this.f1538e).m28M(this.f1555v);
        ((C0009b) this.f1538e).m28M(this.f1556w);
        C0334u c0334u = this.f1547n;
        ValueAnimator valueAnimator = c0334u.f1589b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        SpringAnimation springAnimation = c0334u.f1590c;
        if (springAnimation != null) {
            springAnimation.mo1236c();
        }
        c0334u.m882a(0);
        c0334u.f1589b = null;
        c0334u.f1590c = null;
        C0318h0 c0318h0 = this.f1543j;
        if (c0318h0 != null) {
            if (this.f1582a) {
                boolean z9 = AbstractC3904q.f20478a;
                AbstractC12522mb.m22034e(c0318h0, null);
                this.f1582a = false;
            }
            try {
                ((NestedScrollView) ((C0009b) this.f1538e).f33b).getOverlay().remove(this.f1543j);
            } catch (Exception unused) {
            }
            this.f1543j.setImageDrawable(null);
        }
        this.f1542i = null;
        EnumC0306b0 enumC0306b0 = EnumC0306b0.NONE;
        this.f1546m = enumC0306b0;
        this.f1545l = enumC0306b0;
        this.f1544k.set(0, 0, 0, 0);
        this.f1539f.f1603j = false;
        this.f1551r = 0;
        this.f1552s = false;
        this.f1553t = 0.0f;
        this.f1543j = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m865f(int i11, Rect rect) {
        int paddingLeft = ((NestedScrollView) ((C0009b) this.f1538e).f33b).getPaddingLeft();
        int width = ((NestedScrollView) ((C0009b) this.f1538e).f33b).getWidth() - ((NestedScrollView) ((C0009b) this.f1538e).f33b).getPaddingRight();
        C0335v c0335v = this.f1539f;
        c0335v.getClass();
        int i12 = c0335v.f1600g;
        int i13 = i12 / 2;
        int i14 = paddingLeft + i13;
        int i15 = width - i13;
        if (i14 > i15) {
            i14 = paddingLeft + i13;
            i15 = width - i13;
        }
        int iM19435a = AbstractC10177l0.m19435a(width, paddingLeft, 2, paddingLeft);
        if (iM19435a >= i14) {
            i14 = iM19435a;
        }
        if (i14 <= i15) {
            i15 = i14;
        }
        int height = ((NestedScrollView) ((C0009b) this.f1538e).f33b).getHeight();
        rect.set(i15 - i13, (height - i12) - i11, i15 + i13, height - i11);
    }

    /* JADX INFO: renamed from: g */
    public final void m866g() {
        if (m870k()) {
            this.f1543j.setTranslationY(((NestedScrollView) ((C0009b) this.f1538e).f33b).getScrollY());
            EnumC0306b0 enumC0306b0 = this.f1545l;
            EnumC0306b0 enumC0306b1 = EnumC0306b0.NONE;
            if (enumC0306b0 != enumC0306b1 && !((NestedScrollView) ((C0009b) this.f1538e).f33b).canScrollUp()) {
                m861b(enumC0306b1);
            }
            if (this.f1545l == EnumC0306b0.HIDING && this.f1547n.f1588a == 2) {
                m875p(enumC0306b1);
            }
            if (mo869j()) {
                return;
            }
            this.f1543j.setAlpha(0.0f);
        }
    }

    /* JADX INFO: renamed from: h */
    public int mo867h() {
        return 1500;
    }

    /* JADX INFO: renamed from: i */
    public final void m868i() {
        if (mo869j() && this.f1582a) {
            this.f1543j.invalidate();
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean mo869j() {
        return m870k() && this.f1545l != EnumC0306b0.NONE && m871l();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m870k() {
        return this.f1540g && this.f1543j != null;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m871l() {
        String string;
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1538e.getContext().getSystemService("accessibility");
        return (accessibilityManager == null || !accessibilityManager.isEnabled() || (string = Settings.Secure.getString(this.f1538e.getContext().getContentResolver(), "enabled_accessibility_services")) == null || !(f1535y.matcher(string).matches() || f1536z.matcher(string).matches() || f1533A.matcher(string).matches() || f1534B.matcher(string).matches())) && this.f1538e.getHeight() > this.f1539f.f1602i;
    }

    /* JADX INFO: renamed from: m */
    public final void m872m(int i11) {
        if (i11 == 0) {
            return;
        }
        if (!((NestedScrollView) ((C0009b) this.f1538e).f33b).canScrollDown()) {
            m876q();
            return;
        }
        int i12 = i11 < 0 ? -1 : 1;
        int i13 = this.f1551r;
        if (i13 != 0 && i12 != i13) {
            this.f1552s = true;
            this.f1553t = 0.0f;
        }
        this.f1551r = i12;
        if (this.f1552s) {
            float fAbs = this.f1553t + Math.abs(i11);
            this.f1553t = fAbs;
            if (this.f1554u < 0) {
                this.f1554u = (int) (TypedValue.applyDimension(1, 10.0f, ((NestedScrollView) ((C0009b) this.f1538e).f33b).mContext.getResources().getDisplayMetrics()) + 0.5f);
            }
            if (fAbs < this.f1554u) {
                return;
            } else {
                this.f1552s = false;
            }
        }
        if (i12 < 0) {
            m876q();
        } else if (this.f1540g && this.f1545l == EnumC0306b0.SHOWN) {
            m861b(EnumC0306b0.NONE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX INFO: renamed from: n */
    public final void m873n(boolean z9, boolean z11) {
        Drawable drawable;
        if (!m870k() || z9 == this.f1582a) {
            return;
        }
        C0318h0 view = this.f1543j;
        C0310d0 c0310d0 = (C0310d0) this.f1537d.f40245b;
        if (z9) {
            if (AbstractC3904q.m11329b(view, 2, z11 ? AbstractC0330q.f1580b : AbstractC0330q.f1581c, null, null, 1)) {
                view.setBackground(c0310d0.f1539f.f1598e);
                view.setElevation(c0310d0.f1539f.f1601h);
                view.setClipToOutline(true);
                view.setBackgroundTintList(ColorStateList.valueOf(0));
                this.f1582a = true;
            } else {
                boolean z12 = AbstractC3904q.f20478a;
                AbstractC6405j.m14278f(view, "view");
                AbstractC12522mb.m22034e(view, null);
                this.f1582a = false;
                if (z11) {
                    drawable = c0310d0.f1539f.f1596c;
                } else {
                    drawable = c0310d0.f1539f.f1597d;
                }
                view.setBackground(drawable);
                view.setElevation(c0310d0.f1539f.f1601h);
                view.setBackgroundTintList(null);
                view.setAlpha(0.96f);
                this.f1582a = false;
            }
        } else {
            boolean z13 = AbstractC3904q.f20478a;
            AbstractC6405j.m14278f(view, "view");
            AbstractC12522mb.m22034e(view, null);
            this.f1582a = false;
            if (z11) {
                drawable = c0310d0.f1539f.f1596c;
            } else {
                drawable = c0310d0.f1539f.f1597d;
            }
            view.setBackground(drawable);
            view.setElevation(c0310d0.f1539f.f1601h);
            view.setBackgroundTintList(null);
            view.setAlpha(0.96f);
            this.f1582a = false;
        }
        AbstractC12614rd.m22143a(this.f1543j, ((NestedScrollView) ((C0009b) this.f1538e).f33b).mContext, this.f1539f.f1604k, z11);
    }

    /* JADX INFO: renamed from: o */
    public final void m874o(int i11) {
        if (i11 >= 0 && m870k()) {
            C0335v c0335v = this.f1539f;
            if (i11 == c0335v.f1599f) {
                return;
            }
            c0335v.f1599f = i11;
            c0335v.f1603j = true;
            EnumC0306b0 enumC0306b0 = this.f1545l;
            boolean z9 = (enumC0306b0 == EnumC0306b0.NONE || enumC0306b0 == EnumC0306b0.HIDING) ? false : true;
            if (z9 || this.f1547n.f1588a == 1) {
                m865f(i11, this.f1544k);
                m860a();
                if (z9) {
                    m868i();
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m875p(EnumC0306b0 enumC0306b0) {
        if (enumC0306b0 == EnumC0306b0.HIDING || this.f1545l == enumC0306b0) {
            return;
        }
        this.f1545l = enumC0306b0;
        enumC0306b0.mo850a(this);
        this.f1546m = enumC0306b0;
    }

    /* JADX INFO: renamed from: q */
    public final void m876q() {
        EnumC0306b0 enumC0306b0;
        if (this.f1541h || !this.f1540g || !((NestedScrollView) ((C0009b) this.f1538e).f33b).canScrollUp() || (enumC0306b0 = this.f1545l) == EnumC0306b0.PRESSED) {
            return;
        }
        EnumC0306b0 enumC0306b1 = EnumC0306b0.SHOWN;
        if (enumC0306b0 != enumC0306b1) {
            m861b(enumC0306b1);
        }
        m863d(1);
    }

    /* JADX INFO: renamed from: r */
    public final void m877r(EnumC0306b0 enumC0306b0) {
        if (enumC0306b0 == EnumC0306b0.SHOWN) {
            this.f1551r = -1;
        } else if (enumC0306b0 != EnumC0306b0.NONE && enumC0306b0 != EnumC0306b0.HIDING) {
            return;
        } else {
            this.f1551r = 1;
        }
        this.f1552s = false;
        this.f1553t = 0.0f;
    }
}
