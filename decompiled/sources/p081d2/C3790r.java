package p081d2;

import af.C0254l;
import af.ViewTreeObserverOnScrollChangedListenerC0243a;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.p017ui.focus.C0298a;
import androidx.compose.p017ui.input.key.AbstractC0300a;
import androidx.compose.p017ui.input.rotary.AbstractC0301a;
import androidx.compose.p017ui.semantics.EmptySemanticsElement;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.InterfaceC0529e;
import androidx.lifecycle.LifecycleOwner;
import androidx.room.C0648i0;
import androidx.room.C0651j0;
import androidx.room.C0656l;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ViewTreeObserverOnGlobalLayoutListenerC3093a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import g10.C5020e;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import je.C6146a;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6862k;
import lu.InterfaceC6854c;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0059u0;
import p003a2.C0026f0;
import p003a2.C0056t;
import p003a2.C0065x0;
import p004a3.C0080h;
import p008a7.C0138j0;
import p012ab.RunnableC0209u;
import p015ak.RunnableC0272g;
import p025b2.C0984d;
import p040c0.C1275f;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1450n;
import p042c2.AbstractC1484y0;
import p042c2.C1433h0;
import p042c2.C1436i0;
import p042c2.C1439j0;
import p042c2.C1454o0;
import p042c2.C1465s;
import p042c2.C1466s0;
import p042c2.C1470t1;
import p042c2.C1471u;
import p042c2.C1481x0;
import p042c2.C1487z0;
import p042c2.C1488z1;
import p042c2.EnumC1427f0;
import p042c2.InterfaceC1461q1;
import p042c2.InterfaceC1464r1;
import p042c2.InterfaceC1479w1;
import p042c2.InterfaceC1482x1;
import p080d1.AbstractC3709o;
import p080d1.C3693c;
import p080d1.C3708n;
import p080d1.C3717w;
import p080d1.C3718x;
import p083d4.AbstractC3898n0;
import p085d6.InterfaceC3941g;
import p088d9.C3977g;
import p135f1.AbstractC4518k;
import p135f1.InterfaceC4519l;
import p164g1.C5010a;
import p164g1.C5012c;
import p164g1.C5013d;
import p164g1.C5014e;
import p164g1.C5015f;
import p164g1.InterfaceC5011b;
import p181h1.C5269b;
import p181h1.ViewOnAttachStateChangeListenerC5271d;
import p182h2.C5282i;
import p207i1.InterfaceC5594b;
import p208i2.C5607d;
import p208i2.C5617n;
import p255k1.AbstractC6258e;
import p255k1.AbstractC6271r;
import p255k1.C6255b;
import p255k1.C6260g;
import p255k1.C6274u;
import p255k1.EnumC6272s;
import p255k1.InterfaceC6261h;
import p274l1.C6518c;
import p274l1.C6519d;
import p299m1.AbstractC7044d0;
import p299m1.C7039b;
import p299m1.C7045e;
import p299m1.C7048f0;
import p299m1.InterfaceC7069u;
import p306m8.C7238b;
import p334o2.C7770a;
import p334o2.C7775f;
import p334o2.C7781l;
import p334o2.C7783n;
import p334o2.InterfaceC7772c;
import p334o2.InterfaceC7773d;
import p365p2.C8107c;
import p365p2.C8109e;
import p403qr.C8642l;
import p438s1.InterfaceC9388a;
import p450t0.C9618a0;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p451t1.C9700a;
import p451t1.C9702c;
import p451t1.InterfaceC9701b;
import p474u9.AbstractC10266t6;
import p492v0.C10629d;
import p494v2.C10640a;
import p494v2.C10643d;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p499v8.C10725d;
import p509vt.C10806c;
import p517w1.C10899d;
import p517w1.C10911p;
import p517w1.C10912q;
import p517w1.C10918w;
import p517w1.InterfaceC10906k;
import p517w1.InterfaceC10907l;
import p522w9.AbstractC11149ka;
import p522w9.AbstractC11247pd;
import p571y1.C12226a;
import p578y9.AbstractC12306aa;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12378ea;
import p578y9.AbstractC12687ve;
import p600z.C12957x;
import p600z.C12958y;
import t00.C9699a;

