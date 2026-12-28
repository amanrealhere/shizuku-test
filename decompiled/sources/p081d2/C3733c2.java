package p081d2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p028b5.C1047t;
import p042c2.InterfaceC1461q1;
import p274l1.C6517b;
import p274l1.C6518c;
import p299m1.AbstractC7038a0;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7058k0;
import p299m1.C7039b;
import p299m1.C7048f0;
import p299m1.InterfaceC7042c0;
import p299m1.InterfaceC7062n;
import p364p1.C8100b;
import p403qr.C8642l;
import p500v9.C10736h;

/* JADX INFO: renamed from: d2.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3733c2 extends View implements InterfaceC1461q1 {

    /* JADX INFO: renamed from: k2 */
    public static final C3725a2 f19933k2 = new C3725a2(0);

    /* JADX INFO: renamed from: l2 */
    public static Method f19934l2;

    /* JADX INFO: renamed from: m2 */
    public static Field f19935m2;

    /* JADX INFO: renamed from: n2 */
    public static boolean f19936n2;

    /* JADX INFO: renamed from: o2 */
    public static boolean f19937o2;

    /* JADX INFO: renamed from: H */
    public boolean f19938H;

    /* JADX INFO: renamed from: L */
    public boolean f19939L;

    /* JADX INFO: renamed from: M */
    public final C8642l f19940M;

    /* JADX INFO: renamed from: Q */
    public final C1047t f19941Q;

    /* JADX INFO: renamed from: V1 */
    public long f19942V1;

    /* JADX INFO: renamed from: a */
    public final C3790r f19943a;

    /* JADX INFO: renamed from: b */
    public final C3756i1 f19944b;

    /* JADX INFO: renamed from: c */
    public Function2 f19945c;

    /* JADX INFO: renamed from: d */
    public Function0 f19946d;

    /* JADX INFO: renamed from: e */
    public final C3780o1 f19947e;

    /* JADX INFO: renamed from: f */
    public boolean f19948f;

    /* JADX INFO: renamed from: h2 */
    public boolean f19949h2;

    /* JADX INFO: renamed from: i2 */
    public final long f19950i2;

    /* JADX INFO: renamed from: j2 */
    public int f19951j2;

    /* JADX INFO: renamed from: s */
    public Rect f19952s;

    public C3733c2(C3790r c3790r, C3756i1 c3756i1, Function2 function2, Function0 function0) {
        super(c3790r.getContext());
        this.f19943a = c3790r;
        this.f19944b = c3756i1;
        this.f19945c = function2;
        this.f19946d = function0;
        this.f19947e = new C3780o1();
        this.f19940M = new C8642l((byte) 0, 26);
        this.f19941Q = new C1047t(C3728b1.f19924e);
        this.f19942V1 = AbstractC7058k0.f30200a;
        this.f19949h2 = true;
        setWillNotDraw(false);
        c3756i1.addView(this);
        this.f19950i2 = View.generateViewId();
    }

    private final InterfaceC7042c0 getManualClipPath() {
        if (!getClipToOutline()) {
            return null;
        }
        C3780o1 c3780o1 = this.f19947e;
        if (!c3780o1.f20136f) {
            return null;
        }
        c3780o1.m11114d();
        return c3780o1.f20134d;
    }

    private final void setInvalidated(boolean z9) {
        if (z9 != this.f19938H) {
            this.f19938H = z9;
            this.f19943a.m11138p(this, z9);
        }
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: a */
    public final void mo3283a(C7048f0 c7048f0) {
        Function0 function0;
        int i11 = c7048f0.f30166a | this.f19951j2;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0) {
            long j11 = c7048f0.f30160M;
            this.f19942V1 = j11;
            setPivotX(AbstractC7058k0.m15297b(j11) * getWidth());
            setPivotY(AbstractC7058k0.m15298c(this.f19942V1) * getHeight());
        }
        if ((i11 & 1) != 0) {
            setScaleX(c7048f0.f30167b);
        }
        if ((i11 & 2) != 0) {
            setScaleY(c7048f0.f30168c);
        }
        if ((i11 & 4) != 0) {
            setAlpha(c7048f0.f30169d);
        }
        if ((i11 & 8) != 0) {
            setTranslationX(0.0f);
        }
        if ((i11 & 16) != 0) {
            setTranslationY(0.0f);
        }
        if ((i11 & 32) != 0) {
            setElevation(c7048f0.f30170e);
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            setRotation(c7048f0.f30158H);
        }
        if ((i11 & 256) != 0) {
            setRotationX(0.0f);
        }
        if ((i11 & 512) != 0) {
            setRotationY(0.0f);
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
            setCameraDistancePx(c7048f0.f30159L);
        }
        boolean z9 = getManualClipPath() != null;
        boolean z11 = c7048f0.f30163X;
        C10736h c10736h = AbstractC7044d0.f30154a;
        boolean z12 = z11 && c7048f0.f30161Q != c10736h;
        if ((i11 & 24576) != 0) {
            this.f19948f = z11 && c7048f0.f30161Q == c10736h;
            m11039j();
            setClipToOutline(z12);
        }
        boolean zM11113c = this.f19947e.m11113c(c7048f0.f30172h2, c7048f0.f30169d, z12, c7048f0.f30170e, c7048f0.f30164Y);
        C3780o1 c3780o1 = this.f19947e;
        if (c3780o1.f20135e) {
            setOutlineProvider(c3780o1.m11112b() != null ? f19933k2 : null);
        }
        boolean z13 = getManualClipPath() != null;
        if (z9 != z13 || (z13 && zM11113c)) {
            invalidate();
        }
        if (!this.f19939L && getElevation() > 0.0f && (function0 = this.f19946d) != null) {
            function0.invoke();
        }
        if ((i11 & 7963) != 0) {
            this.f19941Q.m2594c();
        }
        int i12 = i11 & 64;
        C3741e2 c3741e2 = C3741e2.f20023a;
        if (i12 != 0) {
            c3741e2.m11078a(this, AbstractC7044d0.m15280t(c7048f0.f30171f));
        }
        if ((i11 & 128) != 0) {
            c3741e2.m11079b(this, AbstractC7044d0.m15280t(c7048f0.f30173s));
        }
        if ((131072 & i11) != 0) {
            C3745f2.f20028a.m11082a(this, null);
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0) {
            setLayerType(0, null);
            this.f19949h2 = true;
        }
        this.f19951j2 = c7048f0.f30166a;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: b */
    public final boolean mo3284b(long j11) {
        AbstractC7038a0 abstractC7038a0;
        float fM14522d = C6518c.m14522d(j11);
        float fM14523e = C6518c.m14523e(j11);
        if (this.f19948f) {
            if (0.0f > fM14522d || fM14522d >= getWidth() || 0.0f > fM14523e || fM14523e >= getHeight()) {
                return false;
            }
        } else if (getClipToOutline()) {
            C3780o1 c3780o1 = this.f19947e;
            if (c3780o1.f20142l && (abstractC7038a0 = c3780o1.f20132b) != null) {
                return AbstractC3763k0.m11096n(abstractC7038a0, C6518c.m14522d(j11), C6518c.m14523e(j11));
            }
            return true;
        }
        return true;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: c */
    public final long mo3285c(long j11, boolean z9) {
        C1047t c1047t = this.f19941Q;
        if (!z9) {
            return AbstractC7044d0.m15273m(c1047t.m2593b(this), j11);
        }
        float[] fArrM2592a = c1047t.m2592a(this);
        if (fArrM2592a != null) {
            return AbstractC7044d0.m15273m(fArrM2592a, j11);
        }
        return 9187343241974906880L;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: d */
    public final void mo3286d(Function2 function2, Function0 function0) {
        this.f19944b.addView(this);
        this.f19948f = false;
        this.f19939L = false;
        int i11 = AbstractC7058k0.f30201b;
        this.f19942V1 = AbstractC7058k0.f30200a;
        this.f19945c = function2;
        this.f19946d = function0;
    }

    @Override // p042c2.InterfaceC1461q1
    public final void destroy() {
        setInvalidated(false);
        C3790r c3790r = this.f19943a;
        c3790r.f20228t2 = true;
        this.f19945c = null;
        this.f19946d = null;
        c3790r.m11146x(this);
        this.f19944b.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z9;
        C8642l c8642l = this.f19940M;
        C7039b c7039b = (C7039b) c8642l.f36396b;
        Canvas canvas2 = c7039b.f30150a;
        c7039b.f30150a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z9 = false;
        } else {
            c7039b.save();
            this.f19947e.m11111a(c7039b);
            z9 = true;
        }
        Function2 function2 = this.f19945c;
        if (function2 != null) {
            function2.invoke(c7039b, null);
        }
        if (z9) {
            c7039b.mo15256n();
        }
        ((C7039b) c8642l.f36396b).f30150a = canvas2;
        setInvalidated(false);
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: e */
    public final void mo3287e(long j11) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
        if (i11 == getWidth() && i12 == getHeight()) {
            return;
        }
        setPivotX(AbstractC7058k0.m15297b(this.f19942V1) * i11);
        setPivotY(AbstractC7058k0.m15298c(this.f19942V1) * i12);
        setOutlineProvider(this.f19947e.m11112b() != null ? f19933k2 : null);
        layout(getLeft(), getTop(), getLeft() + i11, getTop() + i12);
        m11039j();
        this.f19941Q.m2594c();
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: f */
    public final void mo3288f(C6517b c6517b, boolean z9) {
        C1047t c1047t = this.f19941Q;
        if (!z9) {
            AbstractC7044d0.m15274n(c1047t.m2593b(this), c6517b);
            return;
        }
        float[] fArrM2592a = c1047t.m2592a(this);
        if (fArrM2592a != null) {
            AbstractC7044d0.m15274n(fArrM2592a, c6517b);
            return;
        }
        c6517b.f28592a = 0.0f;
        c6517b.f28593b = 0.0f;
        c6517b.f28594c = 0.0f;
        c6517b.f28595d = 0.0f;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: g */
    public final void mo3289g(long j11) {
        int i11 = (int) (j11 >> 32);
        int left = getLeft();
        C1047t c1047t = this.f19941Q;
        if (i11 != left) {
            offsetLeftAndRight(i11 - getLeft());
            c1047t.m2594c();
        }
        int i12 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
        if (i12 != getTop()) {
            offsetTopAndBottom(i12 - getTop());
            c1047t.m2594c();
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C3756i1 getContainer() {
        return this.f19944b;
    }

    public long getLayerId() {
        return this.f19950i2;
    }

    public final C3790r getOwnerView() {
        return this.f19943a;
    }

    public long getOwnerViewId() {
        return AbstractC3729b2.m11035a(this.f19943a);
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: h */
    public final void mo3290h() {
        if (!this.f19938H || f19937o2) {
            return;
        }
        AbstractC3763k0.m11103u(this);
        setInvalidated(false);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f19949h2;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: i */
    public final void mo3291i(InterfaceC7062n interfaceC7062n, C8100b c8100b) {
        boolean z9 = getElevation() > 0.0f;
        this.f19939L = z9;
        if (z9) {
            interfaceC7062n.mo15257p();
        }
        this.f19944b.m11086a(interfaceC7062n, this, getDrawingTime());
        if (this.f19939L) {
            interfaceC7062n.mo15248f();
        }
    }

    @Override // android.view.View, p042c2.InterfaceC1461q1
    public final void invalidate() {
        if (this.f19938H) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f19943a.invalidate();
    }

    /* JADX INFO: renamed from: j */
    public final void m11039j() {
        Rect rect;
        if (this.f19948f) {
            Rect rect2 = this.f19952s;
            if (rect2 == null) {
                this.f19952s = new Rect(0, 0, getWidth(), getHeight());
            } else {
                AbstractC6405j.m14275c(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f19952s;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
    }

    public final void setCameraDistancePx(float f11) {
        setCameraDistance(f11 * getResources().getDisplayMetrics().densityDpi);
    }
}
