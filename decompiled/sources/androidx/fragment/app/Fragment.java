package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.AbstractC0530e0;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0525c1;
import androidx.lifecycle.C0533f0;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.InterfaceC0528d1;
import androidx.lifecycle.InterfaceC0537g1;
import androidx.lifecycle.InterfaceC0543j;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p004a3.AbstractC0073a;
import p021ay.InterfaceC0905m0;
import p085d6.C3939e;
import p085d6.C3940f;
import p085d6.InterfaceC3941g;
import p133f.AbstractC4446c;
import p133f.InterfaceC4445b;
import p162g.AbstractC4939b;
import p232j3.AbstractC6035l;
import p454t4.AbstractC9718d;
import p454t4.C9717c;
import p454t4.C9720f;
import p454t4.EnumC9716b;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10266t6;
import p499v8.C10725d;
import p541x4.AbstractC11612b;
import p541x4.C11611a;
import p541x4.C11613c;
import p578y9.AbstractC12670uf;
import p578y9.AbstractC12758ze;
import p600z.C12940g0;
import p604z4.C12990a;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, InterfaceC0537g1, InterfaceC0543j, InterfaceC3941g {
    static final Object USE_DEFAULT_TRANSITION = new Object();
    boolean mAdded;
    C0432d0 mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    InterfaceC0528d1 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    AbstractC0441f1 mFragmentManager;
    C0458j2 mFragmentTransitionHelper;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC0484q0 mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    LayoutInflater mLayoutInflater;
    C0573y mLifecycleRegistry;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    C3940f mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    boolean mTransitioning;
    View mView;
    C0516z1 mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    AbstractC0441f1 mChildFragmentManager = new C0445g1();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new RunnableC0483q(1, this);
    EnumC0555p mMaxState = EnumC0555p.RESUMED;
    C0533f0 mViewLifecycleOwnerLiveData = new C0533f0();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<AbstractC0440f0> mOnPreAttachedListeners = new ArrayList<>();
    InterfaceC0905m0 mDisposableHandle = null;
    private boolean mIsBgCustomized = false;
    private final AbstractC0440f0 mSavedStateAttachListener = new C0511y(this);
    private boolean isPredictiveBackEnabled = false;

    public Fragment() {
        m1248e();
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) C0512y0.m1471c(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.setArguments(bundle);
            return fragment;
        } catch (IllegalAccessException e2) {
            throw new C0436e0(0, AbstractC2834b.m8493j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (InstantiationException e11) {
            throw new C0436e0(0, AbstractC2834b.m8493j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new C0436e0(0, AbstractC2834b.m8493j("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new C0436e0(0, AbstractC2834b.m8493j("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0432d0 m1245b() {
        if (this.mAnimationInfo == null) {
            C0432d0 c0432d0 = new C0432d0();
            Object obj = USE_DEFAULT_TRANSITION;
            c0432d0.f1838i = obj;
            c0432d0.f1839j = obj;
            c0432d0.f1840k = obj;
            c0432d0.f1841l = 1.0f;
            c0432d0.f1842m = null;
            this.mAnimationInfo = c0432d0;
        }
        return this.mAnimationInfo;
    }

    /* JADX INFO: renamed from: c */
    public final int m1246c() {
        EnumC0555p enumC0555p = this.mMaxState;
        return (enumC0555p == EnumC0555p.INITIALIZED || this.mParentFragment == null) ? enumC0555p.ordinal() : Math.min(enumC0555p.ordinal(), this.mParentFragment.m1246c());
    }

    public AbstractC0476o0 createFragmentContainer() {
        return new C0514z(this);
    }

    /* JADX INFO: renamed from: d */
    public final Fragment m1247d(boolean z9) {
        String str;
        if (z9) {
            C9717c c9717c = AbstractC9718d.f40101a;
            AbstractC9718d.m18997b(new C9720f(this, "Attempting to get target fragment from fragment " + this));
            AbstractC9718d.m18996a(this).getClass();
            EnumC9716b enumC9716b = EnumC9716b.PENALTY_LOG;
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        AbstractC0441f1 abstractC0441f1 = this.mFragmentManager;
        if (abstractC0441f1 == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return abstractC0441f1.f1872c.m1421b(str);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment fragmentM1247d = m1247d(false);
        if (fragmentM1247d != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentM1247d);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            C0534f1 store = getViewModelStore();
            AbstractC6405j.m14278f(store, "store");
            C11611a defaultCreationExtras = C11611a.f44980b;
            AbstractC6405j.m14278f(defaultCreationExtras, "defaultCreationExtras");
            C10725d c10725d = new C10725d(store, C12990a.f48002c, defaultCreationExtras);
            KClass kClassM22195e = AbstractC12670uf.m22195e(C12990a.class);
            String strMo14266i = kClassM22195e.mo14266i();
            if (strMo14266i == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            C12940g0 c12940g0 = ((C12990a) c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), kClassM22195e)).f48003b;
            if (c12940g0.f47862c > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                if (c12940g0.f47862c > 0) {
                    if (c12940g0.m22440d(0) != null) {
                        throw new ClassCastException();
                    }
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(c12940g0.f47860a[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.m1327v(AbstractC10177l0.m19441g(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: e */
    public final void m1248e() {
        this.mLifecycleRegistry = new C0573y(this);
        this.mSavedStateRegistryController = new C3940f(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        AbstractC0440f0 abstractC0440f0 = this.mSavedStateAttachListener;
        if (this.mState >= 0) {
            abstractC0440f0.mo1266a();
        } else {
            this.mOnPreAttachedListeners.add(abstractC0440f0);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f1872c.m1422c(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final AbstractActivityC0464l0 getActivity() {
        AbstractC0484q0 abstractC0484q0 = this.mHost;
        if (abstractC0484q0 == null) {
            return null;
        }
        return abstractC0484q0.f2045a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return true;
        }
        c0432d0.getClass();
        return true;
    }

    public boolean getAllowReturnTransitionOverlap() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return true;
        }
        c0432d0.getClass();
        return true;
    }

    public View getAnimatingAway() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        c0432d0.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final AbstractC0441f1 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        AbstractC0484q0 abstractC0484q0 = this.mHost;
        if (abstractC0484q0 == null) {
            return null;
        }
        return abstractC0484q0.f2046b;
    }

    @Override // androidx.lifecycle.InterfaceC0543j
    public AbstractC11612b getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C11613c c11613c = new C11613c(0);
        LinkedHashMap linkedHashMap = c11613c.f44981a;
        if (application != null) {
            linkedHashMap.put(C0525c1.f2125d, application);
        }
        linkedHashMap.put(AbstractC0568v0.f2205a, this);
        linkedHashMap.put(AbstractC0568v0.f2206b, this);
        if (getArguments() != null) {
            linkedHashMap.put(AbstractC0568v0.f2207c, getArguments());
        }
        return c11613c;
    }

    public int getEnterAnim() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return 0;
        }
        return c0432d0.f1831b;
    }

    public Object getEnterTransition() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        c0432d0.getClass();
        return null;
    }

    public AbstractC6035l getEnterTransitionCallback() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        c0432d0.getClass();
        return null;
    }

    public int getExitAnim() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return 0;
        }
        return c0432d0.f1832c;
    }

    public Object getExitTransition() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        c0432d0.getClass();
        return null;
    }

    public AbstractC6035l getExitTransitionCallback() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        c0432d0.getClass();
        return null;
    }

    public View getFocusedView() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        return c0432d0.f1842m;
    }

    public final Object getHost() {
        AbstractC0484q0 abstractC0484q0 = this.mHost;
        if (abstractC0484q0 == null) {
            return null;
        }
        return ((C0460k0) abstractC0484q0).f1946e;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC0557q getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public int getNextTransition() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return 0;
        }
        return c0432d0.f1835f;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final AbstractC0441f1 getParentFragmentManager() {
        AbstractC0441f1 abstractC0441f1 = this.mFragmentManager;
        if (abstractC0441f1 != null) {
            return abstractC0441f1;
        }
        throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return false;
        }
        return c0432d0.f1830a;
    }

    public int getPopEnterAnim() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return 0;
        }
        return c0432d0.f1833d;
    }

    public int getPopExitAnim() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return 0;
        }
        return c0432d0.f1834e;
    }

    public float getPostOnViewCreatedAlpha() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return 1.0f;
        }
        return c0432d0.f1841l;
    }

    public float getProgress(float f11) {
        C0458j2 c0458j2 = this.mFragmentTransitionHelper;
        if (c0458j2 == null) {
            return f11;
        }
        c0458j2.getClass();
        float fMax = Math.max(0.0f, Math.min(1.0f, f11));
        return (fMax <= 0.5f || fMax > 1.0f) ? fMax : (((fMax - 0.5f) / 0.5f) * 0.100000024f) + 0.5f;
    }

    public Object getReenterTransition() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        Object obj = c0432d0.f1839j;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    public Object getReturnTransition() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        Object obj = c0432d0.f1838i;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p085d6.InterfaceC3941g
    public final C3939e getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f20548b;
    }

    public Object getSharedElementEnterTransition() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        c0432d0.getClass();
        return null;
    }

    public Object getSharedElementReturnTransition() {
        C0432d0 c0432d0 = this.mAnimationInfo;
        if (c0432d0 == null) {
            return null;
        }
        Object obj = c0432d0.f1840k;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        C0432d0 c0432d0 = this.mAnimationInfo;
        return (c0432d0 == null || (arrayList = c0432d0.f1836g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        C0432d0 c0432d0 = this.mAnimationInfo;
        return (c0432d0 == null || (arrayList = c0432d0.f1837h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i11) {
        return getResources().getString(i11);
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return m1247d(true);
    }

    public View getView() {
        return this.mView;
    }

    public AbstractC0530e0 getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.InterfaceC0537g1
    public C0534f1 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m1246c() == EnumC0555p.INITIALIZED.ordinal()) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.mFragmentManager.f1868O.f1930d;
        C0534f1 c0534f1 = (C0534f1) map.get(this.mWho);
        if (c0534f1 != null) {
            return c0534f1;
        }
        C0534f1 c0534f2 = new C0534f1();
        map.put(this.mWho, c0534f2);
        return c0534f2;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        m1248e();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C0445g1();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public void initTransition() {
        View view;
        C0458j2 c0458j2 = this.mFragmentTransitionHelper;
        if (c0458j2 == null || (view = c0458j2.f1938a) == null) {
            return;
        }
        view.setTranslationX(0.0f);
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        AbstractC0441f1 abstractC0441f1 = this.mFragmentManager;
        if (abstractC0441f1 != null) {
            Fragment fragment = this.mParentFragment;
            abstractC0441f1.getClass();
            if (fragment == null ? false : fragment.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            Fragment fragment = this.mParentFragment;
            if (!(fragment == null ? true : fragment.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        return false;
    }

    public final boolean isStateSaved() {
        AbstractC0441f1 abstractC0441f1 = this.mFragmentManager;
        if (abstractC0441f1 == null) {
            return false;
        }
        return abstractC0441f1.f1861H || abstractC0441f1.f1862I;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.m1290O();
    }

    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i11 + " resultCode: " + i12 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        AbstractC0484q0 abstractC0484q0 = this.mHost;
        AbstractActivityC0464l0 abstractActivityC0464l0 = abstractC0484q0 == null ? null : abstractC0484q0.f2045a;
        if (abstractActivityC0464l0 != null) {
            this.mCalled = false;
            onAttach((Activity) abstractActivityC0464l0);
        }
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        if (abstractC0441f1.f1891v >= 1) {
            return;
        }
        abstractC0441f1.f1861H = false;
        abstractC0441f1.f1862I = false;
        abstractC0441f1.f1868O.f1933s = false;
        abstractC0441f1.m1326u(1);
    }

    public Animation onCreateAnimation(int i11, boolean z9, int i12) {
        View view;
        Context context = getContext();
        if (context != null && TextUtils.isEmpty(Settings.System.getString(context.getContentResolver(), "current_sec_active_themepackage")) && (view = getView()) != null) {
            AbstractActivityC0464l0 activity = getActivity();
            EnumC0430c2.Companion.getClass();
            EnumC0430c2[] enumC0430c2ArrValues = EnumC0430c2.values();
            int length = enumC0430c2ArrValues.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length) {
                    EnumC0430c2.Companion.getClass();
                    for (EnumC0430c2 enumC0430c2 : EnumC0430c2.values()) {
                        if (enumC0430c2.m1267a() == i12) {
                            view.setTranslationZ(1.0f);
                            break;
                        }
                    }
                    break;
                }
                if (enumC0430c2ArrValues[i13].m1268b() == i12) {
                    view.setTranslationZ(0.0f);
                    break;
                }
                i13++;
            }
            EnumC0430c2.Companion.getClass();
            if (C0426b2.m1265a(i12) && !this.mIsBgCustomized) {
                if (activity != null) {
                    activity.getWindow().getDecorView().setBackgroundColor(getResources().getColor(R.color.sesl_fragment_fgcolor));
                }
                view.setBackgroundColor(getResources().getColor(R.color.sesl_fragment_bgcolor));
            }
            final WeakReference weakReference = new WeakReference(view);
            this.mDisposableHandle = new InterfaceC0905m0() { // from class: androidx.fragment.app.w
                @Override // p021ay.InterfaceC0905m0
                public final void dispose() {
                    Animation animation;
                    Fragment fragment = this.f2087a;
                    fragment.getClass();
                    View view2 = (View) weakReference.get();
                    if (view2 != null && (animation = view2.getAnimation()) != null && !animation.hasEnded()) {
                        Log.d("FragmentManager", "Fragment Animation was canceled by back press");
                        view2.clearAnimation();
                    }
                    fragment.mDisposableHandle = null;
                }
            };
        }
        return null;
    }

    public Animator onCreateAnimator(int i11, boolean z9, int i12) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i11 = this.mContentLayoutId;
        if (i11 != 0) {
            return layoutInflater.inflate(i11, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z9) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC0484q0 abstractC0484q0 = this.mHost;
        AbstractActivityC0464l0 abstractActivityC0464l0 = abstractC0484q0 == null ? null : abstractC0484q0.f2045a;
        if (abstractActivityC0464l0 != null) {
            this.mCalled = false;
            onInflate((Activity) abstractActivityC0464l0, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z9) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z9) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z9) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.m1290O();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            restoreViewState(bundle2 != null ? bundle2.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        abstractC0441f1.f1861H = false;
        abstractC0441f1.f1862I = false;
        abstractC0441f1.f1868O.f1933s = false;
        abstractC0441f1.m1326u(4);
    }

    public void performAttach() {
        Iterator<AbstractC0440f0> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().mo1266a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.m1304b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f2046b);
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator it2 = this.mFragmentManager.f1885p.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0461k1) it2.next()).mo1351e(this);
        }
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        abstractC0441f1.f1861H = false;
        abstractC0441f1.f1862I = false;
        abstractC0441f1.f1868O.f1933s = false;
        abstractC0441f1.m1326u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m1315j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m1290O();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.mo1512a(new C0420a0(this));
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.m1531e(EnumC0553o.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z9 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z9 = true;
        }
        return this.mChildFragmentManager.m1316k(menu, menuInflater) | z9;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m1290O();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C0516z1(this, getViewModelStore(), new RunnableC0502v(0, this));
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.f2105d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.m1482b();
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
        }
        AbstractC0568v0.m1525j(this.mView, this.mViewLifecycleOwner);
        AbstractC0568v0.m1526k(this.mView, this.mViewLifecycleOwner);
        AbstractC10266t6.m19537b(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.mo1501d(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.m1317l();
        this.mLifecycleRegistry.m1531e(EnumC0553o.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.m1326u(1);
        if (this.mView != null) {
            C0516z1 c0516z1 = this.mViewLifecycleOwner;
            c0516z1.m1482b();
            if (c0516z1.f2105d.f2218d.m1509a(EnumC0555p.CREATED)) {
                this.mViewLifecycleOwner.m1481a(EnumC0553o.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        C0534f1 store = getViewModelStore();
        AbstractC6405j.m14278f(store, "store");
        C11611a defaultCreationExtras = C11611a.f44980b;
        AbstractC6405j.m14278f(defaultCreationExtras, "defaultCreationExtras");
        C10725d c10725d = new C10725d(store, C12990a.f48002c, defaultCreationExtras);
        KClass kClassM22195e = AbstractC12670uf.m22195e(C12990a.class);
        String strMo14266i = kClassM22195e.mo14266i();
        if (strMo14266i == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C12940g0 c12940g0 = ((C12990a) c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), kClassM22195e)).f48003b;
        if (c12940g0.f47862c <= 0) {
            this.mPerformedCreateView = false;
        } else {
            c12940g0.m22440d(0).getClass();
            throw new ClassCastException();
        }
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onDetach()"));
        }
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        if (abstractC0441f1.f1863J) {
            return;
        }
        abstractC0441f1.m1317l();
        this.mChildFragmentManager = new C0445g1();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z9) {
        onMultiWindowModeChanged(z9);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m1321p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m1322q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.m1326u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m1481a(EnumC0553o.ON_PAUSE);
        }
        this.mLifecycleRegistry.m1531e(EnumC0553o.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z9) {
        onPictureInPictureModeChanged(z9);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z9 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z9 = true;
        }
        return this.mChildFragmentManager.m1325t(menu) | z9;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean zM1278M = AbstractC0441f1.m1278M(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zM1278M) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zM1278M);
            onPrimaryNavigationFragmentChanged(zM1278M);
            AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
            abstractC0441f1.m1310e0();
            abstractC0441f1.m1323r(abstractC0441f1.f1895z);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.m1290O();
        this.mChildFragmentManager.m1331z(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onResume()"));
        }
        C0573y c0573y = this.mLifecycleRegistry;
        EnumC0553o enumC0553o = EnumC0553o.ON_RESUME;
        c0573y.m1531e(enumC0553o);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f2105d.m1531e(enumC0553o);
        }
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        abstractC0441f1.f1861H = false;
        abstractC0441f1.f1862I = false;
        abstractC0441f1.f1868O.f1933s = false;
        abstractC0441f1.m1326u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.m1290O();
        this.mChildFragmentManager.m1331z(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onStart()"));
        }
        C0573y c0573y = this.mLifecycleRegistry;
        EnumC0553o enumC0553o = EnumC0553o.ON_START;
        c0573y.m1531e(enumC0553o);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f2105d.m1531e(enumC0553o);
        }
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        abstractC0441f1.f1861H = false;
        abstractC0441f1.f1862I = false;
        abstractC0441f1.f1868O.f1933s = false;
        abstractC0441f1.m1326u(5);
    }

    public void performStop() {
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        abstractC0441f1.f1862I = true;
        abstractC0441f1.f1868O.f1933s = true;
        abstractC0441f1.m1326u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m1481a(EnumC0553o.ON_STOP);
        }
        this.mLifecycleRegistry.m1531e(EnumC0553o.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.m1326u(2);
    }

    public final <I, O> AbstractC4446c registerForActivityResult(AbstractC4939b abstractC4939b, InterfaceC4445b interfaceC4445b) {
        C0424b0 c0424b0 = new C0424b0(this);
        if (this.mState > 1) {
            throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        C0428c0 c0428c0 = new C0428c0(this, c0424b0, atomicReference, abstractC4939b, interfaceC4445b);
        if (this.mState >= 0) {
            c0428c0.mo1266a();
        } else {
            this.mOnPreAttachedListeners.add(c0428c0);
        }
        return new C0508x(atomicReference);
    }

    public final AbstractActivityC0464l0 requireActivity() {
        AbstractActivityC0464l0 activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " not attached to a context."));
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.m1296U(bundle);
        AbstractC0441f1 abstractC0441f1 = this.mChildFragmentManager;
        abstractC0441f1.f1861H = false;
        abstractC0441f1.f1862I = false;
        abstractC0441f1.f1868O.f1933s = false;
        abstractC0441f1.m1326u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new C0498t2(AbstractC0073a.m159k("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.m1481a(EnumC0553o.ON_CREATE);
        }
    }

    public InterfaceC0444g0 seslGetOnTransitionCallback() {
        return null;
    }

    public boolean seslIsPredictiveBackEnabled() {
        return this.isPredictiveBackEnabled;
    }

    public void setAnimations(int i11, int i12, int i13, int i14) {
        if (this.mAnimationInfo == null && i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) {
            return;
        }
        m1245b().f1831b = i11;
        m1245b().f1832c = i12;
        m1245b().f1833d = i13;
        m1245b().f1834e = i14;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setFocusedView(View view) {
        m1245b().f1842m = view;
    }

    public void setNextTransition(int i11) {
        if (this.mAnimationInfo == null && i11 == 0) {
            return;
        }
        m1245b();
        this.mAnimationInfo.f1835f = i11;
    }

    public void setPopDirection(boolean z9) {
        if (this.mAnimationInfo == null) {
            return;
        }
        m1245b().f1830a = z9;
    }

    public void setPostOnViewCreatedAlpha(float f11) {
        m1245b().f1841l = f11;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        m1245b();
        C0432d0 c0432d0 = this.mAnimationInfo;
        c0432d0.f1836g = arrayList;
        c0432d0.f1837h = arrayList2;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i11) {
        if (fragment != null) {
            C9717c c9717c = AbstractC9718d.f40101a;
            AbstractC9718d.m18997b(new C9720f(this, "Attempting to set target fragment " + fragment + " with request code " + i11 + " for fragment " + this));
            AbstractC9718d.m18996a(this).getClass();
            EnumC9716b enumC9716b = EnumC9716b.PENALTY_LOG;
        }
        AbstractC0441f1 abstractC0441f1 = this.mFragmentManager;
        AbstractC0441f1 abstractC0441f2 = fragment != null ? fragment.mFragmentManager : null;
        if (abstractC0441f1 != null && abstractC0441f2 != null && abstractC0441f1 != abstractC0441f2) {
            throw new IllegalArgumentException(AbstractC0073a.m159k("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (Fragment fragmentM1247d = fragment; fragmentM1247d != null; fragmentM1247d = fragmentM1247d.m1247d(false)) {
            if (fragmentM1247d.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i11;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo != null) {
            m1245b().getClass();
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public final String getString(int i11, Object... objArr) {
        return getResources().getString(i11, objArr);
    }

    public Animator onCreateAnimator(int i11, boolean z9, boolean z11) {
        InterfaceC0450h2 interfaceC0450h2;
        int i12;
        Animator animatorLoadAnimator;
        C0458j2 c0458j2 = this.mFragmentTransitionHelper;
        if (c0458j2 == null && c0458j2 == null) {
            this.mFragmentTransitionHelper = new C0458j2(this.mView);
        }
        C0458j2 c0458j3 = this.mFragmentTransitionHelper;
        if (c0458j3 == null) {
            return null;
        }
        View view = this.mView;
        if (c0458j3.f1938a != view) {
            c0458j3.f1938a = view;
        }
        Context context = getContext();
        int i13 = 0;
        boolean z12 = context != null && AbstractC12758ze.m22258a(context.getResources().getConfiguration());
        C0458j2 c0458j4 = this.mFragmentTransitionHelper;
        c0458j4.getClass();
        if (!z12) {
            EnumC0446g2 enumC0446g2M1332a = EnumC0446g2.m1332a(i11);
            if (enumC0446g2M1332a == null || (interfaceC0450h2 = (InterfaceC0450h2) C0458j2.f1937g.get(enumC0446g2M1332a)) == null) {
                return null;
            }
            int width = c0458j4.f1938a.getWidth() > 0 ? c0458j4.f1938a.getWidth() : c0458j4.f1940c;
            ViewGroup.LayoutParams layoutParams = c0458j4.f1938a.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                i13 = marginLayoutParams.leftMargin;
                i12 = marginLayoutParams.rightMargin;
            } else {
                i12 = 0;
            }
            return interfaceC0450h2.mo1271a(c0458j4, z9, z11, new C0454i2(width, new int[]{i13, i12}));
        }
        EnumC0446g2 enumC0446g2M1332a2 = EnumC0446g2.m1332a(i11);
        if (enumC0446g2M1332a2 != null) {
            switch (AbstractC0442f2.f1896a[enumC0446g2M1332a2.ordinal()]) {
                case 1:
                case 2:
                    i13 = R.animator.sesl_fragment_open_enter_pop_over;
                    break;
                case 3:
                case 4:
                    i13 = R.animator.sesl_fragment_open_exit_pop_over;
                    break;
                case 5:
                case 6:
                    i13 = R.animator.sesl_fragment_close_enter_pop_over;
                    break;
                case 7:
                case 8:
                    i13 = R.animator.sesl_fragment_close_exit_pop_over;
                    break;
            }
        }
        if (i13 == 0 || (animatorLoadAnimator = AnimatorInflater.loadAnimator(c0458j4.f1939b, i13)) == null) {
            return null;
        }
        return C0458j2.m1344a(animatorLoadAnimator);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        AbstractC0484q0 abstractC0484q0 = this.mHost;
        if (abstractC0484q0 == null) {
            throw new IllegalStateException(AbstractC0073a.m159k("Fragment ", this, " not attached to Activity"));
        }
        AbstractC6405j.m14278f(intent, "intent");
        abstractC0484q0.f2046b.startActivity(intent, bundle);
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC0484q0 abstractC0484q0 = this.mHost;
        if (abstractC0484q0 != null) {
            AbstractActivityC0464l0 abstractActivityC0464l0 = ((C0460k0) abstractC0484q0).f1946e;
            LayoutInflater layoutInflaterCloneInContext = abstractActivityC0464l0.getLayoutInflater().cloneInContext(abstractActivityC0464l0);
            layoutInflaterCloneInContext.setFactory2(this.mChildFragmentManager.f1875f);
            return layoutInflaterCloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }
}
