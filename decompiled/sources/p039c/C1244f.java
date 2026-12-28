package p039c;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1244f implements InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1264z f5183a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractActivityC1250l f5184b;

    public /* synthetic */ C1244f(C1264z c1264z, AbstractActivityC1250l abstractActivityC1250l) {
        this.f5183a = c1264z;
        this.f5184b = abstractActivityC1250l;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        if (enumC0553o == EnumC0553o.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.f5184b.getOnBackInvokedDispatcher();
            AbstractC6405j.m14277e(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            C1264z c1264z = this.f5183a;
            c1264z.f5251e = onBackInvokedDispatcher;
            c1264z.m2991d(c1264z.f5253g);
        }
    }
}
