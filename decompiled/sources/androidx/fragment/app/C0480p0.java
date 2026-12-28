package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p441s4.AbstractC9408a;

/* JADX INFO: renamed from: androidx.fragment.app.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0480p0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ArrayList f2033a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f2034b;

    /* JADX INFO: renamed from: c */
    public View.OnApplyWindowInsetsListener f2035c;

    /* JADX INFO: renamed from: d */
    public boolean f2036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0480p0(Context context, AttributeSet attrs, AbstractC0441f1 abstractC0441f1) {
        View view;
        super(context, attrs);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(attrs, "attrs");
        this.f2033a = new ArrayList();
        this.f2034b = new ArrayList();
        this.f2036d = true;
        String classAttribute = attrs.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, AbstractC9408a.f38763b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id2 = getId();
        Fragment fragmentM1281B = abstractC0441f1.m1281B(id2);
        if (classAttribute != null && fragmentM1281B == null) {
            if (id2 == -1) {
                throw new IllegalStateException(AbstractC2834b.m8493j("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            C0512y0 c0512y0M1285G = abstractC0441f1.m1285G();
            context.getClassLoader();
            Fragment fragmentM1472a = c0512y0M1285G.m1472a(classAttribute);
            AbstractC6405j.m14277e(fragmentM1472a, "instantiate(...)");
            fragmentM1472a.mFragmentId = id2;
            fragmentM1472a.mContainerId = id2;
            fragmentM1472a.mTag = string;
            fragmentM1472a.mFragmentManager = abstractC0441f1;
            fragmentM1472a.mHost = abstractC0441f1.f1892w;
            fragmentM1472a.onInflate(context, attrs, (Bundle) null);
            C0419a c0419a = new C0419a(abstractC0441f1);
            c0419a.f1792p = true;
            fragmentM1472a.mContainer = this;
            fragmentM1472a.mInDynamicContainer = true;
            c0419a.m1255g(getId(), fragmentM1472a, string, 1);
            if (c0419a.f1783g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c0419a.f1784h = false;
            AbstractC0441f1 abstractC0441f2 = c0419a.f1794r;
            if (abstractC0441f2.f1892w != null && !abstractC0441f2.f1863J) {
                abstractC0441f2.m1330y(true);
                C0419a c0419a2 = abstractC0441f2.f1877h;
                if (c0419a2 != null) {
                    c0419a2.f1795s = false;
                    c0419a2.m1252d();
                    if (AbstractC0441f1.m1276J(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + abstractC0441f2.f1877h + " as part of execSingleAction for action " + c0419a);
                    }
                    abstractC0441f2.f1877h.m1254f(false, false);
                    abstractC0441f2.f1877h.mo1249a(abstractC0441f2.f1865L, abstractC0441f2.f1866M);
                    Iterator it = abstractC0441f2.f1877h.f1777a.iterator();
                    while (it.hasNext()) {
                        Fragment fragment = ((C0485q1) it.next()).f2050b;
                        if (fragment != null) {
                            fragment.mTransitioning = false;
                        }
                    }
                    abstractC0441f2.f1877h = null;
                }
                c0419a.mo1249a(abstractC0441f2.f1865L, abstractC0441f2.f1866M);
                abstractC0441f2.f1871b = true;
                try {
                    abstractC0441f2.m1295T(abstractC0441f2.f1865L, abstractC0441f2.f1866M);
                    abstractC0441f2.m1307d();
                    abstractC0441f2.m1310e0();
                    if (abstractC0441f2.f1864K) {
                        abstractC0441f2.f1864K = false;
                        abstractC0441f2.m1306c0();
                    }
                    abstractC0441f2.f1872c.f2038b.values().removeAll(Collections.singleton(null));
                } catch (Throwable th2) {
                    abstractC0441f2.m1307d();
                    throw th2;
                }
            }
        }
        for (C0477o1 c0477o1 : abstractC0441f1.f1872c.m1423d()) {
            Fragment fragment2 = c0477o1.f2024c;
            if (fragment2.mContainerId == getId() && (view = fragment2.mView) != null && view.getParent() == null) {
                fragment2.mContainer = this;
                c0477o1.m1390b();
                c0477o1.m1399k();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1419a(View view) {
        if (this.f2034b.contains(view)) {
            this.f2033a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i11, ViewGroup.LayoutParams layoutParams) {
        AbstractC6405j.m14278f(child, "child");
        Object tag = child.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof Fragment ? (Fragment) tag : null) != null) {
            super.addView(child, i11, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        C3896m1 c3896m1M11319e;
        AbstractC6405j.m14278f(insets, "insets");
        C3896m1 c3896m1M11308f = C3896m1.m11308f(null, insets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f2035c;
        if (onApplyWindowInsetsListener != null) {
            AbstractC6405j.m14275c(onApplyWindowInsetsListener);
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, insets);
            AbstractC6405j.m14277e(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
            c3896m1M11319e = C3896m1.m11308f(null, windowInsetsOnApplyWindowInsets);
        } else {
            c3896m1M11319e = AbstractC3898n0.m11319e(this, c3896m1M11308f);
        }
        AbstractC6405j.m14275c(c3896m1M11319e);
        if (!c3896m1M11319e.f20458a.mo11265k()) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                AbstractC3898n0.m11316b(getChildAt(i11), c3896m1M11319e);
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (this.f2036d) {
            Iterator it = this.f2033a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j11) {
        AbstractC6405j.m14278f(canvas, "canvas");
        AbstractC6405j.m14278f(child, "child");
        if (this.f2036d) {
            ArrayList arrayList = this.f2033a;
            if (!arrayList.isEmpty() && arrayList.contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j11);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        AbstractC6405j.m14278f(view, "view");
        this.f2034b.remove(view);
        if (this.f2033a.remove(view)) {
            this.f2036d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends Fragment> F getFragment() {
        AbstractActivityC0464l0 abstractActivityC0464l0;
        Fragment fragment;
        AbstractC0441f1 abstractC0441f1M1360w;
        View view = this;
        while (true) {
            abstractActivityC0464l0 = null;
            if (view == null) {
                fragment = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            fragment = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (fragment == null) {
            for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof AbstractActivityC0464l0) {
                    abstractActivityC0464l0 = (AbstractActivityC0464l0) context;
                    break;
                }
            }
            if (abstractActivityC0464l0 == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            abstractC0441f1M1360w = abstractActivityC0464l0.m1360w();
        } else {
            if (!fragment.isAdded()) {
                throw new IllegalStateException("The Fragment " + fragment + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            abstractC0441f1M1360w = fragment.getChildFragmentManager();
        }
        return (F) abstractC0441f1M1360w.m1281B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets insets) {
        AbstractC6405j.m14278f(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                AbstractC6405j.m14275c(childAt);
                m1419a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        AbstractC6405j.m14278f(view, "view");
        m1419a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i11) {
        View childAt = getChildAt(i11);
        AbstractC6405j.m14275c(childAt);
        m1419a(childAt);
        super.removeViewAt(i11);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        AbstractC6405j.m14278f(view, "view");
        m1419a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i11, int i12) {
        int i13 = i11 + i12;
        for (int i14 = i11; i14 < i13; i14++) {
            View childAt = getChildAt(i14);
            AbstractC6405j.m14275c(childAt);
            m1419a(childAt);
        }
        super.removeViews(i11, i12);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i11, int i12) {
        int i13 = i11 + i12;
        for (int i14 = i11; i14 < i13; i14++) {
            View childAt = getChildAt(i14);
            AbstractC6405j.m14275c(childAt);
            m1419a(childAt);
        }
        super.removeViewsInLayout(i11, i12);
    }

    public final void setDrawDisappearingViewsLast(boolean z9) {
        this.f2036d = z9;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f2035c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        AbstractC6405j.m14278f(view, "view");
        if (view.getParent() == this) {
            this.f2034b.add(view);
        }
        super.startViewTransition(view);
    }
}
