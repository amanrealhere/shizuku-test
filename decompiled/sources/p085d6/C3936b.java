package p085d6;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.C0570w0;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0537g1;
import androidx.lifecycle.InterfaceC0541i;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p039c.AbstractActivityC1250l;
import p039c.C1245g;

/* JADX INFO: renamed from: d6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3936b implements InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20539a;

    /* JADX INFO: renamed from: b */
    public final Object f20540b;

    public /* synthetic */ C3936b(int i11, Object obj) {
        this.f20539a = i11;
        this.f20540b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        switch (this.f20539a) {
            case 0:
                InterfaceC3941g interfaceC3941g = (InterfaceC3941g) this.f20540b;
                if (enumC0553o != EnumC0553o.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                lifecycleOwner.getLifecycle().mo1513b(this);
                Bundle bundleM11370a = interfaceC3941g.getSavedStateRegistry().m11370a("androidx.savedstate.Restarter");
                if (bundleM11370a == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleM11370a.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, C3936b.class.getClassLoader()).asSubclass(InterfaceC3937c.class);
                        AbstractC6405j.m14277e(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                AbstractC6405j.m14277e(objNewInstance, "{\n                constr…wInstance()\n            }");
                                if (!(interfaceC3941g instanceof InterfaceC0537g1)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                }
                                C0534f1 viewModelStore = ((InterfaceC0537g1) interfaceC3941g).getViewModelStore();
                                C3939e savedStateRegistry = interfaceC3941g.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.f2147a;
                                for (String key : new HashSet(linkedHashMap.keySet())) {
                                    AbstractC6405j.m14278f(key, "key");
                                    AbstractC0522b1 abstractC0522b1 = (AbstractC0522b1) linkedHashMap.get(key);
                                    AbstractC6405j.m14275c(abstractC0522b1);
                                    AbstractC0568v0.m1516a(abstractC0522b1, savedStateRegistry, interfaceC3941g.getLifecycle());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.m11373d();
                                }
                            } catch (Exception e2) {
                                throw new RuntimeException(AbstractC2834b.m8492i("Failed to instantiate ", str), e2);
                            }
                        } catch (NoSuchMethodException e11) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
                        }
                    } catch (ClassNotFoundException e12) {
                        throw new RuntimeException(AbstractC2834b.m8493j("Class ", str, " wasn't found"), e12);
                    }
                }
                return;
            case 1:
                new HashMap();
                InterfaceC0541i[] interfaceC0541iArr = (InterfaceC0541i[]) this.f20540b;
                if (interfaceC0541iArr.length > 0) {
                    InterfaceC0541i interfaceC0541i = interfaceC0541iArr[0];
                    throw null;
                }
                if (interfaceC0541iArr.length <= 0) {
                    return;
                }
                InterfaceC0541i interfaceC0541i2 = interfaceC0541iArr[0];
                throw null;
            case 2:
                if (enumC0553o != EnumC0553o.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0553o).toString());
                }
                lifecycleOwner.getLifecycle().mo1513b(this);
                ((C0570w0) this.f20540b).m1527b();
                return;
            default:
                AbstractActivityC1250l abstractActivityC1250l = (AbstractActivityC1250l) this.f20540b;
                if (abstractActivityC1250l.f5217e == null) {
                    C1245g c1245g = (C1245g) abstractActivityC1250l.getLastNonConfigurationInstance();
                    if (c1245g != null) {
                        abstractActivityC1250l.f5217e = c1245g.f5185a;
                    }
                    if (abstractActivityC1250l.f5217e == null) {
                        abstractActivityC1250l.f5217e = new C0534f1();
                    }
                }
                abstractActivityC1250l.f5213a.mo1513b(this);
                return;
        }
    }
}
