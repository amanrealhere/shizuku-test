package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import cy.C3583d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6862k;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p085d6.C3936b;
import p085d6.C3939e;
import p085d6.InterfaceC3938d;
import p085d6.InterfaceC3941g;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p321nd.C7539a;
import p405qu.C8703g;
import p457t9.C9781v;
import p499v8.C10725d;
import p500v9.C10736h;
import p534wx.AbstractC11564l;
import p541x4.AbstractC11612b;
import p541x4.C11611a;
import p541x4.C11613c;
import p545x9.AbstractC11960z6;
import p574y4.C12266a;
import p574y4.C12268c;
import p578y9.AbstractC12670uf;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.lifecycle.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0568v0 {

    /* JADX INFO: renamed from: a */
    public static final C9781v f2205a = new C9781v();

    /* JADX INFO: renamed from: b */
    public static final C10736h f2206b = new C10736h(1);

    /* JADX INFO: renamed from: c */
    public static final C7539a f2207c = new C7539a(1);

    /* JADX INFO: renamed from: d */
    public static final C12268c f2208d = new C12268c();

    /* JADX INFO: renamed from: a */
    public static final void m1516a(AbstractC0522b1 abstractC0522b1, C3939e registry, AbstractC0557q lifecycle) {
        AbstractC6405j.m14278f(registry, "registry");
        AbstractC6405j.m14278f(lifecycle, "lifecycle");
        C0564t0 c0564t0 = (C0564t0) abstractC0522b1.m1490c("androidx.lifecycle.savedstate.vm.tag");
        if (c0564t0 == null || c0564t0.f2203c) {
            return;
        }
        c0564t0.m1515a(lifecycle, registry);
        EnumC0555p enumC0555p = ((C0573y) lifecycle).f2218d;
        if (enumC0555p == EnumC0555p.INITIALIZED || enumC0555p.m1509a(EnumC0555p.STARTED)) {
            registry.m11373d();
        } else {
            lifecycle.mo1512a(new C0535g(lifecycle, registry));
        }
    }

    /* JADX INFO: renamed from: b */
    public static SavedStateHandle m1517b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new SavedStateHandle();
            }
            HashMap map = new HashMap();
            for (String key : bundle2.keySet()) {
                AbstractC6405j.m14277e(key, "key");
                map.put(key, bundle2.get(key));
            }
            return new SavedStateHandle(map);
        }
        ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
        AbstractC6405j.m14275c(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(StateHandler.VALUES);
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = parcelableArrayList.get(i11);
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i11));
        }
        return new SavedStateHandle(linkedHashMap);
    }

    /* JADX INFO: renamed from: c */
    public static final SavedStateHandle m1518c(C11613c c11613c) {
        LinkedHashMap linkedHashMap = c11613c.f44981a;
        InterfaceC3941g interfaceC3941g = (InterfaceC3941g) linkedHashMap.get(f2205a);
        if (interfaceC3941g == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC0537g1 interfaceC0537g1 = (InterfaceC0537g1) linkedHashMap.get(f2206b);
        if (interfaceC0537g1 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f2207c);
        String str = (String) linkedHashMap.get(C12268c.f46492a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        InterfaceC3938d interfaceC3938dM11371b = interfaceC3941g.getSavedStateRegistry().m11371b();
        C0570w0 c0570w0 = interfaceC3938dM11371b instanceof C0570w0 ? (C0570w0) interfaceC3938dM11371b : null;
        if (c0570w0 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = m1522g(interfaceC0537g1).f2215b;
        SavedStateHandle savedStateHandle = (SavedStateHandle) linkedHashMap2.get(str);
        if (savedStateHandle != null) {
            return savedStateHandle;
        }
        Class[] clsArr = SavedStateHandle.f2107f;
        c0570w0.m1527b();
        Bundle bundle2 = c0570w0.f2211c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = c0570w0.f2211c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = c0570w0.f2211c;
        if (bundle5 != null && bundle5.isEmpty()) {
            c0570w0.f2211c = null;
        }
        SavedStateHandle savedStateHandleM1517b = m1517b(bundle3, bundle);
        linkedHashMap2.put(str, savedStateHandleM1517b);
        return savedStateHandleM1517b;
    }

    /* JADX INFO: renamed from: d */
    public static final void m1519d(InterfaceC3941g interfaceC3941g) {
        EnumC0555p enumC0555p = ((C0573y) interfaceC3941g.getLifecycle()).f2218d;
        if (enumC0555p != EnumC0555p.INITIALIZED && enumC0555p != EnumC0555p.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (interfaceC3941g.getSavedStateRegistry().m11371b() == null) {
            C0570w0 c0570w0 = new C0570w0(interfaceC3941g.getSavedStateRegistry(), (InterfaceC0537g1) interfaceC3941g);
            interfaceC3941g.getSavedStateRegistry().m11372c("androidx.lifecycle.internal.SavedStateHandlesProvider", c0570w0);
            interfaceC3941g.getLifecycle().mo1512a(new C3936b(2, c0570w0));
        }
    }

    /* JADX INFO: renamed from: e */
    public static final LifecycleOwner m1520e(View view) {
        AbstractC6405j.m14278f(view, "<this>");
        return (LifecycleOwner) AbstractC11564l.m20812e(AbstractC11564l.m20818k(AbstractC11564l.m20814g(view, C0540h1.f2151c), C0540h1.f2152d));
    }

    /* JADX INFO: renamed from: f */
    public static final C0561s m1521f(LifecycleOwner lifecycleOwner) {
        C0561s c0561s;
        C3583d c3583d;
        Continuation continuation;
        AbstractC6405j.m14278f(lifecycleOwner, "<this>");
        AbstractC0557q lifecycle = lifecycleOwner.getLifecycle();
        AbstractC6405j.m14278f(lifecycle, "<this>");
        AtomicReference atomicReference = lifecycle.f2192a;
        do {
            C0561s c0561s2 = (C0561s) atomicReference.get();
            if (c0561s2 != null) {
                return c0561s2;
            }
            C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
            C6237f c6237f = AbstractC0899k0.f3948a;
            c3583d = AbstractC5528m.f25392a;
            c0561s = new C0561s(lifecycle, AbstractC11960z6.m21366c(c3583d.f19415f, c0921r1M2363e));
            continuation = null;
        } while (!atomicReference.compareAndSet(null, c0561s));
        AbstractC0878d0.m2345C(c0561s, c3583d.f19415f, null, new C0559r(c0561s, continuation, 0), 2);
        return c0561s;
    }

    /* JADX INFO: renamed from: g */
    public static final C0572x0 m1522g(InterfaceC0537g1 interfaceC0537g1) {
        C0566u0 c0566u0 = new C0566u0();
        C0534f1 store = interfaceC0537g1.getViewModelStore();
        AbstractC11612b defaultCreationExtras = interfaceC0537g1 instanceof InterfaceC0543j ? ((InterfaceC0543j) interfaceC0537g1).getDefaultViewModelCreationExtras() : C11611a.f44980b;
        AbstractC6405j.m14278f(store, "store");
        AbstractC6405j.m14278f(defaultCreationExtras, "defaultCreationExtras");
        return (C0572x0) new C10725d(store, c0566u0, defaultCreationExtras).m20063d("androidx.lifecycle.internal.SavedStateHandlesVM", AbstractC12670uf.m22195e(C0572x0.class));
    }

    /* JADX INFO: renamed from: h */
    public static final C12266a m1523h(AbstractC0522b1 abstractC0522b1) {
        C12266a c12266a;
        AbstractC6405j.m14278f(abstractC0522b1, "<this>");
        synchronized (f2208d) {
            c12266a = (C12266a) abstractC0522b1.m1490c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (c12266a == null) {
                CoroutineContext coroutineContext = C8703g.f36530a;
                try {
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    coroutineContext = AbstractC5528m.f25392a.f19415f;
                } catch (IllegalStateException | C6862k unused) {
                }
                C12266a c12266a2 = new C12266a(coroutineContext.mo2091j(AbstractC0878d0.m2363e()));
                abstractC0522b1.m1488a(c12266a2, "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
                c12266a = c12266a2;
            }
        }
        return c12266a;
    }

    /* JADX INFO: renamed from: i */
    public static final Object m1524i(AbstractC0557q abstractC0557q, EnumC0555p enumC0555p, Function2 function2, AbstractC9534h abstractC9534h) {
        Object objM2372n;
        if (enumC0555p != EnumC0555p.INITIALIZED) {
            return (((C0573y) abstractC0557q).f2218d != EnumC0555p.DESTROYED && (objM2372n = AbstractC0878d0.m2372n(new C0550m0(abstractC0557q, enumC0555p, function2, (Continuation) null), abstractC9534h)) == EnumC9174a.COROUTINE_SUSPENDED) ? objM2372n : Unit.f28134a;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    /* JADX INFO: renamed from: j */
    public static final void m1525j(View view, LifecycleOwner lifecycleOwner) {
        AbstractC6405j.m14278f(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, lifecycleOwner);
    }

    /* JADX INFO: renamed from: k */
    public static final void m1526k(View view, InterfaceC0537g1 interfaceC0537g1) {
        AbstractC6405j.m14278f(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, interfaceC0537g1);
    }
}
