package p546xa;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.core.widget.InterfaceC0322j0;
import androidx.core.widget.NestedScrollView;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingGroupLayout$FloatingActionBehavior;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p012ab.C0200l;
import p089da.AbstractC3985a;
import p144fa.C4716w;
import p144fa.InterfaceC4707n;
import p163g0.C4946c;
import p183h3.AbstractC5299c;
import p183h3.InterfaceC5298b;
import p233j4.C6078q0;
import p257k3.AbstractC6317a;
import p278l5.C6581b0;
import p297m.InterfaceC7031a;
import p315n4.C7476g;
import p359ow.C8056e;
import p420ra.AbstractC8939k;
import p453t3.EnumC9711a;
import p458ta.InterfaceC9782a;
import p474u9.AbstractC10177l0;
import p484uq.C10397c;
import p491v.C10604v2;
import p495v3.AbstractC10659a;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11819n9;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12418ge;
import p578y9.AbstractC12522mb;
import p579ya.C12760a;
import za.InterfaceC13073d;

/* JADX INFO: renamed from: xa.g0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11977g0 extends FrameLayout implements InterfaceC5298b, InterfaceC7031a, InterfaceC9782a {

    /* JADX INFO: renamed from: A2 */
    public boolean f45537A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f45538B2;

    /* JADX INFO: renamed from: C2 */
    public boolean f45539C2;

    /* JADX INFO: renamed from: D2 */
    public boolean f45540D2;

    /* JADX INFO: renamed from: E2 */
    public final int f45541E2;

    /* JADX INFO: renamed from: F2 */
    public boolean f45542F2;

    /* JADX INFO: renamed from: G2 */
    public C11973e0 f45543G2;

    /* JADX INFO: renamed from: H */
    public float f45544H;

    /* JADX INFO: renamed from: H2 */
    public C12760a f45545H2;

    /* JADX INFO: renamed from: I2 */
    public final Handler f45546I2;

    /* JADX INFO: renamed from: J2 */
    public final RunnableC11965a0 f45547J2;

    /* JADX INFO: renamed from: K2 */
    public final Handler f45548K2;

    /* JADX INFO: renamed from: L */
    public boolean f45549L;

    /* JADX INFO: renamed from: L2 */
    public final RunnableC11965a0 f45550L2;

    /* JADX INFO: renamed from: M */
    public C11964a f45551M;

    /* JADX INFO: renamed from: M2 */
    public final Handler f45552M2;

    /* JADX INFO: renamed from: N2 */
    public boolean f45553N2;

    /* JADX INFO: renamed from: O2 */
    public InterfaceC11968c f45554O2;

    /* JADX INFO: renamed from: P2 */
    public InterfaceC11989m0 f45555P2;

    /* JADX INFO: renamed from: Q */
    public ViewOnAttachStateChangeListenerC11975f0 f45556Q;

    /* JADX INFO: renamed from: Q2 */
    public int f45557Q2;

    /* JADX INFO: renamed from: R2 */
    public int f45558R2;

    /* JADX INFO: renamed from: S2 */
    public Boolean f45559S2;

    /* JADX INFO: renamed from: T2 */
    public Boolean f45560T2;

    /* JADX INFO: renamed from: U2 */
    public boolean f45561U2;

    /* JADX INFO: renamed from: V1 */
    public ViewOnAttachStateChangeListenerC11975f0 f45562V1;

    /* JADX INFO: renamed from: V2 */
    public final ViewTreeObserverOnPreDrawListenerC12008w f45563V2;

    /* JADX INFO: renamed from: W2 */
    public final C10604v2 f45564W2;

    /* JADX INFO: renamed from: X2 */
    public final C4716w f45565X2;

    /* JADX INFO: renamed from: Y2 */
    public final C12004u f45566Y2;

    /* JADX INFO: renamed from: a */
    public final AttributeSet f45567a;

    /* JADX INFO: renamed from: b */
    public final ObjectAnimator f45568b;

    /* JADX INFO: renamed from: c */
    public float f45569c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f45570d;

    /* JADX INFO: renamed from: e */
    public SpringAnimation f45571e;

    /* JADX INFO: renamed from: f */
    public ArrayList f45572f;

    /* JADX INFO: renamed from: h2 */
    public boolean f45573h2;

    /* JADX INFO: renamed from: i2 */
    public final C12006v f45574i2;

    /* JADX INFO: renamed from: j2 */
    public C12006v f45575j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f45576k2;

    /* JADX INFO: renamed from: l2 */
    public AppBarLayout f45577l2;

    /* JADX INFO: renamed from: m2 */
    public C12012z f45578m2;

    /* JADX INFO: renamed from: n2 */
    public final LinkedHashMap f45579n2;

    /* JADX INFO: renamed from: o2 */
    public WeakReference f45580o2;

    /* JADX INFO: renamed from: p2 */
    public WeakReference f45581p2;

    /* JADX INFO: renamed from: q2 */
    public WeakReference f45582q2;

    /* JADX INFO: renamed from: r2 */
    public final boolean f45583r2;

    /* JADX INFO: renamed from: s */
    public float f45584s;

    /* JADX INFO: renamed from: s2 */
    public boolean f45585s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f45586t2;

    /* JADX INFO: renamed from: u2 */
    public final boolean f45587u2;

    /* JADX INFO: renamed from: v2 */
    public Integer f45588v2;

    /* JADX INFO: renamed from: w2 */
    public Integer f45589w2;

    /* JADX INFO: renamed from: x2 */
    public Float f45590x2;

    /* JADX INFO: renamed from: y2 */
    public int f45591y2;

    /* JADX INFO: renamed from: z2 */
    public boolean f45592z2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13, types: [xa.v] */
    /* JADX WARN: Type inference failed for: r13v14, types: [xa.v] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v5, types: [xa.a0] */
    /* JADX WARN: Type inference failed for: r2v7, types: [xa.a0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public AbstractC11977g0(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f45567a = attributeSet;
        this.f45569c = 1.0f;
        this.f45570d = new ArrayList();
        this.f45584s = 1.0f;
        this.f45544H = 0.94f;
        this.f45551M = new C11964a();
        final int i12 = 1;
        this.f45573h2 = true;
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        C12006v c12006v = new C12006v(context2, true);
        this.f45574i2 = c12006v;
        this.f45576k2 = true;
        this.f45579n2 = new LinkedHashMap();
        this.f45583r2 = true;
        this.f45587u2 = true;
        this.f45592z2 = true;
        this.f45537A2 = true;
        this.f45539C2 = true;
        this.f45541E2 = context.getResources().getDimensionPixelOffset(R.dimen.sesl_floating_layout_hide_start_scroll_range);
        this.f45546I2 = new Handler(Looper.getMainLooper());
        final AbstractC12005u0 abstractC12005u0 = (AbstractC12005u0) this;
        final int i13 = 0;
        this.f45547J2 = new Runnable() { // from class: xa.a0
            @Override // java.lang.Runnable
            public final void run() {
                switch (i13) {
                    case 0:
                        AbstractC12005u0 abstractC12005u1 = abstractC12005u0;
                        abstractC12005u1.f45546I2.removeCallbacks(abstractC12005u1.f45547J2);
                        abstractC12005u1.f45591y2 = 0;
                        break;
                    default:
                        AbstractC12005u0 abstractC12005u2 = abstractC12005u0;
                        abstractC12005u2.f45546I2.removeCallbacks(abstractC12005u2.f45547J2);
                        boolean z9 = false;
                        abstractC12005u2.f45591y2 = 0;
                        Object objMo22260b = abstractC12005u2.getFloatingScrollableManager$material_release().f47190a.mo22260b();
                        View view = objMo22260b instanceof View ? (View) objMo22260b : null;
                        if (view != null && view.canScrollVertically(1)) {
                            z9 = true;
                        }
                        AbstractC11977g0.m21384t(abstractC12005u2, true, !z9, 22);
                        break;
                }
            }
        };
        this.f45548K2 = new Handler(Looper.getMainLooper());
        this.f45550L2 = new Runnable() { // from class: xa.a0
            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        AbstractC12005u0 abstractC12005u1 = abstractC12005u0;
                        abstractC12005u1.f45546I2.removeCallbacks(abstractC12005u1.f45547J2);
                        abstractC12005u1.f45591y2 = 0;
                        break;
                    default:
                        AbstractC12005u0 abstractC12005u2 = abstractC12005u0;
                        abstractC12005u2.f45546I2.removeCallbacks(abstractC12005u2.f45547J2);
                        boolean z9 = false;
                        abstractC12005u2.f45591y2 = 0;
                        Object objMo22260b = abstractC12005u2.getFloatingScrollableManager$material_release().f47190a.mo22260b();
                        View view = objMo22260b instanceof View ? (View) objMo22260b : null;
                        if (view != null && view.canScrollVertically(1)) {
                            z9 = true;
                        }
                        AbstractC11977g0.m21384t(abstractC12005u2, true, !z9, 22);
                        break;
                }
            }
        };
        this.f45552M2 = new Handler(Looper.getMainLooper());
        this.f45555P2 = new C11969c0(this);
        this.f45558R2 = -1;
        this.f45563V2 = new ViewTreeObserverOnPreDrawListenerC12008w(i12, abstractC12005u0);
        this.f45564W2 = new C10604v2(abstractC12005u0);
        this.f45565X2 = new C4716w(4, abstractC12005u0);
        AbstractC8939k.m18231a(context, attributeSet, i11, 0);
        int[] iArr = AbstractC3985a.f20725j;
        AbstractC8939k.m18232b(context, attributeSet, iArr, i11, 0, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        AbstractC6405j.m14277e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            this.f45592z2 = typedArrayObtainStyledAttributes.getBoolean(5, true);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            boolean z9 = typedArrayObtainStyledAttributes.getBoolean(6, false);
            this.f45538B2 = z9;
            if (z9) {
                AbstractC10659a.m20003d(this, "Skip Animation On ".concat(getClass().getSimpleName()));
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            this.f45539C2 = typedArrayObtainStyledAttributes.getBoolean(2, true);
            this.f45540D2 = true;
            AbstractC10659a.m20003d(this, "set expanded CanvasBlur: " + this.f45539C2 + ArcCommonLog.TAG_COMMA + getClass().getSimpleName());
            Iterator it = c12006v.getPrjBgViewList().iterator();
            while (it.hasNext()) {
                AbstractC12522mb.m22037h((C11994p) it.next(), Boolean.valueOf(this.f45539C2));
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f45583r2 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f45587u2 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        }
        if (this.f45587u2) {
            this.f45574i2.getPrjBgEndFirstView().m21402b(context);
            this.f45574i2.getPrjBgStartFirstView().m21402b(context);
            this.f45574i2.getPrjBgStartSecondView().m21402b(context);
        }
        if (typedArrayObtainStyledAttributes.getInt(3, 0) == 1) {
            InterfaceC11989m0.f45604a.getClass();
            this.f45555P2 = C11987l0.f45603b;
        }
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(4);
        ?? arrayList = C7339v.f30921a;
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
            if (resourceId == 0 || !AbstractC6405j.m14274b(getResources().getResourceTypeName(resourceId), "array")) {
                String string = typedArrayObtainStyledAttributes.getString(4);
                List listM21660O = string != null ? AbstractC12165o.m21660O(string, new char[]{'|'}) : null;
                if (listM21660O != null) {
                    arrayList = listM21660O;
                }
            } else {
                String[] stringArray = getResources().getStringArray(resourceId);
                AbstractC6405j.m14277e(stringArray, "getStringArray(...)");
                arrayList = AbstractC7329l.m15681O(stringArray);
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            for (String str : arrayList) {
                AbstractC6405j.m14275c(str);
                arrayList2.add(AbstractC12165o.m21669X(str).toString());
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        getOrCreateCapsuleSlotEngine().setFloatingSlotProvider(this.f45555P2);
        if (!arrayList.isEmpty()) {
            getOrCreateCapsuleSlotEngine().m21459z(arrayList);
            this.f45574i2.m21459z(arrayList);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.f45564W2, getAlpha());
        AbstractC6405j.m14277e(objectAnimatorOfFloat, "ofFloat(...)");
        this.f45568b = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(this.f45538B2 ? 0L : this.f45551M.f45507a);
        objectAnimatorOfFloat.setInterpolator(this.f45551M.f45508b);
        objectAnimatorOfFloat.addListener(this.f45565X2);
        ViewConfiguration.get(context).getScaledTouchSlop();
        AttributeSet attributeSet2 = this.f45567a;
        if ((attributeSet2 != null ? attributeSet2.getAttributeValue("http://schemas.android.com/apk/res/android", "clipChildren") : null) == null) {
            setClipChildren(false);
        }
        AttributeSet attributeSet3 = this.f45567a;
        if ((attributeSet3 != null ? attributeSet3.getAttributeValue("http://schemas.android.com/apk/res/android", "clipToPadding") : null) == null) {
            setClipToPadding(false);
        }
        this.f45566Y2 = new C12004u(abstractC12005u0, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static View m21380e(View view) {
        View blurTargetView;
        InterfaceC7031a interfaceC7031a = view instanceof InterfaceC7031a ? (InterfaceC7031a) view : null;
        return (interfaceC7031a == null || (blurTargetView = interfaceC7031a.getBlurTargetView()) == null) ? view : blurTargetView;
    }

    private final C12006v getOrCreateCapsuleSlotEngine() {
        C12006v c12006v = this.f45575j2;
        if (c12006v == null) {
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            c12006v = new C12006v(context, false);
            EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
            if (AbstractC11807m9.m21113a(enumC9711a)) {
                StringBuilder sb2 = new StringBuilder("[");
                StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "create capsule slot engine owner=");
                sbM19446l.append(AbstractC11819n9.m21124a(this));
                sb2.append(sbM19446l.toString());
                AbstractC10659a.m20000a(this, sb2.toString());
            }
            this.f45575j2 = c12006v;
            c12006v.setClipContentToBackground(this.f45576k2);
            c12006v.setApplyBlurToNewSlots(this.f45587u2);
            if (this.f45540D2) {
                c12006v.setExpandedCanvasBlurForNewSlots$material_release(Boolean.valueOf(this.f45539C2));
            }
            c12006v.setContextForNewSlots$material_release(null);
            c12006v.setSkipReferenceViewAnimation$material_release(getOwnsReferenceViewAnimation$material_release());
            c12006v.setSyncReferenceViewAppearWithPill$material_release(new C6078q0(19, this));
            c12006v.setAnimationConfig(this.f45551M);
            Integer num = this.f45588v2;
            if (num != null) {
                c12006v.setTintForSlots(num.intValue());
            }
            Integer num2 = this.f45589w2;
            if (num2 != null) {
                c12006v.setColorForSlots(num2.intValue());
            }
            Float f11 = this.f45590x2;
            if (f11 != null) {
                c12006v.setBackgroundRadiusForSlots(f11.floatValue());
            }
            c12006v.setAlpha(0.0f);
            super.addView(c12006v, -1, new ViewGroup.LayoutParams(-1, -2));
            c12006v.setTranslationZ(-1.0f);
        }
        return c12006v;
    }

    private final InterfaceC0322j0 getScrollable() {
        WeakReference weakReference = this.f45582q2;
        if (weakReference != null) {
            return (InterfaceC0322j0) weakReference.get();
        }
        return null;
    }

    private final InterfaceC0322j0 getScrollableView() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            return recyclerView;
        }
        NestedScrollView nestedScrollView = getNestedScrollView();
        return nestedScrollView != null ? nestedScrollView : getScrollable();
    }

    /* JADX INFO: renamed from: i */
    public static AppBarLayout m21381i(List list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) list.get(i11);
            if (view instanceof AppBarLayout) {
                return (AppBarLayout) view;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static boolean m21382n(View view) {
        if (view.getVisibility() == 0 && view.getAlpha() != 0.0f && (view instanceof InterfaceC7031a)) {
            return ((InterfaceC7031a) view).mo3746f();
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static void m21383r(AbstractC12005u0 abstractC12005u0) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("startFloatingItemBackgroundRectAnimation(animate=true) " + AbstractC11819n9.m21124a(abstractC12005u0));
            AbstractC10659a.m20000a(abstractC12005u0, sb2.toString());
        }
        if (!abstractC12005u0.f45537A2) {
            abstractC12005u0.f45574i2.m21440H(true);
            return;
        }
        C12006v c12006v = abstractC12005u0.f45575j2;
        if (c12006v != null) {
            if (c12006v.isLaidOut()) {
                c12006v.m21453s();
            } else {
                c12006v.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m21384t(AbstractC11977g0 abstractC11977g0, boolean z9, boolean z11, int i11) {
        boolean z12 = (i11 & 8) == 0;
        boolean z13 = abstractC11977g0.f45583r2;
        ObjectAnimator objectAnimator = abstractC11977g0.f45568b;
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("startViewAlphaAnimation show=" + z9 + " immediately=false force=false byScroll=" + z12 + " byVisibility=false alpha=" + abstractC11977g0.getAlpha() + " target=" + abstractC11977g0.f45569c + " running=" + objectAnimator.isRunning() + " enableScrollTransition=" + z13);
            AbstractC10659a.m20000a(abstractC11977g0, sb2.toString());
        }
        if (!z13) {
            if (!(z12 && z9) && z9) {
                return;
            }
            abstractC11977g0.m21397u(z9, z11);
            return;
        }
        if (!z9 || abstractC11977g0.getAlpha() == 0.0f || (objectAnimator.isRunning() && abstractC11977g0.f45569c == 0.0f)) {
            if (!z9 && objectAnimator.isRunning() && abstractC11977g0.f45569c == 0.0f) {
                if (0.94f == abstractC11977g0.f45544H) {
                    return;
                }
                abstractC11977g0.f45544H = 0.94f;
                SpringAnimation springAnimation = abstractC11977g0.f45571e;
                if (springAnimation == null) {
                    springAnimation = null;
                }
                if (springAnimation != null) {
                    springAnimation.m1242j(0.94f * 10000);
                    return;
                }
                return;
            }
            if (z9) {
                abstractC11977g0.f45548K2.removeCallbacks(abstractC11977g0.f45550L2);
            }
            AbstractC10659a.m20002c(abstractC11977g0, "StartViewAlphaAnimation show:" + z9 + " immediately:false");
            float f11 = z9 ? 1.0f : 0.0f;
            if (f11 == 1.0f) {
                abstractC11977g0.m21396s(0.94f, 1.0f);
            } else {
                abstractC11977g0.f45544H = 0.94f;
                abstractC11977g0.m21396s(1.0f, 0.94f);
            }
            long j11 = abstractC11977g0.f45551M.f45507a;
            if (abstractC11977g0.f45538B2) {
                j11 = 0;
            }
            objectAnimator.setDuration(j11);
            if (!objectAnimator.isRunning()) {
                objectAnimator.setFloatValues(abstractC11977g0.getAlpha(), f11);
                abstractC11977g0.f45569c = f11;
                objectAnimator.start();
                abstractC11977g0.m21397u(f11 == 1.0f, z11);
                return;
            }
            if (abstractC11977g0.f45569c == f11) {
                return;
            }
            abstractC11977g0.f45569c = f11;
            objectAnimator.end();
            objectAnimator.setFloatValues(abstractC11977g0.getAlpha(), f11);
            objectAnimator.start();
            abstractC11977g0.m21397u(f11 == 1.0f, z11);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m21385a(List list) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("addBlurInvalidateTargetViews(views=" + list + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f45579n2.put((View) it.next(), new Rect());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        m21387c();
        super.addView(view, i11, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m21386b(Context context) {
        if (context instanceof LifecycleOwner) {
            C11973e0 c11973e0 = this.f45543G2;
            if (c11973e0 != null) {
                ((LifecycleOwner) context).getLifecycle().mo1513b(c11973e0);
            }
            C11973e0 c11973e1 = new C11973e0(this);
            this.f45543G2 = c11973e1;
            ((LifecycleOwner) context).getLifecycle().mo1512a(c11973e1);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m21387c() {
        if (this.f45537A2) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        C12006v c12006v = this.f45574i2;
        if (indexOfChild(c12006v) != 0) {
            removeView(c12006v);
            super.addView(c12006v, 0, layoutParams);
        }
        m21385a(AbstractC7333p.m15780j(c12006v.getPrjBgEndFirstView(), c12006v.getPrjBgStartFirstView(), c12006v.getPrjBgStartSecondView()));
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo3711d();

    @Override // p297m.InterfaceC7031a
    /* JADX INFO: renamed from: f */
    public final boolean mo3746f() {
        Set setKeySet = this.f45579n2.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (obj instanceof InterfaceC7031a) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((InterfaceC7031a) it.next()).mo3746f()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m21388g(int i11) {
        RunnableC11965a0 runnableC11965a0 = this.f45547J2;
        Handler handler = this.f45546I2;
        if (i11 <= 0) {
            handler.removeCallbacks(runnableC11965a0);
            this.f45591y2 = 0;
            float alpha = getAlpha();
            boolean z9 = this.f45583r2;
            if (alpha != 1.0f || (!z9 && this.f45585s2)) {
                StringBuilder sb2 = new StringBuilder("checkAndRunHideTransition dy<=0, restoring visibility (shouldRestoreGoToTop=");
                sb2.append(!z9 && this.f45585s2);
                sb2.append(')');
                AbstractC10659a.m20000a(this, sb2.toString());
                m21384t(this, true, false, 22);
                return;
            }
            return;
        }
        if (getAlpha() == 1.0f) {
            this.f45591y2 += i11;
        }
        int i12 = this.f45591y2;
        int i13 = this.f45541E2;
        if (i12 > i13) {
            AbstractC10659a.m20000a(this, "checkAndRunHideTransition totalScrollY=" + this.f45591y2 + " > hideStartScrollRange=" + i13 + ", hiding");
            m21384t(this, false, false, 22);
            handler.removeCallbacks(runnableC11965a0);
            this.f45591y2 = 0;
        }
    }

    public final AppBarLayout getAppBarLayout$material_release() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        ViewParent parent = getParent();
        AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
        List listM800d = ((CoordinatorLayout) parent).m800d(this);
        AbstractC6405j.m14277e(listM800d, "getDependencies(...)");
        return m21381i(listM800d);
    }

    public final AttributeSet getAttrs() {
        return this.f45567a;
    }

    public AbstractC5299c getBehavior() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        return new FloatingGroupLayout$FloatingActionBehavior(context, this.f45567a);
    }

    public final boolean getBlockBlurInvalidateOnPreDraw() {
        return this.f45561U2;
    }

    public /* bridge */ /* synthetic */ View getBlurTargetView() {
        return null;
    }

    public final boolean getClipContentToBackground() {
        return this.f45576k2;
    }

    public final View getContentChild$material_release() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != this.f45574i2 && childAt != this.f45575j2) {
                return childAt;
            }
        }
        return null;
    }

    public final C11964a getCurrentAnimationConfig$material_release() {
        return this.f45551M;
    }

    @InterfaceC6854c
    public final InterfaceC11968c getFloatingAware() {
        InterfaceC11968c interfaceC11968c = this.f45554O2;
        return interfaceC11968c == null ? new C8056e(24, this) : interfaceC11968c;
    }

    public final C12760a getFloatingScrollableManager$material_release() {
        WeakHashMap weakHashMap = C12760a.f47184M;
        C12760a c12760aM21938c = AbstractC12418ge.m21938c(this, getScrollableView(), null);
        this.f45545H2 = c12760aM21938c;
        return c12760aM21938c;
    }

    public final InterfaceC11989m0 getFloatingSlotProvider() {
        InterfaceC11989m0 interfaceC11989m0 = this.f45555P2;
        if (interfaceC11989m0 != null) {
            return interfaceC11989m0;
        }
        InterfaceC11968c interfaceC11968c = this.f45554O2;
        C11970d c11970d = interfaceC11968c != null ? new C11970d(interfaceC11968c) : null;
        return c11970d != null ? c11970d : new C11969c0(this);
    }

    public String getLogTag() {
        return "FloatingGroupLayout";
    }

    public final Boolean getManageFadingEdgeBottomOffset() {
        return this.f45560T2;
    }

    public final Boolean getManageGoToTopOffset() {
        return this.f45559S2;
    }

    public final boolean getNeedUpdateProjectionBackgroundBounds$material_release() {
        return this.f45542F2;
    }

    public final NestedScrollView getNestedScrollView() {
        WeakReference weakReference = this.f45581p2;
        if (weakReference != null) {
            return (NestedScrollView) weakReference.get();
        }
        return null;
    }

    public final ViewTreeObserver.OnPreDrawListener getOnPreDrawListener() {
        return this.f45563V2;
    }

    public boolean getOwnsReferenceViewAnimation$material_release() {
        return false;
    }

    public /* bridge */ /* synthetic */ String getPrefix() {
        return "";
    }

    public final C12006v getProjectionView$material_release() {
        return this.f45574i2;
    }

    public final RecyclerView getRecyclerView() {
        WeakReference weakReference = this.f45580o2;
        if (weakReference != null) {
            return (RecyclerView) weakReference.get();
        }
        return null;
    }

    public final boolean getShowBackgroundAtFirst$material_release() {
        return this.f45592z2;
    }

    public final boolean getSkipAnimation$material_release() {
        return this.f45538B2;
    }

    public boolean getSkipSlotAnimationWhileBackgroundHidden$material_release() {
        return false;
    }

    public final boolean getStartBackgroundItemAnimationOnAnimEnd$material_release() {
        return this.f45549L;
    }

    public boolean getSyncReferenceViewAppearWithBackground$material_release() {
        return false;
    }

    public /* bridge */ /* synthetic */ String getVersion() {
        return "[sesl9-material:2.0.33]";
    }

    public final EnumC11979h0 getVisibleState() {
        if (this.f45568b.isRunning()) {
            float f11 = this.f45569c;
            if (f11 == 1.0f) {
                return EnumC11979h0.STATE_ANIMATING_TO_SHOW;
            }
            if (f11 == 0.0f) {
                return EnumC11979h0.STATE_ANIMATING_TO_HIDE;
            }
        } else {
            if (getAlpha() == 1.0f) {
                return EnumC11979h0.STATE_SHOW;
            }
            if (getAlpha() == 0.0f) {
                return EnumC11979h0.STATE_HIDE;
            }
        }
        AbstractC10659a.m20001b(this, "Invalid State on getVisibleState from:" + getAlpha() + " to:" + this.f45569c + " now:" + getAlpha());
        return EnumC11979h0.STATE_SHOW;
    }

    public final int getWindowInsetBottom() {
        return this.f45558R2;
    }

    public final boolean getWithAppBarLayout$material_release() {
        return this.f45573h2;
    }

    /* JADX INFO: renamed from: h */
    public final void m21389h() {
        C12760a c12760a;
        int i11;
        C12760a c12760a2 = this.f45545H2;
        C12004u c12004u = this.f45566Y2;
        if (c12760a2 != null) {
            c12760a2.mo15594c(c12004u);
        }
        WeakReference weakReference = this.f45580o2;
        RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
        ViewOnAttachStateChangeListenerC11975f0 viewOnAttachStateChangeListenerC11975f0 = this.f45556Q;
        if (viewOnAttachStateChangeListenerC11975f0 != null && recyclerView != null) {
            recyclerView.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC11975f0);
        }
        this.f45556Q = null;
        boolean z9 = this instanceof AbstractC12005u0;
        if (z9 && recyclerView != null && (i11 = recyclerView.f2677A3) != 0) {
            int i12 = i11 - 1;
            recyclerView.f2677A3 = i12;
            if (i12 == 0) {
                recyclerView.m1799Q0();
            }
        }
        WeakHashMap weakHashMap = C12760a.f47184M;
        AbstractC12418ge.m21936a(this, recyclerView);
        WeakReference weakReference2 = this.f45580o2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f45580o2 = null;
        WeakReference weakReference3 = this.f45581p2;
        NestedScrollView nestedScrollView = weakReference3 != null ? (NestedScrollView) weakReference3.get() : null;
        ViewOnAttachStateChangeListenerC11975f0 viewOnAttachStateChangeListenerC11975f1 = this.f45562V1;
        if (viewOnAttachStateChangeListenerC11975f1 != null && nestedScrollView != null) {
            nestedScrollView.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC11975f1);
        }
        this.f45562V1 = null;
        if (z9 && nestedScrollView != null) {
            nestedScrollView.seslUnregisterNestedScrollbarDrag();
        }
        AbstractC12418ge.m21936a(this, nestedScrollView);
        WeakReference weakReference4 = this.f45581p2;
        if (weakReference4 != null) {
            weakReference4.clear();
        }
        this.f45581p2 = null;
        AbstractC12418ge.m21936a(this, getScrollable());
        WeakReference weakReference5 = this.f45582q2;
        if (weakReference5 != null) {
            weakReference5.clear();
        }
        this.f45582q2 = null;
        if (!isAttachedToWindow() && (c12760a = this.f45545H2) != null) {
            c12760a.mo15594c(c12004u);
        }
        this.f45545H2 = null;
        this.f45586t2 = false;
    }

    /* JADX INFO: renamed from: j */
    public final void m21390j() {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_BLUR;
        boolean zM21113a = AbstractC11807m9.m21113a(enumC9711a);
        LinkedHashMap linkedHashMap = this.f45579n2;
        if (zM21113a) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "invalidateBlurTargetView targets=");
            sbM19446l.append(AbstractC7332o.m15727O(linkedHashMap.keySet(), null, null, null, new C10397c(16), 31));
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        for (View view : linkedHashMap.keySet()) {
            if (view.getAlpha() != 0.0f) {
                m21380e(view).invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m21391k() {
        C12006v c12006v;
        FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) this;
        if (floatingToolbarLayout.f45537A2) {
            if (floatingToolbarLayout.getAlpha() == 0.0f || (c12006v = floatingToolbarLayout.f45575j2) == null || c12006v.getAlpha() != 1.0f) {
                return;
            }
            Collection collectionValues = c12006v.f45752o2.values();
            AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
            Collection collection = collectionValues;
            if (collection.isEmpty()) {
                return;
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (((C12000s) it.next()).f45667a.getAlpha() == 1.0f) {
                }
            }
            return;
        }
        if (floatingToolbarLayout.getAlpha() == 0.0f || floatingToolbarLayout.getProjectionView$material_release().getAlpha() == 0.0f) {
            return;
        }
        for (View view : this.f45579n2.keySet()) {
            if (m21382n(view)) {
                m21380e(view).invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m21392l() {
        SpringAnimation springAnimation;
        return this.f45568b.isRunning() || ((springAnimation = this.f45571e) != null && springAnimation.f1767f);
    }

    /* JADX INFO: renamed from: m */
    public final void m21393m(View view) {
        AbstractC6405j.m14278f(view, "view");
        ArrayList arrayList = this.f45572f;
        SpringAnimation springAnimation = this.f45571e;
        if (springAnimation == null || !springAnimation.f1767f || arrayList == null) {
            float f11 = this.f45569c == 0.0f ? this.f45544H : 1.0f;
            view.setScaleX(f11);
            view.setScaleY(f11);
        } else {
            view.setScaleX(this.f45584s);
            view.setScaleY(this.f45584s);
            arrayList.add(view);
        }
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo3712o(AppBarLayout appBarLayout, int i11);

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC11807m9.m21115c();
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "onAttachedToWindow ");
            sbM19446l.append(AbstractC11819n9.m21124a(this));
            sbM19446l.append(" alpha=");
            sbM19446l.append(getAlpha());
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        AbstractC11807m9.m21115c();
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "onConfigurationChanged orientation=");
            sbM19446l.append(newConfig.orientation);
            sbM19446l.append(" uiMode=0x");
            sbM19446l.append(Integer.toHexString(newConfig.uiMode));
            sbM19446l.append(" size=");
            sbM19446l.append(newConfig.screenWidthDp);
            sbM19446l.append('x');
            sbM19446l.append(newConfig.screenHeightDp);
            sbM19446l.append("dp ");
            sbM19446l.append(AbstractC11819n9.m21124a(this));
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setContextForNewSlots$material_release(null);
        }
        Context context = getContext();
        this.f45574i2.m21456w(context);
        C12006v c12006v2 = this.f45575j2;
        if (c12006v2 != null) {
            c12006v2.m21456w(context);
        }
        Integer num = this.f45588v2;
        if (num != null) {
            setTintForFloatingBackground(num.intValue());
        }
        Integer num2 = this.f45589w2;
        if (num2 != null) {
            setColorForFloatingBackground(num2.intValue());
        }
        Float f11 = this.f45590x2;
        if (f11 != null) {
            setFloatingBackgroundRadius(f11.floatValue());
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C11973e0 c11973e0;
        AppBarLayout appBarLayout;
        ArrayList arrayList;
        AbstractC10659a.m20002c(this, "onDetachedFromWindow " + this);
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb2, "] ", "onDetachedFromWindow ");
            sbM19446l.append(AbstractC11819n9.m21124a(this));
            sbM19446l.append(" alpha=");
            sbM19446l.append(getAlpha());
            sb2.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        C12012z c12012z = this.f45578m2;
        if (c12012z != null && (appBarLayout = this.f45577l2) != null && (arrayList = appBarLayout.f6859H) != null) {
            arrayList.remove(c12012z);
        }
        this.f45578m2 = null;
        this.f45577l2 = null;
        m21389h();
        if ((getContext() instanceof LifecycleOwner) && (c11973e0 = this.f45543G2) != null) {
            Object context = getContext();
            AbstractC6405j.m14276d(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) context).getLifecycle().mo1513b(c11973e0);
        }
        this.f45543G2 = null;
        this.f45546I2.removeCallbacks(this.f45547J2);
        this.f45548K2.removeCallbacks(this.f45550L2);
        C12006v c12006v = this.f45574i2;
        Iterator it = c12006v.f45724Q.values().iterator();
        while (it.hasNext()) {
            ((Rect) it.next()).setEmpty();
        }
        ValueAnimator valueAnimator = c12006v.f45742d.f41475a.f41472d;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        c12006v.m21458y();
        this.f45552M2.removeCallbacksAndMessages(null);
        this.f45553N2 = false;
        setBlockBlurInvalidateOnPreDraw(false);
        getViewTreeObserver().removeOnPreDrawListener(this.f45563V2);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getVisibleState() != EnumC11979h0.STATE_SHOW) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [fa.n, xa.z] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        AppBarLayout appBarLayout;
        ArrayList arrayList;
        AppBarLayout appBarLayout$material_release = getAppBarLayout$material_release();
        if (appBarLayout$material_release != this.f45577l2) {
            AbstractC10659a.m20000a(this, "updateAppBarOffsetListener " + this.f45577l2 + " -> " + appBarLayout$material_release);
            C12012z c12012z = this.f45578m2;
            if (c12012z != null && (appBarLayout = this.f45577l2) != null && (arrayList = appBarLayout.f6859H) != null) {
                arrayList.remove(c12012z);
            }
            this.f45578m2 = null;
            this.f45577l2 = null;
            if (appBarLayout$material_release != 0) {
                ?? r1 = new InterfaceC4707n() { // from class: xa.z
                    @Override // p144fa.InterfaceC4707n
                    /* JADX INFO: renamed from: a */
                    public final void mo12182a(AppBarLayout appBarLayout2, int i15) {
                        AbstractC11977g0 abstractC11977g0 = this.f45783a;
                        if (i15 == 0 || abstractC11977g0.f45557Q2 != i15) {
                            abstractC11977g0.f45557Q2 = i15;
                            abstractC11977g0.mo3712o(appBarLayout2, i15);
                        }
                    }
                };
                appBarLayout$material_release.m3611a(r1);
                this.f45578m2 = r1;
                this.f45577l2 = appBarLayout$material_release;
            }
        }
        if (this.f45592z2 && !(getParent() instanceof CoordinatorLayout)) {
            m21395q(true, false);
        } else if (this instanceof FloatingToolbarLayout) {
            m21383r((AbstractC12005u0) this);
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (getChildCount() <= 1) {
            super.onMeasure(i11, i12);
            return;
        }
        View contentChild$material_release = getContentChild$material_release();
        if (contentChild$material_release == null) {
            super.onMeasure(i11, i12);
            return;
        }
        measureChild(contentChild$material_release, i11, i12);
        contentChild$material_release.getMeasuredWidth();
        getPaddingStart();
        getPaddingEnd();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + contentChild$material_release.getMeasuredHeight();
        View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824);
        setMeasuredDimension(i11, paddingBottom);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(contentChild$material_release.getMeasuredHeight(), 1073741824);
        C12006v c12006v = this.f45574i2;
        if (c12006v.getParent() == this) {
            c12006v.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        C12006v c12006v2 = this.f45575j2;
        if (c12006v2 != null) {
            c12006v2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z9) {
        C12006v c12006v;
        super.onVisibilityAggregated(z9);
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("onVisibilityAggregated isVisible=" + z9 + ' ' + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        if (!z9 || (c12006v = this.f45575j2) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = c12006v.f45752o2;
        EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_SLOT;
        if (AbstractC11807m9.m21113a(enumC9711a2)) {
            StringBuilder sb3 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a2, sb3, "] ", "requestImmediateRecomputeForExistingSlots ");
            sbM19446l.append(AbstractC11819n9.m21124a(c12006v));
            sbM19446l.append(" slotStates=");
            sbM19446l.append(linkedHashMap.keySet());
            sb3.append(sbM19446l.toString());
            AbstractC10659a.m20000a(c12006v, sb3.toString());
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        if (AbstractC11807m9.m21113a(enumC9711a2)) {
            StringBuilder sb4 = new StringBuilder("[");
            StringBuilder sbM19446l2 = AbstractC10177l0.m19446l(enumC9711a2, sb4, "] ", "requestImmediateRecomputeUntilNextDraw ");
            sbM19446l2.append(AbstractC11819n9.m21124a(c12006v));
            sbM19446l2.append(" alreadyRequested=");
            sbM19446l2.append(c12006v.f45707C2);
            sb4.append(sbM19446l2.toString());
            AbstractC10659a.m20000a(c12006v, sb4.toString());
        }
        if (c12006v.f45707C2) {
            return;
        }
        c12006v.f45707C2 = true;
        c12006v.getViewTreeObserver().addOnPreDrawListener(c12006v.f45708D2);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        AbstractC10659a.m20000a(this, "onWindowVisibilityChanged visibility=" + i11 + ' ' + this);
        ViewTreeObserverOnPreDrawListenerC12008w viewTreeObserverOnPreDrawListenerC12008w = this.f45563V2;
        if (i11 == 0) {
            setBlockBlurInvalidateOnPreDraw(false);
            getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC12008w);
            return;
        }
        setBlockBlurInvalidateOnPreDraw(true);
        this.f45552M2.removeCallbacksAndMessages(null);
        this.f45553N2 = false;
        getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC12008w);
        this.f45574i2.m21458y();
    }

    /* JADX INFO: renamed from: p */
    public final void m21394p(List views) {
        AbstractC6405j.m14278f(views, "views");
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("removeBlurInvalidateTargetViews(views=" + views + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        Iterator it = views.iterator();
        while (it.hasNext()) {
            this.f45579n2.remove((View) it.next());
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m21395q(boolean z9, boolean z11) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("showFloatingItemBackground show=" + z9 + " animate=" + z11 + " capsuleActive=" + this.f45537A2 + ' ' + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        if (!this.f45537A2) {
            C12006v c12006v = this.f45574i2;
            c12006v.m21440H(z11);
            c12006v.m21439G(z9 ? 1.0f : 0.0f, !z11);
            if (z9) {
                m21390j();
                return;
            }
            return;
        }
        C12006v c12006v2 = this.f45575j2;
        if (c12006v2 != null) {
            if (!z11 && z9 && !c12006v2.f45750m2) {
                EnumC9711a enumC9711a2 = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a2)) {
                    StringBuilder sb3 = new StringBuilder("[");
                    StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a2, sb3, "] ", "requestImmediateNextRecompute ");
                    sbM19446l.append(AbstractC11819n9.m21124a(c12006v2));
                    sbM19446l.append(" isShowRequested=");
                    sbM19446l.append(c12006v2.f45750m2);
                    sbM19446l.append(" slotStates=");
                    sbM19446l.append(c12006v2.f45752o2.keySet());
                    sbM19446l.append(" caller=");
                    StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                    AbstractC6405j.m14277e(stackTrace, "getStackTrace(...)");
                    sbM19446l.append(AbstractC7332o.m15727O(AbstractC7332o.m15755q0(AbstractC7329l.m15699p(1, stackTrace), 3), " < ", null, null, new C10397c(13), 30));
                    sb3.append(sbM19446l.toString());
                    AbstractC10659a.m20000a(c12006v2, sb3.toString());
                }
                c12006v2.f45706B2 = true;
            }
            if (c12006v2.isLaidOut()) {
                c12006v2.m21453s();
            } else {
                c12006v2.requestLayout();
            }
            c12006v2.m21442J(z9, !z11);
        }
        if (z9) {
            m21390j();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m21396s(float f11, float f12) {
        C12006v c12006v;
        List<View> slotBackgroundViews$material_release;
        InterfaceC11989m0 floatingSlotProvider = getFloatingSlotProvider();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C12006v c12006v2 = this.f45574i2;
        linkedHashSet.addAll(c12006v2.getPrjBgViewList());
        if (this.f45537A2 && (c12006v = this.f45575j2) != null && (slotBackgroundViews$material_release = c12006v.getSlotBackgroundViews$material_release()) != null) {
            linkedHashSet.addAll(slotBackgroundViews$material_release);
        }
        List listMo21378a = floatingSlotProvider.mo21378a();
        floatingSlotProvider.mo21379b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo21378a) {
            ((C11972e) obj).getClass();
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List listM21428k = C12006v.m21428k(((C11972e) it.next()).f45527b, false);
            if (listM21428k != null) {
                Iterator it2 = listM21428k.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add((View) it2.next());
                }
            }
        }
        List<View> listM15762v0 = AbstractC7332o.m15762v0(linkedHashSet);
        SpringAnimation springAnimation = this.f45571e;
        boolean z9 = springAnimation != null && springAnimation.f1767f;
        if (z9) {
            f11 = this.f45584s;
        }
        StringBuilder sbM172x = AbstractC0073a.m172x("startSpringScaleAnimationInternal ", "-> ", ", targetViews=", f11, f12);
        sbM172x.append(listM15762v0);
        AbstractC10659a.m20000a(this, sbM172x.toString());
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_VISIBILITY;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("scaleVI start " + f11 + " -> " + f12 + " wasRunning=" + z9 + " skipAnimation=" + this.f45538B2 + " targets=" + listM15762v0.size());
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        SpringAnimation springAnimation2 = this.f45571e;
        if (springAnimation2 != null) {
            springAnimation2.mo1236c();
        }
        if (this.f45538B2) {
            this.f45572f = null;
            this.f45584s = f12;
            for (View view : listM15762v0) {
                view.setScaleX(f12);
                view.setScaleY(f12);
            }
            if (this.f45549L) {
                c12006v2.m21440H(true);
                this.f45549L = false;
                return;
            }
            return;
        }
        this.f45584s = f11;
        ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(listM15762v0);
        this.f45572f = arrayListM15766x0;
        SpringAnimation springAnimation3 = new SpringAnimation(new C4946c(4));
        C7476g c7476g = new C7476g();
        c7476g.m16001a(0.65f);
        c7476g.m16002b(650.0f);
        float f13 = 10000;
        c7476g.f31288i = f12 * f13;
        springAnimation3.f1774u = c7476g;
        springAnimation3.m1240h(f11 * f13);
        int i11 = 1;
        springAnimation3.m1235b(new C0200l(i11, this, arrayListM15766x0));
        springAnimation3.m1234a(new C6581b0(i11, this));
        springAnimation3.m1243k();
        this.f45571e = springAnimation3;
    }

    public void setAnimationConfig(C11964a config) {
        AbstractC6405j.m14278f(config, "config");
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setAnimationConfig(config=" + config + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        this.f45551M = config;
        this.f45574i2.setAnimationConfig(config);
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setAnimationConfig(config);
        }
    }

    public final void setBlockBlurInvalidateOnPreDraw(boolean z9) {
        if (this.f45561U2 != z9) {
            AbstractC10659a.m20000a(this, "set blockBlurInvalidate=" + z9 + ' ' + this);
            this.f45561U2 = z9;
        }
    }

    @Override // p297m.InterfaceC7031a
    public void setBlurMode(int i11) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_BLUR;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setBlurMode mode=" + i11 + ' ' + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        Set setKeySet = this.f45579n2.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (obj instanceof InterfaceC7031a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC7031a) it.next()).setBlurMode(i11);
        }
    }

    public final void setCapsuleEngineActive$material_release(boolean z9) {
        this.f45537A2 = z9;
    }

    public final void setClipContentToBackground(boolean z9) {
        this.f45576k2 = z9;
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setClipContentToBackground(z9);
        }
    }

    public final void setColorForFloatingBackground(int i11) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setColorForFloatingBackground(color=" + i11 + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        this.f45589w2 = Integer.valueOf(i11);
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setColorForSlots(i11);
        }
        if (this.f45537A2) {
            return;
        }
        C12006v c12006v2 = this.f45574i2;
        Drawable background = c12006v2.getPrjBgEndFirstView().getBackground();
        Drawable drawableMutate = background != null ? background.mutate() : null;
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(ColorStateList.valueOf(i11));
        }
        Drawable background2 = c12006v2.getPrjBgStartFirstView().getBackground();
        Drawable drawableMutate2 = background2 != null ? background2.mutate() : null;
        GradientDrawable gradientDrawable2 = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
        if (gradientDrawable2 != null) {
            gradientDrawable2.setColor(ColorStateList.valueOf(i11));
        }
        Drawable background3 = c12006v2.getPrjBgStartSecondView().getBackground();
        Drawable drawableMutate3 = background3 != null ? background3.mutate() : null;
        GradientDrawable gradientDrawable3 = drawableMutate3 instanceof GradientDrawable ? (GradientDrawable) drawableMutate3 : null;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setColor(ColorStateList.valueOf(i11));
        }
    }

    public final void setCustomPadding(Rect rect) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setCustomPadding(paddingRect=" + rect + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
    }

    public void setElevationForFloatingBackground(Float f11) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setElevationForFloatingBackground(elevation=" + f11 + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        if (!this.f45537A2) {
            this.f45574i2.setElevation(f11);
            return;
        }
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setElevationForSlots(f11 != null ? f11.floatValue() : getResources().getDimension(R.dimen.sesl_floating_toolbar_projection_background_elevation));
        }
    }

    public final void setExpandedCanvasBlurEnabled(boolean z9) {
        this.f45539C2 = z9;
        this.f45540D2 = true;
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setExpandedCanvasBlurForNewSlots$material_release(Boolean.valueOf(z9));
        }
        AbstractC10659a.m20003d(this, "new set expandedCanvasBlurEnabled " + z9 + ' ' + getClass().getSimpleName());
        Iterator it = this.f45579n2.keySet().iterator();
        while (it.hasNext()) {
            AbstractC12522mb.m22037h(m21380e((View) it.next()), Boolean.valueOf(this.f45539C2));
        }
    }

    @InterfaceC6854c
    public void setFloatingAware(InterfaceC11968c interfaceC11968c) {
        boolean z9;
        StringBuilder sb2 = new StringBuilder("setFloatingAware floatingAware=");
        sb2.append(interfaceC11968c != null);
        sb2.append(' ');
        sb2.append(getClass().getSimpleName());
        AbstractC10659a.m20002c(this, sb2.toString());
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb3 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb3, "] ", "setFloatingAware floatingAware=");
            sbM19446l.append(interfaceC11968c != null ? interfaceC11968c.getClass().getSimpleName() : null);
            sbM19446l.append(' ');
            sbM19446l.append(AbstractC11819n9.m21124a(this));
            sb3.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb3.toString());
        }
        if (interfaceC11968c == null) {
            interfaceC11968c = new C8056e(24, this);
        }
        this.f45554O2 = interfaceC11968c;
        this.f45555P2 = null;
        C12006v c12006v = this.f45574i2;
        if (c12006v.getParent() != null) {
            return;
        }
        if (this.f45537A2) {
            C12006v c12006v2 = this.f45575j2;
            z9 = c12006v2 != null ? c12006v2.f45750m2 : false;
        } else {
            z9 = c12006v.f45750m2;
        }
        C12006v c12006v3 = this.f45575j2;
        if (c12006v3 != null) {
            c12006v3.setVisibility(8);
        }
        this.f45537A2 = false;
        m21387c();
        m21395q(z9, false);
    }

    public final void setFloatingBackgroundRadius(float f11) {
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setFloatingBackgroundRadius(radius=" + f11 + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        this.f45590x2 = Float.valueOf(f11);
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setBackgroundRadiusForSlots(f11);
        }
        if (this.f45537A2) {
            return;
        }
        for (C11994p c11994p : this.f45574i2.getPrjBgViewList()) {
            if (c11994p.getBackground() instanceof GradientDrawable) {
                Drawable background = c11994p.getBackground();
                AbstractC6405j.m14276d(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) background).setCornerRadius(f11);
            }
            Drawable foreground = c11994p.getForeground();
            SeslStrokeDrawable seslStrokeDrawable = foreground instanceof SeslStrokeDrawable ? (SeslStrokeDrawable) foreground : null;
            if (seslStrokeDrawable != null) {
                seslStrokeDrawable.m838p(f11);
            }
        }
    }

    public final void setFloatingCapsuleSlotProvider(InterfaceC11989m0 interfaceC11989m0) {
        Boolean boolValueOf;
        boolean z9;
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setFloatingCapsuleSlotProvider(provider=" + interfaceC11989m0 + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        boolean z11 = this.f45537A2;
        C12006v c12006v = this.f45574i2;
        if (z11) {
            boolValueOf = null;
        } else {
            if (z11) {
                C12006v c12006v2 = this.f45575j2;
                z9 = c12006v2 != null ? c12006v2.f45750m2 : false;
            } else {
                z9 = c12006v.f45750m2;
            }
            boolValueOf = Boolean.valueOf(z9);
        }
        C12006v orCreateCapsuleSlotEngine = getOrCreateCapsuleSlotEngine();
        orCreateCapsuleSlotEngine.setVisibility(0);
        orCreateCapsuleSlotEngine.setFloatingSlotProvider(interfaceC11989m0);
        if (!this.f45537A2) {
            AbstractC10659a.m20002c(this, "setFloatingCapsuleSlotProvider switching from legacy projectionView to dynamic capsule slot engine, this=" + hashCode());
            this.f45537A2 = true;
            removeView(c12006v);
            m21394p(c12006v.getPrjBgViewList());
        }
        if (boolValueOf != null) {
            m21395q(boolValueOf.booleanValue(), false);
        }
    }

    public final void setFloatingScrollableAdapter(InterfaceC13073d floatingScrollableAdapter) {
        C12760a c12760aM21938c;
        AbstractC6405j.m14278f(floatingScrollableAdapter, "floatingScrollableAdapter");
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setFloatingScrollableAdapter(floatingScrollableAdapter=" + floatingScrollableAdapter + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        m21389h();
        if (floatingScrollableAdapter.mo22260b() == null) {
            AbstractC10659a.m20003d(this, "setFloatingScrollableAdapter fail(getFloatingScrollable return null), scrollableAdapter=" + floatingScrollableAdapter);
            return;
        }
        WeakHashMap weakHashMap = C12760a.f47184M;
        if (floatingScrollableAdapter.mo22260b() == null) {
            Log.w("FloatingScrollManager", "getInstance fail. using default (adapter scrollable is null), scrollableAdapter=" + floatingScrollableAdapter);
            synchronized (C12760a.f47187Y) {
                c12760aM21938c = AbstractC12418ge.m21937b(this);
            }
        } else {
            c12760aM21938c = AbstractC12418ge.m21938c(this, floatingScrollableAdapter.mo22260b(), floatingScrollableAdapter);
        }
        this.f45545H2 = c12760aM21938c;
        this.f45582q2 = new WeakReference(floatingScrollableAdapter.mo22260b());
        c12760aM21938c.mo15595d(this.f45566Y2);
        mo3711d();
    }

    public void setFloatingSlotProvider(InterfaceC11989m0 interfaceC11989m0) {
        StringBuilder sb2 = new StringBuilder("setFloatingSlotProvider provider=");
        sb2.append(interfaceC11989m0 != null);
        sb2.append(' ');
        sb2.append(getClass().getSimpleName());
        AbstractC10659a.m20002c(this, sb2.toString());
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_LAYOUT;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb3 = new StringBuilder("[");
            StringBuilder sbM19446l = AbstractC10177l0.m19446l(enumC9711a, sb3, "] ", "setFloatingSlotProvider provider=");
            sbM19446l.append(interfaceC11989m0 != null ? interfaceC11989m0.getClass().getSimpleName() : null);
            sbM19446l.append(' ');
            sbM19446l.append(AbstractC11819n9.m21124a(this));
            sb3.append(sbM19446l.toString());
            AbstractC10659a.m20000a(this, sb3.toString());
        }
        if (interfaceC11989m0 == null) {
            interfaceC11989m0 = new C11969c0(this);
        }
        this.f45555P2 = interfaceC11989m0;
        this.f45554O2 = null;
        setFloatingCapsuleSlotProvider(interfaceC11989m0);
    }

    public final void setLayoutAlphaAnimationListener$material_release(InterfaceC11971d0 interfaceC11971d0) {
    }

    public final void setManageFadingEdgeBottomOffset(Boolean bool) {
        this.f45560T2 = bool;
    }

    public final void setManageGoToTopOffset(Boolean bool) {
        this.f45559S2 = bool;
    }

    public final void setNeedUpdateProjectionBackgroundBounds$material_release(boolean z9) {
        this.f45542F2 = z9;
    }

    public void setNestedScrollView(NestedScrollView nestedScrollView) {
        AbstractC6405j.m14278f(nestedScrollView, "nestedScrollView");
        AbstractC10659a.m20002c(this, "setNestedScrollView isSame=" + nestedScrollView.equals(getNestedScrollView()) + ", nestedScrollView=" + nestedScrollView + '(' + nestedScrollView.hashCode() + ')');
        if (nestedScrollView.equals(getNestedScrollView())) {
            return;
        }
        m21389h();
        this.f45581p2 = new WeakReference(nestedScrollView);
        if (this instanceof AbstractC12005u0) {
            nestedScrollView.seslRegisterNestedScrollbarDrag();
        }
        C12760a floatingScrollableManager$material_release = getFloatingScrollableManager$material_release();
        floatingScrollableManager$material_release.m22264h(nestedScrollView);
        floatingScrollableManager$material_release.mo15595d(this.f45566Y2);
        mo3711d();
        if (this.f45562V1 == null) {
            this.f45562V1 = new ViewOnAttachStateChangeListenerC11975f0(this, 0);
        }
        ViewOnAttachStateChangeListenerC11975f0 viewOnAttachStateChangeListenerC11975f0 = this.f45562V1;
        if (viewOnAttachStateChangeListenerC11975f0 != null) {
            nestedScrollView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC11975f0);
        }
        Context context = nestedScrollView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        m21386b(context);
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        AbstractC6405j.m14278f(recyclerView, "recyclerView");
        AbstractC10659a.m20002c(this, "setRecyclerView isSame=" + recyclerView.equals(getRecyclerView()) + ", recyclerView=" + recyclerView + '(' + recyclerView.hashCode() + ')');
        if (recyclerView.equals(getRecyclerView())) {
            return;
        }
        m21389h();
        this.f45580o2 = new WeakReference(recyclerView);
        if (this instanceof AbstractC12005u0) {
            recyclerView.f2677A3++;
        }
        C12760a floatingScrollableManager$material_release = getFloatingScrollableManager$material_release();
        floatingScrollableManager$material_release.m22264h(recyclerView);
        floatingScrollableManager$material_release.mo15595d(this.f45566Y2);
        mo3711d();
        if (this.f45556Q == null) {
            this.f45556Q = new ViewOnAttachStateChangeListenerC11975f0(this, 1);
        }
        ViewOnAttachStateChangeListenerC11975f0 viewOnAttachStateChangeListenerC11975f0 = this.f45556Q;
        if (viewOnAttachStateChangeListenerC11975f0 != null) {
            recyclerView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC11975f0);
        }
        Context context = recyclerView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        m21386b(context);
    }

    public final void setShowBackgroundAtFirst$material_release(boolean z9) {
        this.f45592z2 = z9;
    }

    public final void setSkipAnimation(boolean z9) {
        this.f45538B2 = z9;
        AbstractC10659a.m20003d(this, "new set skipAnimation " + z9 + ' ' + getClass().getSimpleName());
    }

    public final void setSkipAnimation$material_release(boolean z9) {
        this.f45538B2 = z9;
    }

    public final void setStartBackgroundItemAnimationOnAnimEnd$material_release(boolean z9) {
        this.f45549L = z9;
    }

    public final void setTintForFloatingBackground(int i11) {
        Drawable drawableMutate;
        Drawable drawableMutate2;
        Drawable drawableMutate3;
        EnumC9711a enumC9711a = EnumC9711a.FLOATING_API;
        if (AbstractC11807m9.m21113a(enumC9711a)) {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(enumC9711a.m18994b());
            sb2.append("] ");
            sb2.append("setTintForFloatingBackground(tintColor=" + i11 + ") " + AbstractC11819n9.m21124a(this));
            AbstractC10659a.m20000a(this, sb2.toString());
        }
        this.f45588v2 = Integer.valueOf(i11);
        C12006v c12006v = this.f45575j2;
        if (c12006v != null) {
            c12006v.setTintForSlots(i11);
        }
        if (this.f45537A2) {
            return;
        }
        C12006v c12006v2 = this.f45574i2;
        Drawable background = c12006v2.getPrjBgEndFirstView().getBackground();
        if (background != null && (drawableMutate3 = background.mutate()) != null) {
            drawableMutate3.setTint(i11);
        }
        Drawable background2 = c12006v2.getPrjBgStartFirstView().getBackground();
        if (background2 != null && (drawableMutate2 = background2.mutate()) != null) {
            drawableMutate2.setTint(i11);
        }
        Drawable background3 = c12006v2.getPrjBgStartSecondView().getBackground();
        if (background3 == null || (drawableMutate = background3.mutate()) == null) {
            return;
        }
        drawableMutate.setTint(i11);
    }

    public final void setWindowBottomInset(int i11) {
        StringBuilder sb2 = new StringBuilder("setWindowBottomInset ");
        AbstractC6317a.m14178v(sb2, this.f45558R2, " -> ", i11, ", this=");
        sb2.append(hashCode());
        AbstractC10659a.m20002c(this, sb2.toString());
        this.f45558R2 = i11;
        getFloatingScrollableManager$material_release().m22267k(i11);
    }

    public final void setWindowInsetBottom(int i11) {
        this.f45558R2 = i11;
    }

    public final void setWithAppBarLayout$material_release(boolean z9) {
        this.f45573h2 = z9;
    }

    /* JADX INFO: renamed from: u */
    public final void m21397u(boolean z9, boolean z11) {
        C12760a floatingScrollableManager$material_release = getFloatingScrollableManager$material_release();
        boolean z12 = !z9;
        this.f45585s2 = z12;
        floatingScrollableManager$material_release.getClass();
        AbstractC10659a.m20000a(floatingScrollableManager$material_release, "setGoToTopSuppressed suppressed=" + z12);
        InterfaceC0322j0 interfaceC0322j0Mo22260b = floatingScrollableManager$material_release.f47190a.mo22260b();
        if (interfaceC0322j0Mo22260b != null) {
            interfaceC0322j0Mo22260b.seslSetGoToTopSuppressed(z12);
        }
        if (z11) {
            if (!z9) {
                StringBuilder sb2 = new StringBuilder("hideGoToTop scrollable=");
                InterfaceC0322j0 interfaceC0322j0Mo22260b2 = floatingScrollableManager$material_release.f47190a.mo22260b();
                sb2.append(interfaceC0322j0Mo22260b2 != null ? interfaceC0322j0Mo22260b2.hashCode() : 0);
                AbstractC10659a.m20000a(floatingScrollableManager$material_release, sb2.toString());
                InterfaceC0322j0 interfaceC0322j0Mo22260b3 = floatingScrollableManager$material_release.f47190a.mo22260b();
                if (interfaceC0322j0Mo22260b3 != null) {
                    interfaceC0322j0Mo22260b3.seslHideGoToTop();
                    return;
                }
                return;
            }
            StringBuilder sb3 = new StringBuilder("showGoToTop scrollable=");
            InterfaceC0322j0 interfaceC0322j0Mo22260b4 = floatingScrollableManager$material_release.f47190a.mo22260b();
            sb3.append(interfaceC0322j0Mo22260b4 != null ? interfaceC0322j0Mo22260b4.hashCode() : 0);
            AbstractC10659a.m20000a(floatingScrollableManager$material_release, sb3.toString());
            InterfaceC0322j0 interfaceC0322j0Mo22260b5 = floatingScrollableManager$material_release.f47190a.mo22260b();
            if (interfaceC0322j0Mo22260b5 != null) {
                interfaceC0322j0Mo22260b5.seslShowGoToTop();
            }
            Object objMo22260b = floatingScrollableManager$material_release.f47190a.mo22260b();
            View view = objMo22260b instanceof View ? (View) objMo22260b : null;
            if (view != null) {
                view.invalidate();
            }
        }
    }
}
