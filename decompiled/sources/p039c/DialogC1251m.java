package p039c;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.AbstractC6405j;
import p015ak.RunnableC0272g;
import p085d6.C3939e;
import p085d6.C3940f;
import p085d6.InterfaceC3941g;
import p474u9.AbstractC10266t6;
import p474u9.AbstractC10269u;

/* JADX INFO: renamed from: c.m */
/* JADX INFO: loaded from: classes.dex */
public class DialogC1251m extends Dialog implements LifecycleOwner, InterfaceC1238b0, InterfaceC3941g {
    private C0573y _lifecycleRegistry;
    private final C1264z onBackPressedDispatcher;
    private final C3940f savedStateRegistryController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC1251m(Context context, int i11) {
        super(context, i11);
        AbstractC6405j.m14278f(context, "context");
        this.savedStateRegistryController = new C3940f(this);
        this.onBackPressedDispatcher = new C1264z(new RunnableC0272g(5, this));
    }

    /* JADX INFO: renamed from: a */
    public static void m2985a(DialogC1251m dialogC1251m) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC6405j.m14278f(view, "view");
        initializeViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC0557q getLifecycle() {
        C0573y c0573y = this._lifecycleRegistry;
        if (c0573y != null) {
            return c0573y;
        }
        C0573y c0573y2 = new C0573y(this);
        this._lifecycleRegistry = c0573y2;
        return c0573y2;
    }

    @Override // p039c.InterfaceC1238b0
    public final C1264z getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    @Override // p085d6.InterfaceC3941g
    public C3939e getSavedStateRegistry() {
        return this.savedStateRegistryController.f20548b;
    }

    public void initializeViewTreeOwners() {
        Window window = getWindow();
        AbstractC6405j.m14275c(window);
        View decorView = window.getDecorView();
        AbstractC6405j.m14277e(decorView, "window!!.decorView");
        AbstractC0568v0.m1525j(decorView, this);
        Window window2 = getWindow();
        AbstractC6405j.m14275c(window2);
        View decorView2 = window2.getDecorView();
        AbstractC6405j.m14277e(decorView2, "window!!.decorView");
        AbstractC10269u.m19540a(decorView2, this);
        Window window3 = getWindow();
        AbstractC6405j.m14275c(window3);
        View decorView3 = window3.getDecorView();
        AbstractC6405j.m14277e(decorView3, "window!!.decorView");
        AbstractC10266t6.m19537b(decorView3, this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.onBackPressedDispatcher.m2990c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1264z c1264z = this.onBackPressedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
        AbstractC6405j.m14277e(onBackInvokedDispatcher, "onBackInvokedDispatcher");
        c1264z.f5251e = onBackInvokedDispatcher;
        c1264z.m2991d(c1264z.f5253g);
        this.savedStateRegistryController.m11375b(bundle);
        C0573y c0573y = this._lifecycleRegistry;
        if (c0573y == null) {
            c0573y = new C0573y(this);
            this._lifecycleRegistry = c0573y;
        }
        c0573y.m1531e(EnumC0553o.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        AbstractC6405j.m14277e(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.savedStateRegistryController.m11376c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        C0573y c0573y = this._lifecycleRegistry;
        if (c0573y == null) {
            c0573y = new C0573y(this);
            this._lifecycleRegistry = c0573y;
        }
        c0573y.m1531e(EnumC0553o.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        C0573y c0573y = this._lifecycleRegistry;
        if (c0573y == null) {
            c0573y = new C0573y(this);
            this._lifecycleRegistry = c0573y;
        }
        c0573y.m1531e(EnumC0553o.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i11) {
        initializeViewTreeOwners();
        super.setContentView(i11);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        AbstractC6405j.m14278f(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC6405j.m14278f(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view, layoutParams);
    }
}
