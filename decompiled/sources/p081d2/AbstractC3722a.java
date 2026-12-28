package p081d2;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.C0468m0;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0548l0;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.smartcapture.R;
import cy.AbstractC3584e;
import cy.C3583d;
import java.lang.ref.WeakReference;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.C6415t;
import lu.C6866o;
import p003a2.C0056t;
import p021ay.AbstractC0878d0;
import p021ay.C0932v0;
import p024b1.C0972b;
import p042c2.C1448m0;
import p042c2.InterfaceC1464r1;
import p135f1.C4508a;
import p135f1.InterfaceC4521n;
import p203hy.C5518c;
import p405qu.C8703g;
import p450t0.AbstractC9669q;
import p450t0.C9653k1;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.EnumC9644h1;
import p450t0.InterfaceC9667p0;
import p474u9.AbstractC10141h8;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: d2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3722a extends ViewGroup {

    /* JADX INFO: renamed from: H */
    public boolean f19903H;

    /* JADX INFO: renamed from: a */
    public WeakReference f19904a;

    /* JADX INFO: renamed from: b */
    public IBinder f19905b;

    /* JADX INFO: renamed from: c */
    public C3797s2 f19906c;

    /* JADX INFO: renamed from: d */
    public AbstractC9669q f19907d;

    /* JADX INFO: renamed from: e */
    public C1448m0 f19908e;

    /* JADX INFO: renamed from: f */
    public boolean f19909f;

    /* JADX INFO: renamed from: s */
    public boolean f19910s;

    public AbstractC3722a(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        ViewOnAttachStateChangeListenerC3802u viewOnAttachStateChangeListenerC3802u = new ViewOnAttachStateChangeListenerC3802u(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC3802u);
        C3814x1 c3814x1 = new C3814x1(this);
        AbstractC10141h8.m19388b(this).f22457a.add(c3814x1);
        this.f19908e = new C1448m0(this, viewOnAttachStateChangeListenerC3802u, c3814x1, 3);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC9669q abstractC9669q) {
        if (this.f19907d != abstractC9669q) {
            this.f19907d = abstractC9669q;
            if (abstractC9669q != null) {
                this.f19904a = null;
            }
            C3797s2 c3797s2 = this.f19906c;
            if (c3797s2 != null) {
                c3797s2.m11150a();
                this.f19906c = null;
                if (isAttachedToWindow()) {
                    m11010d();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f19905b != iBinder) {
            this.f19905b = iBinder;
            this.f19904a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo11007a(C9663o c9663o, int i11);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        m11008b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        m11008b();
        return super.addViewInLayout(view, i11, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m11008b() {
        if (this.f19910s) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    /* JADX INFO: renamed from: c */
    public final void m11009c() {
        C3797s2 c3797s2 = this.f19906c;
        if (c3797s2 != null) {
            c3797s2.m11150a();
        }
        this.f19906c = null;
        requestLayout();
    }

    /* JADX INFO: renamed from: d */
    public final void m11010d() {
        if (this.f19906c == null) {
            try {
                this.f19910s = true;
                this.f19906c = AbstractC3805u2.m11160a(this, m11013g(), new C0972b(new C0056t(5, this), -656146368, true));
            } finally {
                this.f19910s = false;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo11011e(int i11, int i12, int i13, int i14, boolean z9) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i13 - i11) - getPaddingRight(), (i14 - i12) - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo11012f(int i11, int i12) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i11, i12);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i11)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i12) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i12)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC9669q m11013g() {
        C9653k1 c9653k1;
        CoroutineContext coroutineContext;
        C3807v0 c3807v0;
        AbstractC9669q abstractC9669qM11117b = this.f19907d;
        if (abstractC9669qM11117b == null) {
            abstractC9669qM11117b = AbstractC3785p2.m11117b(this);
            if (abstractC9669qM11117b == null) {
                for (ViewParent parent = getParent(); abstractC9669qM11117b == null && (parent instanceof View); parent = parent.getParent()) {
                    abstractC9669qM11117b = AbstractC3785p2.m11117b((View) parent);
                }
            }
            boolean z9 = false;
            if (abstractC9669qM11117b != null) {
                AbstractC9669q abstractC9669q = (!(abstractC9669qM11117b instanceof C9653k1) || ((EnumC9644h1) ((C9653k1) abstractC9669qM11117b).f39854r.getValue()).compareTo(EnumC9644h1.ShuttingDown) > 0) ? abstractC9669qM11117b : null;
                if (abstractC9669q != null) {
                    this.f19904a = new WeakReference(abstractC9669q);
                }
            } else {
                abstractC9669qM11117b = null;
            }
            if (abstractC9669qM11117b == null) {
                WeakReference weakReference = this.f19904a;
                if (weakReference == null || (abstractC9669qM11117b = (AbstractC9669q) weakReference.get()) == null || ((abstractC9669qM11117b instanceof C9653k1) && ((EnumC9644h1) ((C9653k1) abstractC9669qM11117b).f39854r.getValue()).compareTo(EnumC9644h1.ShuttingDown) <= 0)) {
                    abstractC9669qM11117b = null;
                }
                if (abstractC9669qM11117b == null) {
                    if (!isAttachedToWindow()) {
                        AbstractC12687ve.m22203b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                        throw null;
                    }
                    View view = this;
                    Object parent2 = getParent();
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC9669q abstractC9669qM11117b2 = AbstractC3785p2.m11117b(view);
                    if (abstractC9669qM11117b2 == null) {
                        ((C3757i2) AbstractC3761j2.f20047a.get()).getClass();
                        CoroutineContext coroutineContext2 = C8703g.f36530a;
                        C6866o c6866o = C3799t0.f20267Y;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            coroutineContext = (CoroutineContext) C3799t0.f20267Y.getValue();
                        } else {
                            coroutineContext = (CoroutineContext) C3799t0.f20268Z.get();
                            if (coroutineContext == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        CoroutineContext coroutineContextMo2091j = coroutineContext.mo2091j(coroutineContext2);
                        InterfaceC9667p0 interfaceC9667p0 = (InterfaceC9667p0) coroutineContextMo2091j.mo2090U(C9664o0.f39920b);
                        if (interfaceC9667p0 != null) {
                            c3807v0 = new C3807v0(interfaceC9667p0);
                            C0468m0 c0468m0 = (C0468m0) c3807v0.f20292c;
                            synchronized (c0468m0.f1981c) {
                                c0468m0.f1980b = false;
                            }
                        } else {
                            c3807v0 = null;
                        }
                        C6415t c6415t = new C6415t();
                        CoroutineContext c3772m1 = (InterfaceC4521n) coroutineContextMo2091j.mo2090U(C4508a.f22147V1);
                        if (c3772m1 == null) {
                            c3772m1 = new C3772m1();
                            c6415t.f28155a = c3772m1;
                        }
                        if (c3807v0 != null) {
                            coroutineContext2 = c3807v0;
                        }
                        CoroutineContext coroutineContextMo2091j2 = coroutineContextMo2091j.mo2091j(coroutineContext2).mo2091j(c3772m1);
                        c9653k1 = new C9653k1(coroutineContextMo2091j2);
                        synchronized (c9653k1.f39838b) {
                            c9653k1.f39853q = true;
                        }
                        C5518c c5518cM2361c = AbstractC0878d0.m2361c(coroutineContextMo2091j2);
                        LifecycleOwner lifecycleOwnerM1520e = AbstractC0568v0.m1520e(view);
                        AbstractC0557q lifecycle = lifecycleOwnerM1520e != null ? lifecycleOwnerM1520e.getLifecycle() : null;
                        if (lifecycle == null) {
                            AbstractC12687ve.m22204c("ViewTreeLifecycleOwner not found from " + view);
                            throw null;
                        }
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3765k2(view, c9653k1));
                        lifecycle.mo1512a(new C3777n2(c5518cM2361c, c3807v0, c9653k1, c6415t, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, c9653k1);
                        C0932v0 c0932v0 = C0932v0.f3988a;
                        Handler handler = view.getHandler();
                        int i11 = AbstractC3584e.f19416a;
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3802u(2, AbstractC0878d0.m2345C(c0932v0, new C3583d(handler, "windowRecomposer cleanup", false).f19415f, null, new C0548l0(c9653k1, view, z9 ? 1 : 0, 10), 2)));
                    } else {
                        if (!(abstractC9669qM11117b2 instanceof C9653k1)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        c9653k1 = (C9653k1) abstractC9669qM11117b2;
                    }
                    C9653k1 c9653k2 = ((EnumC9644h1) c9653k1.f39854r.getValue()).compareTo(EnumC9644h1.ShuttingDown) > 0 ? c9653k1 : null;
                    if (c9653k2 != null) {
                        this.f19904a = new WeakReference(c9653k2);
                    }
                    return c9653k1;
                }
            }
        }
        return abstractC9669qM11117b;
    }

    public final boolean getHasComposition() {
        return this.f19906c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f19909f;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f19903H || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            m11010d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        mo11011e(i11, i12, i13, i14, z9);
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        m11010d();
        mo11012f(i11, i12);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i11);
    }

    public final void setParentCompositionContext(AbstractC9669q abstractC9669q) {
        setParentContext(abstractC9669q);
    }

    public final void setShowLayoutBounds(boolean z9) {
        this.f19909f = z9;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C3790r) ((InterfaceC1464r1) childAt)).setShowLayoutBounds(z9);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z9) {
        super.setTransitionGroup(z9);
        this.f19903H = true;
    }

    public final void setViewCompositionStrategy(InterfaceC3817y1 interfaceC3817y1) {
        C1448m0 c1448m0 = this.f19908e;
        if (c1448m0 != null) {
            c1448m0.invoke();
        }
        ((AbstractC3763k0) interfaceC3817y1).getClass();
        ViewOnAttachStateChangeListenerC3802u viewOnAttachStateChangeListenerC3802u = new ViewOnAttachStateChangeListenerC3802u(1, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC3802u);
        C3814x1 c3814x1 = new C3814x1(this);
        AbstractC10141h8.m19388b(this).f22457a.add(c3814x1);
        this.f19908e = new C1448m0(this, viewOnAttachStateChangeListenerC3802u, c3814x1, 3);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11) {
        m11008b();
        super.addView(view, i11);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i11, ViewGroup.LayoutParams layoutParams, boolean z9) {
        m11008b();
        return super.addViewInLayout(view, i11, layoutParams, z9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11, int i12) {
        m11008b();
        super.addView(view, i11, i12);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m11008b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        m11008b();
        super.addView(view, i11, layoutParams);
    }
}
