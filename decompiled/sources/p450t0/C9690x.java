package p450t0;

import android.content.Context;
import p081d2.AbstractC3787q0;
import p108e0.AbstractC4111g;
import p108e0.C4099c;
import p108e0.C4105e;
import p108e0.InterfaceC4102d;

/* JADX INFO: renamed from: t0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C9690x implements InterfaceC9628c2 {
    @Override // p450t0.InterfaceC9628c2
    /* JADX INFO: renamed from: a */
    public final Object mo18740a(InterfaceC9631d1 interfaceC9631d1) {
        C9620a2 c9620a2 = AbstractC3787q0.f20152b;
        interfaceC9631d1.getClass();
        if (((Context) C9629d.m18749G(interfaceC9631d1, c9620a2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
            return AbstractC4111g.f21060b;
        }
        InterfaceC4102d.f21022a.getClass();
        return C4099c.f21016c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9690x)) {
            return false;
        }
        Object obj2 = C4105e.f21035c;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C4105e.f21035c.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + C4105e.f21035c + ')';
    }
}