/* JADX INFO: renamed from: d2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C3790r extends ViewGroup implements InterfaceC1464r1, InterfaceC1482x1, InterfaceC0529e {

    /* JADX INFO: renamed from: p3 */
    public static Class f20161p3;

    /* JADX INFO: renamed from: q3 */
    public static Method f20162q3;

    /* JADX INFO: renamed from: A2 */
    public boolean f20163A2;

    /* JADX INFO: renamed from: B2 */
    public final C1487z0 f20164B2;

    /* JADX INFO: renamed from: C2 */
    public final C3813x0 f20165C2;

    /* JADX INFO: renamed from: D2 */
    public long f20166D2;

    /* JADX INFO: renamed from: E2 */
    public final int[] f20167E2;

    /* JADX INFO: renamed from: F2 */
    public final float[] f20168F2;

    /* JADX INFO: renamed from: G2 */
    public final float[] f20169G2;

    /* JADX INFO: renamed from: H */
    public final C3753h2 f20170H;

    /* JADX INFO: renamed from: H2 */
    public long f20171H2;

    /* JADX INFO: renamed from: I2 */
    public boolean f20172I2;

    /* JADX INFO: renamed from: J2 */
    public long f20173J2;

    /* JADX INFO: renamed from: K2 */
    public boolean f20174K2;

    /* JADX INFO: renamed from: L */
    public final C8642l f20175L;

    /* JADX INFO: renamed from: L2 */
    public final C9619a1 f20176L2;

    /* JADX INFO: renamed from: M */
    public final C1433h0 f20177M;

    /* JADX INFO: renamed from: M2 */
    public final C9618a0 f20178M2;

    /* JADX INFO: renamed from: N2 */
    public Function1 f20179N2;

    /* JADX INFO: renamed from: O2 */
    public final ViewTreeObserverOnGlobalLayoutListenerC3093a f20180O2;

    /* JADX INFO: renamed from: P2 */
    public final ViewTreeObserverOnScrollChangedListenerC0243a f20181P2;

    /* JADX INFO: renamed from: Q */
    public final C3790r f20182Q;

    /* JADX INFO: renamed from: Q2 */
    public final ViewTreeObserverOnTouchModeChangeListenerC3758j f20183Q2;

    /* JADX INFO: renamed from: R2 */
    public final C8107c f20184R2;

    /* JADX INFO: renamed from: S2 */
    public final C8109e f20185S2;

    /* JADX INFO: renamed from: T2 */
    public final AtomicReference f20186T2;

    /* JADX INFO: renamed from: U2 */
    public final C3768l1 f20187U2;

    /* JADX INFO: renamed from: V1 */
    public final C5617n f20188V1;

    /* JADX INFO: renamed from: V2 */
    public final C3768l1 f20189V2;

    /* JADX INFO: renamed from: W2 */
    public final C9619a1 f20190W2;

    /* JADX INFO: renamed from: X2 */
    public int f20191X2;

    /* JADX INFO: renamed from: Y2 */
    public final C9619a1 f20192Y2;

    /* JADX INFO: renamed from: Z2 */
    public final C10806c f20193Z2;

    /* JADX INFO: renamed from: a */
    public long f20194a;

    /* JADX INFO: renamed from: a3 */
    public final C9702c f20195a3;

    /* JADX INFO: renamed from: b */
    public final boolean f20196b;

    /* JADX INFO: renamed from: b3 */
    public final C0984d f20197b3;

    /* JADX INFO: renamed from: c */
    public final C1439j0 f20198c;

    /* JADX INFO: renamed from: c3 */
    public final C3768l1 f20199c3;

    /* JADX INFO: renamed from: d */
    public final C9619a1 f20200d;

    /* JADX INFO: renamed from: d3 */
    public MotionEvent f20201d3;

    /* JADX INFO: renamed from: e */
    public final C0298a f20202e;

    /* JADX INFO: renamed from: e3 */
    public long f20203e3;

    /* JADX INFO: renamed from: f */
    public CoroutineContext f20204f;

    /* JADX INFO: renamed from: f3 */
    public final C0080h f20205f3;

    /* JADX INFO: renamed from: g3 */
    public final C10629d f20206g3;

    /* JADX INFO: renamed from: h2 */
    public final C3739e0 f20207h2;

    /* JADX INFO: renamed from: h3 */
    public final RunnableC0209u f20208h3;

    /* JADX INFO: renamed from: i2 */
    public ViewOnAttachStateChangeListenerC5271d f20209i2;

    /* JADX INFO: renamed from: i3 */
    public final RunnableC0272g f20210i3;

    /* JADX INFO: renamed from: j2 */
    public final C3750h f20211j2;

    /* JADX INFO: renamed from: j3 */
    public boolean f20212j3;

    /* JADX INFO: renamed from: k2 */
    public final C7045e f20213k2;

    /* JADX INFO: renamed from: k3 */
    public final C3782p f20214k3;

    /* JADX INFO: renamed from: l2 */
    public final C5015f f20215l2;

    /* JADX INFO: renamed from: l3 */
    public final C3819z0 f20216l3;

    /* JADX INFO: renamed from: m2 */
    public final ArrayList f20217m2;

    /* JADX INFO: renamed from: m3 */
    public boolean f20218m3;

    /* JADX INFO: renamed from: n2 */
    public ArrayList f20219n2;

    /* JADX INFO: renamed from: n3 */
    public final C5282i f20220n3;

    /* JADX INFO: renamed from: o2 */
    public boolean f20221o2;

    /* JADX INFO: renamed from: o3 */
    public final C3768l1 f20222o3;

    /* JADX INFO: renamed from: p2 */
    public final C10899d f20223p2;

    /* JADX INFO: renamed from: q2 */
    public final C5020e f20224q2;

    /* JADX INFO: renamed from: r2 */
    public Function1 f20225r2;

    /* JADX INFO: renamed from: s */
    public final ViewOnDragListenerC3752h1 f20226s;

    /* JADX INFO: renamed from: s2 */
    public final C5010a f20227s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f20228t2;

    /* JADX INFO: renamed from: u2 */
    public final C3754i f20229u2;

    /* JADX INFO: renamed from: v2 */
    public final C1470t1 f20230v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f20231w2;

    /* JADX INFO: renamed from: x2 */
    public C3816y0 f20232x2;

    /* JADX INFO: renamed from: y2 */
    public C3756i1 f20233y2;

    /* JADX INFO: renamed from: z2 */
    public C10640a f20234z2;

    public C3790r(Context context, CoroutineContext coroutineContext) {
        super(context);
        this.f20194a = 9205357640488583168L;
        this.f20196b = true;
        this.f20198c = new C1439j0();
        C10643d c10643dM21836a = AbstractC12306aa.m21836a(context);
        C9664o0 c9664o0 = C9664o0.f39922d;
        this.f20200d = C9629d.m18748F(c10643dM21836a, c9664o0);
        C5607d c5607d = new C5607d();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(c5607d);
        int i11 = 0;
        int i12 = 0;
        this.f20202e = new C0298a(new C0656l(1, this, C3790r.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", i11, 3), new C0651j0(2, this, C3790r.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", i11, 2), new C0656l(1, this, C3790r.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", i11, 4), new C0648i0(i12, this, C3790r.class, "onClearFocusForOwner", "onClearFocusForOwner()V", i11, 22), new C0648i0(i12, this, C3790r.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", i11, 23), new C3778o(this, C3790r.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0));
        ViewOnDragListenerC3752h1 viewOnDragListenerC3752h1 = new ViewOnDragListenerC3752h1(new C3774n(3, 0, C3790r.class, this, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z"));
        this.f20204f = coroutineContext;
        this.f20226s = viewOnDragListenerC3752h1;
        this.f20170H = new C3753h2();
        InterfaceC4519l interfaceC4519lM781a = AbstractC0300a.m781a(new C3766l(this, 1));
        InterfaceC4519l interfaceC4519lM782a = AbstractC0301a.m782a();
        this.f20175L = new C8642l((byte) 0, 26);
        C1433h0 c1433h0 = new C1433h0(3);
        c1433h0.m3166Y(C0065x0.f135b);
        c1433h0.m3164W(getDensity());
        c1433h0.m3167Z(emptySemanticsElement.mo11932d(interfaceC4519lM782a).mo11932d(interfaceC4519lM781a).mo11932d(((C0298a) getFocusOwner()).f1405g).mo11932d(viewOnDragListenerC3752h1.f20036c));
        this.f20177M = c1433h0;
        this.f20182Q = this;
        this.f20188V1 = new C5617n(getRoot(), c5607d);
        C3739e0 c3739e0 = new C3739e0(this);
        this.f20207h2 = c3739e0;
        this.f20209i2 = new ViewOnAttachStateChangeListenerC5271d(this, new C0648i0(0, this, AbstractC3763k0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 21));
        C3750h c3750h = new C3750h();
        Object systemService = context.getSystemService("accessibility");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f20211j2 = c3750h;
        this.f20213k2 = new C7045e(this);
        this.f20215l2 = new C5015f();
        this.f20217m2 = new ArrayList();
        this.f20223p2 = new C10899d();
        this.f20224q2 = new C5020e(getRoot());
        this.f20225r2 = C3770m.f20108c;
        this.f20227s2 = new C5010a(this, getAutofillTree());
        this.f20229u2 = new C3754i(context);
        this.f20230v2 = new C1470t1(new C3766l(this, 2));
        this.f20164B2 = new C1487z0(getRoot());
        this.f20165C2 = new C3813x0(ViewConfiguration.get(context));
        this.f20166D2 = AbstractC12378ea.m21897a(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE);
        this.f20167E2 = new int[]{0, 0};
        this.f20168F2 = AbstractC7044d0.m15271k();
        this.f20169G2 = AbstractC7044d0.m15271k();
        this.f20171H2 = -1L;
        this.f20173J2 = 9187343241974906880L;
        this.f20174K2 = true;
        C9664o0 c9664o1 = C9664o0.f39924f;
        EnumC10649j enumC10649j = null;
        this.f20176L2 = C9629d.m18748F(null, c9664o1);
        int i13 = 1;
        this.f20178M2 = C9629d.m18784y(new C3782p(this, i13));
        this.f20180O2 = new ViewTreeObserverOnGlobalLayoutListenerC3093a(i13, this);
        this.f20181P2 = new ViewTreeObserverOnScrollChangedListenerC0243a(i13, this);
        this.f20183Q2 = new ViewTreeObserverOnTouchModeChangeListenerC3758j(this, 0);
        this.f20184R2 = new C8107c(getView(), this);
        C8109e c8109e = new C8109e();
        new AtomicReference(null);
        this.f20185S2 = c8109e;
        this.f20186T2 = new AtomicReference(null);
        getTextInputService();
        this.f20187U2 = new C3768l1();
        this.f20189V2 = new C3768l1();
        C3977g c3977g = new C3977g(13);
        context.getApplicationContext();
        this.f20190W2 = C9629d.m18748F(new C7775f(c3977g, new C7770a(C7781l.f32545a.m16455a(context))), c9664o0);
        this.f20191X2 = context.getResources().getConfiguration().fontWeightAdjustment;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        if (layoutDirection == 0) {
            enumC10649j = EnumC10649j.Ltr;
        } else if (layoutDirection == 1) {
            enumC10649j = EnumC10649j.Rtl;
        }
        this.f20192Y2 = C9629d.m18748F(enumC10649j == null ? EnumC10649j.Ltr : enumC10649j, c9664o1);
        this.f20193Z2 = new C10806c((byte) 0, 16);
        this.f20195a3 = new C9702c(isInTouchMode() ? 1 : 2, new C3766l(this, 0));
        this.f20197b3 = new C0984d(this);
        this.f20199c3 = new C3768l1();
        this.f20205f3 = new C0080h(17);
        this.f20206g3 = new C10629d(new Function0[16]);
        this.f20208h3 = new RunnableC0209u(8, this);
        this.f20210i3 = new RunnableC0272g(17, this);
        this.f20214k3 = new C3782p(this, 0);
        this.f20216l3 = new C3819z0();
        addOnAttachStateChangeListener(this.f20209i2);
        setWillNotDraw(false);
        setFocusable(true);
        C3759j0.f20044a.m11087a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC3898n0.m11322h(this, c3739e0);
        setOnDragListener(viewOnDragListenerC3752h1);
        getRoot().m3170e(this);
        C3743f0.f20025a.m11081a(this);
        this.f20220n3 = new C5282i();
        C3768l1 c3768l1 = new C3768l1();
        InterfaceC10906k.f43468a.getClass();
        this.f20222o3 = c3768l1;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m11123c(C3790r c3790r, C6255b c6255b, C6519d c6519d) {
        Integer numM14087I;
        if (c3790r.isFocused() || c3790r.hasFocus()) {
            return true;
        }
        return super.requestFocus((c6255b == null || (numM14087I = AbstractC6258e.m14087I(c6255b.f27702a)) == null) ? MOCRLang.THAI : numM14087I.intValue(), c6519d != null ? AbstractC7044d0.m15278r(c6519d) : null);
    }

    /* JADX INFO: renamed from: d */
    public static void m11124d(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof C3790r) {
                ((C3790r) childAt).m11139q();
            } else if (childAt instanceof ViewGroup) {
                m11124d((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static long m11125f(int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE) {
            return (((long) 0) << 32) | ((long) size);
        }
        if (mode == 0) {
            return (((long) 0) << 32) | ((long) EnumC1814f0.EDITION_MAX_VALUE);
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j11 = size;
        return j11 | (j11 << 32);
    }

    @InterfaceC6854c
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3762k get_viewTreeOwners() {
        return (C3762k) this.f20176L2.getValue();
    }

    /* JADX INFO: renamed from: h */
    public static void m11126h(C1433h0 c1433h0) {
        c1433h0.m3146A();
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i11 = c10629dM3187w.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            int i12 = 0;
            do {
                m11126h((C1433h0) objArr[i12]);
                i12++;
            } while (i12 < i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX INFO: renamed from: j */
    public static boolean m11127j(MotionEvent motionEvent) {
        boolean z9;
        float x2 = motionEvent.getX();
        if (Float.isInfinite(x2) || Float.isNaN(x2)) {
            z9 = true;
        } else {
            float y6 = motionEvent.getY();
            if (Float.isInfinite(y6) || Float.isNaN(y6)) {
                z9 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z9 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
            }
        }
        if (!z9) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i11 = 1; i11 < pointerCount; i11++) {
                float x5 = motionEvent.getX(i11);
                if (Float.isInfinite(x5) || Float.isNaN(x5)) {
                    z9 = true;
                } else {
                    float y11 = motionEvent.getY(i11);
                    if (Float.isInfinite(y11) || Float.isNaN(y11) || !C3776n1.f20123a.m11108a(motionEvent, i11)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
                if (z9) {
                    break;
                }
            }
        }
        return z9;
    }

    private void setDensity(InterfaceC10641b interfaceC10641b) {
        this.f20200d.setValue(interfaceC10641b);
    }

    private void setFontFamilyResolver(InterfaceC7773d interfaceC7773d) {
        this.f20190W2.setValue(interfaceC7773d);
    }

    private void setLayoutDirection(EnumC10649j enumC10649j) {
        this.f20192Y2.setValue(enumC10649j);
    }

    private final void set_viewTreeOwners(C3762k c3762k) {
        this.f20176L2.setValue(c3762k);
    }

    /* JADX INFO: renamed from: A */
    public final int m11128A(MotionEvent motionEvent) {
        Object obj;
        if (this.f20218m3) {
            this.f20218m3 = false;
            int metaState = motionEvent.getMetaState();
            this.f20170H.getClass();
            C3753h2.f20037b.setValue(new C10912q(metaState));
        }
        C10899d c10899d = this.f20223p2;
        C9699a c9699aM20291a = c10899d.m20291a(motionEvent, this);
        C5020e c5020e = this.f20224q2;
        if (c9699aM20291a == null) {
            c5020e.m12459p();
            return 0;
        }
        List list = (List) c9699aM20291a.f40026b;
        int size = list.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i11 = size - 1;
            obj = list.get(size);
            if (((C10911p) obj).f43490e) {
                break;
            }
            if (i11 < 0) {
                obj = null;
                break;
            }
            size = i11;
        }
        C10911p c10911p = (C10911p) obj;
        if (c10911p != null) {
            this.f20194a = c10911p.f43489d;
        }
        int iM12458o = c5020e.m12458o(c9699aM20291a, this, m11133k(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iM12458o & 1) != 0) {
            return iM12458o;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        c10899d.f43452c.delete(pointerId);
        c10899d.f43451b.delete(pointerId);
        return iM12458o;
    }

    /* JADX INFO: renamed from: B */
    public final void m11129B(MotionEvent motionEvent, int i11, long j11, boolean z9) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i11 != 9 && i11 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i12 = 0; i12 < pointerCount; i12++) {
            pointerPropertiesArr[i12] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i13 = 0; i13 < pointerCount; i13++) {
            pointerCoordsArr[i13] = new MotionEvent.PointerCoords();
        }
        int i14 = 0;
        while (i14 < pointerCount) {
            int i15 = ((actionIndex < 0 || i14 < actionIndex) ? 0 : 1) + i14;
            motionEvent.getPointerProperties(i15, pointerPropertiesArr[i14]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i14];
            motionEvent.getPointerCoords(i15, pointerCoords);
            long jM11135m = m11135m(AbstractC11247pd.m20526a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = C6518c.m14522d(jM11135m);
            pointerCoords.y = C6518c.m14523e(jM11135m);
            i14++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j11 : motionEvent.getDownTime(), j11, i11, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z9 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        C9699a c9699aM20291a = this.f20223p2.m20291a(motionEventObtain, this);
        AbstractC6405j.m14275c(c9699aM20291a);
        this.f20224q2.m12458o(c9699aM20291a, this, true);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: C */
    public final void m11130C() {
        int[] iArr = this.f20167E2;
        getLocationOnScreen(iArr);
        long j11 = this.f20166D2;
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
        boolean z9 = false;
        int i13 = iArr[0];
        if (i11 != i13 || i12 != iArr[1]) {
            this.f20166D2 = AbstractC12378ea.m21897a(i13, iArr[1]);
            if (i11 != Integer.MAX_VALUE && i12 != Integer.MAX_VALUE) {
                getRoot().f5764q2.f5926r.m3278h0();
                z9 = true;
            }
        }
        this.f20164B2.m3325a(z9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        C5010a c5010a = this.f20227s2;
        if (c5010a != null) {
            int size = sparseArray.size();
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = sparseArray.keyAt(i11);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                C5013d c5013d = C5013d.f23650a;
                if (c5013d.m12431d(autofillValue)) {
                    C5015f c5015f = c5010a.f23647b;
                    c5013d.m12436i(autofillValue).toString();
                    if (c5015f.f23652a.get(Integer.valueOf(iKeyAt)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (c5013d.m12429b(autofillValue)) {
                        throw new C6862k("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (c5013d.m12430c(autofillValue)) {
                        throw new C6862k("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (c5013d.m12432e(autofillValue)) {
                        throw new C6862k("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i11) {
        return this.f20207h2.m11059d(i11, this.f20194a, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i11) {
        return this.f20207h2.m11059d(i11, this.f20194a, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z9;
        if (!isAttachedToWindow()) {
            m11126h(getRoot());
        }
        m11136n(true);
        synchronized (AbstractC3709o.f19855b) {
            C12958y c12958y = ((C3693c) AbstractC3709o.f19862i.get()).f19804h;
            z9 = c12958y != null && c12958y.m22502h();
        }
        if (z9) {
            AbstractC3709o.m10960a();
        }
        this.f20221o2 = true;
        C8642l c8642l = this.f20175L;
        C7039b c7039b = (C7039b) c8642l.f36396b;
        Canvas canvas2 = c7039b.f30150a;
        c7039b.f30150a = canvas;
        getRoot().m3175j(c7039b, null);
        ((C7039b) c8642l.f36396b).f30150a = canvas2;
        if (!this.f20217m2.isEmpty()) {
            int size = this.f20217m2.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((InterfaceC1461q1) this.f20217m2.get(i11)).mo3290h();
            }
        }
        if (C3733c2.f19937o2) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f20217m2.clear();
        this.f20221o2 = false;
        ArrayList arrayList = this.f20219n2;
        if (arrayList != null) {
            this.f20217m2.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        C12226a c12226a;
        int size;
        C0138j0 c0138j0;
        AbstractC4518k abstractC4518kM3121f;
        C0138j0 c0138j1;
        if (this.f20212j3) {
            RunnableC0272g runnableC0272g = this.f20210i3;
            removeCallbacks(runnableC0272g);
            if (motionEvent.getActionMasked() == 8) {
                this.f20212j3 = false;
            } else {
                runnableC0272g.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (m11127j(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE)) {
            return (m11131g(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        viewConfiguration.getScaledVerticalScrollFactor();
        getContext();
        viewConfiguration.getScaledHorizontalScrollFactor();
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        C0298a c0298a = (C0298a) getFocusOwner();
        if (c0298a.f1403e.m14116a()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        C6274u c6274uM14096g = AbstractC6258e.m14096g(c0298a.f1402d);
        if (c6274uM14096g != null) {
            AbstractC4518k abstractC4518k = c6274uM14096g.f22174a;
            if (!abstractC4518k.f22173Y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274uM14096g);
            loop0: while (true) {
                if (c1433h0M3137v == null) {
                    abstractC4518kM3121f = null;
                    break;
                }
                if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & 16384) != 0) {
                    while (abstractC4518k != null) {
                        if ((abstractC4518k.f22176c & 16384) != 0) {
                            C10629d c10629d = null;
                            abstractC4518kM3121f = abstractC4518k;
                            while (abstractC4518kM3121f != null) {
                                if (abstractC4518kM3121f instanceof C12226a) {
                                    break loop0;
                                }
                                if ((abstractC4518kM3121f.f22176c & 16384) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                    int i11 = 0;
                                    for (AbstractC4518k abstractC4518k2 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
                                        if ((abstractC4518k2.f22176c & 16384) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                abstractC4518kM3121f = abstractC4518k2;
                                            } else {
                                                if (c10629d == null) {
                                                    c10629d = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (abstractC4518kM3121f != null) {
                                                    c10629d.m19930b(abstractC4518kM3121f);
                                                    abstractC4518kM3121f = null;
                                                }
                                                c10629d.m19930b(abstractC4518k2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                            }
                        }
                        abstractC4518k = abstractC4518k.f22178e;
                    }
                }
                c1433h0M3137v = c1433h0M3137v.m3184t();
                abstractC4518k = (c1433h0M3137v == null || (c0138j1 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j1.f388e;
            }
            c12226a = (C12226a) abstractC4518kM3121f;
        } else {
            c12226a = null;
        }
        if (c12226a != null) {
            C12226a c12226a2 = c12226a;
            AbstractC4518k abstractC4518k3 = c12226a2.f22174a;
            if (!abstractC4518k3.f22173Y) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            AbstractC4518k abstractC4518k4 = abstractC4518k3.f22178e;
            C1433h0 c1433h0M3137v2 = AbstractC1426f.m3137v(c12226a);
            ArrayList arrayList = null;
            while (c1433h0M3137v2 != null) {
                if ((((AbstractC4518k) c1433h0M3137v2.f5763p2.f389f).f22177d & 16384) != 0) {
                    while (abstractC4518k4 != null) {
                        if ((abstractC4518k4.f22176c & 16384) != 0) {
                            AbstractC4518k abstractC4518kM3121f2 = abstractC4518k4;
                            C10629d c10629d2 = null;
                            while (abstractC4518kM3121f2 != null) {
                                if (abstractC4518kM3121f2 instanceof C12226a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC4518kM3121f2);
                                } else if ((abstractC4518kM3121f2.f22176c & 16384) != 0 && (abstractC4518kM3121f2 instanceof AbstractC1450n)) {
                                    int i12 = 0;
                                    for (AbstractC4518k abstractC4518k5 = ((AbstractC1450n) abstractC4518kM3121f2).f5839V1; abstractC4518k5 != null; abstractC4518k5 = abstractC4518k5.f22179f) {
                                        if ((abstractC4518k5.f22176c & 16384) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                abstractC4518kM3121f2 = abstractC4518k5;
                                            } else {
                                                if (c10629d2 == null) {
                                                    c10629d2 = new C10629d(new AbstractC4518k[16]);
                                                }
                                                if (abstractC4518kM3121f2 != null) {
                                                    c10629d2.m19930b(abstractC4518kM3121f2);
                                                    abstractC4518kM3121f2 = null;
                                                }
                                                c10629d2.m19930b(abstractC4518k5);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                abstractC4518kM3121f2 = AbstractC1426f.m3121f(c10629d2);
                            }
                        }
                        abstractC4518k4 = abstractC4518k4.f22178e;
                    }
                }
                c1433h0M3137v2 = c1433h0M3137v2.m3184t();
                abstractC4518k4 = (c1433h0M3137v2 == null || (c0138j0 = c1433h0M3137v2.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i13 = size - 1;
                    ((C12226a) arrayList.get(size)).getClass();
                    if (i13 < 0) {
                        break;
                    }
                    size = i13;
                }
            }
            AbstractC4518k abstractC4518kM3121f3 = c12226a2.f22174a;
            C10629d c10629d3 = null;
            while (abstractC4518kM3121f3 != null) {
                if (abstractC4518kM3121f3 instanceof C12226a) {
                } else if ((abstractC4518kM3121f3.f22176c & 16384) != 0 && (abstractC4518kM3121f3 instanceof AbstractC1450n)) {
                    int i14 = 0;
                    for (AbstractC4518k abstractC4518k6 = ((AbstractC1450n) abstractC4518kM3121f3).f5839V1; abstractC4518k6 != null; abstractC4518k6 = abstractC4518k6.f22179f) {
                        if ((abstractC4518k6.f22176c & 16384) != 0) {
                            i14++;
                            if (i14 == 1) {
                                abstractC4518kM3121f3 = abstractC4518k6;
                            } else {
                                if (c10629d3 == null) {
                                    c10629d3 = new C10629d(new AbstractC4518k[16]);
                                }
                                if (abstractC4518kM3121f3 != null) {
                                    c10629d3.m19930b(abstractC4518kM3121f3);
                                    abstractC4518kM3121f3 = null;
                                }
                                c10629d3.m19930b(abstractC4518k6);
                            }
                        }
                    }
                    if (i14 == 1) {
                    }
                }
                abstractC4518kM3121f3 = AbstractC1426f.m3121f(c10629d3);
            }
            AbstractC4518k abstractC4518kM3121f4 = c12226a2.f22174a;
            C10629d c10629d4 = null;
            while (abstractC4518kM3121f4 != null) {
                if (abstractC4518kM3121f4 instanceof C12226a) {
                } else if ((abstractC4518kM3121f4.f22176c & 16384) != 0 && (abstractC4518kM3121f4 instanceof AbstractC1450n)) {
                    int i15 = 0;
                    for (AbstractC4518k abstractC4518k7 = ((AbstractC1450n) abstractC4518kM3121f4).f5839V1; abstractC4518k7 != null; abstractC4518k7 = abstractC4518k7.f22179f) {
                        if ((abstractC4518k7.f22176c & 16384) != 0) {
                            i15++;
                            if (i15 == 1) {
                                abstractC4518kM3121f4 = abstractC4518k7;
                            } else {
                                if (c10629d4 == null) {
                                    c10629d4 = new C10629d(new AbstractC4518k[16]);
                                }
                                if (abstractC4518kM3121f4 != null) {
                                    c10629d4.m19930b(abstractC4518kM3121f4);
                                    abstractC4518kM3121f4 = null;
                                }
                                c10629d4.m19930b(abstractC4518k7);
                            }
                        }
                    }
                    if (i15 == 1) {
                    }
                }
                abstractC4518kM3121f4 = AbstractC1426f.m3121f(c10629d4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i16 = 0; i16 < size2; i16++) {
                    C3770m c3770m = ((C12226a) arrayList.get(i16)).f46403Z;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iM11071u;
        boolean z9 = this.f20212j3;
        RunnableC0272g runnableC0272g = this.f20210i3;
        if (z9) {
            removeCallbacks(runnableC0272g);
            runnableC0272g.run();
        }
        if (!m11127j(motionEvent) && isAttachedToWindow()) {
            C3739e0 c3739e0 = this.f20207h2;
            C3790r c3790r = c3739e0.f19977a;
            AccessibilityManager accessibilityManager = c3739e0.f19980d;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x2 = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    c3790r.m11136n(true);
                    C1465s c1465s = new C1465s();
                    C1433h0 root = c3790r.getRoot();
                    long jM20526a = AbstractC11247pd.m20526a(x2, y6);
                    C0138j0 c0138j0 = root.f5763p2;
                    AbstractC1440j1 abstractC1440j1 = (AbstractC1440j1) c0138j0.f387d;
                    C7048f0 c7048f0 = AbstractC1440j1.f5807w2;
                    ((AbstractC1440j1) c0138j0.f387d).m3214F0(AbstractC1440j1.f5810z2, abstractC1440j1.m3247y0(jM20526a), c1465s, true, true);
                    int iM15778h = AbstractC7333p.m15778h(c1465s);
                    while (true) {
                        if (-1 >= iM15778h) {
                            iM11071u = Integer.MIN_VALUE;
                            break;
                        }
                        Object obj = c1465s.f5904a[iM15778h];
                        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v((AbstractC4518k) obj);
                        if (c3790r.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c1433h0M3137v) != null) {
                            throw new ClassCastException();
                        }
                        if (c1433h0M3137v.f5763p2.m365g(8)) {
                            iM11071u = c3739e0.m11071u(c1433h0M3137v.f5750b);
                            if (AbstractC3763k0.m11095m(AbstractC11149ka.m20439a(c1433h0M3137v, false))) {
                                break;
                            }
                        }
                        iM15778h--;
                    }
                    c3790r.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    int i11 = c3739e0.f19978b;
                    if (i11 != iM11071u) {
                        c3739e0.f19978b = iM11071u;
                        C3739e0.m11048y(c3739e0, iM11071u, 128, null, 12);
                        C3739e0.m11048y(c3739e0, i11, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i12 = c3739e0.f19978b;
                    if (i12 == Integer.MIN_VALUE) {
                        c3790r.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    } else if (i12 != Integer.MIN_VALUE) {
                        c3739e0.f19978b = Integer.MIN_VALUE;
                        C3739e0.m11048y(c3739e0, Integer.MIN_VALUE, 128, null, 12);
                        C3739e0.m11048y(c3739e0, i12, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && m11133k(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.f20201d3;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f20201d3 = MotionEvent.obtainNoHistory(motionEvent);
                        this.f20212j3 = true;
                        postDelayed(runnableC0272g, 8L);
                        return false;
                    }
                } else if ((m11131g(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (m11134l(motionEvent)) {
                if ((m11131g(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((C0298a) getFocusOwner()).m778b(keyEvent, new C1275f(5, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f20170H.getClass();
        C3753h2.f20037b.setValue(new C10912q(metaState));
        return ((C0298a) getFocusOwner()).m778b(keyEvent, C6260g.f27711c) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        C0138j0 c0138j0;
        if (isFocused()) {
            C0298a c0298a = (C0298a) getFocusOwner();
            if (c0298a.f1403e.m14116a()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                C6274u c6274uM14096g = AbstractC6258e.m14096g(c0298a.f1402d);
                if (c6274uM14096g != null) {
                    AbstractC4518k abstractC4518k = c6274uM14096g.f22174a;
                    if (!abstractC4518k.f22173Y) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(c6274uM14096g);
                    while (c1433h0M3137v != null) {
                        if ((((AbstractC4518k) c1433h0M3137v.f5763p2.f389f).f22177d & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
                            while (abstractC4518k != null) {
                                if ((abstractC4518k.f22176c & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
                                    AbstractC4518k abstractC4518kM3121f = abstractC4518k;
                                    C10629d c10629d = null;
                                    while (abstractC4518kM3121f != null) {
                                        if ((abstractC4518kM3121f.f22176c & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 && (abstractC4518kM3121f instanceof AbstractC1450n)) {
                                            int i11 = 0;
                                            for (AbstractC4518k abstractC4518k2 = ((AbstractC1450n) abstractC4518kM3121f).f5839V1; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22179f) {
                                                if ((abstractC4518k2.f22176c & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
                                                    i11++;
                                                    if (i11 == 1) {
                                                        abstractC4518kM3121f = abstractC4518k2;
                                                    } else {
                                                        if (c10629d == null) {
                                                            c10629d = new C10629d(new AbstractC4518k[16]);
                                                        }
                                                        if (abstractC4518kM3121f != null) {
                                                            c10629d.m19930b(abstractC4518kM3121f);
                                                            abstractC4518kM3121f = null;
                                                        }
                                                        c10629d.m19930b(abstractC4518k2);
                                                    }
                                                }
                                            }
                                            if (i11 == 1) {
                                            }
                                        }
                                        abstractC4518kM3121f = AbstractC1426f.m3121f(c10629d);
                                    }
                                }
                                abstractC4518k = abstractC4518k.f22178e;
                            }
                        }
                        c1433h0M3137v = c1433h0M3137v.m3184t();
                        abstractC4518k = (c1433h0M3137v == null || (c0138j0 = c1433h0M3137v.f5763p2) == null) ? null : (C1488z1) c0138j0.f388e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f20212j3) {
            RunnableC0272g runnableC0272g = this.f20210i3;
            removeCallbacks(runnableC0272g);
            MotionEvent motionEvent2 = this.f20201d3;
            AbstractC6405j.m14275c(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f20212j3 = false;
            } else {
                runnableC0272g.run();
            }
        }
        if (!m11127j(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || m11134l(motionEvent))) {
            int iM11131g = m11131g(motionEvent);
            if ((iM11131g & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iM11131g & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i11) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i11));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i11) {
        if (view != null) {
            C6519d c6519dM14093d = AbstractC6258e.m14093d(view);
            C6255b c6255bM14088J = AbstractC6258e.m14088J(i11);
            if (AbstractC6405j.m14274b(((C0298a) getFocusOwner()).m779c(c6255bM14088J != null ? c6255bM14088J.f27702a : 6, c6519dM14093d, C3770m.f20109d), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i11);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX INFO: renamed from: g */
    public final int m11131g(MotionEvent motionEvent) {
        int actionMasked;
        C3790r c3790r;
        float[] fArr = this.f20168F2;
        removeCallbacks(this.f20208h3);
        try {
            this.f20171H2 = AnimationUtils.currentAnimationTimeMillis();
            this.f20216l3.m11169a(this, fArr);
            AbstractC3763k0.m11094l(fArr, this.f20169G2);
            long jM15273m = AbstractC7044d0.m15273m(fArr, AbstractC11247pd.m20526a(motionEvent.getX(), motionEvent.getY()));
            this.f20173J2 = AbstractC11247pd.m20526a(motionEvent.getRawX() - C6518c.m14522d(jM15273m), motionEvent.getRawY() - C6518c.m14523e(jM15273m));
            boolean z9 = true;
            this.f20172I2 = true;
            m11136n(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.f20201d3;
                boolean z11 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                C5020e c5020e = this.f20224q2;
                if (motionEvent2 != null) {
                    try {
                        if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                            if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                                c5020e.m12459p();
                            } else if (motionEvent2.getActionMasked() != 10 && z11) {
                                m11129B(motionEvent2, 10, motionEvent2.getEventTime(), true);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Trace.endSection();
                        throw th;
                    }
                }
                boolean z12 = motionEvent.getToolType(0) == 3;
                if (z11 || !z12 || actionMasked2 == 3 || actionMasked2 == 9 || !m11133k(motionEvent)) {
                    c3790r = this;
                } else {
                    c3790r = this;
                    c3790r.m11129B(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != 0) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = c3790r.f20201d3;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = c3790r.f20201d3;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    C10899d c10899d = c3790r.f20223p2;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            c10899d.f43452c.delete(pointerId);
                            c10899d.f43451b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = c3790r.f20201d3;
                        float x2 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = c3790r.f20201d3;
                        boolean z13 = (x2 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = c3790r.f20201d3;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z9 = false;
                        }
                        if (z13 || z9) {
                            if (pointerId >= 0) {
                                c10899d.f43452c.delete(pointerId);
                                c10899d.f43451b.delete(pointerId);
                            }
                            ((C10629d) ((C7783n) ((C10725d) c5020e.f23658b).f42840c).f32546a).m19935h();
                        }
                    }
                }
                c3790r.f20201d3 = MotionEvent.obtainNoHistory(motionEvent);
                int iM11128A = m11128A(motionEvent);
                Trace.endSection();
                c3790r.f20172I2 = false;
                return iM11128A;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            this.f20172I2 = false;
            throw th4;
        }
    }

    public final C3816y0 getAndroidViewsHandler$ui_release() {
        if (this.f20232x2 == null) {
            C3816y0 c3816y0 = new C3816y0(getContext());
            this.f20232x2 = c3816y0;
            addView(c3816y0, -1);
            requestLayout();
        }
        C3816y0 c3816y1 = this.f20232x2;
        AbstractC6405j.m14275c(c3816y1);
        return c3816y1;
    }

    public InterfaceC5011b getAutofill() {
        return this.f20227s2;
    }

    public C5015f getAutofillTree() {
        return this.f20215l2;
    }

    public final Function1 getConfigurationChangeObserver() {
        return this.f20225r2;
    }

    public final ViewOnAttachStateChangeListenerC5271d getContentCaptureManager$ui_release() {
        return this.f20209i2;
    }

    public CoroutineContext getCoroutineContext() {
        return this.f20204f;
    }

    public InterfaceC10641b getDensity() {
        return (InterfaceC10641b) this.f20200d.getValue();
    }

    public InterfaceC5594b getDragAndDropManager() {
        return this.f20226s;
    }

    public InterfaceC6261h getFocusOwner() {
        return this.f20202e;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        Unit unit;
        C6519d c6519dM11140r = m11140r();
        if (c6519dM11140r != null) {
            rect.left = Math.round(c6519dM11140r.f28598a);
            rect.top = Math.round(c6519dM11140r.f28599b);
            rect.right = Math.round(c6519dM11140r.f28600c);
            rect.bottom = Math.round(c6519dM11140r.f28601d);
            unit = Unit.f28134a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    public InterfaceC7773d getFontFamilyResolver() {
        return (InterfaceC7773d) this.f20190W2.getValue();
    }

    public InterfaceC7772c getFontLoader() {
        return this.f20189V2;
    }

    public InterfaceC7069u getGraphicsContext() {
        return this.f20213k2;
    }

    public InterfaceC9388a getHapticFeedBack() {
        return this.f20193Z2;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f20164B2.f5974b.m259C();
    }

    public InterfaceC9701b getInputModeManager() {
        return this.f20195a3;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f20171H2;
    }

    @Override // android.view.View, android.view.ViewParent
    public EnumC10649j getLayoutDirection() {
        return (EnumC10649j) this.f20192Y2.getValue();
    }

    public long getMeasureIteration() {
        C1487z0 c1487z0 = this.f20164B2;
        if (c1487z0.f5975c) {
            return c1487z0.f5979g;
        }
        AbstractC12687ve.m22202a("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public C0984d getModifierLocalManager() {
        return this.f20197b3;
    }

    public AbstractC0053r0 getPlacementScope() {
        int i11 = AbstractC0059u0.f116b;
        return new C0026f0(1, this);
    }

    public InterfaceC10907l getPointerIconService() {
        return this.f20222o3;
    }

    public C1433h0 getRoot() {
        return this.f20177M;
    }

    public InterfaceC1482x1 getRootForTest() {
        return this.f20182Q;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        C5282i c5282i = this.f20220n3;
        if (c5282i != null) {
            return ((Boolean) c5282i.f24512a.getValue()).booleanValue();
        }
        return false;
    }

    public C5617n getSemanticsOwner() {
        return this.f20188V1;
    }

    public C1439j0 getSharedDrawScope() {
        return this.f20198c;
    }

    public boolean getShowLayoutBounds() {
        return this.f20231w2;
    }

    public C1470t1 getSnapshotObserver() {
        return this.f20230v2;
    }

    public InterfaceC3808v1 getSoftwareKeyboardController() {
        return this.f20187U2;
    }

    public C8109e getTextInputService() {
        return this.f20185S2;
    }

    public InterfaceC3811w1 getTextToolbar() {
        return this.f20199c3;
    }

    public View getView() {
        return this;
    }

    public InterfaceC3820z1 getViewConfiguration() {
        return this.f20165C2;
    }

    public final C3762k getViewTreeOwners() {
        return (C3762k) this.f20178M2.getValue();
    }

    public InterfaceC3749g2 getWindowInfo() {
        return this.f20170H;
    }

    /* JADX INFO: renamed from: i */
    public final void m11132i(C1433h0 c1433h0) {
        int i11 = 0;
        this.f20164B2.m3336o(c1433h0, false);
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i12 = c10629dM3187w.f42457c;
        if (i12 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            do {
                m11132i((C1433h0) objArr[i11]);
                i11++;
            } while (i11 < i12);
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m11133k(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y6 = motionEvent.getY();
        return 0.0f <= x2 && x2 <= ((float) getWidth()) && 0.0f <= y6 && y6 <= ((float) getHeight());
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11134l(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f20201d3) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public final long m11135m(long j11) {
        m11145w();
        long jM15273m = AbstractC7044d0.m15273m(this.f20168F2, j11);
        return AbstractC11247pd.m20526a(C6518c.m14522d(this.f20173J2) + C6518c.m14522d(jM15273m), C6518c.m14523e(this.f20173J2) + C6518c.m14523e(jM15273m));
    }

    /* JADX INFO: renamed from: n */
    public final void m11136n(boolean z9) {
        C3782p c3782p;
        C1487z0 c1487z0 = this.f20164B2;
        if (c1487z0.f5974b.m259C() || ((C10629d) c1487z0.f5977e.f202b).m19940m()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z9) {
                try {
                    c3782p = this.f20214k3;
                } finally {
                    Trace.endSection();
                }
            } else {
                c3782p = null;
            }
            if (c1487z0.m3330i(c3782p)) {
                requestLayout();
            }
            c1487z0.m3325a(false);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11137o(C1433h0 c1433h0, long j11) {
        C1487z0 c1487z0 = this.f20164B2;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            c1487z0.m3331j(c1433h0, j11);
            if (!c1487z0.f5974b.m259C()) {
                c1487z0.m3325a(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Collection] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC0557q lifecycle;
        LifecycleOwner lifecycleOwner;
        super.onAttachedToWindow();
        this.f20170H.f20038a.setValue(Boolean.valueOf(hasWindowFocus()));
        m11132i(getRoot());
        m11126h(getRoot());
        C3718x c3718x = getSnapshotObserver().f5935a;
        C0056t c0056t = c3718x.f19892d;
        C7238b c7238b = AbstractC3709o.f19854a;
        AbstractC3709o.m10965f(C3708n.f19852d);
        synchronized (AbstractC3709o.f19855b) {
            AbstractC3709o.f19860g = AbstractC7332o.m15745g0(AbstractC3709o.f19860g, c0056t);
        }
        c3718x.f19895g = new C0254l(20, c0056t);
        C5010a c5010a = this.f20227s2;
        if (c5010a != null) {
            C5014e.f23651a.m12437a(c5010a);
        }
        LifecycleOwner lifecycleOwnerM1520e = AbstractC0568v0.m1520e(this);
        InterfaceC3941g interfaceC3941gM19536a = AbstractC10266t6.m19536a(this);
        C3762k viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (lifecycleOwnerM1520e != null && interfaceC3941gM19536a != null && (lifecycleOwnerM1520e != (lifecycleOwner = viewTreeOwners.f20048a) || interfaceC3941gM19536a != lifecycleOwner))) {
            if (lifecycleOwnerM1520e == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (interfaceC3941gM19536a == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f20048a.getLifecycle()) != null) {
                lifecycle.mo1513b(this);
            }
            lifecycleOwnerM1520e.getLifecycle().mo1512a(this);
            C3762k c3762k = new C3762k(lifecycleOwnerM1520e, interfaceC3941gM19536a);
            set_viewTreeOwners(c3762k);
            Function1 function1 = this.f20179N2;
            if (function1 != null) {
                function1.invoke(c3762k);
            }
            this.f20179N2 = null;
        }
        this.f20195a3.f40029a.setValue(new C9700a(isInTouchMode() ? 1 : 2));
        C3762k viewTreeOwners2 = getViewTreeOwners();
        AbstractC0557q lifecycle2 = viewTreeOwners2 != null ? viewTreeOwners2.f20048a.getLifecycle() : null;
        if (lifecycle2 == null) {
            AbstractC12687ve.m22204c("No lifecycle owner exists");
            throw null;
        }
        lifecycle2.mo1512a(this);
        lifecycle2.mo1512a(this.f20209i2);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f20180O2);
        getViewTreeObserver().addOnScrollChangedListener(this.f20181P2);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f20183Q2);
        C3755i0.f20040a.m11085b(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.f20186T2.get() != null) {
            throw new ClassCastException();
        }
        this.f20184R2.getClass();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(AbstractC12306aa.m21836a(getContext()));
        int i11 = configuration.fontWeightAdjustment;
        if (i11 != this.f20191X2) {
            this.f20191X2 = i11;
            Context context = getContext();
            C3977g c3977g = new C3977g(13);
            context.getApplicationContext();
            setFontFamilyResolver(new C7775f(c3977g, new C7770a(C7781l.f32545a.m16455a(context))));
        }
        this.f20225r2.invoke(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.f20186T2.get() != null) {
            throw new ClassCastException();
        }
        this.f20184R2.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d = this.f20209i2;
        viewOnAttachStateChangeListenerC5271d.getClass();
        C5269b.f24444a.m12735b(viewOnAttachStateChangeListenerC5271d, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1470t1 snapshotObserver = getSnapshotObserver();
        C0254l c0254l = snapshotObserver.f5935a.f19895g;
        if (c0254l != null) {
            c0254l.m570a();
        }
        C3718x c3718x = snapshotObserver.f5935a;
        synchronized (c3718x.f19894f) {
            C10629d c10629d = c3718x.f19894f;
            int i11 = c10629d.f42457c;
            if (i11 > 0) {
                Object[] objArr = c10629d.f42455a;
                int i12 = 0;
                do {
                    C3717w c3717w = (C3717w) objArr[i12];
                    ((C12957x) c3717w.f19881e.f34309b).m22486a();
                    c3717w.f19882f.m22486a();
                    ((C12957x) c3717w.f19887k.f34309b).m22486a();
                    c3717w.f19888l.clear();
                    i12++;
                } while (i12 < i11);
            }
        }
        C3762k viewTreeOwners = getViewTreeOwners();
        AbstractC0557q lifecycle = viewTreeOwners != null ? viewTreeOwners.f20048a.getLifecycle() : null;
        if (lifecycle == null) {
            AbstractC12687ve.m22204c("No lifecycle owner exists");
            throw null;
        }
        lifecycle.mo1513b(this.f20209i2);
        lifecycle.mo1513b(this);
        C5010a c5010a = this.f20227s2;
        if (c5010a != null) {
            C5014e.f23651a.m12438b(c5010a);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f20180O2);
        getViewTreeObserver().removeOnScrollChangedListener(this.f20181P2);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f20183Q2);
        C3755i0.f20040a.m11084a(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z9, int i11, Rect rect) {
        super.onFocusChanged(z9, i11, rect);
        if (z9 || hasFocus()) {
            return;
        }
        C0298a c0298a = (C0298a) getFocusOwner();
        C6274u c6274u = c0298a.f1402d;
        C6146a c6146a = c0298a.f1404f;
        if (c6146a.f27438a) {
            AbstractC6258e.m14094e(c6274u, true);
            return;
        }
        try {
            c6146a.f27438a = true;
            AbstractC6258e.m14094e(c6274u, true);
        } finally {
            C6146a.m13925c(c6146a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        this.f20164B2.m3330i(this.f20214k3);
        this.f20234z2 = null;
        m11130C();
        if (this.f20232x2 != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i13 - i11, i14 - i12);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        C1487z0 c1487z0 = this.f20164B2;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m11132i(getRoot());
            }
            long jM11125f = m11125f(i11);
            int i13 = (int) (jM11125f >>> 32);
            int i14 = (int) (jM11125f & SeslTokenColorPrimitives.basic_token_gray_white);
            long jM11125f2 = m11125f(i12);
            int i15 = (int) (SeslTokenColorPrimitives.basic_token_gray_white & jM11125f2);
            int iMin = Math.min((int) (jM11125f2 >>> 32), 262142);
            int iMin2 = EnumC1814f0.EDITION_MAX_VALUE;
            int iMin3 = i15 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i15, 262142);
            int iM21848c = AbstractC12324ba.m21848c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
            if (i14 != Integer.MAX_VALUE) {
                iMin2 = Math.min(iM21848c, i14);
            }
            long jM21846a = AbstractC12324ba.m21846a(Math.min(iM21848c, i13), iMin2, iMin, iMin3);
            C10640a c10640a = this.f20234z2;
            if (c10640a == null) {
                this.f20234z2 = new C10640a(jM21846a);
                this.f20163A2 = false;
            } else if (!C10640a.m19959b(c10640a.f42514a, jM21846a)) {
                this.f20163A2 = true;
            }
            c1487z0.m3337p(jM21846a);
            c1487z0.m3332k();
            setMeasuredDimension(getRoot().f5764q2.f5926r.f104a, getRoot().f5764q2.f5926r.f105b);
            if (this.f20232x2 != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f5764q2.f5926r.f104a, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f5764q2.f5926r.f105b, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i11) {
        C5010a c5010a;
        if (viewStructure == null || (c5010a = this.f20227s2) == null) {
            return;
        }
        C5015f c5015f = c5010a.f23647b;
        int size = c5015f.f23652a.size();
        C5012c c5012c = C5012c.f23649a;
        int iM12424a = c5012c.m12424a(viewStructure, size);
        for (Map.Entry entry : c5015f.f23652a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureM12425b = c5012c.m12425b(viewStructure, iM12424a);
            if (viewStructureM12425b != null) {
                C5013d c5013d = C5013d.f23650a;
                AutofillId autofillIdM12428a = c5013d.m12428a(viewStructure);
                AbstractC6405j.m14275c(autofillIdM12428a);
                c5013d.m12434g(viewStructureM12425b, autofillIdM12428a, iIntValue);
                c5012c.m12427d(viewStructureM12425b, iIntValue, c5010a.f23646a.getContext().getPackageName(), null, null);
                c5013d.m12435h(viewStructureM12425b, 1);
                throw null;
            }
            iM12424a++;
        }
    }

    @Override // androidx.lifecycle.InterfaceC0529e
    public final void onResume(LifecycleOwner lifecycleOwner) {
        setShowLayoutBounds(C3768l1.m11106a());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        EnumC10649j enumC10649j;
        if (this.f20196b) {
            if (i11 != 0) {
                enumC10649j = i11 != 1 ? null : EnumC10649j.Rtl;
            } else {
                enumC10649j = EnumC10649j.Ltr;
            }
            if (enumC10649j == null) {
                enumC10649j = EnumC10649j.Ltr;
            }
            setLayoutDirection(enumC10649j);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        C5282i c5282i = this.f20220n3;
        if (c5282i != null) {
            c5282i.m12756a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
        }
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d = this.f20209i2;
        viewOnAttachStateChangeListenerC5271d.getClass();
        C5269b.f24444a.m12736c(viewOnAttachStateChangeListenerC5271d, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z9) {
        boolean zM11106a;
        this.f20170H.f20038a.setValue(Boolean.valueOf(z9));
        this.f20218m3 = true;
        super.onWindowFocusChanged(z9);
        if (!z9 || getShowLayoutBounds() == (zM11106a = C3768l1.m11106a())) {
            return;
        }
        setShowLayoutBounds(zM11106a);
        m11126h(getRoot());
    }

    /* JADX INFO: renamed from: p */
    public final void m11138p(InterfaceC1461q1 interfaceC1461q1, boolean z9) {
        ArrayList arrayList = this.f20217m2;
        if (!z9) {
            if (this.f20221o2) {
                return;
            }
            arrayList.remove(interfaceC1461q1);
            ArrayList arrayList2 = this.f20219n2;
            if (arrayList2 != null) {
                arrayList2.remove(interfaceC1461q1);
                return;
            }
            return;
        }
        if (!this.f20221o2) {
            arrayList.add(interfaceC1461q1);
            return;
        }
        ArrayList arrayList3 = this.f20219n2;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f20219n2 = arrayList3;
        }
        arrayList3.add(interfaceC1461q1);
    }

    /* JADX INFO: renamed from: q */
    public final void m11139q() {
        if (this.f20228t2) {
            C3718x c3718x = getSnapshotObserver().f5935a;
            synchronized (c3718x.f19894f) {
                try {
                    C10629d c10629d = c3718x.f19894f;
                    int i11 = c10629d.f42457c;
                    int i12 = 0;
                    for (int i13 = 0; i13 < i11; i13++) {
                        C3717w c3717w = (C3717w) c10629d.f42455a[i13];
                        c3717w.m11002e();
                        if (!(c3717w.f19882f.f47925e != 0)) {
                            i12++;
                        } else if (i12 > 0) {
                            Object[] objArr = c10629d.f42455a;
                            objArr[i13 - i12] = objArr[i13];
                        }
                    }
                    int i14 = i11 - i12;
                    Arrays.fill(c10629d.f42455a, i14, i11, (Object) null);
                    c10629d.f42457c = i14;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f20228t2 = false;
        }
        C3816y0 c3816y0 = this.f20232x2;
        if (c3816y0 != null) {
            m11124d(c3816y0);
        }
        while (this.f20206g3.m19940m()) {
            int i15 = this.f20206g3.f42457c;
            for (int i16 = 0; i16 < i15; i16++) {
                Object[] objArr2 = this.f20206g3.f42455a;
                Function0 function0 = (Function0) objArr2[i16];
                objArr2[i16] = null;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.f20206g3.m19943p(0, i15);
        }
    }

    /* JADX INFO: renamed from: r */
    public final C6519d m11140r() {
        if (isFocused()) {
            C6274u c6274uM14096g = AbstractC6258e.m14096g(((C0298a) getFocusOwner()).f1402d);
            if (c6274uM14096g != null) {
                return AbstractC6258e.m14099j(c6274uM14096g);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return AbstractC6258e.m14093d(viewFindFocus);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i11, Rect rect) {
        if (isFocused()) {
            return true;
        }
        EnumC6272s enumC6272sM14123w0 = ((C0298a) getFocusOwner()).f1402d.m14123w0();
        enumC6272sM14123w0.getClass();
        int i12 = AbstractC6271r.f27735a[enumC6272sM14123w0.ordinal()];
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            return super.requestFocus(i11, rect);
        }
        if (i12 != 4) {
            throw new C0436e0(7);
        }
        C6255b c6255bM14088J = AbstractC6258e.m14088J(i11);
        int i13 = c6255bM14088J != null ? c6255bM14088J.f27702a : 7;
        Boolean boolM779c = ((C0298a) getFocusOwner()).m779c(i13, rect != null ? new C6519d(rect.left, rect.top, rect.right, rect.bottom) : null, new C3770m(i13));
        if (boolM779c != null) {
            return boolM779c.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final void m11141s(C1433h0 c1433h0) {
        C3739e0 c3739e0 = this.f20207h2;
        c3739e0.f19998v = true;
        if (c3739e0.m11068o()) {
            c3739e0.m11070q(c1433h0);
        }
        ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d = this.f20209i2;
        viewOnAttachStateChangeListenerC5271d.f24450H = true;
        if (viewOnAttachStateChangeListenerC5271d.m12739c() && viewOnAttachStateChangeListenerC5271d.f24451L.add(c1433h0)) {
            viewOnAttachStateChangeListenerC5271d.f24452M.mo11473c(Unit.f28134a);
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j11) {
        this.f20207h2.f19981e = j11;
    }

    public final void setConfigurationChangeObserver(Function1 function1) {
        this.f20225r2 = function1;
    }

    public final void setContentCaptureManager$ui_release(ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d) {
        this.f20209i2 = viewOnAttachStateChangeListenerC5271d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public void setCoroutineContext(CoroutineContext coroutineContext) {
        int i11;
        int i12;
        this.f20204f = coroutineContext;
        AbstractC4518k abstractC4518k = (AbstractC4518k) getRoot().f5763p2.f389f;
        if (abstractC4518k instanceof C10918w) {
            ((C10918w) abstractC4518k).m20308w0();
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22174a;
        if (!abstractC4518k2.f22173Y) {
            AbstractC12687ve.m22203b("visitSubtree called on an unattached node");
            throw null;
        }
        AbstractC4518k abstractC4518k3 = abstractC4518k2.f22179f;
        C1433h0 c1433h0M3137v = AbstractC1426f.m3137v(abstractC4518k);
        int[] iArrCopyOf = new int[16];
        C10629d[] c10629dArr = new C10629d[16];
        int i13 = 0;
        while (c1433h0M3137v != null) {
            if (abstractC4518k3 == null) {
                abstractC4518k3 = (AbstractC4518k) c1433h0M3137v.f5763p2.f389f;
            }
            if ((abstractC4518k3.f22177d & 16) != 0) {
                while (abstractC4518k3 != null) {
                    if ((abstractC4518k3.f22176c & 16) != 0) {
                        ?? M3121f = abstractC4518k3;
                        ?? c10629d = 0;
                        while (M3121f != 0) {
                            if (M3121f instanceof InterfaceC1479w1) {
                                InterfaceC1479w1 interfaceC1479w1 = (InterfaceC1479w1) M3121f;
                                if (interfaceC1479w1 instanceof C10918w) {
                                    ((C10918w) interfaceC1479w1).m20308w0();
                                }
                            } else if ((M3121f.f22176c & 16) != 0 && (M3121f instanceof AbstractC1450n)) {
                                AbstractC4518k abstractC4518k4 = ((AbstractC1450n) M3121f).f5839V1;
                                int i14 = 0;
                                M3121f = M3121f;
                                c10629d = c10629d;
                                while (abstractC4518k4 != null) {
                                    if ((abstractC4518k4.f22176c & 16) != 0) {
                                        i14++;
                                        c10629d = c10629d;
                                        if (i14 == 1) {
                                            M3121f = abstractC4518k4;
                                        } else {
                                            if (c10629d == 0) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (M3121f != 0) {
                                                c10629d.m19930b(M3121f);
                                                M3121f = 0;
                                            }
                                            c10629d.m19930b(abstractC4518k4);
                                        }
                                    }
                                    abstractC4518k4 = abstractC4518k4.f22179f;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                }
                                if (i14 == 1) {
                                }
                            }
                            M3121f = AbstractC1426f.m3121f(c10629d);
                        }
                    }
                    abstractC4518k3 = abstractC4518k3.f22179f;
                }
            }
            C10629d c10629dM3187w = c1433h0M3137v.m3187w();
            if (!c10629dM3187w.m19939l()) {
                if (i13 >= iArrCopyOf.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                    AbstractC6405j.m14277e(iArrCopyOf, "copyOf(this, newSize)");
                    Object[] objArrCopyOf = Arrays.copyOf(c10629dArr, c10629dArr.length * 2);
                    AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
                    c10629dArr = (C10629d[]) objArrCopyOf;
                }
                iArrCopyOf[i13] = c10629dM3187w.f42457c - 1;
                c10629dArr[i13] = c10629dM3187w;
                i13++;
            }
            if (i13 <= 0 || (i12 = iArrCopyOf[(i11 = i13 - 1)]) < 0) {
                c1433h0M3137v = null;
            } else {
                if (i13 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
                }
                C10629d c10629d2 = c10629dArr[i11];
                AbstractC6405j.m14275c(c10629d2);
                if (i12 > 0) {
                    iArrCopyOf[i11] = iArrCopyOf[i11] - 1;
                } else if (i12 == 0) {
                    c10629dArr[i11] = null;
                    i13--;
                }
                c1433h0M3137v = (C1433h0) c10629d2.f42455a[i12];
            }
            abstractC4518k3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j11) {
        this.f20171H2 = j11;
    }

    public final void setOnViewTreeOwnersAvailable(Function1 function1) {
        C3762k viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            function1.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f20179N2 = function1;
    }

    public void setShowLayoutBounds(boolean z9) {
        this.f20231w2 = z9;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final void m11142t(C1433h0 c1433h0, boolean z9, boolean z11, boolean z12) {
        C1433h0 c1433h0M3184t;
        C1433h0 c1433h0M3184t2;
        C1454o0 c1454o0;
        C1436i0 c1436i0;
        C1487z0 c1487z0 = this.f20164B2;
        if (!z9) {
            if (c1487z0.m3336o(c1433h0, z11) && z12) {
                m11147y(c1433h0);
                return;
            }
            return;
        }
        C0080h c0080h = c1487z0.f5974b;
        C1433h0 c1433h1 = c1433h0.f5751c;
        C1466s0 c1466s0 = c1433h0.f5764q2;
        if (c1433h1 == null) {
            AbstractC12687ve.m22203b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        int i11 = AbstractC1484y0.f5971a[c1466s0.f5911c.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3 || i11 == 4) {
                c1487z0.f5980h.m19930b(new C1481x0(c1433h0, true, z11));
                return;
            }
            if (i11 != 5) {
                throw new C0436e0(7);
            }
            if (!c1466s0.f5915g || z11) {
                c1466s0.f5915g = true;
                c1466s0.f5912d = true;
                if (c1433h0.f5772x2) {
                    return;
                }
                if ((AbstractC6405j.m14274b(c1433h0.m3152G(), Boolean.TRUE) || (c1466s0.f5915g && (c1433h0.m3182r() == EnumC1427f0.InMeasureBlock || !((c1454o0 = c1466s0.f5927s) == null || (c1436i0 = c1454o0.f5854i2) == null || !c1436i0.m3195e())))) && ((c1433h0M3184t = c1433h0.m3184t()) == null || !c1433h0M3184t.f5764q2.f5915g)) {
                    c0080h.m284t(c1433h0, true);
                } else if ((c1433h0.m3151F() || (c1466s0.f5912d && C1487z0.m3324h(c1433h0))) && ((c1433h0M3184t2 = c1433h0.m3184t()) == null || !c1433h0M3184t2.f5764q2.f5912d)) {
                    c0080h.m284t(c1433h0, false);
                }
                if (c1487z0.f5976d || !z12) {
                    return;
                }
                m11147y(c1433h0);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11143u(C1433h0 c1433h0, boolean z9, boolean z11) {
        C1466s0 c1466s0 = c1433h0.f5764q2;
        C1487z0 c1487z0 = this.f20164B2;
        if (!z9) {
            c1487z0.getClass();
            int i11 = AbstractC1484y0.f5971a[c1466s0.f5911c.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
                return;
            }
            if (i11 != 5) {
                throw new C0436e0(7);
            }
            if (!z11 && c1433h0.m3151F() == c1466s0.f5926r.f5884k2 && (c1466s0.f5912d || c1466s0.f5913e)) {
                return;
            }
            c1466s0.f5913e = true;
            c1466s0.f5914f = true;
            if (!c1433h0.f5772x2 && c1466s0.f5926r.f5884k2) {
                C1433h0 c1433h0M3184t = c1433h0.m3184t();
                if ((c1433h0M3184t == null || !c1433h0M3184t.f5764q2.f5913e) && (c1433h0M3184t == null || !c1433h0M3184t.f5764q2.f5912d)) {
                    c1487z0.f5974b.m284t(c1433h0, false);
                }
                if (c1487z0.f5976d) {
                    return;
                }
                m11147y(null);
                return;
            }
            return;
        }
        C0080h c0080h = c1487z0.f5974b;
        int i12 = AbstractC1484y0.f5971a[c1466s0.f5911c.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 == 3) {
                    return;
                }
                if (i12 != 4 && i12 != 5) {
                    throw new C0436e0(7);
                }
            }
            if ((c1466s0.f5915g || c1466s0.f5916h) && !z11) {
                return;
            }
            c1466s0.f5916h = true;
            c1466s0.f5917i = true;
            c1466s0.f5913e = true;
            c1466s0.f5914f = true;
            if (c1433h0.f5772x2) {
                return;
            }
            C1433h0 c1433h0M3184t2 = c1433h0.m3184t();
            if (AbstractC6405j.m14274b(c1433h0.m3152G(), Boolean.TRUE) && ((c1433h0M3184t2 == null || !c1433h0M3184t2.f5764q2.f5915g) && (c1433h0M3184t2 == null || !c1433h0M3184t2.f5764q2.f5916h))) {
                c0080h.m284t(c1433h0, true);
            } else if (c1433h0.m3151F() && ((c1433h0M3184t2 == null || !c1433h0M3184t2.f5764q2.f5913e) && (c1433h0M3184t2 == null || !c1433h0M3184t2.f5764q2.f5912d))) {
                c0080h.m284t(c1433h0, false);
            }
            if (c1487z0.f5976d) {
                return;
            }
            m11147y(null);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m11144v() {
        C3739e0 c3739e0 = this.f20207h2;
        c3739e0.f19998v = true;
        if (c3739e0.m11068o() && !c3739e0.f19973G) {
            c3739e0.f19973G = true;
            c3739e0.f19985i.post(c3739e0.f19974H);
        }
        ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d = this.f20209i2;
        viewOnAttachStateChangeListenerC5271d.f24450H = true;
        if (!viewOnAttachStateChangeListenerC5271d.m12739c() || viewOnAttachStateChangeListenerC5271d.f24464h2) {
            return;
        }
        viewOnAttachStateChangeListenerC5271d.f24464h2 = true;
        viewOnAttachStateChangeListenerC5271d.f24453Q.post(viewOnAttachStateChangeListenerC5271d.f24465i2);
    }

    /* JADX INFO: renamed from: w */
    public final void m11145w() {
        if (this.f20172I2) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f20171H2) {
            this.f20171H2 = jCurrentAnimationTimeMillis;
            C3819z0 c3819z0 = this.f20216l3;
            float[] fArr = this.f20168F2;
            c3819z0.m11169a(this, fArr);
            AbstractC3763k0.m11094l(fArr, this.f20169G2);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f20167E2;
            view.getLocationOnScreen(iArr);
            float f11 = iArr[0];
            float f12 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f20173J2 = AbstractC11247pd.m20526a(f11 - iArr[0], f12 - iArr[1]);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m11146x(InterfaceC1461q1 interfaceC1461q1) {
        C0080h c0080h;
        C10629d c10629d;
        Reference referencePoll;
        if (this.f20233y2 != null) {
            C3725a2 c3725a2 = C3733c2.f19933k2;
        }
        do {
            c0080h = this.f20205f3;
            ReferenceQueue referenceQueue = (ReferenceQueue) c0080h.f203c;
            c10629d = (C10629d) c0080h.f202b;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                c10629d.m19941n(referencePoll);
            }
        } while (referencePoll != null);
        c10629d.m19930b(new WeakReference(interfaceC1461q1, (ReferenceQueue) c0080h.f203c));
    }

    /* JADX INFO: renamed from: y */
    public final void m11147y(C1433h0 c1433h0) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (c1433h0 != null) {
            while (c1433h0 != null && c1433h0.f5764q2.f5926r.f5875Q == EnumC1427f0.InMeasureBlock) {
                if (!this.f20163A2) {
                    C1433h0 c1433h0M3184t = c1433h0.m3184t();
                    if (c1433h0M3184t == null) {
                        break;
                    }
                    long j11 = ((C1471u) c1433h0M3184t.f5763p2.f386c).f107d;
                    if (C10640a.m19963f(j11) && C10640a.m19962e(j11)) {
                        break;
                    }
                }
                c1433h0 = c1433h0.m3184t();
            }
            if (c1433h0 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: z */
    public final long m11148z(long j11) {
        m11145w();
        return AbstractC7044d0.m15273m(this.f20169G2, AbstractC11247pd.m20526a(C6518c.m14522d(j11) - C6518c.m14522d(this.f20173J2), C6518c.m14523e(j11) - C6518c.m14523e(this.f20173J2)));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11) {
        AbstractC6405j.m14275c(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i11, layoutParams, true);
    }

    public C3750h getAccessibilityManager() {
        return this.f20211j2;
    }

    public C3754i getClipboardManager() {
        return this.f20229u2;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11, int i12) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i11;
        layoutParamsGenerateDefaultLayoutParams.height = i12;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i11, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
