package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p085d6.C3939e;

/* JADX INFO: renamed from: androidx.lifecycle.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0535g implements InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2148a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f2149b;

    /* JADX INFO: renamed from: c */
    public final Object f2150c;

    public C0535g(InterfaceC0529e defaultLifecycleObserver, InterfaceC0567v interfaceC0567v) {
        AbstractC6405j.m14278f(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f2149b = defaultLifecycleObserver;
        this.f2150c = interfaceC0567v;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        switch (this.f2148a) {
            case 0:
                InterfaceC0529e interfaceC0529e = (InterfaceC0529e) this.f2149b;
                switch (AbstractC0532f.f2146a[enumC0553o.ordinal()]) {
                    case 1:
                        interfaceC0529e.onCreate(lifecycleOwner);
                        break;
                    case 2:
                        interfaceC0529e.onStart(lifecycleOwner);
                        break;
                    case 3:
                        interfaceC0529e.onResume(lifecycleOwner);
                        break;
                    case 4:
                        interfaceC0529e.onPause(lifecycleOwner);
                        break;
                    case 5:
                        interfaceC0529e.onStop(lifecycleOwner);
                        break;
                    case 6:
                        interfaceC0529e.onDestroy(lifecycleOwner);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                InterfaceC0567v interfaceC0567v = (InterfaceC0567v) this.f2150c;
                if (interfaceC0567v != null) {
                    interfaceC0567v.mo1258e(lifecycleOwner, enumC0553o);
                    return;
                }
                return;
            case 1:
                if (enumC0553o == EnumC0553o.ON_START) {
                    ((AbstractC0557q) this.f2149b).mo1513b(this);
                    ((C3939e) this.f2150c).m11373d();
                    return;
                }
                return;
            default:
                HashMap map = ((C0520b) this.f2150c).f2119a;
                List list = (List) map.get(enumC0553o);
                Object obj = this.f2149b;
                C0520b.m1486a(list, lifecycleOwner, enumC0553o, obj);
                C0520b.m1486a((List) map.get(EnumC0553o.ON_ANY), lifecycleOwner, enumC0553o, obj);
                return;
        }
    }

    public C0535g(InterfaceC0569w interfaceC0569w) {
        this.f2149b = interfaceC0569w;
        C0526d c0526d = C0526d.f2127c;
        Class<?> cls = interfaceC0569w.getClass();
        C0520b c0520b = (C0520b) c0526d.f2128a.get(cls);
        this.f2150c = c0520b == null ? c0526d.m1494a(cls, null) : c0520b;
    }

    public C0535g(AbstractC0557q abstractC0557q, C3939e c3939e) {
        this.f2149b = abstractC0557q;
        this.f2150c = c3939e;
    }
}
