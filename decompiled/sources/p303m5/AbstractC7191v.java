package p303m5;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.AbstractC0441f1;
import androidx.fragment.app.C0419a;
import androidx.fragment.app.C0512y0;
import androidx.fragment.app.Fragment;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.smartcapture.R;
import p006a5.HandlerC0111a;
import p012ab.RunnableC0209u;
import p081d2.ViewOnAttachStateChangeListenerC3802u;
import p179h.AbstractC5200a;
import p436s.C9360c;
import p436s.C9361d;

/* JADX INFO: renamed from: m5.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7191v extends Fragment implements InterfaceC7163b0, InterfaceC7162b {

    /* JADX INFO: renamed from: H */
    public C9360c f30521H;

    /* JADX INFO: renamed from: L */
    public C9360c f30522L;

    /* JADX INFO: renamed from: M */
    public C9361d f30523M;

    /* JADX INFO: renamed from: Q */
    public int f30524Q;

    /* JADX INFO: renamed from: V1 */
    public int f30525V1;

    /* JADX INFO: renamed from: Y */
    public ViewTreeObserverOnPreDrawListenerC7189t f30527Y;

    /* JADX INFO: renamed from: Z */
    public int f30528Z;

    /* JADX INFO: renamed from: b */
    public C7165c0 f30530b;

    /* JADX INFO: renamed from: c */
    public RecyclerView f30531c;

    /* JADX INFO: renamed from: d */
    public ViewOnAttachStateChangeListenerC7175h0 f30532d;

    /* JADX INFO: renamed from: e */
    public boolean f30533e;

    /* JADX INFO: renamed from: f */
    public boolean f30534f;

    /* JADX INFO: renamed from: h2 */
    public boolean f30535h2;

    /* JADX INFO: renamed from: i2 */
    public int f30536i2;

    /* JADX INFO: renamed from: a */
    public final C7190u f30529a = new C7190u(this);

    /* JADX INFO: renamed from: s */
    public int f30544s = R.layout.preference_list_fragment;

    /* JADX INFO: renamed from: X */
    public final boolean f30526X = true;

    /* JADX INFO: renamed from: j2 */
    public int f30537j2 = -1;

    /* JADX INFO: renamed from: k2 */
    public int f30538k2 = -1;

    /* JADX INFO: renamed from: l2 */
    public int f30539l2 = -1;

    /* JADX INFO: renamed from: m2 */
    public int f30540m2 = -1;

    /* JADX INFO: renamed from: n2 */
    public int f30541n2 = -1;

    /* JADX INFO: renamed from: o2 */
    public final HandlerC0111a f30542o2 = new HandlerC0111a(this, Looper.getMainLooper(), 2);

    /* JADX INFO: renamed from: p2 */
    public final RunnableC0209u f30543p2 = new RunnableC0209u(26, this);

    /* JADX INFO: renamed from: a */
    public boolean mo5492a(Preference preference) {
        String str = preference.f2561V1;
        if (str == null) {
            return false;
        }
        for (Fragment parentFragment = this; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
        }
        getContext();
        getActivity();
        Log.w("SeslPreferenceFragmentC", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
        AbstractC0441f1 parentFragmentManager = getParentFragmentManager();
        if (preference.f2571h2 == null) {
            preference.f2571h2 = new Bundle();
        }
        Bundle bundle = preference.f2571h2;
        C0512y0 c0512y0M1285G = parentFragmentManager.m1285G();
        requireActivity().getClassLoader();
        Fragment fragmentM1472a = c0512y0M1285G.m1472a(str);
        fragmentM1472a.setArguments(bundle);
        fragmentM1472a.setTargetFragment(this, 0);
        C0419a c0419a = new C0419a(parentFragmentManager);
        c0419a.m1257i(((View) requireView().getParent()).getId(), fragmentM1472a, null);
        if (!c0419a.f1784h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        c0419a.f1783g = true;
        c0419a.f1785i = null;
        c0419a.m1253e();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final Preference m15513f(CharSequence charSequence) {
        PreferenceScreen preferenceScreen;
        C7165c0 c7165c0 = this.f30530b;
        if (c7165c0 == null || (preferenceScreen = c7165c0.f30460g) == null) {
            return null;
        }
        return preferenceScreen.m1659H(charSequence);
    }

    /* JADX INFO: renamed from: g */
    public RecyclerView.Adapter mo5029g(PreferenceScreen preferenceScreen) {
        return new C7195z(preferenceScreen);
    }

    /* JADX INFO: renamed from: h */
    public LinearLayoutManager mo5493h() {
        requireContext();
        return new LinearLayoutManager(1);
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo5030i(String str);

    /* JADX INFO: renamed from: j */
    public final void m15514j(int i11, int i12, int i13, int i14) {
        this.f30538k2 = i11;
        this.f30539l2 = i12;
        this.f30540m2 = i13;
        this.f30541n2 = i14;
        RecyclerView recyclerView = this.f30531c;
        if (recyclerView != null) {
            recyclerView.setPadding(i11, i12, i13, i14);
            RecyclerView recyclerView2 = this.f30531c;
            boolean z9 = (this.f30538k2 == 0 && this.f30540m2 == 0 && this.f30539l2 == 0 && this.f30541n2 == 0) ? false : true;
            recyclerView2.f2796j4 = z9;
            int dimensionPixelOffset = z9 ? recyclerView2.getResources().getDimensionPixelOffset(R.dimen.sesl_system_scroller_vertical_padding) : 0;
            recyclerView2.f2837t4 = dimensionPixelOffset;
            recyclerView2.f2841u4 = dimensionPixelOffset;
            recyclerView2.m1803S0();
            recyclerView2.requestLayout();
            this.f30531c.setScrollBarStyle((this.f30538k2 > 0 || this.f30540m2 > 0) ? 33554432 : 0);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m15515k(PreferenceScreen preferenceScreen) {
        C7165c0 c7165c0 = this.f30530b;
        PreferenceScreen preferenceScreen2 = c7165c0.f30460g;
        if (preferenceScreen != preferenceScreen2) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.mo1654q();
            }
            c7165c0.f30460g = preferenceScreen;
            this.f30533e = true;
            if (this.f30534f) {
                HandlerC0111a handlerC0111a = this.f30542o2;
                if (handlerC0111a.hasMessages(1)) {
                    return;
                }
                handlerC0111a.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Context context;
        RecyclerView recyclerView = this.f30531c;
        if (recyclerView != null) {
            if (this.f30527Y == null) {
                ViewTreeObserver viewTreeObserver = recyclerView.getViewTreeObserver();
                if (this.f30531c != null) {
                    this.f30527Y = new ViewTreeObserverOnPreDrawListenerC7189t(this);
                }
                viewTreeObserver.addOnPreDrawListener(this.f30527Y);
            }
            RecyclerView.Adapter adapter = this.f30531c.getAdapter();
            AbstractC0589d0 layoutManager = this.f30531c.getLayoutManager();
            boolean z9 = configuration.screenWidthDp <= 250;
            int i11 = configuration.densityDpi;
            boolean z11 = i11 != this.f30536i2;
            this.f30536i2 = i11;
            if (z11 && (context = getContext()) != null) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_preference_padding_horizontal);
                int i12 = this.f30537j2;
                if (dimensionPixelSize != i12) {
                    int i13 = this.f30538k2;
                    if (i13 == i12) {
                        i13 = dimensionPixelSize;
                    }
                    int i14 = this.f30540m2;
                    if (i14 == i12) {
                        i14 = dimensionPixelSize;
                    }
                    this.f30537j2 = dimensionPixelSize;
                    m15514j(i13, this.f30539l2, i14, this.f30541n2);
                }
                if (this.f30521H != null) {
                    this.f30521H = new C9360c(context, 0);
                }
                if (this.f30523M != null) {
                    this.f30523M = new C9361d(context, 0);
                }
                if (this.f30522L != null) {
                    C9360c c9360c = new C9360c(context, 0);
                    this.f30522L = c9360c;
                    c9360c.m18527c(3);
                }
            }
            if (((z9 != this.f30535h2 && (adapter instanceof C7195z)) || (z11 && adapter != null)) && layoutManager != null) {
                this.f30535h2 = z9;
                if (getContext() != null) {
                    TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC7171f0.f30480g, R.attr.preferenceFragmentCompatStyle, 0);
                    try {
                        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
                        C7190u c7190u = this.f30529a;
                        if (drawable != null) {
                            c7190u.getClass();
                            c7190u.f30518b = drawable.getIntrinsicHeight();
                        } else {
                            c7190u.f30518b = 0;
                        }
                        c7190u.f30517a = drawable;
                        c7190u.f30520d.f30531c.m1811e0();
                        Parcelable parcelableMo1748o0 = layoutManager.mo1748o0();
                        RecyclerView recyclerView2 = this.f30531c;
                        recyclerView2.setAdapter(recyclerView2.getAdapter());
                        layoutManager.mo1746n0(parcelableMo1748o0);
                        typedArrayObtainStyledAttributes.recycle();
                    } catch (Throwable th2) {
                        typedArrayObtainStyledAttributes.recycle();
                        throw th2;
                    }
                }
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        Configuration configuration = getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        this.f30525V1 = ((i11 > 320 || configuration.fontScale < 1.1f) && (i11 >= 411 || configuration.fontScale < 1.3f)) ? 2 : 1;
        this.f30528Z = i11;
        this.f30535h2 = i11 <= 250;
        this.f30536i2 = configuration.densityDpi;
        int i12 = typedValue.resourceId;
        if (i12 == 0) {
            i12 = R.style.PreferenceThemeOverlay;
        }
        requireContext().getTheme().applyStyle(i12, false);
        C7165c0 c7165c0 = new C7165c0(requireContext());
        this.f30530b = c7165c0;
        c7165c0.f30463j = this;
        mo5030i(getArguments() != null ? getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = requireContext().obtainStyledAttributes(null, AbstractC7171f0.f30480g, R.attr.preferenceFragmentCompatStyle, 0);
        this.f30544s = typedArrayObtainStyledAttributes.getResourceId(0, this.f30544s);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC5200a.f24254C, android.R.attr.listSeparatorTextViewStyle, 0);
            Drawable drawable2 = typedArrayObtainStyledAttributes2.getDrawable(1);
            if (drawable2 instanceof ColorDrawable) {
                this.f30524Q = ((ColorDrawable) drawable2).getColor();
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(context);
        View viewInflate = layoutInflaterCloneInContext.inflate(this.f30544s, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!requireContext().getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.sesl_preference_recyclerview, viewGroup2, false);
            recyclerView.setLayoutManager(mo5493h());
            recyclerView.setAccessibilityDelegateCompat(new C7169e0(recyclerView));
        }
        this.f30531c = recyclerView;
        this.f30532d = new ViewOnAttachStateChangeListenerC7175h0(recyclerView);
        if (this.f30527Y == null) {
            ViewTreeObserver viewTreeObserver = this.f30531c.getViewTreeObserver();
            if (this.f30531c != null) {
                this.f30527Y = new ViewTreeObserverOnPreDrawListenerC7189t(this);
            }
            viewTreeObserver.addOnPreDrawListener(this.f30527Y);
        }
        this.f30531c.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3802u(6, this));
        C7190u c7190u = this.f30529a;
        recyclerView.m1815h(c7190u);
        if (drawable != null) {
            c7190u.getClass();
            c7190u.f30518b = drawable.getIntrinsicHeight();
        } else {
            c7190u.f30518b = 0;
        }
        c7190u.f30517a = drawable;
        c7190u.f30520d.f30531c.m1811e0();
        if (dimensionPixelSize != -1) {
            c7190u.f30518b = dimensionPixelSize;
            c7190u.f30520d.f30531c.m1811e0();
        }
        c7190u.f30519c = z9;
        this.f30531c.setItemAnimator(null);
        this.f30521H = new C9360c(context, 0);
        this.f30523M = new C9361d(context, 0);
        if (this.f30526X) {
            if (recyclerView.f2794j2 instanceof LinearLayoutManager) {
                recyclerView.f2804l4 = true;
                recyclerView.requestLayout();
            }
            int i11 = this.f30524Q;
            recyclerView.f2828r4.setColor(i11);
            recyclerView.f2833s4.m18526b(12, i11);
            C9360c c9360c = new C9360c(context, 0);
            this.f30522L = c9360c;
            c9360c.m18527c(3);
        }
        if (this.f30531c.getParent() == null) {
            viewGroup2.addView(this.f30531c);
        }
        this.f30542o2.post(this.f30543p2);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.sesl_preference_padding_horizontal);
        this.f30537j2 = dimensionPixelSize2;
        int i12 = this.f30538k2;
        if (i12 < 0) {
            i12 = dimensionPixelSize2;
        }
        int i13 = this.f30539l2;
        if (i13 < 0) {
            i13 = 0;
        }
        int i14 = this.f30540m2;
        if (i14 >= 0) {
            dimensionPixelSize2 = i14;
        }
        int i15 = this.f30541n2;
        m15514j(i12, i13, dimensionPixelSize2, i15 >= 0 ? i15 : 0);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        RunnableC0209u runnableC0209u = this.f30543p2;
        HandlerC0111a handlerC0111a = this.f30542o2;
        handlerC0111a.removeCallbacks(runnableC0209u);
        handlerC0111a.removeMessages(1);
        if (this.f30533e) {
            this.f30531c.setAdapter(null);
            PreferenceScreen preferenceScreen = this.f30530b.f30460g;
            if (preferenceScreen != null) {
                preferenceScreen.mo1654q();
            }
        }
        if (this.f30527Y != null && (recyclerView = this.f30531c) != null) {
            recyclerView.getViewTreeObserver().removeOnPreDrawListener(this.f30527Y);
        }
        ViewOnAttachStateChangeListenerC7175h0 viewOnAttachStateChangeListenerC7175h0 = this.f30532d;
        if (viewOnAttachStateChangeListenerC7175h0 != null) {
            RecyclerView recyclerView2 = viewOnAttachStateChangeListenerC7175h0.f30492a;
            recyclerView2.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC7175h0);
            viewOnAttachStateChangeListenerC7175h0.onViewDetachedFromWindow(recyclerView2);
            this.f30532d = null;
        }
        this.f30531c = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        PreferenceScreen preferenceScreen = this.f30530b.f30460g;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.mo1645d(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C7165c0 c7165c0 = this.f30530b;
        c7165c0.f30461h = this;
        c7165c0.f30462i = this;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C7165c0 c7165c0 = this.f30530b;
        c7165c0.f30461h = null;
        c7165c0.f30462i = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.f30530b.f30460g) != null) {
            preferenceScreen2.mo1644c(bundle2);
        }
        if (this.f30533e && (preferenceScreen = this.f30530b.f30460g) != null) {
            this.f30531c.setAdapter(mo5029g(preferenceScreen));
            preferenceScreen.mo1652m();
        }
        this.f30534f = true;
    }
}
