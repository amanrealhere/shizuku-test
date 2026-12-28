package p546xa;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.C0436e0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.C0656l;
import ar.C0758b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.vexfwk.sdk.imagetranslator.C3261e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import mu.C7340w;
import mu.C7341x;
import ng.C7551d;
import p008a7.C0130f0;
import p008a7.RunnableC0127e;
import p104dv.AbstractC4040a;
import p139f5.RunnableC4570b0;
import p183h3.ViewTreeObserverOnPreDrawListenerC5303g;
import p242jj.RunnableC6151c;
import p257k3.AbstractC6317a;
import p414r3.InterfaceC8834a;
import p434ry.C9275a1;
import p453t3.EnumC9711a;
import p458ta.InterfaceC9782a;
import p474u9.AbstractC10177l0;
import p484uq.C10397c;
import p491v.C10604v2;
import p495v3.AbstractC10659a;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11346v1;
import p527wj.RunnableC11458c;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11819n9;
import p578y9.AbstractC12308ac;
import p578y9.AbstractC12418ge;
import p578y9.AbstractC12522mb;
import p579ya.C12760a;
import tj.C9808m;
import ua.C10332d;
import ua.C10334f;
import ua.C10337i;
import va.C10745b;

/* JADX INFO: renamed from: xa.v */
/* JADX INFO: loaded from: classes.dex */
public final class C12006v extends FrameLayout implements InterfaceC9782a {

    /* JADX INFO: renamed from: d3 */
    public static final /* synthetic */ int f45704d3 = 0;

    /* JADX INFO: renamed from: A2 */
    public boolean f45705A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f45706B2;

    /* JADX INFO: renamed from: C2 */
    public boolean f45707C2;

    /* JADX INFO: renamed from: D2 */
    public final ViewTreeObserverOnPreDrawListenerC5303g f45708D2;

    /* JADX INFO: renamed from: E2 */
    public final LinkedHashSet f45709E2;

    /* JADX INFO: renamed from: F2 */
    public final LinkedHashSet f45710F2;

    /* JADX INFO: renamed from: G2 */
    public boolean f45711G2;

    /* JADX INFO: renamed from: H */
    public final C6866o f45712H;

    /* JADX INFO: renamed from: H2 */
    public final ViewTreeObserverOnDrawListenerC11980i f45713H2;

    /* JADX INFO: renamed from: I2 */
    public final LinkedHashSet f45714I2;

    /* JADX INFO: renamed from: J2 */
    public final LinkedHashSet f45715J2;

    /* JADX INFO: renamed from: K2 */
    public final RunnableC11982j f45716K2;

    /* JADX INFO: renamed from: L */
    public final C6866o f45717L;

    /* JADX INFO: renamed from: L2 */
    public boolean f45718L2;

    /* JADX INFO: renamed from: M */
    public final C6866o f45719M;

    /* JADX INFO: renamed from: M2 */
    public final LinkedHashMap f45720M2;

    /* JADX INFO: renamed from: N2 */
    public boolean f45721N2;

    /* JADX INFO: renamed from: O2 */
    public Function0 f45722O2;

    /* JADX INFO: renamed from: P2 */
    public ViewTreeObserverOnPreDrawListenerC11974f f45723P2;

    /* JADX INFO: renamed from: Q */
    public final Object f45724Q;

    /* JADX INFO: renamed from: Q2 */
    public List f45725Q2;

    /* JADX INFO: renamed from: R2 */
    public boolean f45726R2;

    /* JADX INFO: renamed from: S2 */
    public final LinkedHashSet f45727S2;

    /* JADX INFO: renamed from: T2 */
    public Object f45728T2;

    /* JADX INFO: renamed from: U2 */
    public int f45729U2;

    /* JADX INFO: renamed from: V1 */
    public final ObjectAnimator f45730V1;

    /* JADX INFO: renamed from: V2 */
    public final LinkedHashMap f45731V2;

    /* JADX INFO: renamed from: W2 */
    public int f45732W2;

    /* JADX INFO: renamed from: X2 */
    public C12760a f45733X2;

    /* JADX INFO: renamed from: Y2 */
    public final C12004u f45734Y2;

    /* JADX INFO: renamed from: Z2 */
    public final ArrayList f45735Z2;

    /* JADX INFO: renamed from: a */
    public final boolean f45736a;

    /* JADX INFO: renamed from: a3 */
    public float f45737a3;

    /* JADX INFO: renamed from: b */
    public final ArrayList f45738b;

    /* JADX INFO: renamed from: b3 */
    public final C6866o f45739b3;

    /* JADX INFO: renamed from: c */
    public final C10745b f45740c;

    /* JADX INFO: renamed from: c3 */
    public final C6866o f45741c3;

    /* JADX INFO: renamed from: d */
    public final C10337i f45742d;

    /* JADX INFO: renamed from: e */
    public boolean f45743e;

    /* JADX INFO: renamed from: f */
    public int f45744f;

    /* JADX INFO: renamed from: h2 */
    public float f45745h2;

    /* JADX INFO: renamed from: i2 */
    public C11964a f45746i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f45747j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f45748k2;

    /* JADX INFO: renamed from: l2 */
    public final ViewTreeObserverOnPreDrawListenerC11974f f45749l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f45750m2;

    /* JADX INFO: renamed from: n2 */
    public InterfaceC11989m0 f45751n2;

    /* JADX INFO: renamed from: o2 */
    public final LinkedHashMap f45752o2;

    /* JADX INFO: renamed from: p2 */
    public final LinkedHashMap f45753p2;

    /* JADX INFO: renamed from: q2 */
    public final LinkedHashMap f45754q2;

    /* JADX INFO: renamed from: r2 */
    public final LinkedHashMap f45755r2;

    /* JADX INFO: renamed from: s */
    public final C6866o f45756s;

    /* JADX INFO: renamed from: s2 */
    public final Set f45757s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f45758t2;

    /* JADX INFO: renamed from: u2 */
    public Context f45759u2;

    /* JADX INFO: renamed from: v2 */
    public Integer f45760v2;

    /* JADX INFO: renamed from: w2 */
    public Boolean f45761w2;

    /* JADX INFO: renamed from: x2 */
    public Integer f45762x2;

    /* JADX INFO: renamed from: y2 */
    public Float f45763y2;

