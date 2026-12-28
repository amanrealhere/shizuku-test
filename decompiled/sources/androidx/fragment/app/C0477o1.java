package androidx.fragment.app;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.InterfaceC0537g1;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3898n0;
import p257k3.AbstractC6317a;
import p454t4.AbstractC9718d;
import p454t4.C9715a;
import p454t4.C9717c;
import p454t4.C9719e;
import p454t4.EnumC9716b;

/* JADX INFO: renamed from: androidx.fragment.app.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0477o1 {

    /* JADX INFO: renamed from: a */
    public final C0496t0 f2022a;

    /* JADX INFO: renamed from: b */
    public final C0481p1 f2023b;

    /* JADX INFO: renamed from: c */
    public final Fragment f2024c;

    /* JADX INFO: renamed from: d */
    public boolean f2025d = false;

    /* JADX INFO: renamed from: e */
    public int f2026e = -1;

    public C0477o1(C0496t0 c0496t0, C0481p1 c0481p1, Fragment fragment) {
        this.f2022a = c0496t0;
        this.f2023b = c0481p1;
        this.f2024c = fragment;
    }

    /* JADX INFO: renamed from: a */
    public final void m1389a() {
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        Fragment fragment = this.f2024c;
        if (zM1276J) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.performActivityCreated(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f2022a.m1431a(fragment, false);
    }

    /* JADX INFO: renamed from: b */
    public final void m1390b() {
        Fragment fragment;
        View view;
        View view2;
        Fragment fragment2 = this.f2024c;
        View view3 = fragment2.mContainer;
        while (true) {
            fragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            Fragment fragment3 = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment3 != null) {
                fragment = fragment3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        Fragment parentFragment = fragment2.getParentFragment();
        if (fragment != null && !fragment.equals(parentFragment)) {
            int i11 = fragment2.mContainerId;
            C9717c c9717c = AbstractC9718d.f40101a;
            StringBuilder sb2 = new StringBuilder("Attempting to nest fragment ");
            sb2.append(fragment2);
            sb2.append(" within the view of parent fragment ");
            sb2.append(fragment);
            sb2.append(" via container with ID ");
            AbstractC9718d.m18997b(new C9715a(fragment2, AbstractC6317a.m14169m(sb2, i11, " without using parent's childFragmentManager")));
            AbstractC9718d.m18996a(fragment2).getClass();
            EnumC9716b enumC9716b = EnumC9716b.PENALTY_LOG;
        }
        ArrayList arrayList = this.f2023b.f2037a;
        ViewGroup viewGroup = fragment2.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(fragment2);
            for (int i12 = iIndexOf - 1; i12 >= 0; i12--) {
                Fragment fragment4 = (Fragment) arrayList.get(i12);
                if (fragment4.mContainer == viewGroup && (view2 = fragment4.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                Fragment fragment5 = (Fragment) arrayList.get(iIndexOf);
                if (fragment5.mContainer == viewGroup && (view = fragment5.mView) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        fragment2.mContainer.addView(fragment2.mView, iIndexOfChild);
    }

    /* JADX INFO: renamed from: c */
    public final void m1391c() {
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        Fragment fragment = this.f2024c;
        if (zM1276J) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        C0477o1 c0477o1 = null;
        C0481p1 c0481p1 = this.f2023b;
        if (fragment2 != null) {
            C0477o1 c0477o2 = (C0477o1) c0481p1.f2038b.get(fragment2.mWho);
            if (c0477o2 == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            c0477o1 = c0477o2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (c0477o1 = (C0477o1) c0481p1.f2038b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(fragment);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(AbstractC0073a.m167s(sb2, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (c0477o1 != null) {
            c0477o1.m1399k();
        }
        AbstractC0441f1 abstractC0441f1 = fragment.mFragmentManager;
        fragment.mHost = abstractC0441f1.f1892w;
        fragment.mParentFragment = abstractC0441f1.f1894y;
        C0496t0 c0496t0 = this.f2022a;
        c0496t0.m1437g(fragment, false);
        fragment.performAttach();
        c0496t0.m1432b(fragment, false);
    }

    /* JADX INFO: renamed from: d */
    public final int m1392d() {
        Fragment fragment = this.f2024c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f2026e;
        int i11 = AbstractC0473n1.f2018a[fragment.mMaxState.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i11 != 3) {
                iMin = i11 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.f2026e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f2026e < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (fragment.mInDynamicContainer && fragment.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        EnumC0474n2 enumC0474n2 = null;
        if (viewGroup != null) {
            C0479p c0479pM1407j = C0479p.m1407j(viewGroup, fragment.getParentFragmentManager());
            C0470m2 c0470m2M1414g = c0479pM1407j.m1414g(fragment);
            EnumC0474n2 enumC0474n3 = c0470m2M1414g != null ? c0470m2M1414g.f1986b : null;
            C0470m2 c0470m2M1415h = c0479pM1407j.m1415h(fragment);
            enumC0474n2 = c0470m2M1415h != null ? c0470m2M1415h.f1986b : null;
            int i12 = enumC0474n3 == null ? -1 : AbstractC0494s2.f2068a[enumC0474n3.ordinal()];
            if (i12 != -1 && i12 != 1) {
                enumC0474n2 = enumC0474n3;
            }
        }
        if (enumC0474n2 == EnumC0474n2.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (enumC0474n2 == EnumC0474n2.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (fragment.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    public final void m1393e() {
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        Fragment fragment = this.f2024c;
        if (zM1276J) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            C0496t0 c0496t0 = this.f2022a;
            c0496t0.m1438h(fragment, false);
            fragment.performCreate(bundle2);
            c0496t0.m1433c(fragment, false);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1394f() {
        String resourceName;
        Fragment fragment = this.f2024c;
        if (fragment.mFromLayout) {
            return;
        }
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i11 = fragment.mContainerId;
            if (i11 != 0) {
                if (i11 == -1) {
                    throw new IllegalArgumentException(AbstractC0073a.m159k("Cannot create fragment ", fragment, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.f1893x.mo1352g(i11);
                if (viewGroup == null) {
                    if (!fragment.mRestored && !fragment.mInDynamicContainer) {
                        try {
                            resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = ModelDownloader.MODEL_FEATURE_UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof C0480p0)) {
                    C9717c c9717c = AbstractC9718d.f40101a;
                    AbstractC9718d.m18997b(new C9719e(fragment, viewGroup, 1));
                    AbstractC9718d.m18996a(fragment).getClass();
                    EnumC9716b enumC9716b = EnumC9716b.PENALTY_LOG;
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (fragment.mView != null) {
            if (AbstractC0441f1.m1276J(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + fragment);
            }
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                m1390b();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            if (fragment.mView.isAttachedToWindow()) {
                View view = fragment.mView;
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                AbstractC3874f0.m11267b(view);
            } else {
                View view2 = fragment.mView;
                view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0469m1(view2));
            }
            fragment.performViewCreated();
            this.f2022a.m1443m(fragment, fragment.mView, false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    /* JADX INFO: renamed from: g */
    public final void m1395g() {
        Fragment fragmentM1421b;
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        Fragment fragment = this.f2024c;
        if (zM1276J) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean zIsChangingConfigurations = true;
        boolean z9 = fragment.mRemoving && !fragment.isInBackStack();
        C0481p1 c0481p1 = this.f2023b;
        if (z9 && !fragment.mBeingSaved) {
            c0481p1.m1428i(null, fragment.mWho);
        }
        if (!z9) {
            C0457j1 c0457j1 = c0481p1.f2040d;
            if (!((c0457j1.f1928b.containsKey(fragment.mWho) && c0457j1.f1931e) ? c0457j1.f1932f : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentM1421b = c0481p1.m1421b(str)) != null && fragmentM1421b.mRetainInstance) {
                    fragment.mTarget = fragmentM1421b;
                }
                fragment.mState = 0;
                return;
            }
        }
        AbstractC0484q0 abstractC0484q0 = fragment.mHost;
        if (abstractC0484q0 instanceof InterfaceC0537g1) {
            zIsChangingConfigurations = c0481p1.f2040d.f1932f;
        } else {
            AbstractActivityC0464l0 abstractActivityC0464l0 = abstractC0484q0.f2046b;
            if (abstractActivityC0464l0 != null) {
                zIsChangingConfigurations = true ^ abstractActivityC0464l0.isChangingConfigurations();
            }
        }
        if ((z9 && !fragment.mBeingSaved) || zIsChangingConfigurations) {
            c0481p1.f2040d.m1340f(fragment, false);
        }
        fragment.performDestroy();
        this.f2022a.m1434d(fragment, false);
        for (C0477o1 c0477o1 : c0481p1.m1423d()) {
            if (c0477o1 != null) {
                Fragment fragment2 = c0477o1.f2024c;
                if (fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str2 = fragment.mTargetWho;
        if (str2 != null) {
            fragment.mTarget = c0481p1.m1421b(str2);
        }
        c0481p1.m1427h(this);
    }

    /* JADX INFO: renamed from: h */
    public final void m1396h() {
        View view;
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        Fragment fragment = this.f2024c;
        if (zM1276J) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f2022a.m1444n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.mo1501d(null);
        fragment.mInLayout = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m1397i() {
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        Fragment fragment = this.f2024c;
        if (zM1276J) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.performDetach();
        this.f2022a.m1435e(fragment, false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            C0457j1 c0457j1 = this.f2023b.f2040d;
            if (!((c0457j1.f1928b.containsKey(fragment.mWho) && c0457j1.f1931e) ? c0457j1.f1932f : true)) {
                return;
            }
        }
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    /* JADX INFO: renamed from: j */
    public final void m1398j() {
        Fragment fragment = this.f2024c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (AbstractC0441f1.m1276J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            Bundle bundle = fragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            fragment.performCreateView(fragment.performGetLayoutInflater(bundle2), null, bundle2);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f2022a.m1443m(fragment, fragment.mView, false);
                fragment.mState = 2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1399k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z9 = this.f2025d;
        Fragment fragment = this.f2024c;
        if (z9) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.f2025d = true;
            boolean z11 = false;
            while (true) {
                int iM1392d = m1392d();
                int i11 = fragment.mState;
                C0481p1 c0481p1 = this.f2023b;
                if (iM1392d == i11) {
                    if (!z11 && i11 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !fragment.mBeingSaved) {
                        if (AbstractC0441f1.m1276J(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        c0481p1.f2040d.m1340f(fragment, true);
                        c0481p1.m1427h(this);
                        if (AbstractC0441f1.m1276J(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            C0479p c0479pM1407j = C0479p.m1407j(viewGroup, fragment.getParentFragmentManager());
                            if (fragment.mHidden) {
                                if (AbstractC0441f1.m1276J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                c0479pM1407j.m1412d(EnumC0486q2.GONE, EnumC0474n2.NONE, this);
                            } else {
                                if (AbstractC0441f1.m1276J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                c0479pM1407j.m1412d(EnumC0486q2.VISIBLE, EnumC0474n2.NONE, this);
                            }
                        }
                        AbstractC0441f1 abstractC0441f1 = fragment.mFragmentManager;
                        if (abstractC0441f1 != null && fragment.mAdded && AbstractC0441f1.m1277K(fragment)) {
                            abstractC0441f1.f1860G = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                        fragment.mChildFragmentManager.m1320o();
                    }
                    return;
                }
                C0496t0 c0496t0 = this.f2022a;
                if (iM1392d <= i11) {
                    switch (i11 - 1) {
                        case -1:
                            m1397i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved) {
                                if (((Bundle) c0481p1.f2039c.get(fragment.mWho)) == null) {
                                    c0481p1.m1428i(m1402n(), fragment.mWho);
                                }
                            }
                            m1395g();
                            break;
                        case 1:
                            m1396h();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (AbstractC0441f1.m1276J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mBeingSaved) {
                                c0481p1.m1428i(m1402n(), fragment.mWho);
                            } else if (fragment.mView != null && fragment.mSavedViewState == null) {
                                m1403o();
                            }
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                C0479p c0479pM1407j2 = C0479p.m1407j(viewGroup2, fragment.getParentFragmentManager());
                                if (AbstractC0441f1.m1276J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                }
                                c0479pM1407j2.m1412d(EnumC0486q2.REMOVED, EnumC0474n2.REMOVING, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            if (AbstractC0441f1.m1276J(3)) {
                                Log.d("FragmentManager", "movefrom STARTED: " + fragment);
                            }
                            fragment.performStop();
                            c0496t0.m1442l(fragment, false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            if (AbstractC0441f1.m1276J(3)) {
                                Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
                            }
                            fragment.performPause();
                            c0496t0.m1436f(fragment, false);
                            break;
                    }
                } else {
                    switch (i11 + 1) {
                        case 0:
                            m1391c();
                            break;
                        case 1:
                            m1393e();
                            break;
                        case 2:
                            m1398j();
                            m1394f();
                            break;
                        case 3:
                            m1389a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                C0479p c0479pM1407j3 = C0479p.m1407j(viewGroup3, fragment.getParentFragmentManager());
                                int visibility = fragment.mView.getVisibility();
                                EnumC0486q2.Companion.getClass();
                                EnumC0486q2 finalState = C0478o2.m1405b(visibility);
                                AbstractC6405j.m14278f(finalState, "finalState");
                                if (AbstractC0441f1.m1276J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                }
                                c0479pM1407j3.m1412d(finalState, EnumC0474n2.ADDING, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            if (AbstractC0441f1.m1276J(3)) {
                                Log.d("FragmentManager", "moveto STARTED: " + fragment);
                            }
                            fragment.performStart();
                            c0496t0.m1441k(fragment, false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            m1401m();
                            break;
                    }
                }
                z11 = true;
            }
        } finally {
            this.f2025d = false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1400l(ClassLoader classLoader) {
        Fragment fragment = this.f2024c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
            C0465l1 c0465l1 = (C0465l1) fragment.mSavedFragmentState.getParcelable("state");
            if (c0465l1 != null) {
                fragment.mTargetWho = c0465l1.f1965Y;
                fragment.mTargetRequestCode = c0465l1.f1966Z;
                Boolean bool = fragment.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment.mUserVisibleHint = bool.booleanValue();
                    fragment.mSavedUserVisibleHint = null;
                } else {
                    fragment.mUserVisibleHint = c0465l1.f1963V1;
                }
            }
            if (fragment.mUserVisibleHint) {
                return;
            }
            fragment.mDeferStart = true;
        } catch (BadParcelableException e2) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + fragment, e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX INFO: renamed from: m */
    public final void m1401m() {
        boolean zRequestFocus;
        String str;
        boolean zM1276J = AbstractC0441f1.m1276J(3);
        Fragment fragment = this.f2024c;
        if (zM1276J) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView == fragment.mView) {
                zRequestFocus = focusedView.requestFocus();
                if (AbstractC0441f1.m1276J(2)) {
                    StringBuilder sb2 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb2.append(focusedView);
                    sb2.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb2.append(str);
                    sb2.append(" on Fragment ");
                    sb2.append(fragment);
                    sb2.append(" resulting in focused view ");
                    sb2.append(fragment.mView.findFocus());
                    Log.v("FragmentManager", sb2.toString());
                }
            } else {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == fragment.mView) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
                zRequestFocus = focusedView.requestFocus();
                if (AbstractC0441f1.m1276J(2)) {
                    StringBuilder sb3 = new StringBuilder("requestFocus: Restoring focused view ");
                    sb3.append(focusedView);
                    sb3.append(" ");
                    if (zRequestFocus) {
                        str = "succeeded";
                    } else {
                        str = "failed";
                    }
                    sb3.append(str);
                    sb3.append(" on Fragment ");
                    sb3.append(fragment);
                    sb3.append(" resulting in focused view ");
                    sb3.append(fragment.mView.findFocus());
                    Log.v("FragmentManager", sb3.toString());
                }
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.f2022a.m1439i(fragment, false);
        this.f2023b.m1428i(null, fragment.mWho);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* JADX INFO: renamed from: n */
    public final Bundle m1402n() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f2024c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new C0465l1(fragment));
        if (fragment.mState > 0) {
            Bundle bundle3 = new Bundle();
            fragment.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f2022a.m1440j(fragment, bundle3, false);
            Bundle bundle4 = new Bundle();
            fragment.mSavedStateRegistryController.m11376c(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM1297V = fragment.mChildFragmentManager.m1297V();
            if (!bundleM1297V.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM1297V);
            }
            if (fragment.mView != null) {
                m1403o();
            }
            SparseArray<Parcelable> sparseArray = fragment.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = fragment.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = fragment.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: o */
    public final void m1403o() {
        Fragment fragment = this.f2024c;
        if (fragment.mView == null) {
            return;
        }
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + fragment + " with view " + fragment.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.f2106e.m11376c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public C0477o1(C0496t0 c0496t0, C0481p1 c0481p1, ClassLoader classLoader, C0512y0 c0512y0, Bundle bundle) {
        this.f2022a = c0496t0;
        this.f2023b = c0481p1;
        C0465l1 c0465l1 = (C0465l1) bundle.getParcelable("state");
        Fragment fragmentM1472a = c0512y0.m1472a(c0465l1.f1967a);
        fragmentM1472a.mWho = c0465l1.f1968b;
        fragmentM1472a.mFromLayout = c0465l1.f1969c;
        fragmentM1472a.mInDynamicContainer = c0465l1.f1970d;
        fragmentM1472a.mRestored = true;
        fragmentM1472a.mFragmentId = c0465l1.f1971e;
        fragmentM1472a.mContainerId = c0465l1.f1972f;
        fragmentM1472a.mTag = c0465l1.f1973s;
        fragmentM1472a.mRetainInstance = c0465l1.f1959H;
        fragmentM1472a.mRemoving = c0465l1.f1960L;
        fragmentM1472a.mDetached = c0465l1.f1961M;
        fragmentM1472a.mHidden = c0465l1.f1962Q;
        fragmentM1472a.mMaxState = EnumC0555p.values()[c0465l1.f1964X];
        fragmentM1472a.mTargetWho = c0465l1.f1965Y;
        fragmentM1472a.mTargetRequestCode = c0465l1.f1966Z;
        fragmentM1472a.mUserVisibleHint = c0465l1.f1963V1;
        this.f2024c = fragmentM1472a;
        fragmentM1472a.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentM1472a.setArguments(bundle2);
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentM1472a);
        }
    }

    public C0477o1(C0496t0 c0496t0, C0481p1 c0481p1, Fragment fragment, Bundle bundle) {
        this.f2022a = c0496t0;
        this.f2023b = c0481p1;
        this.f2024c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}
