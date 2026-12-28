package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.AbstractC0524c0;
import androidx.lifecycle.AbstractC0527d0;
import androidx.lifecycle.AbstractC0530e0;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0521b0;
import androidx.lifecycle.InterfaceC0536g0;
import p004a3.AbstractC0073a;
import p039c.DialogC1251m;
import p474u9.AbstractC10266t6;
import p537x.C11578c;
import p537x.C11581f;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.fragment.app.u */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0499u extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private boolean mCreatingDialog;
    private Dialog mDialog;
    private boolean mDismissed;
    private Handler mHandler;
    private boolean mShownByMe;
    private boolean mViewDestroyed;
    private Runnable mDismissRunnable = new RunnableC0483q(0, this);
    private DialogInterface.OnCancelListener mOnCancelListener = new DialogInterfaceOnCancelListenerC0487r(this);
    private DialogInterface.OnDismissListener mOnDismissListener = new DialogInterfaceOnDismissListenerC0491s(this);
    private int mStyle = 0;
    private int mTheme = 0;
    private boolean mCancelable = true;
    private boolean mShowsDialog = true;
    private int mBackStackId = -1;
    private InterfaceC0536g0 mObserver = new C0424b0(this);
    private boolean mDialogCreated = false;

    @Override // androidx.fragment.app.Fragment
    public AbstractC0476o0 createFragmentContainer() {
        return new C0495t(this, new C0514z(this));
    }

    public void dismiss() {
        m1445f(false, false);
    }

    public void dismissAllowingStateLoss() {
        m1445f(true, false);
    }

    /* JADX INFO: renamed from: f */
    public final void m1445f(boolean z9, boolean z11) {
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    onDismiss(this.mDialog);
                } else {
                    this.mHandler.post(this.mDismissRunnable);
                }
            }
        }
        this.mViewDestroyed = true;
        if (this.mBackStackId >= 0) {
            AbstractC0441f1 parentFragmentManager = getParentFragmentManager();
            int i11 = this.mBackStackId;
            parentFragmentManager.getClass();
            if (i11 < 0) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Bad id: "));
            }
            parentFragmentManager.m1329x(new C0433d1(parentFragmentManager, i11), z9);
            this.mBackStackId = -1;
            return;
        }
        AbstractC0441f1 parentFragmentManager2 = getParentFragmentManager();
        parentFragmentManager2.getClass();
        C0419a c0419a = new C0419a(parentFragmentManager2);
        c0419a.f1792p = true;
        AbstractC0441f1 abstractC0441f1 = this.mFragmentManager;
        if (abstractC0441f1 != null && abstractC0441f1 != c0419a.f1794r) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        c0419a.m1250b(new C0485q1(this, 3));
        if (z9) {
            c0419a.m1254f(true, true);
        } else {
            c0419a.m1253e();
        }
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public int getTheme() {
        return this.mTheme;
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Object obj;
        super.onAttach(context);
        AbstractC0530e0 viewLifecycleOwnerLiveData = getViewLifecycleOwnerLiveData();
        InterfaceC0536g0 interfaceC0536g0 = this.mObserver;
        viewLifecycleOwnerLiveData.getClass();
        AbstractC0530e0.m1498a("observeForever");
        C0521b0 c0521b0 = new C0521b0(viewLifecycleOwnerLiveData, interfaceC0536g0);
        C11581f c11581f = viewLifecycleOwnerLiveData.f2136b;
        C11578c c11578cMo20849e = c11581f.mo20849e(interfaceC0536g0);
        if (c11578cMo20849e != null) {
            obj = c11578cMo20849e.f44808b;
        } else {
            C11578c c11578c = new C11578c(interfaceC0536g0, c0521b0);
            c11581f.f44817d++;
            C11578c c11578c2 = c11581f.f44815b;
            if (c11578c2 == null) {
                c11581f.f44814a = c11578c;
                c11581f.f44815b = c11578c;
            } else {
                c11578c2.f44809c = c11578c;
                c11578c.f44810d = c11578c2;
                c11581f.f44815b = c11578c;
            }
            obj = null;
        }
        AbstractC0527d0 abstractC0527d0 = (AbstractC0527d0) obj;
        if (abstractC0527d0 instanceof AbstractC0524c0) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC0527d0 == null) {
            c0521b0.m1495a(true);
        }
        if (this.mShownByMe) {
            return;
        }
        this.mDismissed = false;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mHandler = new Handler();
        this.mShowsDialog = this.mContainerId == 0;
        if (bundle != null) {
            this.mStyle = bundle.getInt("android:style", 0);
            this.mTheme = bundle.getInt("android:theme", 0);
            this.mCancelable = bundle.getBoolean("android:cancelable", true);
            this.mShowsDialog = bundle.getBoolean("android:showsDialog", this.mShowsDialog);
            this.mBackStackId = bundle.getInt("android:backStackId", -1);
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("SeslDialogFragment", "onCreateDialog called for DialogFragment " + this);
        }
        return new DialogC1251m(requireContext(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = true;
            dialog.setOnDismissListener(null);
            this.mDialog.dismiss();
            if (!this.mDismissed) {
                onDismiss(this.mDialog);
            }
            this.mDialog = null;
            this.mDialogCreated = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
        AbstractC0530e0 viewLifecycleOwnerLiveData = getViewLifecycleOwnerLiveData();
        InterfaceC0536g0 interfaceC0536g0 = this.mObserver;
        viewLifecycleOwnerLiveData.getClass();
        AbstractC0530e0.m1498a("removeObserver");
        AbstractC0527d0 abstractC0527d0 = (AbstractC0527d0) viewLifecycleOwnerLiveData.f2136b.mo20850f(interfaceC0536g0);
        if (abstractC0527d0 == null) {
            return;
        }
        abstractC0527d0.getClass();
        abstractC0527d0.m1495a(false);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.mViewDestroyed) {
            return;
        }
        if (AbstractC0441f1.m1276J(3)) {
            Log.d("SeslDialogFragment", "onDismiss called for DialogFragment " + this);
        }
        m1445f(true, true);
    }

    public View onFindViewById(int i11) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog.findViewById(i11);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflater = getLayoutInflater(bundle);
        boolean z9 = this.mShowsDialog;
        if (z9 && !this.mCreatingDialog) {
            if (z9 && !this.mDialogCreated) {
                try {
                    this.mCreatingDialog = true;
                    Dialog dialogOnCreateDialog = onCreateDialog(bundle);
                    this.mDialog = dialogOnCreateDialog;
                    if (this.mShowsDialog) {
                        setupDialog(dialogOnCreateDialog, this.mStyle);
                        Context context = getContext();
                        if (context instanceof Activity) {
                            this.mDialog.setOwnerActivity((Activity) context);
                        }
                        this.mDialog.setCancelable(this.mCancelable);
                        this.mDialog.setOnCancelListener(this.mOnCancelListener);
                        this.mDialog.setOnDismissListener(this.mOnDismissListener);
                        this.mDialogCreated = true;
                    } else {
                        this.mDialog = null;
                    }
                    this.mCreatingDialog = false;
                } catch (Throwable th2) {
                    this.mCreatingDialog = false;
                    throw th2;
                }
            }
            if (AbstractC0441f1.m1276J(2)) {
                Log.d("SeslDialogFragment", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.mDialog;
            if (dialog != null) {
                return layoutInflater.cloneInContext(dialog.getContext());
            }
        } else if (AbstractC0441f1.m1276J(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.mShowsDialog) {
                AbstractC0073a.m145A("mShowsDialog = false: ", str, "SeslDialogFragment");
                return layoutInflater;
            }
            AbstractC0073a.m145A("mCreatingDialog = true: ", str, "SeslDialogFragment");
        }
        return layoutInflater;
    }

    public boolean onHasView() {
        return this.mDialogCreated;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i11 = this.mStyle;
        if (i11 != 0) {
            bundle.putInt("android:style", i11);
        }
        int i12 = this.mTheme;
        if (i12 != 0) {
            bundle.putInt("android:theme", i12);
        }
        boolean z9 = this.mCancelable;
        if (!z9) {
            bundle.putBoolean("android:cancelable", z9);
        }
        boolean z11 = this.mShowsDialog;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i13 = this.mBackStackId;
        if (i13 != -1) {
            bundle.putInt("android:backStackId", i13);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = false;
            dialog.show();
            View decorView = this.mDialog.getWindow().getDecorView();
            AbstractC0568v0.m1525j(decorView, this);
            AbstractC0568v0.m1526k(decorView, this);
            AbstractC10266t6.m19537b(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.mDialog == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.mDialog.onRestoreInstanceState(bundle2);
    }

    public void setShowsDialog(boolean z9) {
        this.mShowsDialog = z9;
    }

    public void setupDialog(Dialog dialog, int i11) {
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void show(AbstractC0441f1 abstractC0441f1, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        abstractC0441f1.getClass();
        C0419a c0419a = new C0419a(abstractC0441f1);
        c0419a.f1792p = true;
        c0419a.m1255g(0, this, str, 1);
        c0419a.m1253e();
    }
}