    /* JADX INFO: renamed from: z2 */
    public final C11988m f45764z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r12v11, types: [xa.i] */
    public C12006v(final Context context, boolean z9) {
        super(context, null, 0);
        final int i11 = 0;
        this.f45736a = z9;
        this.f45738b = new ArrayList();
        C10745b c10745b = new C10745b(context);
        this.f45740c = c10745b;
        this.f45742d = new C10337i(c10745b);
        this.f45756s = AbstractC11248pe.m20529b(new Function0() { // from class: xa.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new C11994p(context, this.f45740c);
                    case 1:
                        return new C11994p(context, this.f45740c);
                    default:
                        return new C11994p(context, this.f45740c);
                }
            }
        });
        final int i12 = 1;
        this.f45712H = AbstractC11248pe.m20529b(new Function0() { // from class: xa.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return new C11994p(context, this.f45740c);
                    case 1:
                        return new C11994p(context, this.f45740c);
                    default:
                        return new C11994p(context, this.f45740c);
                }
            }
        });
        final int i13 = 2;
        this.f45717L = AbstractC11248pe.m20529b(new Function0() { // from class: xa.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return new C11994p(context, this.f45740c);
                    case 1:
                        return new C11994p(context, this.f45740c);
                    default:
                        return new C11994p(context, this.f45740c);
                }
            }
        });
        this.f45719M = AbstractC11248pe.m20529b(new Function0(this) { // from class: xa.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C12006v f45594b;

            {
                this.f45594b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        C12006v c12006v = this.f45594b;
                        return AbstractC7333p.m15780j(c12006v.getPrjBgStartFirstView(), c12006v.getPrjBgStartSecondView(), c12006v.getPrjBgEndFirstView());
                    default:
                        return C12006v.m21423a(this.f45594b);
                }
            }
        });
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        EnumC11966b enumC11966b = EnumC11966b.START_FIRST;
        Pair pair = new Pair(enumC11966b.getId(), rect);
        EnumC11966b enumC11966b2 = EnumC11966b.START_SECOND;
        Pair pair2 = new Pair(enumC11966b2.getId(), rect2);
        EnumC11966b enumC11966b3 = EnumC11966b.END_FIRST;
        this.f45724Q = AbstractC7313b0.m15640g(pair, pair2, new Pair(enumC11966b3.getId(), rect3));
        this.f45730V1 = new ObjectAnimator();
        C10604v2 c10604v2 = new C10604v2("SeslProjectionView", 3);
        this.f45746i2 = new C11964a();
        this.f45747j2 = true;
        this.f45749l2 = new ViewTreeObserverOnPreDrawListenerC11974f(this, i12);
        if (z9) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, c10604v2, getAlpha());
            AbstractC6405j.m14277e(objectAnimatorOfFloat, "ofFloat(...)");
            this.f45730V1 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(this.f45746i2.f45509c);
            objectAnimatorOfFloat.setInterpolator(this.f45746i2.f45510d);
            setAlpha(0.0f);
            objectAnimatorOfFloat.addListener(new C11986l(this, 0));
            getPrjBgStartFirstView().m21405e(R.id.floating_toolbar_item_background_start_first, enumC11966b.getId());
            getPrjBgStartSecondView().m21405e(R.id.floating_toolbar_item_background_start_second, enumC11966b2.getId());
            getPrjBgEndFirstView().m21405e(R.id.floating_toolbar_item_background_end_first, enumC11966b3.getId());
            addView(getPrjBgEndFirstView(), 0, -1);
            addView(getPrjBgStartFirstView(), 0, -1);
            addView(getPrjBgStartSecondView(), 0, -1);
        }
        setClipChildren(false);
        setClipToPadding(false);
        this.f45752o2 = new LinkedHashMap();
        this.f45753p2 = new LinkedHashMap();
        this.f45754q2 = new LinkedHashMap();
        this.f45755r2 = new LinkedHashMap();
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        AbstractC6405j.m14277e(setNewSetFromMap, "newSetFromMap(...)");
        this.f45757s2 = setNewSetFromMap;
        this.f45758t2 = true;
        C11988m c11988m = new C11988m(context);
        c11988m.setClipChildren(false);
        c11988m.setClipToPadding(false);
        addView(c11988m, 0, new FrameLayout.LayoutParams(-1, -1));
        this.f45764z2 = c11988m;
        this.f45705A2 = true;
        this.f45708D2 = new ViewTreeObserverOnPreDrawListenerC5303g(this, i12);
        this.f45709E2 = new LinkedHashSet();
        this.f45710F2 = new LinkedHashSet();
        this.f45713H2 = new ViewTreeObserver.OnDrawListener() { // from class: xa.i
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                C12006v c12006v = this.f45595a;
                LinkedHashSet linkedHashSet = c12006v.f45709E2;
                Set setM15711A0 = AbstractC7332o.m15711A0(linkedHashSet);
                C9275a1 c9275a1 = new C9275a1(7, c12006v);
                Iterator it = linkedHashSet.iterator();
                boolean z11 = false;
                while (it.hasNext()) {
                    if (((Boolean) c9275a1.invoke(it.next())).booleanValue()) {
                        it.remove();
                        z11 = true;
                    }
                }
                if (z11) {
                    c12006v.f45710F2.retainAll(linkedHashSet);
                    AbstractC10659a.m20000a(c12006v, "releaseDrawnImmediateSlots released=" + AbstractC7325h0.m15655c(setM15711A0, linkedHashSet) + " remaining=" + linkedHashSet);
                }
                if (linkedHashSet.isEmpty()) {
                    c12006v.post(new RunnableC11982j(c12006v, 1));
                }
            }
        };
        this.f45714I2 = new LinkedHashSet();
        this.f45715J2 = new LinkedHashSet();
        this.f45716K2 = new RunnableC11982j(this, 0);
        this.f45720M2 = new LinkedHashMap();
        int i14 = 12;
        this.f45722O2 = new C9808m(i14);
        this.f45725Q2 = C7339v.f30921a;
        this.f45727S2 = new LinkedHashSet();
        this.f45728T2 = C7340w.f30922a;
        this.f45731V2 = new LinkedHashMap();
        this.f45734Y2 = new C12004u(this, 0);
        this.f45735Z2 = new ArrayList();
        this.f45737a3 = Float.NaN;
        this.f45739b3 = AbstractC11248pe.m20529b(new C7551d(context, i14));
        this.f45741c3 = AbstractC11248pe.m20529b(new Function0(this) { // from class: xa.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C12006v f45594b;

            {
                this.f45594b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        C12006v c12006v = this.f45594b;
                        return AbstractC7333p.m15780j(c12006v.getPrjBgStartFirstView(), c12006v.getPrjBgStartSecondView(), c12006v.getPrjBgEndFirstView());
                    default:
                        return C12006v.m21423a(this.f45594b);
                }
            }
        });
    }

    /* JADX INFO: renamed from: L */
    public static ArrayList m21422L(C11972e c11972e, boolean z9) {
        List list = c11972e.f45527b;
        if (!z9) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((View) obj).getVisibility() == 0) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            View view = (View) obj2;
            if (!view.isAttachedToWindow() || !view.isLaidOut() || view.isLayoutRequested() || (view.getWidth() > 0 && view.getHeight() > 0)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public static C10337i m21423a(C12006v c12006v) {
        return new C10337i(c12006v.getDynamicSlotBlurElevationPolicy());
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: b */
    public static void m21424b(C12006v c12006v) {
        C11994p prjBgStartFirstView;
        boolean z9;
        Rect rect;
        c12006v.m21458y();
        boolean z11 = c12006v.f45747j2;
        AbstractC11977g0 safeParentFloatingLayout = c12006v.getSafeParentFloatingLayout();
        if (safeParentFloatingLayout == null) {
            return;
        }
        boolean z12 = false;
        boolean z13 = true;
        boolean z14 = (!z11 || c12006v.f45743e || safeParentFloatingLayout.getSkipAnimation$material_release()) ? false : true;
        c12006v.f45743e = false;
        if (safeParentFloatingLayout.getScaleX() != 1.0f) {
            safeParentFloatingLayout.setStartBackgroundItemAnimationOnAnimEnd$material_release(true);
            return;
        }
        InterfaceC11989m0 floatingSlotProvider = safeParentFloatingLayout.getFloatingSlotProvider();
        List listMo21378a = floatingSlotProvider.mo21378a();
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(listMo21378a, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : listMo21378a) {
            linkedHashMap.put(((C11972e) obj).f45526a, obj);
        }
        floatingSlotProvider.mo21379b();
        for (EnumC11966b enumC11966b : EnumC11966b.m21375a()) {
            String slotId = enumC11966b.getId();
            AbstractC6405j.m14278f(slotId, "slotId");
            boolean zContains = c12006v.f45709E2.contains(slotId);
            boolean z15 = (!z14 || zContains) ? z12 : z13;
            ArrayList arrayList = c12006v.f45738b;
            int i11 = AbstractC12002t.f45694a[enumC11966b.ordinal()];
            if (i11 == z13) {
                prjBgStartFirstView = c12006v.getPrjBgStartFirstView();
            } else if (i11 == 2) {
                prjBgStartFirstView = c12006v.getPrjBgStartSecondView();
            } else {
                if (i11 != 3) {
                    throw new C0436e0(7);
                }
                prjBgStartFirstView = c12006v.getPrjBgEndFirstView();
            }
            C11994p c11994p = prjBgStartFirstView;
            C11972e c11972e = (C11972e) linkedHashMap.get(enumC11966b.getId());
            List listM21428k = m21428k(c11972e != null ? c11972e.f45527b : null, z12);
            if (!arrayList.contains(enumC11966b) && listM21428k != null) {
                if (c11972e == null || (rect = c11972e.f45528c) == null) {
                    rect = new Rect();
                }
                Rect rect2 = rect;
                Rect rect3 = (Rect) c12006v.f45724Q.get(c11994p.getTag());
                if (rect3 == null) {
                    rect3 = new Rect();
                }
                boolean z16 = rect3.isEmpty() ? z12 : z15;
                if (rect3.left < 0 || rect3.top < 0 || rect3.right < 0 || rect3.bottom < 0) {
                    z16 = z12;
                }
                if (c11994p.getAlpha() == 0.0f) {
                    z16 = z12;
                }
                Rect rectM21448i = c12006v.m21448i(c11994p, listM21428k, rect2);
                if (rectM21448i != null) {
                    if (rect3.width() == rectM21448i.width()) {
                        z16 = false;
                    }
                    AbstractC10659a.m20002c(c12006v, "[FloatingItemBG Animation: animRequest:" + z15 + " should:" + z16 + " tag[" + c11994p.getTag() + "] hashCode{" + c11994p.hashCode() + "} visible:" + c11994p.getVisibility() + " alpha:" + c11994p.getAlpha() + ' ' + rect3 + " -> " + rectM21448i + ", paddingRect:" + rect2.toShortString() + " ref:" + listM21428k + ArcCommonLog.TAG_COMMA + c11994p.getParent().getParent() + ' ' + c11994p.getParent().getParent().hashCode());
                    if (z16) {
                        c11994p.m21401a(rectM21448i);
                        c11994p.setOnResizeUpdate(new C3261e(c12006v, c11994p, listM21428k, z15, rect2, rectM21448i));
                    } else {
                        c11994p.setFinalPosition(rectM21448i);
                        c11994p.setOnResizeUpdate(new C10397c(11));
                    }
                }
            }
            if (listM21428k == null) {
                z9 = false;
                c11994p.m21406g(false, z15);
            } else {
                z9 = false;
                c11994p.m21406g(true, z15);
            }
            boolean z17 = (listM21428k == null || arrayList.contains(enumC11966b)) ? z9 : true;
            if (zContains && z17) {
                c12006v.f45710F2.add(enumC11966b.getId());
            }
            z12 = z9;
            z13 = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21425c(C12006v c12006v, C11994p c11994p, List list, Rect rect, Rect rect2, Rect rect3) {
        Rect rectM21448i;
        AbstractC6405j.m14278f(rect3, "rect");
        if (c12006v.getSafeParentFloatingLayout() == null || (rectM21448i = c12006v.m21448i(c11994p, list, rect)) == null || AbstractC6405j.m14274b(c11994p.getLastFinalRect(), rectM21448i)) {
            return;
        }
        c11994p.m21401a(rectM21448i);
        AbstractC10659a.m20002c(c12006v, "[FloatingItemBG Animation] " + c11994p.getTag() + " changed newRect:" + rect2 + " viewRect:" + c11994p.getLastFinalRect() + " realTimeRect:" + rectM21448i);
    }

    private final C10337i getDynamicSlotBlurElevationAnimator() {
        return (C10337i) this.f45741c3.getValue();
    }

    private final C10745b getDynamicSlotBlurElevationPolicy() {
        return (C10745b) this.f45739b3.getValue();
    }

    private final AbstractC11977g0 getParentFloatingLayoutOrNull() {
        ViewParent parent = getParent();
        if (parent instanceof AbstractC11977g0) {
            return (AbstractC11977g0) parent;
        }
        return null;
    }

    public static /* synthetic */ void getPendingTensionReturnsCancelledCount$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC11977g0 getSafeParentFloatingLayout() {
        if (getParent() instanceof AbstractC11977g0) {
            ViewParent parent = getParent();
            AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type com.google.android.material.oneui.floatingactioncontainer.FloatingGroupLayout");
            return (AbstractC11977g0) parent;
        }
        StringBuilder sb2 = new StringBuilder("FloatingCapsuleContainer (legacy mode) must have a FloatingGroupLayout as its parent, but found: ");
        ViewParent parent2 = getParent();
        sb2.append(parent2 != null ? parent2.getClass().getSimpleName() : null);
        AbstractC10659a.m20003d(this, sb2.toString());
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static void m21427j(View view, int[] iArr) {
        view.getLocationOnScreen(iArr);
        if (view.getScaleX() == 1.0f && view.getScaleY() == 1.0f) {
            return;
        }
        iArr[0] = AbstractC4040a.m11465b((view.getScaleX() - 1.0f) * view.getPivotX()) + iArr[0];
        iArr[1] = AbstractC4040a.m11465b((view.getScaleY() - 1.0f) * view.getPivotY()) + iArr[1];
    }

    /* JADX INFO: renamed from: k */
    public static List m21428k(List list, boolean z9) {
        if (z9) {
            if (list == null || list.isEmpty()) {
                return null;
            }
            return list;
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view.getVisibility() == 0) {
                arrayList.add(view);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public static String m21429o(C11972e c11972e) {
        return AbstractC6317a.m14170n(new StringBuilder(), c11972e.f45526a, " ref=", AbstractC7332o.m15727O(c11972e.f45527b, null, "[", "]", new C10397c(14), 25));
    }

    /* JADX INFO: renamed from: p */
    public static void m21430p(C12000s c12000s, boolean z9) {
        if (!AbstractC6405j.m14274b(c12000s.f45692z, Boolean.valueOf(z9)) || AbstractC6405j.m14274b(c12000s.f45661A, Boolean.valueOf(z9))) {
            return;
        }
        if (c12000s.f45667a.getAlpha() == (z9 ? 1.0f : 0.0f)) {
            c12000s.f45661A = Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m21431q(C12000s c12000s, boolean z9) {
        if (AbstractC6405j.m14274b(c12000s.f45692z, Boolean.valueOf(z9))) {
            return;
        }
        c12000s.f45692z = Boolean.valueOf(z9);
        c12000s.f45661A = null;
    }

    /* JADX INFO: renamed from: t */
    public static String m21432t(View view) {
        return AbstractC11819n9.m21124a(view) + " alpha=" + view.getAlpha();
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: A */
    public final void m21433A(List list) {
        Collection collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(collectionValues, this.f45754q2.values());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayListM15744f0.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(linkedHashSet, ((C12000s) it.next()).f45673g);
        }
        ArrayList<View> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!linkedHashSet.contains((View) obj)) {
                arrayList.add(obj);
            }
        }
        for (View view : arrayList) {
            C10334f c10334f = (C10334f) this.f45755r2.remove(view);
            if (c10334f != null) {
                c10334f.m19595b();
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m21434B(View view, boolean z9) {
        if (this.f45721N2 || m21438F(view)) {
            return;
        }
        if (!z9) {
            C10334f c10334f = (C10334f) this.f45755r2.get(view);
            if (c10334f != null) {
                c10334f.m19595b();
            }
            view.setScaleX(0.94f);
            view.setScaleY(0.94f);
        }
        m21444e(view, 1.0f, 0.65f, 650.0f);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX INFO: renamed from: C */
    public final void m21435C(List list, boolean z9, boolean z11) {
        this.f45725Q2 = list;
        this.f45726R2 = z9;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C11972e) it.next()).f45526a);
        }
        Set setM15711A0 = AbstractC7332o.m15711A0(arrayList);
        LinkedHashSet linkedHashSet = this.f45727S2;
        linkedHashSet.retainAll(setM15711A0);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C11972e c11972e = (C11972e) it2.next();
            LinkedHashSet linkedHashSet2 = this.f45709E2;
            if (z11) {
                linkedHashSet.add(c11972e.f45526a);
            } else {
                String slotId = c11972e.f45526a;
                AbstractC6405j.m14278f(slotId, "slotId");
                if (linkedHashSet2.contains(slotId)) {
                    linkedHashSet.add(c11972e.f45526a);
                }
            }
            EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                StringBuilder sb2 = new StringBuilder("[");
                StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "scheduleFallbackPathSlots immediate id=");
                sbM19446l.append(c11972e.f45526a);
                sbM19446l.append(" recomputeImmediate=");
                sbM19446l.append(z11);
                sbM19446l.append(" untilDrawn=");
                String slotId2 = c11972e.f45526a;
                AbstractC6405j.m14278f(slotId2, "slotId");
                sbM19446l.append(linkedHashSet2.contains(slotId2));
                sbM19446l.append(" pending=");
                sbM19446l.append(linkedHashSet);
                sbM19446l.append(' ');
                sbM19446l.append(AbstractC11819n9.m21124a(this));
                sb2.append(sbM19446l.toString());
                AbstractC10659a.m20000a(this, sb2.toString());
            }
        }
        if (list.isEmpty()) {
            if (this.f45723P2 != null) {
                AbstractC10659a.m20000a(this, "scheduleFallbackPathSlots no more fallback slots, removing predraw listener");
            }
            ViewTreeObserverOnPreDrawListenerC11974f viewTreeObserverOnPreDrawListenerC11974f = this.f45723P2;
            if (viewTreeObserverOnPreDrawListenerC11974f != null) {
                getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC11974f);
            }
            this.f45723P2 = null;
            return;
        }
        if (this.f45723P2 != null) {
            return;
        }
        StringBuilder sb3 = new StringBuilder("scheduleFallbackPathSlots registering predraw listener for slots=");
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList2.add(m21429o((C11972e) it3.next()));
        }
        sb3.append(arrayList2);
        AbstractC10659a.m20000a(this, sb3.toString());
        this.f45728T2 = C7340w.f30922a;
        this.f45729U2 = 0;
        ViewTreeObserverOnPreDrawListenerC11974f viewTreeObserverOnPreDrawListenerC11974f2 = new ViewTreeObserverOnPreDrawListenerC11974f(this, 0);
        this.f45723P2 = viewTreeObserverOnPreDrawListenerC11974f2;
        getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC11974f2);
    }

    /* JADX INFO: renamed from: D */
    public final void m21436D(int i11, boolean z9) {
        if (z9 || !(this.f45744f == i11 || i11 == 0)) {
            AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
            if ((safeParentFloatingLayout != null ? safeParentFloatingLayout.getFloatingAware() : null) != null) {
                this.f45744f = i11;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final boolean m21437E(View view, float f11) {
        if (!m21451n()) {
            return false;
        }
        view.animate().cancel();
        view.setAlpha(f11);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m21438F(View view) {
        if (!m21451n()) {
            return false;
        }
        AbstractC11977g0 parentFloatingLayoutOrNull = getParentFloatingLayoutOrNull();
        if (parentFloatingLayoutOrNull != null) {
            AbstractC6405j.m14278f(view, "view");
            ArrayList arrayList = parentFloatingLayoutOrNull.f45572f;
            if (arrayList != null) {
                arrayList.remove(view);
            }
        }
        C10334f c10334f = (C10334f) this.f45755r2.remove(view);
        if (c10334f != null) {
            c10334f.m19595b();
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        return true;
    }

    /* JADX INFO: renamed from: G */
    public final void m21439G(float f11, boolean z9) {
        this.f45750m2 = f11 == 1.0f;
        ObjectAnimator objectAnimator = this.f45730V1;
        Object target = objectAnimator.getTarget();
        AbstractC6405j.m14276d(target, "null cannot be cast to non-null type android.view.View");
        if (((View) target).getAlpha() != f11 || objectAnimator.isRunning()) {
            if (objectAnimator.isRunning() && f11 == this.f45745h2) {
                return;
            }
            if (objectAnimator.isRunning() && this.f45745h2 + f11 == 1.0f) {
                objectAnimator.cancel();
            }
            C11994p prjBgStartFirstView = getPrjBgStartFirstView();
            EnumC11966b enumC11966b = EnumC11966b.START_FIRST;
            ArrayList arrayList = this.f45738b;
            prjBgStartFirstView.setVisibility(arrayList.contains(enumC11966b) ? 8 : 0);
            getPrjBgStartSecondView().setVisibility(arrayList.contains(EnumC11966b.START_SECOND) ? 8 : 0);
            getPrjBgEndFirstView().setVisibility(arrayList.contains(EnumC11966b.END_FIRST) ? 8 : 0);
            AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
            if (safeParentFloatingLayout == null) {
                return;
            }
            if (z9 || safeParentFloatingLayout.getSkipAnimation$material_release()) {
                Log.d("ProjectionView", "ProjectionBackgroundAnimation: SKIP ANIMATION to=" + f11);
                if (objectAnimator.isRunning()) {
                    objectAnimator.cancel();
                }
                safeParentFloatingLayout.getFloatingAware();
                m21436D(getAlpha() != 0.0f ? 2 : 1, false);
                this.f45745h2 = f11;
                setAlpha(f11);
                Iterator<T> it = getPrjBgViewList().iterator();
                while (it.hasNext()) {
                    ((C11994p) it.next()).setAlpha(f11);
                }
                return;
            }
            long j11 = this.f45746i2.f45509c;
            if (safeParentFloatingLayout.f45538B2) {
                j11 = 0;
            }
            objectAnimator.setDuration(j11);
            Log.d("ProjectionView", "ProjectionBackgroundAnimation: to=" + f11 + ", duration=" + objectAnimator.getDuration() + ", isRunning=" + objectAnimator.isRunning());
            if (!objectAnimator.isRunning()) {
                this.f45745h2 = f11;
                objectAnimator.setFloatValues(getAlpha(), f11);
                objectAnimator.start();
            } else {
                if (this.f45745h2 == f11) {
                    return;
                }
                this.f45745h2 = f11;
                objectAnimator.end();
                objectAnimator.setFloatValues(getAlpha(), f11);
                objectAnimator.start();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m21440H(boolean z9) {
        AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
        if (safeParentFloatingLayout == null) {
            return;
        }
        if (this.f45736a && safeParentFloatingLayout.f45537A2) {
            return;
        }
        this.f45747j2 = z9;
        m21458y();
        safeParentFloatingLayout.getViewTreeObserver().addOnPreDrawListener(this.f45749l2);
        this.f45748k2 = true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: I */
    public final void m21441I(C12000s c12000s) {
        if (c12000s.f45688v.isEmpty()) {
            return;
        }
        if (c12000s.f45689w) {
            c12000s.f45689w = false;
            Iterator it = c12000s.f45688v.iterator();
            while (it.hasNext()) {
                m21434B((View) it.next(), true);
            }
        }
        C12009w0 c12009w0 = c12000s.f45667a;
        c12009w0.setAlphaUpdateListener$material_release(new C0130f0(c12000s, c12009w0, this, 11));
    }

    /* JADX INFO: renamed from: J */
    public final void m21442J(boolean z9, boolean z11) {
        AbstractC11977g0 safeParentFloatingLayout;
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("startVisibilityAnimation show=" + z9 + " immediately=" + z11 + " wasShowRequested=" + this.f45750m2 + " alpha=" + getAlpha() + ' ' + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        this.f45750m2 = z9;
        float f11 = z9 ? 1.0f : 0.0f;
        if ((Float.isNaN(this.f45737a3) ? getAlpha() : this.f45737a3) == f11) {
            return;
        }
        if (!Float.isNaN(this.f45737a3)) {
            animate().cancel();
        }
        this.f45737a3 = Float.NaN;
        int i11 = z9 ? 1 : 2;
        if (!z11 && ((safeParentFloatingLayout = getSafeParentFloatingLayout()) == null || !safeParentFloatingLayout.getSkipAnimation$material_release())) {
            this.f45737a3 = f11;
            animate().alpha(f11).setDuration(this.f45746i2.f45509c).setInterpolator(this.f45746i2.f45510d).setListener(this.f45735Z2.isEmpty() ? null : new C11986l(this, 1)).withStartAction(new RunnableC4570b0(this, i11, z9)).withEndAction(new RunnableC11982j(this, 2)).start();
        } else {
            animate().cancel();
            setAlpha(f11);
            m21436D(i11, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:253:0x0783  */
    /* JADX WARN: Code duplicated, block: B:258:0x079e  */
    /* JADX WARN: Code duplicated, block: B:266:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:269:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:274:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:276:0x0818  */
    /* JADX WARN: Code duplicated, block: B:279:0x081e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0824  */
    /* JADX WARN: Code duplicated, block: B:283:0x082a  */
    /* JADX WARN: Code duplicated, block: B:287:0x0852  */
    /* JADX WARN: Code duplicated, block: B:288:0x0873  */
    /* JADX WARN: Code duplicated, block: B:291:0x087c  */
    /* JADX WARN: Code duplicated, block: B:292:0x0880  */
    /* JADX WARN: Code duplicated, block: B:295:0x0889  */
    /* JADX WARN: Code duplicated, block: B:297:0x089d  */
    /* JADX WARN: Code duplicated, block: B:303:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:306:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:308:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:310:0x0917 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x0919  */
    /* JADX WARN: Code duplicated, block: B:313:0x0921  */
    /* JADX WARN: Code duplicated, block: B:316:0x095c  */
    /* JADX WARN: Code duplicated, block: B:318:0x097a  */
    /* JADX WARN: Code duplicated, block: B:319:0x097f  */
    /* JADX WARN: Code duplicated, block: B:320:0x0999  */
    /* JADX WARN: Code duplicated, block: B:322:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:325:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:326:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:328:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:332:0x0a65  */
    /* JADX WARN: Code duplicated, block: B:334:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:340:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:349:0x0a9d A[LOOP:3: B:347:0x0a97->B:349:0x0a9d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:353:0x0aca A[LOOP:4: B:351:0x0ac4->B:353:0x0aca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:356:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:359:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:361:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:363:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:366:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:368:0x0b4a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r34v0, types: [android.view.View, java.lang.Object, ta.a, xa.v] */
    /* JADX WARN: Type inference failed for: r35v0, types: [java.lang.Object, xa.s] */
    /* JADX WARN: Type inference failed for: r3v94, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v27, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v49, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: K */
    public final void m21443K(C12000s c12000s, Rect rect, ArrayList arrayList, boolean z9, boolean z11) {
        ArrayList arrayList2;
        Rect rect2;
        List list;
        List list2;
        ?? r11;
        boolean z12;
        ?? r12;
        boolean z13;
        boolean z14;
        boolean z15;
        Iterator it;
        Set set;
        boolean z16;
        Rect rect3;
        boolean z17;
        C10332d c10332d;
        String str;
        String str2;
        Rect rect4;
        boolean z18;
        EnumC9711a enumC9711a;
        boolean z19;
        EnumC9711a enumC9711a2;
        float fAbs;
        float f11;
        float fMax;
        Pair pair;
        RunnableC11458c runnableC11458c;
        LinkedHashSet linkedHashSet;
        AbstractC11977g0 parentFloatingLayoutOrNull;
        boolean z21;
        Iterator it2;
        C11990n c11990n;
        Iterator it3;
        EnumC9711a enumC9711a3;
        RectF rectF;
        EnumC9711a enumC9711a4;
        boolean z22;
        EnumC9711a enumC9711a5;
        String str3;
        RunnableC6151c runnableC6151c;
        boolean z23;
        RunnableC6151c runnableC6151c2;
        String str4;
        String str5 = c12000s.f45670d;
        C12009w0 c12009w0 = c12000s.f45667a;
        AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
        boolean zM21392l = safeParentFloatingLayout != null ? safeParentFloatingLayout.m21392l() : false;
        boolean z24 = z9 || zM21392l;
        EnumC9711a enumC9711a6 = EnumC9711a.FLOATING_SLOT;
        String str6 = "updateSlotPosition id=";
        if (AbstractC11807m9.m21113a(enumC9711a6)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19447m = AbstractC10177l0.m19447m(enumC9711a6, sb2, "] ", "updateSlotPosition id=", str5);
            sbM19447m.append(" rect=");
            sbM19447m.append(rect);
            sbM19447m.append(" everRevealed=");
            sbM19447m.append(c12000s.f45685s);
            sbM19447m.append(" alpha=");
            sbM19447m.append(c12009w0.getAlpha());
            sbM19447m.append(" immediate=");
            sbM19447m.append(z9);
            sbM19447m.append(" joiningContainerVi=");
            sbM19447m.append(zM21392l);
            sbM19447m.append(" skipOwnAppearVi=");
            sbM19447m.append(z24);
            sbM19447m.append(" revealWhenStable=");
            sbM19447m.append(z11);
            sb2.append(sbM19447m.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        C10332d c10332d2 = c12000s.f45663C;
        Rect rect5 = c12000s.f45672f;
        if (c10332d2.f41458h.m19587d()) {
            c12000s.f45680n = true;
        }
        c12000s.m21413e(this.f45705A2);
        ?? r13 = c12000s.f45673g;
        boolean z25 = zM21392l;
        boolean z26 = c12000s.f45691y;
        String str7 = " immediate=";
        c12000s.f45691y = false;
        if (AbstractC11807m9.m21113a(enumC9711a6)) {
            StringBuilder sb3 = new StringBuilder("[");
            StringBuilder sbM19447m2 = AbstractC10177l0.m19447m(enumC9711a6, sb3, "] ", "updateReferenceViewFade id=", str5);
            sbM19447m2.append(" everRevealed=");
            sbM19447m2.append(c12000s.f45685s);
            sbM19447m2.append(" skipReferenceViewAnimation=");
            sbM19447m2.append(this.f45721N2);
            sbM19447m2.append(" skipAppear=");
            sbM19447m2.append(z24);
            sbM19447m2.append(" snapSwap=");
            sbM19447m2.append(z26);
            sbM19447m2.append(" containerAlpha=");
            sbM19447m2.append(getAlpha());
            sbM19447m2.append(" previous=");
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(r13, 10));
            Iterator it4 = r13.iterator();
            while (it4.hasNext()) {
                arrayList3.add(m21432t((View) it4.next()));
            }
            sbM19447m2.append(arrayList3);
            sbM19447m2.append(" current=");
            arrayList2 = arrayList;
            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList4.add(m21432t((View) it5.next()));
            }
            sbM19447m2.append(arrayList4);
            sb3.append(sbM19447m2.toString());
            AbstractC10659a.m20000a(this, sb3.toString());
        } else {
            arrayList2 = arrayList;
        }
        boolean zM14274b = AbstractC6405j.m14274b(r13, arrayList2);
        List list3 = C7339v.f30921a;
        if (!zM14274b) {
            rect2 = rect5;
            str6 = str6;
            str7 = str7;
            C7341x c7341x = C7341x.f30923a;
            if (!z26 || r13.isEmpty()) {
                Set set2 = c12000s.f45690x;
                c12000s.f45690x = c7341x;
                if (this.f45721N2) {
                    if (r13.isEmpty()) {
                        if (z24 == 0 && getAlpha() == 1.0f && ((Boolean) this.f45722O2.invoke()).booleanValue()) {
                            z16 = false;
                            m21450m(c12000s, arrayList2, false);
                        }
                        c12000s.f45673g = arrayList2;
                        rect2 = rect2;
                        z12 = z16;
                        c10332d2 = c10332d2;
                        str5 = str5;
                        z13 = z24;
                    } else {
                        m21454u(c12000s);
                    }
                    z16 = false;
                    c12000s.f45673g = arrayList2;
                    rect2 = rect2;
                    z12 = z16;
                    c10332d2 = c10332d2;
                    str5 = str5;
                    z13 = z24;
                } else {
                    Set setM15711A0 = AbstractC7332o.m15711A0(r13);
                    List listM15741c0 = AbstractC7332o.m15741c0(AbstractC7332o.m15711A0(arrayList2), (List) r13);
                    List listM15741c1 = AbstractC7332o.m15741c0(setM15711A0, arrayList2);
                    if (r13.isEmpty()) {
                        list = list3;
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj : listM15741c0) {
                            List list4 = list3;
                            Set set3 = set2;
                            if (obj instanceof InterfaceC8834a) {
                                arrayList5.add(obj);
                            }
                            list3 = list4;
                            set2 = set3;
                        }
                        list = list3;
                        list3 = arrayList5;
                    }
                    Set set4 = set2;
                    if (r13.isEmpty()) {
                        list2 = list;
                        r11 = r13;
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it6 = listM15741c1.iterator();
                        ?? r14 = r13;
                        while (it6.hasNext()) {
                            Iterator it7 = it6;
                            Object next = it7.next();
                            ?? r31 = r14;
                            if (next instanceof InterfaceC8834a) {
                                arrayList6.add(next);
                            }
                            it6 = it7;
                            r14 = r31;
                        }
                        list2 = arrayList6;
                        r11 = r14;
                    }
                    ?? r32 = r11;
                    if (list3.isEmpty() && list2.isEmpty()) {
                        z12 = false;
                    } else {
                        for (Iterator it8 = AbstractC7332o.m15744f0(list3, list2).iterator(); it8.hasNext(); it8 = it8) {
                            View view = ((InterfaceC8834a) it8.next()).getView();
                            view.animate().cancel();
                            view.setAlpha(1.0f);
                        }
                        z12 = false;
                        c12000s.m21414f(c12000s.f45662B, rect.width(), list3, list2, new Rect(rect2), m21451n());
                    }
                    ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
                    Iterator it9 = list3.iterator();
                    while (it9.hasNext()) {
                        arrayList7.add(((InterfaceC8834a) it9.next()).getView());
                    }
                    Set setM15711A1 = AbstractC7332o.m15711A0(arrayList7);
                    ArrayList arrayList8 = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                    Iterator it10 = list2.iterator();
                    while (it10.hasNext()) {
                        arrayList8.add(((InterfaceC8834a) it10.next()).getView());
                    }
                    Set setM15711A2 = AbstractC7332o.m15711A0(arrayList8);
                    if (!r32.isEmpty()) {
                        m21454u(c12000s);
                    }
                    List listM15741c2 = AbstractC7332o.m15741c0(setM15711A1, listM15741c0);
                    ArrayList<View> arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    Iterator it11 = listM15741c2.iterator();
                    while (it11.hasNext()) {
                        Object next2 = it11.next();
                        View view2 = (View) next2;
                        if (!(view2 instanceof ViewGroup) || listM15741c1.isEmpty()) {
                            it = it11;
                            set = setM15711A2;
                            arrayList10.add(next2);
                            break;
                        }
                        Iterator it12 = listM15741c1.iterator();
                        while (true) {
                            if (!it12.hasNext()) {
                                it = it11;
                                set = setM15711A2;
                                arrayList10.add(next2);
                                break;
                                break;
                            }
                            View view3 = (View) it12.next();
                            it = it11;
                            ViewGroup viewGroup = (ViewGroup) view2;
                            set = setM15711A2;
                            AbstractC6405j.m14278f(view3, "<this>");
                            for (ViewParent parent = view3.getParent(); parent != null; parent = parent.getParent()) {
                                if (parent == viewGroup) {
                                    arrayList9.add(next2);
                                    break;
                                }
                            }
                            it11 = it;
                            setM15711A2 = set;
                        }
                        it11 = it;
                        setM15711A2 = set;
                    }
                    Set set5 = setM15711A2;
                    ArrayList<View> arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    for (Object obj2 : arrayList10) {
                        if (((View) obj2).isAttachedToWindow()) {
                            arrayList12.add(obj2);
                        } else {
                            arrayList11.add(obj2);
                        }
                    }
                    for (View view4 : arrayList11) {
                        EnumC9711a enumC9711a7 = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a7)) {
                            StringBuilder sb4 = new StringBuilder("[");
                            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a7, sb4, "] ", "skip fade-out of detached outgoing view ");
                            sbM19446l.append(m21432t(view4));
                            sb4.append(sbM19446l.toString());
                            AbstractC10659a.m20000a(this, sb4.toString());
                        }
                    }
                    Iterator it13 = arrayList12.iterator();
                    while (true) {
                        boolean zHasNext = it13.hasNext();
                        r12 = this.f45757s2;
                        if (!zHasNext) {
                            break;
                        }
                        View view5 = (View) it13.next();
                        EnumC9711a enumC9711a8 = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a8)) {
                            StringBuilder sb5 = new StringBuilder("[");
                            StringBuilder sbM19446l2 = AbstractC10177l0.m19446l(enumC9711a8, sb5, "] ", "fadeViewOut ");
                            sbM19446l2.append(m21432t(view5));
                            sbM19446l2.append(" skipReferenceViewAnimation=");
                            sbM19446l2.append(this.f45721N2);
                            sbM19446l2.append(" skipAnimation=");
                            sbM19446l2.append(m21451n());
                            sb5.append(sbM19446l2.toString());
                            AbstractC10659a.m20000a(this, sb5.toString());
                        }
                        if (!this.f45721N2) {
                            r12.add(view5);
                            if (!m21437E(view5, 0.0f)) {
                                view5.animate().cancel();
                                view5.animate().alpha(0.0f).setDuration(30L).setInterpolator(C11964a.f45506o).start();
                            }
                        }
                    }
                    for (View view6 : arrayList9) {
                        EnumC9711a enumC9711a9 = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a9)) {
                            StringBuilder sb6 = new StringBuilder("[");
                            StringBuilder sbM19446l3 = AbstractC10177l0.m19446l(enumC9711a9, sb6, "] ", "keep ancestor opaque (incoming is its descendant) ");
                            sbM19446l3.append(m21432t(view6));
                            sb6.append(sbM19446l3.toString());
                            AbstractC10659a.m20000a(this, sb6.toString());
                        }
                        view6.animate().cancel();
                        view6.setAlpha(1.0f);
                    }
                    boolean zIsEmpty = r32.isEmpty();
                    boolean z27 = (set4.isEmpty() && c12000s.f45685s) ? z12 : true;
                    boolean z28 = (zIsEmpty && !z24 && getAlpha() == 1.0f && ((Boolean) this.f45722O2.invoke()).booleanValue()) ? true : z12;
                    if (z28) {
                        m21450m(c12000s, arrayList2, z27);
                    }
                    for (?? r15 : AbstractC7332o.m15741c0(set5, listM15741c1)) {
                        InterfaceC8834a interfaceC8834a = r15 instanceof InterfaceC8834a ? (InterfaceC8834a) r15 : null;
                        if (interfaceC8834a != null) {
                            interfaceC8834a.mo655g();
                        }
                        if (z28) {
                            z14 = zIsEmpty;
                            z15 = z27;
                            z28 = z28;
                            z24 = z24;
                        } else {
                            if (this.f45750m2 || getAlpha() >= 1.0f || r12.contains(r15)) {
                                z14 = zIsEmpty;
                                z15 = z27;
                                if (z24) {
                                    EnumC9711a enumC9711a10 = EnumC9711a.FLOATING_SLOT;
                                    if (AbstractC11807m9.m21113a(enumC9711a10)) {
                                        StringBuilder sb7 = new StringBuilder("[");
                                        StringBuilder sbM19446l4 = AbstractC10177l0.m19446l(enumC9711a10, sb7, "] ", "skipAppear restore alpha=1 ");
                                        sbM19446l4.append(m21432t(r15));
                                        sb7.append(sbM19446l4.toString());
                                        AbstractC10659a.m20000a(this, sb7.toString());
                                    }
                                    r15.animate().cancel();
                                    r15.setAlpha(1.0f);
                                    m21433A(AbstractC7333p.m15779i(r15));
                                } else if (z14) {
                                    boolean zContains = set4.contains(r15);
                                    EnumC9711a enumC9711a11 = EnumC9711a.FLOATING_SLOT;
                                    if (AbstractC11807m9.m21113a(enumC9711a11)) {
                                        StringBuilder sb8 = new StringBuilder("[");
                                        StringBuilder sbM19446l5 = AbstractC10177l0.m19446l(enumC9711a11, sb8, "] ", "fadeOuterViewIn ");
                                        sbM19446l5.append(m21432t(r15));
                                        sbM19446l5.append(" fromCurrent=");
                                        sbM19446l5.append(zContains);
                                        sbM19446l5.append(" skipReferenceViewAnimation=");
                                        sbM19446l5.append(this.f45721N2);
                                        sbM19446l5.append(" skipAnimation=");
                                        sbM19446l5.append(m21451n());
                                        sb8.append(sbM19446l5.toString());
                                        AbstractC10659a.m20000a(this, sb8.toString());
                                    }
                                    r12.remove(r15);
                                    if (!this.f45721N2 && !m21437E(r15, 1.0f)) {
                                        r15.animate().cancel();
                                        if (!zContains) {
                                            r15.setAlpha(0.0f);
                                        }
                                        r15.animate().alpha(1.0f).setStartDelay(0L).setDuration(this.f45746i2.f45509c).setInterpolator(this.f45746i2.f45510d).start();
                                    }
                                    if (z15) {
                                        m21434B(r15, zContains);
                                    }
                                } else {
                                    z28 = z28;
                                    z24 = z24;
                                    EnumC9711a enumC9711a12 = EnumC9711a.FLOATING_SLOT;
                                    if (AbstractC11807m9.m21113a(enumC9711a12)) {
                                        StringBuilder sb9 = new StringBuilder("[");
                                        StringBuilder sbM19446l6 = AbstractC10177l0.m19446l(enumC9711a12, sb9, "] ", "fadeViewIn ");
                                        sbM19446l6.append(m21432t(r15));
                                        sbM19446l6.append(" skipReferenceViewAnimation=");
                                        sbM19446l6.append(this.f45721N2);
                                        sbM19446l6.append(" skipAnimation=");
                                        sbM19446l6.append(m21451n());
                                        sb9.append(sbM19446l6.toString());
                                        AbstractC10659a.m20000a(this, sb9.toString());
                                    }
                                    r12.remove(r15);
                                    if (!this.f45721N2 && !m21437E(r15, 1.0f)) {
                                        r15.animate().cancel();
                                        r15.setAlpha(0.0f);
                                        r15.animate().alpha(1.0f).setStartDelay(50L).setDuration(100L).setInterpolator(C11964a.f45506o).start();
                                    }
                                }
                            } else {
                                EnumC9711a enumC9711a13 = EnumC9711a.FLOATING_SLOT;
                                if (AbstractC11807m9.m21113a(enumC9711a13)) {
                                    z14 = zIsEmpty;
                                    StringBuilder sb10 = new StringBuilder("[");
                                    sb10.append(enumC9711a13.m18994b());
                                    sb10.append("] ");
                                    z15 = z27;
                                    sb10.append("keep host-owned alpha on incoming view (background not requested, skipAppear=" + z24 + ") " + m21432t(r15));
                                    AbstractC10659a.m20000a(this, sb10.toString());
                                } else {
                                    z14 = zIsEmpty;
                                    z15 = z27;
                                }
                            }
                            z28 = z28;
                            z24 = z24;
                        }
                        arrayList2 = arrayList;
                        z24 = z24;
                        zIsEmpty = z14;
                        z27 = z15;
                        z28 = z28;
                    }
                    z13 = z24;
                    c12000s.f45673g = arrayList2;
                }
            } else {
                m21454u(c12000s);
                c12000s.f45690x = c7341x;
                for (?? r16 : AbstractC7332o.m15741c0(AbstractC7332o.m15711A0(r13), arrayList2)) {
                    EnumC9711a enumC9711a14 = EnumC9711a.FLOATING_SLOT;
                    if (AbstractC11807m9.m21113a(enumC9711a14)) {
                        StringBuilder sb11 = new StringBuilder("[");
                        StringBuilder sbM19446l7 = AbstractC10177l0.m19446l(enumC9711a14, sb11, "] ", "snapSwap restore alpha=1 ");
                        sbM19446l7.append(m21432t(r16));
                        sb11.append(sbM19446l7.toString());
                        AbstractC10659a.m20000a(this, sb11.toString());
                    }
                    InterfaceC8834a interfaceC8834a2 = r16 instanceof InterfaceC8834a ? (InterfaceC8834a) r16 : null;
                    if (interfaceC8834a2 != null) {
                        interfaceC8834a2.mo655g();
                    }
                    r16.animate().cancel();
                    r16.setAlpha(1.0f);
                    m21433A(AbstractC7333p.m15779i(r16));
                }
                c12000s.f45673g = arrayList2;
                rect2 = rect2;
            }
            c10332d2.getClass();
            if (!c12000s.f45685s) {
                AbstractC12308ac.m21838b(rect, c12009w0);
                c10332d2.m19591c(new RectF(rect));
                c12000s.m21411b(rect.width());
                c12000s.f45662B = rect.width();
                if (z25 || c12000s.f45687u) {
                    z22 = true;
                } else {
                    if (safeParentFloatingLayout != null) {
                        safeParentFloatingLayout.m21393m(c12009w0);
                    }
                    z22 = true;
                    c12000s.f45687u = true;
                }
                rect2.set(rect);
                enumC9711a5 = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a5)) {
                    StringBuilder sb12 = new StringBuilder("[");
                    sb12.append(enumC9711a5.m18994b());
                    sb12.append("] ");
                    if (!z13 || z11) {
                        str4 = "firstReveal-schedule";
                    } else {
                        str4 = "firstReveal-wait";
                    }
                    StringBuilder sb13 = new StringBuilder(str6);
                    str3 = str5;
                    sb13.append(str3);
                    sb13.append(" branch=");
                    sb13.append(str4);
                    sb12.append(sb13.toString());
                    AbstractC10659a.m20000a(this, sb12.toString());
                } else {
                    str3 = str5;
                }
                if (z13 || z11) {
                    runnableC6151c = c12000s.f45686t;
                    if (runnableC6151c != null) {
                        if (AbstractC11807m9.m21113a(enumC9711a5)) {
                            StringBuilder sb14 = new StringBuilder("[");
                            StringBuilder sbM19447m3 = AbstractC10177l0.m19447m(enumC9711a5, sb14, "] ", "scheduleFirstReveal id=", str3);
                            sbM19447m3.append(" cancel previous pending");
                            sb14.append(sbM19447m3.toString());
                            AbstractC10659a.m20000a(this, sb14.toString());
                        }
                        c12009w0.removeCallbacks(runnableC6151c);
                    }
                    c12000s.f45686t = null;
                    if (AbstractC11807m9.m21113a(enumC9711a5)) {
                        StringBuilder sb15 = new StringBuilder("[");
                        StringBuilder sbM19447m4 = AbstractC10177l0.m19447m(enumC9711a5, sb15, "] ", "scheduleFirstReveal id=", str3);
                        sbM19447m4.append(str7);
                        z23 = z13;
                        sbM19447m4.append(z23);
                        sb15.append(sbM19447m4.toString());
                        AbstractC10659a.m20000a(this, sb15.toString());
                    } else {
                        z23 = z13;
                    }
                    runnableC6151c2 = new RunnableC6151c(3, this, c12000s, z23);
                    if (z23) {
                        runnableC6151c2.run();
                    } else {
                        c12000s.f45686t = runnableC6151c2;
                        c12009w0.postOnAnimation(runnableC6151c2);
                    }
                }
                c12000s.m21415g(z22);
                return;
            }
            rect3 = rect;
            z17 = z13;
            c10332d = c10332d2;
            str = str6;
            str2 = str5;
            rect4 = rect2;
            z18 = true;
            if (AbstractC6405j.m14274b(rect4, rect3)) {
                c12000s.m21411b(rect3.width());
            } else {
                if (rect3.width() == rect4.width() || rect3.height() != rect4.height()) {
                    z19 = true;
                } else {
                    z19 = z12;
                }
                if (z9) {
                    enumC9711a4 = EnumC9711a.FLOATING_SLOT;
                    if (AbstractC11807m9.m21113a(enumC9711a4)) {
                        StringBuilder sb16 = new StringBuilder("[");
                        StringBuilder sbM19447m5 = AbstractC10177l0.m19447m(enumC9711a4, sb16, "] ", str, str2);
                        sbM19447m5.append(" branch=immediate-snap ");
                        sbM19447m5.append(rect4);
                        sbM19447m5.append(" -> ");
                        sbM19447m5.append(rect3);
                        sbM19447m5.append(" cancelInFlightResize=");
                        sbM19447m5.append(c10332d.f41458h.m19587d());
                        sb16.append(sbM19447m5.toString());
                        AbstractC10659a.m20000a(this, sb16.toString());
                    }
                    c10332d.f41458h.m19586c();
                    AbstractC12308ac.m21838b(rect3, c12009w0);
                    c10332d.m19591c(new RectF(rect3));
                    c12000s.m21411b(rect3.width());
                    c12000s.f45662B = rect3.width();
                    c12000s.m21415g(true);
                } else if (z19) {
                    enumC9711a2 = EnumC9711a.FLOATING_SLOT;
                    if (AbstractC11807m9.m21113a(enumC9711a2)) {
                        StringBuilder sb17 = new StringBuilder("[");
                        StringBuilder sbM19447m6 = AbstractC10177l0.m19447m(enumC9711a2, sb17, "] ", str, str2);
                        sbM19447m6.append(" branch=spring ");
                        sbM19447m6.append(rect4);
                        sbM19447m6.append(" -> ");
                        sbM19447m6.append(rect3);
                        sbM19447m6.append(" sizeChanged=");
                        sbM19447m6.append(z19);
                        sbM19447m6.append(" anchored=false");
                        sb17.append(sbM19447m6.toString());
                        AbstractC10659a.m20000a(this, sb17.toString());
                    }
                    fAbs = Math.abs(rect3.width() - c12000s.f45662B);
                    f11 = getResources().getDisplayMetrics().density * 100.0f;
                    if (f11 <= 0.0f) {
                        pair = new Pair(Float.valueOf(0.65f), Float.valueOf(650.0f));
                    } else {
                        float fM20595b = AbstractC11346v1.m20595b(Math.abs(fAbs) / f11, 1.0f, 2.5f);
                        float fSqrt = 650.0f / ((float) Math.sqrt(fM20595b));
                        fMax = (Math.max(0.0f, fM20595b - 1.0f) * 0.15f) + 0.65f;
                        if (fMax > 1.0f) {
                            fMax = 1.0f;
                        }
                        pair = new Pair(Float.valueOf(fMax), Float.valueOf(fSqrt));
                    }
                    c10332d.f41458h.m19588e(Float.valueOf(((Number) pair.f28131a).floatValue()), Float.valueOf(((Number) pair.f28132b).floatValue()));
                    rect3 = rect;
                    c10332d.m19589a(new RectF(rect3));
                    if (z19) {
                        runnableC11458c = c12000s.f45683q;
                        C10334f c10334f = c12000s.f45664D;
                        linkedHashSet = c12000s.f45684r;
                        if (runnableC11458c != null) {
                            c12009w0.removeCallbacks(runnableC11458c);
                        }
                        parentFloatingLayoutOrNull = getParentFloatingLayoutOrNull();
                        if (parentFloatingLayoutOrNull == null && parentFloatingLayoutOrNull.m21392l()) {
                            z21 = true;
                        } else {
                            z21 = z12;
                        }
                        if (!this.f45721N2 && !z21 && (c11990n = c12000s.f45674h) != null) {
                            it3 = AbstractC7332o.m15744f0(c11990n.f45606b, c11990n.f45607c).iterator();
                            while (it3.hasNext()) {
                                linkedHashSet.add(((InterfaceC8834a) it3.next()).getView());
                            }
                        }
                        c10334f.m19597d(Float.valueOf(1.0f), Float.valueOf(1200.0f));
                        c10334f.m19594a(0.88f, 0.88f);
                        it2 = linkedHashSet.iterator();
                        while (it2.hasNext()) {
                            m21444e((View) it2.next(), 0.88f, 1.0f, 1200.0f);
                        }
                        RunnableC11458c runnableC11458c2 = new RunnableC11458c(1, c12000s, this);
                        c12000s.f45683q = runnableC11458c2;
                        c12009w0.postDelayed(runnableC11458c2, 55L);
                    }
                    z18 = true;
                    c12000s.f45680n = true;
                } else {
                    enumC9711a3 = EnumC9711a.FLOATING_SLOT;
                    if (AbstractC11807m9.m21113a(enumC9711a3)) {
                        StringBuilder sb18 = new StringBuilder("[");
                        StringBuilder sbM19447m7 = AbstractC10177l0.m19447m(enumC9711a3, sb18, "] ", str, str2);
                        sbM19447m7.append(" branch=position-only ");
                        sbM19447m7.append(rect4);
                        sbM19447m7.append(" -> ");
                        sbM19447m7.append(rect3);
                        sbM19447m7.append(" resizeRunning=");
                        sbM19447m7.append(c10332d.f41458h.m19587d());
                        sb18.append(sbM19447m7.toString());
                        AbstractC10659a.m20000a(this, sb18.toString());
                    }
                    if (c10332d.f41458h.m19587d()) {
                        float f12 = rect3.left - rect4.left;
                        float f13 = rect3.top - rect4.top;
                        c10332d.f41454d += f12;
                        c10332d.f41455e += f13;
                        rectF = c10332d.f41453c;
                        if (!rectF.isEmpty()) {
                            c10332d.m19590b(rectF);
                        }
                    } else {
                        AbstractC12308ac.m21838b(rect3, c12009w0);
                        c10332d.m19591c(new RectF(rect3));
                        c12000s.m21411b(rect3.width());
                        c12000s.f45662B = rect3.width();
                    }
                }
            }
            rect4.set(rect3);
            c12000s.m21415g(z18);
            if (c12009w0.getAlpha() == 1.0f) {
                m21454u(c12000s);
                return;
            }
            enumC9711a = EnumC9711a.FLOATING_SLOT;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                StringBuilder sb19 = new StringBuilder("[");
                StringBuilder sbM19447m8 = AbstractC10177l0.m19447m(enumC9711a, sb19, "] ", str, str2);
                sbM19447m8.append(" alpha ");
                sbM19447m8.append(c12009w0.getAlpha());
                sbM19447m8.append(" -> 1 snap=");
                sbM19447m8.append(z17);
                sb19.append(sbM19447m8.toString());
                AbstractC10659a.m20000a(this, sb19.toString());
            }
            m21431q(c12000s, true);
            if (z17) {
                c12009w0.m21463d();
                c12009w0.setAlpha(1.0f);
                m21454u(c12000s);
                m21430p(c12000s, true);
                return;
            }
            this.f45746i2.getClass();
            C11964a c11964a = this.f45746i2;
            c12009w0.m21460a(1.0f, 0L, c11964a.f45509c, c11964a.f45510d, new C11984k(this, c12000s, 2));
            m21441I(c12000s);
        }
        if (!this.f45721N2 && z24 == 0 && c12000s.f45685s && rect5.width() != rect.width()) {
            ArrayList arrayList13 = new ArrayList();
            for (Object obj3 : arrayList2) {
                if (obj3 instanceof InterfaceC8834a) {
                    arrayList13.add(obj3);
                }
            }
            if (!arrayList13.isEmpty()) {
                rect5 = rect5;
                c12000s.m21414f(c12000s.f45662B, rect.width(), list3, arrayList13, new Rect(rect5), false);
            }
            rect2 = rect5;
        }
        rect2 = rect5;
        str5 = str5;
        z13 = z24;
        z12 = false;
        c10332d2.getClass();
        if (!c12000s.f45685s) {
            AbstractC12308ac.m21838b(rect, c12009w0);
            c10332d2.m19591c(new RectF(rect));
            c12000s.m21411b(rect.width());
            c12000s.f45662B = rect.width();
            if (z25) {
                z22 = true;
            } else {
                z22 = true;
            }
            rect2.set(rect);
            enumC9711a5 = EnumC9711a.FLOATING_SLOT;
            if (AbstractC11807m9.m21113a(enumC9711a5)) {
                StringBuilder sb110 = new StringBuilder("[");
                sb110.append(enumC9711a5.m18994b());
                sb110.append("] ");
                if (z13) {
                    str4 = "firstReveal-schedule";
                } else {
                    str4 = "firstReveal-schedule";
                }
                StringBuilder sb111 = new StringBuilder(str6);
                str3 = str5;
                sb111.append(str3);
                sb111.append(" branch=");
                sb111.append(str4);
                sb110.append(sb111.toString());
                AbstractC10659a.m20000a(this, sb110.toString());
            } else {
                str3 = str5;
            }
            if (z13) {
                runnableC6151c = c12000s.f45686t;
                if (runnableC6151c != null) {
                    if (AbstractC11807m9.m21113a(enumC9711a5)) {
                        StringBuilder sb112 = new StringBuilder("[");
                        StringBuilder sbM19447m9 = AbstractC10177l0.m19447m(enumC9711a5, sb112, "] ", "scheduleFirstReveal id=", str3);
                        sbM19447m9.append(" cancel previous pending");
                        sb112.append(sbM19447m9.toString());
                        AbstractC10659a.m20000a(this, sb112.toString());
                    }
                    c12009w0.removeCallbacks(runnableC6151c);
                }
                c12000s.f45686t = null;
                if (AbstractC11807m9.m21113a(enumC9711a5)) {
                    StringBuilder sb113 = new StringBuilder("[");
                    StringBuilder sbM19447m10 = AbstractC10177l0.m19447m(enumC9711a5, sb113, "] ", "scheduleFirstReveal id=", str3);
                    sbM19447m10.append(str7);
                    z23 = z13;
                    sbM19447m10.append(z23);
                    sb113.append(sbM19447m10.toString());
                    AbstractC10659a.m20000a(this, sb113.toString());
                } else {
                    z23 = z13;
                }
                runnableC6151c2 = new RunnableC6151c(3, this, c12000s, z23);
                if (z23) {
                    runnableC6151c2.run();
                } else {
                    c12000s.f45686t = runnableC6151c2;
                    c12009w0.postOnAnimation(runnableC6151c2);
                }
            } else {
                runnableC6151c = c12000s.f45686t;
                if (runnableC6151c != null) {
                    if (AbstractC11807m9.m21113a(enumC9711a5)) {
                        StringBuilder sb114 = new StringBuilder("[");
                        StringBuilder sbM19447m11 = AbstractC10177l0.m19447m(enumC9711a5, sb114, "] ", "scheduleFirstReveal id=", str3);
                        sbM19447m11.append(" cancel previous pending");
                        sb114.append(sbM19447m11.toString());
                        AbstractC10659a.m20000a(this, sb114.toString());
                    }
                    c12009w0.removeCallbacks(runnableC6151c);
                }
                c12000s.f45686t = null;
                if (AbstractC11807m9.m21113a(enumC9711a5)) {
                    StringBuilder sb115 = new StringBuilder("[");
                    StringBuilder sbM19447m12 = AbstractC10177l0.m19447m(enumC9711a5, sb115, "] ", "scheduleFirstReveal id=", str3);
                    sbM19447m12.append(str7);
                    z23 = z13;
                    sbM19447m12.append(z23);
                    sb115.append(sbM19447m12.toString());
                    AbstractC10659a.m20000a(this, sb115.toString());
                } else {
                    z23 = z13;
                }
                runnableC6151c2 = new RunnableC6151c(3, this, c12000s, z23);
                if (z23) {
                    runnableC6151c2.run();
                } else {
                    c12000s.f45686t = runnableC6151c2;
                    c12009w0.postOnAnimation(runnableC6151c2);
                }
            }
            c12000s.m21415g(z22);
            return;
        }
        rect3 = rect;
        z17 = z13;
        c10332d = c10332d2;
        str = str6;
        str2 = str5;
        rect4 = rect2;
        z18 = true;
        if (AbstractC6405j.m14274b(rect4, rect3)) {
            if (rect3.width() == rect4.width()) {
                z19 = true;
            } else {
                z19 = true;
            }
            if (z9) {
                enumC9711a4 = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a4)) {
                    StringBuilder sb116 = new StringBuilder("[");
                    StringBuilder sbM19447m13 = AbstractC10177l0.m19447m(enumC9711a4, sb116, "] ", str, str2);
                    sbM19447m13.append(" branch=immediate-snap ");
                    sbM19447m13.append(rect4);
                    sbM19447m13.append(" -> ");
                    sbM19447m13.append(rect3);
                    sbM19447m13.append(" cancelInFlightResize=");
                    sbM19447m13.append(c10332d.f41458h.m19587d());
                    sb116.append(sbM19447m13.toString());
                    AbstractC10659a.m20000a(this, sb116.toString());
                }
                c10332d.f41458h.m19586c();
                AbstractC12308ac.m21838b(rect3, c12009w0);
                c10332d.m19591c(new RectF(rect3));
                c12000s.m21411b(rect3.width());
                c12000s.f45662B = rect3.width();
                c12000s.m21415g(true);
            } else if (z19) {
                enumC9711a3 = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a3)) {
                    StringBuilder sb117 = new StringBuilder("[");
                    StringBuilder sbM19447m14 = AbstractC10177l0.m19447m(enumC9711a3, sb117, "] ", str, str2);
                    sbM19447m14.append(" branch=position-only ");
                    sbM19447m14.append(rect4);
                    sbM19447m14.append(" -> ");
                    sbM19447m14.append(rect3);
                    sbM19447m14.append(" resizeRunning=");
                    sbM19447m14.append(c10332d.f41458h.m19587d());
                    sb117.append(sbM19447m14.toString());
                    AbstractC10659a.m20000a(this, sb117.toString());
                }
                if (c10332d.f41458h.m19587d()) {
                    float f14 = rect3.left - rect4.left;
                    float f15 = rect3.top - rect4.top;
                    c10332d.f41454d += f14;
                    c10332d.f41455e += f15;
                    rectF = c10332d.f41453c;
                    if (!rectF.isEmpty()) {
                        c10332d.m19590b(rectF);
                    }
                } else {
                    AbstractC12308ac.m21838b(rect3, c12009w0);
                    c10332d.m19591c(new RectF(rect3));
                    c12000s.m21411b(rect3.width());
                    c12000s.f45662B = rect3.width();
                }
            } else {
                enumC9711a2 = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a2)) {
                    StringBuilder sb118 = new StringBuilder("[");
                    StringBuilder sbM19447m15 = AbstractC10177l0.m19447m(enumC9711a2, sb118, "] ", str, str2);
                    sbM19447m15.append(" branch=spring ");
                    sbM19447m15.append(rect4);
                    sbM19447m15.append(" -> ");
                    sbM19447m15.append(rect3);
                    sbM19447m15.append(" sizeChanged=");
                    sbM19447m15.append(z19);
                    sbM19447m15.append(" anchored=false");
                    sb118.append(sbM19447m15.toString());
                    AbstractC10659a.m20000a(this, sb118.toString());
                }
                fAbs = Math.abs(rect3.width() - c12000s.f45662B);
                f11 = getResources().getDisplayMetrics().density * 100.0f;
                if (f11 <= 0.0f) {
                    pair = new Pair(Float.valueOf(0.65f), Float.valueOf(650.0f));
                } else {
                    float fM20595b2 = AbstractC11346v1.m20595b(Math.abs(fAbs) / f11, 1.0f, 2.5f);
                    float fSqrt2 = 650.0f / ((float) Math.sqrt(fM20595b2));
                    fMax = (Math.max(0.0f, fM20595b2 - 1.0f) * 0.15f) + 0.65f;
                    if (fMax > 1.0f) {
                        fMax = 1.0f;
                    }
                    pair = new Pair(Float.valueOf(fMax), Float.valueOf(fSqrt2));
                }
                c10332d.f41458h.m19588e(Float.valueOf(((Number) pair.f28131a).floatValue()), Float.valueOf(((Number) pair.f28132b).floatValue()));
                rect3 = rect;
                c10332d.m19589a(new RectF(rect3));
                if (z19) {
                    runnableC11458c = c12000s.f45683q;
                    C10334f c10334f2 = c12000s.f45664D;
                    linkedHashSet = c12000s.f45684r;
                    if (runnableC11458c != null) {
                        c12009w0.removeCallbacks(runnableC11458c);
                    }
                    parentFloatingLayoutOrNull = getParentFloatingLayoutOrNull();
                    if (parentFloatingLayoutOrNull == null) {
                        z21 = z12;
                    } else {
                        z21 = z12;
                    }
                    if (!this.f45721N2) {
                        it3 = AbstractC7332o.m15744f0(c11990n.f45606b, c11990n.f45607c).iterator();
                        while (it3.hasNext()) {
                            linkedHashSet.add(((InterfaceC8834a) it3.next()).getView());
                        }
                    }
                    c10334f2.m19597d(Float.valueOf(1.0f), Float.valueOf(1200.0f));
                    c10334f2.m19594a(0.88f, 0.88f);
                    it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        m21444e((View) it2.next(), 0.88f, 1.0f, 1200.0f);
                    }
                    RunnableC11458c runnableC11458c3 = new RunnableC11458c(1, c12000s, this);
                    c12000s.f45683q = runnableC11458c3;
                    c12009w0.postDelayed(runnableC11458c3, 55L);
                }
                z18 = true;
                c12000s.f45680n = true;
            }
        } else {
            c12000s.m21411b(rect3.width());
        }
        rect4.set(rect3);
        c12000s.m21415g(z18);
        if (c12009w0.getAlpha() == 1.0f) {
            m21454u(c12000s);
            return;
        }
        enumC9711a = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb119 = new StringBuilder("[");
            StringBuilder sbM19447m16 = AbstractC10177l0.m19447m(enumC9711a, sb119, "] ", str, str2);
            sbM19447m16.append(" alpha ");
            sbM19447m16.append(c12009w0.getAlpha());
            sbM19447m16.append(" -> 1 snap=");
            sbM19447m16.append(z17);
            sb119.append(sbM19447m16.toString());
            AbstractC10659a.m20000a(this, sb119.toString());
        }
        m21431q(c12000s, true);
        if (z17) {
            c12009w0.m21463d();
            c12009w0.setAlpha(1.0f);
            m21454u(c12000s);
            m21430p(c12000s, true);
            return;
        }
        this.f45746i2.getClass();
        C11964a c11964a2 = this.f45746i2;
        c12009w0.m21460a(1.0f, 0L, c11964a2.f45509c, c11964a2.f45510d, new C11984k(this, c12000s, 2));
        m21441I(c12000s);
    }

    /* JADX INFO: renamed from: e */
    public final void m21444e(View view, float f11, float f12, float f13) {
        LinkedHashMap linkedHashMap = this.f45755r2;
        Object obj = linkedHashMap.get(view);
        Object obj2 = obj;
        if (obj == null) {
            C10334f c10334f = new C10334f(view);
            c10334f.f41463d.add(new C0758b(view, this, c10334f, 12));
            linkedHashMap.put(view, c10334f);
            obj2 = c10334f;
        }
        C10334f c10334f2 = (C10334f) obj2;
        c10334f2.m19597d(Float.valueOf(f12), Float.valueOf(f13));
        c10334f2.m19594a(f11, f11);
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m21445f(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C11972e c11972e = (C11972e) it.next();
            if (linkedHashSet.add(c11972e.f45526a)) {
                arrayList.add(c11972e);
            } else {
                AbstractC10659a.m20003d(this, "getSlots() returned duplicate id '" + c11972e.f45526a + "'; ignoring extra entry");
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m21446g(View view) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "fadeOuterViewOut ");
            sbM19446l.append(m21432t(view));
            sbM19446l.append(" skipReferenceViewAnimation=");
            sbM19446l.append(this.f45721N2);
            sbM19446l.append(" skipAnimation=");
            sbM19446l.append(m21451n());
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        if (this.f45721N2) {
            return;
        }
        this.f45757s2.add(view);
        if (m21437E(view, 0.0f)) {
            return;
        }
        view.animate().cancel();
        view.animate().alpha(0.0f).setStartDelay(0L).setDuration(this.f45746i2.f45509c).setInterpolator(this.f45746i2.f45510d).start();
    }

    public final boolean getApplyBlurToNewSlots() {
        return this.f45758t2;
    }

    public final boolean getClipContentToBackground() {
        return this.f45705A2;
    }

    public final Context getContextForNewSlots$material_release() {
        return this.f45759u2;
    }

    public final Boolean getExpandedCanvasBlurForNewSlots$material_release() {
        return this.f45761w2;
    }

    public final InterfaceC11989m0 getFloatingSlotProvider() {
        InterfaceC11989m0 interfaceC11989m0 = this.f45751n2;
        if (interfaceC11989m0 != null) {
            return interfaceC11989m0;
        }
        InterfaceC11989m0.f45604a.getClass();
        return C11987l0.f45603b;
    }

    @Override // p458ta.InterfaceC9782a
    public String getLogTag() {
        return this.f45736a ? "SeslProjectionView" : "FloatingCapsuleContainer";
    }

    public final int getPendingTensionReturnsCancelledCount() {
        return this.f45732W2;
    }

    @Override // p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getPrefix() {
        return "";
    }

    public final C11994p getPrjBgEndFirstView() {
        return (C11994p) this.f45756s.getValue();
    }

    public final C11994p getPrjBgStartFirstView() {
        return (C11994p) this.f45712H.getValue();
    }

    public final C11994p getPrjBgStartSecondView() {
        return (C11994p) this.f45717L.getValue();
    }

    public final List<C11994p> getPrjBgViewList() {
        return (List) this.f45719M.getValue();
    }

    public final boolean getSkipReferenceViewAnimation$material_release() {
        return this.f45721N2;
    }

    public final List<View> getSlotBackgroundViews$material_release() {
        Collection collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Collection collection = collectionValues;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((C12000s) it.next()).f45667a);
        }
        return arrayList;
    }

    public final int getSlotCount() {
        return this.f45752o2.size();
    }

    public final Function0 getSyncReferenceViewAppearWithPill$material_release() {
        return this.f45722O2;
    }

    @Override // p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getVersion() {
        return "[sesl9-material:2.0.33]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: h */
    public final void m21447h(String str, C12000s c12000s) {
        C12009w0 c12009w0 = c12000s.f45667a;
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        boolean zM21113a = AbstractC11807m9.m21113a(enumC9711a);
        LinkedHashMap linkedHashMap = this.f45720M2;
        if (zM21113a) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19447m = AbstractC10177l0.m19447m(enumC9711a, sb2, "] ", "finishRemoval id=", str);
            sbM19447m.append(" alpha=");
            sbM19447m.append(c12009w0.getAlpha());
            sbM19447m.append(" takenOverByVi=");
            sbM19447m.append(linkedHashMap.containsKey(str));
            sbM19447m.append(" referenceViews=");
            ?? r11 = c12000s.f45673g;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(r11, 10));
            Iterator it = r11.iterator();
            while (it.hasNext()) {
                arrayList.add(m21432t((View) it.next()));
            }
            sbM19447m.append(arrayList);
            sb2.append(sbM19447m.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        if (AbstractC11807m9.m21113a(EnumC9711a.FLOATING_SLOT)) {
            postDelayed(new RunnableC0127e(this, str, c12000s.f45673g, 18), 500L);
        }
        LinkedHashMap linkedHashMap2 = this.f45754q2;
        if (linkedHashMap2.get(str) == c12000s) {
            linkedHashMap2.remove(str);
        }
        c12000s.f45664D.m19595b();
        this.f45764z2.removeView(c12009w0);
        AbstractC11977g0 abstractC11977g0 = c12000s.f45669c;
        if (abstractC11977g0 != null) {
            abstractC11977g0.m21394p(AbstractC7333p.m15779i(c12009w0));
        }
        if (linkedHashMap.containsKey(str)) {
            Iterator it2 = c12000s.f45673g.iterator();
            while (it2.hasNext()) {
                C10334f c10334f = (C10334f) this.f45755r2.remove((View) it2.next());
                if (c10334f != null) {
                    c10334f.m19595b();
                }
            }
            return;
        }
        m21433A(c12000s.f45673g);
        ?? r12 = c12000s.f45673g;
        if (!this.f45721N2) {
            Collection collectionValues = this.f45752o2.values();
            AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
            ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(collectionValues, linkedHashMap2.values());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it3 = arrayListM15744f0.iterator();
            while (it3.hasNext()) {
                AbstractC7337t.m15788r(linkedHashSet, ((C12000s) it3.next()).f45673g);
            }
            ArrayList<View> arrayList2 = new ArrayList();
            for (Object obj : r12) {
                if (!linkedHashSet.contains((View) obj)) {
                    arrayList2.add(obj);
                }
            }
            for (View view : arrayList2) {
                if (!view.isAttachedToWindow()) {
                    EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_SLOT;
                    if (AbstractC11807m9.m21113a(enumC9711a2)) {
                        StringBuilder sb3 = new StringBuilder("[");
                        StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a2, sb3, "] ", "restoreReferenceViewAlpha ");
                        sbM19446l.append(m21432t(view));
                        sb3.append(sbM19446l.toString());
                        AbstractC10659a.m20000a(this, sb3.toString());
                    }
                    InterfaceC8834a interfaceC8834a = view instanceof InterfaceC8834a ? (InterfaceC8834a) view : null;
                    if (interfaceC8834a != null) {
                        interfaceC8834a.mo655g();
                    }
                    view.animate().cancel();
                    view.setAlpha(1.0f);
                }
            }
        }
        m21430p(c12000s, false);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: i */
    public final Rect m21448i(C11994p c11994p, List list, Rect rect) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (!view.isAttachedToWindow() || view.getParent() == null) {
                AbstractC10659a.m20003d(this, c11994p.getTag() + " Floating ReferView is detached");
                return null;
            }
        }
        int[] iArr = new int[2];
        Iterator it2 = list.iterator();
        int iMin = EnumC1814f0.EDITION_MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        int iMin3 = Integer.MAX_VALUE;
        while (it2.hasNext()) {
            View view2 = (View) it2.next();
            m21427j(view2, iArr);
            iMin3 = Math.min(iMin3, iArr[0]);
            iMax2 = Math.max(iMax2, view2.getWidth() + iArr[0]);
            iMax = Math.max(iMax, view2.getHeight() + iArr[1]);
            iMin2 = Math.min(iMin2, iArr[0]);
            iMin = Math.min(iMin, iArr[1]);
        }
        int i11 = iMax - iMin;
        int[] iArr2 = {iMin2, iMin};
        int[] iArr3 = new int[2];
        AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
        if (safeParentFloatingLayout == null) {
            return new Rect();
        }
        safeParentFloatingLayout.getLocationOnScreen(iArr3);
        Rect rect2 = (Rect) this.f45724Q.get(c11994p.getTag());
        if (rect2 == null) {
            rect2 = new Rect();
        }
        rect2.set(c11994p.getLeft(), c11994p.getTop(), c11994p.getRight(), c11994p.getBottom());
        int top = (iArr2[1] - iArr3[1]) - getTop();
        return new Rect(((iMin3 - iArr3[0]) - safeParentFloatingLayout.getPaddingLeft()) + (getLayoutDirection() == 1 ? rect.right : rect.left), top + rect.top, ((iMax2 - iArr3[0]) - safeParentFloatingLayout.getPaddingLeft()) + (-(getLayoutDirection() == 1 ? rect.left : rect.right)), (i11 + top) - rect.bottom);
    }

    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: l */
    public final void m21449l(C11972e c11972e) {
        String str = c11972e.f45526a;
        LinkedHashMap linkedHashMap = this.f45752o2;
        C12000s c12000s = (C12000s) linkedHashMap.get(str);
        if (c12000s == null) {
            c12000s = (C12000s) this.f45754q2.remove(str);
            if (c12000s == null) {
                c12000s = null;
            } else {
                C12009w0 c12009w0 = c12000s.f45667a;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    StringBuilder sbM19447m = AbstractC10177l0.m19447m(enumC9711a, sb2, "] ", "reclaimRemovingAsHidden id=", str);
                    sbM19447m.append(" alpha=");
                    sbM19447m.append(c12009w0.getAlpha());
                    sb2.append(sbM19447m.toString());
                    AbstractC10659a.m20000a(this, sb2.toString());
                }
                c12009w0.m21463d();
                C10334f c10334f = c12000s.f45664D;
                c10334f.m19597d(Float.valueOf(0.65f), Float.valueOf(650.0f));
                c10334f.m19594a(1.0f, 1.0f);
                Iterator it = c12000s.f45673g.iterator();
                while (it.hasNext()) {
                    m21434B((View) it.next(), true);
                }
                linkedHashMap.put(str, c12000s);
            }
            if (c12000s == null) {
                return;
            }
        }
        C12009w0 c12009w1 = c12000s.f45667a;
        c12000s.m21413e(false);
        RunnableC6151c runnableC6151c = c12000s.f45686t;
        if (runnableC6151c != null) {
            c12009w1.removeCallbacks(runnableC6151c);
        }
        c12000s.f45686t = null;
        m21454u(c12000s);
        if (c12009w1.getAlpha() == 0.0f) {
            EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_SLOT;
            if (AbstractC11807m9.m21113a(enumC9711a2)) {
                StringBuilder sb3 = new StringBuilder("[");
                StringBuilder sbM19447m2 = AbstractC10177l0.m19447m(enumC9711a2, sb3, "] ", "hideSlotBackground id=", str);
                sbM19447m2.append(" already hidden everRevealed=");
                sbM19447m2.append(c12000s.f45685s);
                sb3.append(sbM19447m2.toString());
                AbstractC10659a.m20000a(this, sb3.toString());
                return;
            }
            return;
        }
        EnumC9711a enumC9711a3 = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a3)) {
            StringBuilder sb4 = new StringBuilder("[");
            StringBuilder sbM19447m3 = AbstractC10177l0.m19447m(enumC9711a3, sb4, "] ", "hideSlotBackground id=", str);
            sbM19447m3.append(" alpha=");
            sbM19447m3.append(c12009w1.getAlpha());
            sbM19447m3.append(" -> 0 skipAnimation=");
            sbM19447m3.append(m21451n());
            sbM19447m3.append(" everRevealed=");
            sbM19447m3.append(c12000s.f45685s);
            sb4.append(sbM19447m3.toString());
            AbstractC10659a.m20000a(this, sb4.toString());
        }
        Iterator it2 = c12000s.f45673g.iterator();
        while (it2.hasNext()) {
            m21446g((View) it2.next());
        }
        c12000s.f45673g = C7339v.f30921a;
        m21431q(c12000s, false);
        if (!m21451n()) {
            C11964a c11964a = this.f45746i2;
            c12009w1.m21460a(0.0f, 0L, c11964a.f45509c, c11964a.f45510d, new C11984k(this, c12000s, 0));
        } else {
            c12009w1.m21463d();
            c12009w1.setAlpha(0.0f);
            m21430p(c12000s, false);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m21450m(C12000s c12000s, ArrayList arrayList, boolean z9) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "holdReferenceViewsForPill id=");
            sbM19446l.append(c12000s.f45670d);
            sbM19446l.append(" scaleIn=");
            sbM19446l.append(z9);
            sbM19446l.append(" views=");
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(m21432t((View) it.next()));
            }
            sbM19446l.append(arrayList2);
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            view.animate().cancel();
            view.setAlpha(0.0f);
            if (z9) {
                C10334f c10334f = (C10334f) this.f45755r2.get(view);
                if (c10334f != null) {
                    c10334f.m19595b();
                }
                view.setScaleX(0.94f);
                view.setScaleY(0.94f);
            }
        }
        c12000s.f45688v = arrayList;
        c12000s.f45689w = z9;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m21451n() {
        AbstractC11977g0 parentFloatingLayoutOrNull = getParentFloatingLayoutOrNull();
        if (parentFloatingLayoutOrNull == null) {
            return false;
        }
        if (parentFloatingLayoutOrNull.getSkipAnimation$material_release()) {
            return true;
        }
        return parentFloatingLayoutOrNull.getSkipSlotAnimationWhileBackgroundHidden$material_release() && !this.f45750m2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC11807m9.m21115c();
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "onAttachedToWindow ");
            sbM19446l.append(AbstractC11819n9.m21124a(this));
            sbM19446l.append(" pendingFallback=");
            List list = this.f45725Q2;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C11972e) it.next()).f45526a);
            }
            sbM19446l.append(arrayList);
            sbM19446l.append(" slotStates=");
            sbM19446l.append(this.f45752o2.keySet());
            sbM19446l.append(" reRegister=");
            sbM19446l.append(!this.f45725Q2.isEmpty());
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        if (this.f45725Q2.isEmpty()) {
            return;
        }
        this.f45723P2 = null;
        m21435C(this.f45725Q2, this.f45726R2, false);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        InterfaceC11968c floatingAware;
        super.onConfigurationChanged(configuration);
        this.f45743e = true;
        AbstractC10659a.m20000a(this, "onConfigurationChanged " + this);
        m21456w(getContext());
        if (this.f45736a) {
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            this.f45740c.m20078b(context);
        }
        AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
        if (safeParentFloatingLayout == null || (floatingAware = safeParentFloatingLayout.getFloatingAware()) == null) {
            return;
        }
        getAlpha();
        floatingAware.mo21376b(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        boolean zM21113a = AbstractC11807m9.m21113a(enumC9711a);
        LinkedHashMap linkedHashMap = this.f45754q2;
        LinkedHashMap linkedHashMap2 = this.f45752o2;
        if (zM21113a) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "onDetachedFromWindow ");
            sbM19446l.append(AbstractC11819n9.m21124a(this));
            sbM19446l.append(" slotStates=");
            sbM19446l.append(linkedHashMap2.keySet());
            sbM19446l.append(" removing=");
            sbM19446l.append(linkedHashMap.keySet());
            sbM19446l.append(" pendingFallback=");
            List list = this.f45725Q2;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C11972e) it.next()).f45526a);
            }
            sbM19446l.append(arrayList);
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        m21458y();
        ValueAnimator valueAnimator = this.f45742d.f41475a.f41472d;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        ViewTreeObserverOnPreDrawListenerC11974f viewTreeObserverOnPreDrawListenerC11974f = this.f45723P2;
        if (viewTreeObserverOnPreDrawListenerC11974f != null) {
            getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC11974f);
        }
        this.f45723P2 = null;
        LinkedHashSet linkedHashSet = this.f45709E2;
        LinkedHashSet linkedHashSet2 = this.f45715J2;
        linkedHashSet.removeAll(linkedHashSet2);
        linkedHashSet2.clear();
        this.f45714I2.clear();
        removeCallbacks(this.f45716K2);
        linkedHashSet.clear();
        this.f45710F2.clear();
        m21457x();
        Collection<C12000s> collectionValues = linkedHashMap2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        for (C12000s c12000s : collectionValues) {
            c12000s.m21413e(false);
            m21454u(c12000s);
            RunnableC11458c runnableC11458c = c12000s.f45683q;
            LinkedHashSet<View> linkedHashSet3 = c12000s.f45684r;
            if (runnableC11458c != null) {
                c12000s.f45667a.removeCallbacks(runnableC11458c);
            }
            c12000s.f45683q = null;
            for (View view : linkedHashSet3) {
                C10334f c10334f = (C10334f) this.f45755r2.remove(view);
                if (c10334f != null) {
                    c10334f.m19595b();
                }
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
            linkedHashSet3.clear();
        }
        for (Map.Entry entry : AbstractC7332o.m15762v0(linkedHashMap.entrySet())) {
            String str = (String) entry.getKey();
            C12000s c12000s2 = (C12000s) entry.getValue();
            c12000s2.f45667a.m21463d();
            c12000s2.f45667a.setAlpha(0.0f);
            m21447h(str, c12000s2);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        C12006v c12006v;
        AbstractC11977g0 safeParentFloatingLayout;
        if (this.f45736a) {
            if (z9 && (safeParentFloatingLayout = getSafeParentFloatingLayout()) != null) {
                safeParentFloatingLayout.setNeedUpdateProjectionBackgroundBounds$material_release(true);
                if (getAlpha() == 1.0f) {
                    m21440H(true);
                }
            }
            c12006v = this;
        } else {
            c12006v = this;
            super.onLayout(z9, i11, i12, i13, i14);
        }
        c12006v.m21453s();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: r */
    public final C12000s m21452r(String str, boolean z9) {
        Drawable drawableMutate;
        LinkedHashMap linkedHashMap = this.f45752o2;
        C12000s c12000s = (C12000s) linkedHashMap.get(str);
        if (c12000s == null) {
            c12000s = (C12000s) this.f45754q2.remove(str);
            if (c12000s == null) {
                c12000s = null;
            } else {
                C10334f c10334f = c12000s.f45664D;
                C12009w0 c12009w0 = c12000s.f45667a;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    StringBuilder sbM19447m = AbstractC10177l0.m19447m(enumC9711a, sb2, "] ", "revive id=", str);
                    sbM19447m.append(" immediate=");
                    sbM19447m.append(z9);
                    sbM19447m.append(" alpha=");
                    sbM19447m.append(c12009w0.getAlpha());
                    sbM19447m.append(" everRevealed=");
                    sbM19447m.append(c12000s.f45685s);
                    sb2.append(sbM19447m.toString());
                    AbstractC10659a.m20000a(this, sb2.toString());
                }
                c12009w0.m21463d();
                AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
                if (safeParentFloatingLayout != null && safeParentFloatingLayout.m21392l()) {
                    c10334f.m19595b();
                    safeParentFloatingLayout.m21393m(c12009w0);
                    c12000s.f45687u = true;
                    if (!this.f45721N2) {
                        for (View view : c12000s.f45673g) {
                            C10334f c10334f2 = (C10334f) this.f45755r2.remove(view);
                            if (c10334f2 != null) {
                                c10334f2.m19595b();
                            }
                            safeParentFloatingLayout.m21393m(view);
                        }
                    }
                } else if (z9) {
                    c10334f.m19595b();
                    c12009w0.setScaleX(1.0f);
                    c12009w0.setScaleY(1.0f);
                } else {
                    c10334f.m19597d(Float.valueOf(0.65f), Float.valueOf(650.0f));
                    c10334f.m19594a(1.0f, 1.0f);
                }
                c12000s.f45690x = AbstractC7332o.m15711A0(c12000s.f45673g);
                c12000s.f45673g = C7339v.f30921a;
                linkedHashMap.put(str, c12000s);
            }
            if (c12000s == null) {
                Context context = getContext();
                AbstractC6405j.m14277e(context, "getContext(...)");
                C12009w0 c12009w1 = new C12009w0(context);
                Context context2 = this.f45759u2;
                if (context2 == null) {
                    context2 = getContext();
                }
                if (context2 != getContext()) {
                    AbstractC6405j.m14275c(context2);
                    c12009w1.m21462c(context2);
                }
                if (this.f45758t2) {
                    AbstractC6405j.m14275c(context2);
                    c12009w1.m21461b(context2);
                }
                Boolean bool = this.f45761w2;
                if (bool != null) {
                    AbstractC12522mb.m22037h(c12009w1.getFillView$material_release(), bool);
                }
                Integer num = this.f45760v2;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Drawable fillBackground$material_release = c12009w1.getFillBackground$material_release();
                    if (fillBackground$material_release != null && (drawableMutate = fillBackground$material_release.mutate()) != null) {
                        drawableMutate.setTint(iIntValue);
                    }
                }
                Integer num2 = this.f45762x2;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    Drawable fillBackground$material_release2 = c12009w1.getFillBackground$material_release();
                    Drawable drawableMutate2 = fillBackground$material_release2 != null ? fillBackground$material_release2.mutate() : null;
                    GradientDrawable gradientDrawable = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(ColorStateList.valueOf(iIntValue2));
                    }
                }
                Float f11 = this.f45763y2;
                if (f11 != null) {
                    c12009w1.setBackgroundRadius$material_release(f11.floatValue());
                }
                this.f45764z2.addView(c12009w1, 0, new FrameLayout.LayoutParams(0, 0));
                AbstractC11977g0 parentFloatingLayoutOrNull = getParentFloatingLayoutOrNull();
                if (parentFloatingLayoutOrNull != null) {
                    parentFloatingLayoutOrNull.m21385a(AbstractC7333p.m15779i(c12009w1));
                }
                if (!z9) {
                    c12009w1.setAlpha(0.0f);
                    c12009w1.setScaleX(0.94f);
                    c12009w1.setScaleY(0.94f);
                }
                C12000s c12000s2 = new C12000s(c12009w1, this.f45731V2, parentFloatingLayoutOrNull, str, this.f45753p2);
                linkedHashMap.put(str, c12000s2);
                return c12000s2;
            }
        }
        return c12000s;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x03af  */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: s */
    public final void m21453s() {
        LinkedHashMap linkedHashMap;
        LinkedHashSet linkedHashSet;
        String str;
        boolean z9;
        float f11;
        char c11;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet2;
        ArrayList arrayList2;
        boolean z11;
        ArrayList arrayList3;
        Rect rect;
        boolean z12;
        boolean z13 = this.f45718L2;
        this.f45718L2 = false;
        LinkedHashMap linkedHashMap2 = this.f45752o2;
        if (z13) {
            Collection collectionValues = linkedHashMap2.values();
            AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((C12000s) it.next()).f45691y = true;
            }
        }
        boolean z14 = this.f45706B2 || this.f45707C2 || this.f45743e || m21451n() || z13;
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        String str2 = " skipAnimation=";
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            StringBuilder sb3 = new StringBuilder("recomputeSlots immediate=");
            sb3.append(z14);
            sb3.append(" force=");
            sb3.append(this.f45706B2);
            sb3.append(" untilNextDraw=");
            sb3.append(this.f45707C2);
            sb3.append(" configChanged=");
            sb3.append(this.f45743e);
            sb3.append(" skipAnimation=");
            sb3.append(m21451n());
            sb3.append(" snapProviderChange=");
            sb3.append(z13);
            sb3.append(" isShowRequested=");
            sb3.append(this.f45750m2);
            sb3.append(" parent=");
            AbstractC11977g0 parentFloatingLayoutOrNull = getParentFloatingLayoutOrNull();
            sb3.append(parentFloatingLayoutOrNull != null ? AbstractC11819n9.m21124a(parentFloatingLayoutOrNull) : null);
            sb2.append(sb3.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        this.f45706B2 = false;
        this.f45743e = false;
        InterfaceC11989m0 interfaceC11989m0 = this.f45751n2;
        ArrayList arrayListM21445f = m21445f(interfaceC11989m0 != null ? interfaceC11989m0.mo21378a() : C7339v.f30921a);
        InterfaceC11989m0 interfaceC11989m1 = this.f45751n2;
        if (interfaceC11989m1 != null) {
            interfaceC11989m1.mo21379b();
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList<C11972e> arrayList5 = new ArrayList();
        for (Object obj : arrayListM21445f) {
            ((C11972e) obj).getClass();
            arrayList5.add(obj);
        }
        Iterator it2 = arrayList4.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            linkedHashMap = this.f45720M2;
            if (!zHasNext) {
                break;
            }
            C11972e c11972e = (C11972e) it2.next();
            if (!linkedHashMap.containsKey(c11972e.f45526a)) {
                AbstractC10659a.m20000a(this, "applySlotViSlots onShow slot=" + m21429o(c11972e));
                linkedHashMap.put(c11972e.f45526a, new C9808m(13));
            }
        }
        LinkedHashMap linkedHashMap3 = this.f45753p2;
        linkedHashMap3.clear();
        for (C11972e c11972e2 : arrayList5) {
            Iterator it3 = c11972e2.f45527b.iterator();
            while (it3.hasNext()) {
                linkedHashMap3.put((View) it3.next(), c11972e2.f45526a);
                arrayList5 = arrayList5;
            }
        }
        ArrayList arrayList6 = arrayList5;
        Collection<C12000s> collectionValues2 = linkedHashMap2.values();
        AbstractC6405j.m14277e(collectionValues2, "<get-values>(...)");
        for (C12000s c12000s : collectionValues2) {
            c12000s.f45677k = null;
            c12000s.f45675i.m12891d(new C0656l(1, c12000s, C12000s.class, "ownsContentClip", "ownsContentClip(Landroid/view/View;)Z", 0, 20));
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        for (Object obj2 : arrayList6) {
            C11972e c11972e3 = (C11972e) obj2;
            if (!c11972e3.f45527b.isEmpty()) {
                List list = c11972e3.f45527b;
                if (list == null || !list.isEmpty()) {
                    Iterator it4 = list.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            View view = (View) it4.next();
                            AbstractC6405j.m14278f(view, "<this>");
                            ViewParent parent = view.getParent();
                            while (true) {
                                if (parent != null) {
                                    if (parent != this) {
                                        parent = parent.getParent();
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList7.add(obj2);
            }
            arrayList8.add(obj2);
        }
        Iterator it5 = arrayList7.iterator();
        while (true) {
            boolean zHasNext2 = it5.hasNext();
            linkedHashSet = this.f45709E2;
            if (!zHasNext2) {
                break;
            }
            C11972e c11972e4 = (C11972e) it5.next();
            List list2 = c11972e4.f45527b;
            Rect rect2 = c11972e4.f45528c;
            String slotId = c11972e4.f45526a;
            LinkedHashMap linkedHashMap4 = linkedHashMap;
            if (list2.isEmpty()) {
                EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a2)) {
                    StringBuilder sb4 = new StringBuilder("[");
                    StringBuilder sbM19447m = AbstractC10177l0.m19447m(enumC9711a2, sb4, "] ", "fastPath skip id=", slotId);
                    sbM19447m.append(" reason=noRefViews");
                    sb4.append(sbM19447m.toString());
                    AbstractC10659a.m20000a(this, sb4.toString());
                }
                linkedHashMap = linkedHashMap4;
            } else {
                String str3 = str2;
                it5 = it5;
                ArrayList arrayListM21422L = m21422L(c11972e4, false);
                if (arrayListM21422L.isEmpty()) {
                    EnumC9711a enumC9711a3 = EnumC9711a.FLOATING_SLOT;
                    if (AbstractC11807m9.m21113a(enumC9711a3)) {
                        StringBuilder sb5 = new StringBuilder("[");
                        StringBuilder sbM19447m2 = AbstractC10177l0.m19447m(enumC9711a3, sb5, "] ", "fastPath skip id=", slotId);
                        sbM19447m2.append(" reason=hidden->hide");
                        sb5.append(sbM19447m2.toString());
                        AbstractC10659a.m20000a(this, sb5.toString());
                    }
                    m21449l(c11972e4);
                    it5 = it5;
                    linkedHashMap = linkedHashMap4;
                    str2 = str3;
                } else {
                    Rect rect3 = new Rect();
                    Iterator it6 = arrayListM21422L.iterator();
                    ArrayList arrayList9 = arrayList7;
                    int iMin = Integer.MAX_VALUE;
                    int iMax = Integer.MIN_VALUE;
                    boolean z15 = z13;
                    LinkedHashMap linkedHashMap5 = linkedHashMap2;
                    int iMin2 = Integer.MAX_VALUE;
                    int iMax2 = Integer.MIN_VALUE;
                    while (true) {
                        if (!it6.hasNext()) {
                            linkedHashSet2 = linkedHashSet;
                            arrayList2 = arrayList8;
                            z11 = z14;
                            arrayList3 = arrayList4;
                            if (iMin <= iMax2 && iMin2 <= iMax) {
                                rect = new Rect(iMin + (getLayoutDirection() == 1 ? rect2.right : rect2.left), iMin2 + rect2.top, iMax2 - (getLayoutDirection() == 1 ? rect2.left : rect2.right), iMax - rect2.bottom);
                                break;
                            }
                            break;
                        }
                        arrayList3 = arrayList4;
                        View view2 = (View) it6.next();
                        if (view2.isAttachedToWindow() && view2.getWidth() > 0 && view2.getHeight() > 0) {
                            rect3.set(0, 0, view2.getWidth(), view2.getHeight());
                            offsetDescendantRectToMyCoords(view2, rect3);
                            iMin = Math.min(iMin, rect3.left);
                            iMin2 = Math.min(iMin2, rect3.top);
                            iMax2 = Math.max(iMax2, rect3.right);
                            iMax = Math.max(iMax, rect3.bottom);
                            arrayList8 = arrayList8;
                            arrayList4 = arrayList3;
                            z14 = z14;
                            linkedHashSet = linkedHashSet;
                        } else {
                            linkedHashSet2 = linkedHashSet;
                            arrayList2 = arrayList8;
                            z11 = z14;
                        }
                        rect = null;
                        break;
                    }
                    if (rect == null) {
                        EnumC9711a enumC9711a4 = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a4)) {
                            StringBuilder sb6 = new StringBuilder("[");
                            StringBuilder sbM19447m3 = AbstractC10177l0.m19447m(enumC9711a4, sb6, "] ", "fastPath skip id=", slotId);
                            sbM19447m3.append(" reason=notAttachedOrSize0 refs=");
                            ArrayList arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayListM21422L, 10));
                            Iterator it7 = arrayListM21422L.iterator();
                            while (it7.hasNext()) {
                                arrayList10.add(AbstractC11819n9.m21124a((View) it7.next()));
                            }
                            sbM19447m3.append(arrayList10);
                            sb6.append(sbM19447m3.toString());
                            AbstractC10659a.m20000a(this, sb6.toString());
                        }
                        linkedHashMap = linkedHashMap4;
                    } else {
                        if (z11) {
                            z12 = true;
                        } else {
                            AbstractC6405j.m14278f(slotId, "slotId");
                            if (linkedHashSet2.contains(slotId)) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        }
                        EnumC9711a enumC9711a5 = EnumC9711a.FLOATING_SLOT;
                        if (AbstractC11807m9.m21113a(enumC9711a5)) {
                            StringBuilder sb7 = new StringBuilder("[");
                            StringBuilder sbM19447m4 = AbstractC10177l0.m19447m(enumC9711a5, sb7, "] ", "fastPath id=", slotId);
                            sbM19447m4.append(" rect=");
                            sbM19447m4.append(rect);
                            sbM19447m4.append(" inset=");
                            sbM19447m4.append(rect2);
                            sbM19447m4.append(" immediate=");
                            sbM19447m4.append(z12);
                            sb7.append(sbM19447m4.toString());
                            AbstractC10659a.m20000a(this, sb7.toString());
                        }
                        m21443K(m21452r(slotId, z12), rect, arrayListM21422L, z12, true);
                        linkedHashMap = linkedHashMap4;
                    }
                    str2 = str3;
                    z13 = z15;
                    linkedHashMap2 = linkedHashMap5;
                    arrayList7 = arrayList9;
                    arrayList8 = arrayList2;
                    arrayList4 = arrayList3;
                    z14 = z11;
                }
            }
        }
        Set set = linkedHashSet;
        boolean z16 = z13;
        ArrayList arrayList11 = arrayList7;
        LinkedHashMap linkedHashMap6 = linkedHashMap2;
        List list3 = arrayList8;
        String str4 = str2;
        ArrayList arrayList12 = arrayList4;
        LinkedHashMap linkedHashMap7 = linkedHashMap;
        m21435C(list3, false, z14);
        StringBuilder sb8 = new StringBuilder("recomputeSlots vi=");
        ArrayList arrayList13 = new ArrayList(AbstractC7333p.m15774d(arrayList12, 10));
        Iterator it8 = arrayList12.iterator();
        while (it8.hasNext()) {
            arrayList13.add(m21429o((C11972e) it8.next()));
        }
        sb8.append(arrayList13);
        sb8.append(" fast=");
        ArrayList arrayList14 = new ArrayList(AbstractC7333p.m15774d(arrayList11, 10));
        Iterator it9 = arrayList11.iterator();
        while (it9.hasNext()) {
            arrayList14.add(m21429o((C11972e) it9.next()));
        }
        sb8.append(arrayList14);
        sb8.append(" fallback=");
        ArrayList arrayList15 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
        Iterator it10 = list3.iterator();
        while (it10.hasNext()) {
            arrayList15.add(m21429o((C11972e) it10.next()));
        }
        sb8.append(arrayList15);
        sb8.append(" skipVisibilityCheck=");
        sb8.append(false);
        AbstractC10659a.m20000a(this, sb8.toString());
        ArrayList arrayList16 = new ArrayList(AbstractC7333p.m15774d(arrayList11, 10));
        Iterator it11 = arrayList11.iterator();
        while (it11.hasNext()) {
            arrayList16.add(((C11972e) it11.next()).f45526a);
        }
        ArrayList arrayList17 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
        Iterator it12 = list3.iterator();
        while (it12.hasNext()) {
            arrayList17.add(((C11972e) it12.next()).f45526a);
        }
        Set setM15711A0 = AbstractC7332o.m15711A0(AbstractC7332o.m15744f0(arrayList16, arrayList17));
        ArrayList arrayList18 = new ArrayList(AbstractC7333p.m15774d(arrayList12, 10));
        Iterator it13 = arrayList12.iterator();
        while (it13.hasNext()) {
            arrayList18.add(((C11972e) it13.next()).f45526a);
        }
        Set setM15711A1 = AbstractC7332o.m15711A0(arrayList18);
        Set setKeySet = linkedHashMap6.keySet();
        AbstractC6405j.m14277e(setKeySet, "<get-keys>(...)");
        Iterator it14 = AbstractC7325h0.m15655c(setKeySet, setM15711A0).iterator();
        while (it14.hasNext()) {
            String str5 = (String) it14.next();
            linkedHashMap6 = linkedHashMap6;
            C12000s c12000s2 = (C12000s) linkedHashMap6.remove(str5);
            if (c12000s2 != null) {
                C12009w0 c12009w0 = c12000s2.f45667a;
                this.f45727S2.remove(str5);
                set.remove(str5);
                EnumC9711a enumC9711a6 = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a6)) {
                    StringBuilder sb9 = new StringBuilder("[");
                    StringBuilder sbM19447m5 = AbstractC10177l0.m19447m(enumC9711a6, sb9, "] ", "fadeOutAndRemove id=", str5);
                    sbM19447m5.append(" snapReferenceViews=");
                    z9 = z16;
                    sbM19447m5.append(z9);
                    str = str4;
                    sbM19447m5.append(str);
                    sbM19447m5.append(m21451n());
                    sbM19447m5.append(" alpha=");
                    sbM19447m5.append(c12009w0.getAlpha());
                    sbM19447m5.append(" everRevealed=");
                    sbM19447m5.append(c12000s2.f45685s);
                    sb9.append(sbM19447m5.toString());
                    AbstractC10659a.m20000a(this, sb9.toString());
                } else {
                    str = str4;
                    z9 = z16;
                }
                this.f45754q2.put(str5, c12000s2);
                c12000s2.m21413e(false);
                C10334f c10334f = c12000s2.f45664D;
                m21454u(c12000s2);
                RunnableC6151c runnableC6151c = c12000s2.f45686t;
                if (runnableC6151c != null) {
                    c12009w0.removeCallbacks(runnableC6151c);
                }
                c12000s2.f45686t = null;
                RunnableC11458c runnableC11458c = c12000s2.f45683q;
                if (runnableC11458c != null) {
                    c12009w0.removeCallbacks(runnableC11458c);
                    this.f45732W2++;
                }
                c12000s2.f45683q = null;
                m21455v(c12000s2);
                AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
                if (safeParentFloatingLayout != null && (arrayList = safeParentFloatingLayout.f45572f) != null) {
                    arrayList.remove(c12009w0);
                }
                c12000s2.f45687u = false;
                float f12 = 650.0f;
                c10334f.m19597d(Float.valueOf(0.65f), Float.valueOf(650.0f));
                c10334f.m19594a(0.94f, 0.94f);
                if (!z9) {
                    for (Iterator it15 = c12000s2.f45673g.iterator(); it15.hasNext(); it15 = it15) {
                        View view3 = (View) it15.next();
                        m21446g(view3);
                        if (this.f45721N2 || m21438F(view3)) {
                            f11 = f12;
                            c11 = 41943;
                        } else {
                            AbstractC11977g0 parentFloatingLayoutOrNull2 = getParentFloatingLayoutOrNull();
                            if (parentFloatingLayoutOrNull2 != null) {
                                AbstractC6405j.m14278f(view3, "view");
                                ArrayList arrayList19 = parentFloatingLayoutOrNull2.f45572f;
                                if (arrayList19 != null) {
                                    arrayList19.remove(view3);
                                }
                            }
                            f11 = f12;
                            c11 = 41943;
                            m21444e(view3, 0.94f, 0.65f, f11);
                        }
                        f12 = f11;
                        it14 = it14;
                    }
                }
                Iterator it16 = it14;
                m21431q(c12000s2, false);
                if (m21451n() || z9) {
                    c12009w0.m21463d();
                    c12009w0.setAlpha(0.0f);
                    m21447h(str5, c12000s2);
                } else {
                    C11964a c11964a = this.f45746i2;
                    c12009w0.m21460a(0.0f, 0L, c11964a.f45509c, c11964a.f45510d, new C0130f0(this, str5, c12000s2, 10));
                }
                z16 = z9;
                str4 = str;
                set = set;
                it14 = it16;
            }
        }
        boolean z17 = z16;
        LinkedHashMap linkedHashMap8 = linkedHashMap6;
        for (String str6 : AbstractC7325h0.m15655c(linkedHashMap7.keySet(), setM15711A1)) {
            Function0 function0 = (Function0) linkedHashMap7.remove(str6);
            if (function0 != null) {
                AbstractC10659a.m20000a(this, "removeStaleSlotVi onHide id=" + str6);
                function0.invoke();
            }
        }
        if (z17) {
            ArrayList arrayList20 = new ArrayList(AbstractC7333p.m15774d(list3, 10));
            Iterator it17 = list3.iterator();
            while (it17.hasNext()) {
                arrayList20.add(((C11972e) it17.next()).f45526a);
            }
            Set setM15711A2 = AbstractC7332o.m15711A0(arrayList20);
            for (Map.Entry entry : linkedHashMap8.entrySet()) {
                String str7 = (String) entry.getKey();
                C12000s c12000s3 = (C12000s) entry.getValue();
                if (!setM15711A2.contains(str7)) {
                    c12000s3.f45691y = false;
                }
            }
        }
    }

    public final void setAnimationConfig(C11964a animationConfigs) {
        AbstractC6405j.m14278f(animationConfigs, "animationConfigs");
        this.f45746i2 = animationConfigs;
        Iterator<T> it = getPrjBgViewList().iterator();
        while (it.hasNext()) {
            ((C11994p) it.next()).setAnimationConfig(animationConfigs);
        }
    }

    public final void setApplyBlurToNewSlots(boolean z9) {
        this.f45758t2 = z9;
    }

    public final void setBackgroundRadiusForSlots(float f11) {
        this.f45763y2 = Float.valueOf(f11);
        Collection collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C12000s) it.next()).f45667a.setBackgroundRadius$material_release(f11);
        }
    }

    public final void setClipContentToBackground(boolean z9) {
        boolean z11;
        this.f45705A2 = z9;
        Collection<C12000s> collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        for (C12000s c12000s : collectionValues) {
            if (z9) {
                z11 = true;
            } else {
                c12000s.getClass();
                z11 = false;
            }
            c12000s.m21413e(z11);
        }
    }

    public final void setColorForSlots(int i11) {
        this.f45762x2 = Integer.valueOf(i11);
        Collection collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            Drawable fillBackground$material_release = ((C12000s) it.next()).f45667a.getFillBackground$material_release();
            Drawable drawableMutate = fillBackground$material_release != null ? fillBackground$material_release.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(ColorStateList.valueOf(i11));
            }
        }
    }

    public final void setContextForNewSlots$material_release(Context context) {
        this.f45759u2 = context;
    }

    public final void setElevation(Float f11) {
        float fFloatValue = f11 != null ? f11.floatValue() : getResources().getDimension(R.dimen.sesl_floating_toolbar_projection_background_elevation);
        getPrjBgEndFirstView().setElevation(fFloatValue);
        getPrjBgStartFirstView().setElevation(fFloatValue);
        getPrjBgStartSecondView().setElevation(fFloatValue);
    }

    public final void setElevationForSlots(float f11) {
        Collection collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((C12000s) it.next()).f45667a.setFillElevation$material_release(f11);
        }
    }

    public final void setExpandedCanvasBlurForNewSlots$material_release(Boolean bool) {
        this.f45761w2 = bool;
    }

    public final void setFloatingSlotProvider(InterfaceC11989m0 interfaceC11989m0) {
        this.f45751n2 = interfaceC11989m0;
        if (isLaidOut()) {
            m21453s();
        } else {
            requestLayout();
        }
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        AbstractC6405j.m14278f(recyclerView, "recyclerView");
        C12760a c12760a = this.f45733X2;
        C12004u c12004u = this.f45734Y2;
        if (c12760a != null) {
            c12760a.mo15594c(c12004u);
        }
        WeakHashMap weakHashMap = C12760a.f47184M;
        C12760a c12760aM21938c = AbstractC12418ge.m21938c(this, recyclerView, null);
        c12760aM21938c.mo15595d(c12004u);
        this.f45733X2 = c12760aM21938c;
    }

    public final void setSkipReferenceViewAnimation$material_release(boolean z9) {
        this.f45721N2 = z9;
    }

    public final void setSyncReferenceViewAppearWithPill$material_release(Function0 function0) {
        AbstractC6405j.m14278f(function0, "<set-?>");
        this.f45722O2 = function0;
    }

    public final void setTintForSlots(int i11) {
        Drawable drawableMutate;
        this.f45760v2 = Integer.valueOf(i11);
        Collection collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            Drawable fillBackground$material_release = ((C12000s) it.next()).f45667a.getFillBackground$material_release();
            if (fillBackground$material_release != null && (drawableMutate = fillBackground$material_release.mutate()) != null) {
                drawableMutate.setTint(i11);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: u */
    public final void m21454u(C12000s c12000s) {
        ?? r1 = c12000s.f45688v;
        C12009w0 c12009w0 = c12000s.f45667a;
        if (r1.isEmpty()) {
            return;
        }
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "releaseReferenceViewsHeldForPill id=");
            sbM19446l.append(c12000s.f45670d);
            sbM19446l.append(" views=");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(r1, 10));
            Iterator it = r1.iterator();
            while (it.hasNext()) {
                arrayList.add(m21432t((View) it.next()));
            }
            sbM19446l.append(arrayList);
            sbM19446l.append(" pillAlpha=");
            sbM19446l.append(c12009w0.getAlpha());
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        c12000s.f45688v = C7339v.f30921a;
        c12009w0.setAlphaUpdateListener$material_release(null);
        boolean z9 = c12000s.f45689w;
        c12000s.f45689w = false;
        for (View view : r1) {
            view.animate().cancel();
            view.setAlpha(1.0f);
            if (z9) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m21455v(C12000s c12000s) {
        LinkedHashSet linkedHashSet = c12000s.f45684r;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            m21444e((View) it.next(), 1.0f, 1.0f, 420.0f);
        }
        linkedHashSet.clear();
    }

    /* JADX INFO: renamed from: w */
    public final void m21456w(Context context) {
        Drawable drawableMutate;
        AbstractC6405j.m14278f(context, "context");
        if (this.f45736a) {
            Iterator<T> it = getPrjBgViewList().iterator();
            while (it.hasNext()) {
                ((C11994p) it.next()).m21403c(context);
            }
        }
        Collection collectionValues = this.f45752o2.values();
        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            C12009w0 c12009w0 = ((C12000s) it2.next()).f45667a;
            if (c12009w0.m21462c(context)) {
                Integer num = this.f45760v2;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Drawable fillBackground$material_release = c12009w0.getFillBackground$material_release();
                    if (fillBackground$material_release != null && (drawableMutate = fillBackground$material_release.mutate()) != null) {
                        drawableMutate.setTint(iIntValue);
                    }
                }
                Integer num2 = this.f45762x2;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    Drawable fillBackground$material_release2 = c12009w0.getFillBackground$material_release();
                    Drawable drawableMutate2 = fillBackground$material_release2 != null ? fillBackground$material_release2.mutate() : null;
                    GradientDrawable gradientDrawable = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(ColorStateList.valueOf(iIntValue2));
                    }
                }
                Float f11 = this.f45763y2;
                if (f11 != null) {
                    c12009w0.setBackgroundRadius$material_release(f11.floatValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m21457x() {
        if (this.f45709E2.isEmpty() && this.f45711G2) {
            if (getViewTreeObserver().isAlive()) {
                getViewTreeObserver().removeOnDrawListener(this.f45713H2);
            }
            this.f45711G2 = false;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m21458y() {
        if (this.f45748k2) {
            AbstractC11977g0 safeParentFloatingLayout = getSafeParentFloatingLayout();
            if (safeParentFloatingLayout != null) {
                ViewTreeObserver viewTreeObserver = safeParentFloatingLayout.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this.f45749l2);
                }
            }
            this.f45748k2 = false;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m21459z(List list) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
        boolean zM21113a = AbstractC11807m9.m21113a(enumC9711a);
        LinkedHashSet linkedHashSet = this.f45709E2;
        if (zM21113a) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("requestImmediateBackgroundUpdateOnce(slotIds=" + list + ") " + AbstractC11819n9.m21124a(this) + " before=" + linkedHashSet);
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        if (linkedHashSet.addAll(list) && !this.f45711G2) {
            getViewTreeObserver().addOnDrawListener(this.f45713H2);
            this.f45711G2 = true;
        }
    }
}
