package p545x9;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import lu.C6864m;
import mu.AbstractC7333p;
import p191hb.C5374f;
import p224iv.C5860x;
import p224iv.InterfaceC5857u;
import p233j4.C6078q0;
import p330ny.AbstractC7705j;
import p330ny.C7699d;
import p330ny.InterfaceC7696a;
import p434ry.AbstractC9354z0;
import p434ry.InterfaceC9313l1;

/* JADX INFO: renamed from: x9.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11773k {
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7696a m21084a(C5374f c5374f, InterfaceC5857u interfaceC5857u, boolean z9) {
        InterfaceC7696a interfaceC7696aMo15070f;
        InterfaceC7696a interfaceC7696aM21074a;
        C7699d c7699d;
        KClass kClassM18521h = AbstractC9354z0.m18521h(interfaceC5857u);
        boolean zMo13404a = interfaceC5857u.mo13404a();
        List<C5860x> listMo13405d = interfaceC5857u.mo13405d();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo13405d, 10));
        for (C5860x c5860x : listMo13405d) {
            AbstractC6405j.m14278f(c5860x, "<this>");
            InterfaceC5857u interfaceC5857u2 = c5860x.f26364b;
            if (interfaceC5857u2 == null) {
                throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + interfaceC5857u2).toString());
            }
            arrayList.add(interfaceC5857u2);
        }
        if (arrayList.isEmpty()) {
            if (AbstractC9354z0.m18520g(kClassM18521h)) {
                c5374f.getClass();
            }
            InterfaceC9313l1 interfaceC9313l1 = AbstractC7705j.f32188a;
            if (zMo13404a) {
                interfaceC7696aMo15070f = AbstractC7705j.f32189b.mo15070f(kClassM18521h);
            } else {
                interfaceC7696aMo15070f = AbstractC7705j.f32188a.mo15070f(kClassM18521h);
                if (interfaceC7696aMo15070f == null) {
                    interfaceC7696aMo15070f = null;
                }
            }
        } else {
            c5374f.getClass();
            InterfaceC9313l1 interfaceC9313l2 = AbstractC7705j.f32188a;
            Object objM17578m = !zMo13404a ? AbstractC7705j.f32190c.m17578m(kClassM18521h, arrayList) : AbstractC7705j.f32191d.m17578m(kClassM18521h, arrayList);
            if (objM17578m instanceof C6864m) {
                objM17578m = null;
            }
            interfaceC7696aMo15070f = (InterfaceC7696a) objM17578m;
        }
        if (interfaceC7696aMo15070f != null) {
            return interfaceC7696aMo15070f;
        }
        if (arrayList.isEmpty()) {
            interfaceC7696aM21074a = AbstractC11761j.m21076c(kClassM18521h);
            if (interfaceC7696aM21074a == null) {
                c5374f.getClass();
                if (AbstractC9354z0.m18520g(kClassM18521h)) {
                    c7699d = new C7699d(kClassM18521h);
                    interfaceC7696aM21074a = c7699d;
                } else {
                    interfaceC7696aM21074a = null;
                }
            }
            if (interfaceC7696aM21074a != null) {
                if (zMo13404a) {
                    return AbstractC11923w5.m21310a(interfaceC7696aM21074a);
                }
                return interfaceC7696aM21074a;
            }
        } else {
            ArrayList arrayListM21077d = AbstractC11761j.m21077d(c5374f, arrayList, z9);
            if (arrayListM21077d != null) {
                interfaceC7696aM21074a = AbstractC11761j.m21074a(kClassM18521h, arrayListM21077d, new C6078q0(8, arrayList));
                if (interfaceC7696aM21074a == null) {
                    if (AbstractC9354z0.m18520g(kClassM18521h)) {
                        c7699d = new C7699d(kClassM18521h);
                        interfaceC7696aM21074a = c7699d;
                    } else {
                        interfaceC7696aM21074a = null;
                    }
                }
                if (interfaceC7696aM21074a != null) {
                    if (zMo13404a) {
                        return AbstractC11923w5.m21310a(interfaceC7696aM21074a);
                    }
                    return interfaceC7696aM21074a;
                }
            }
        }
        return null;
    }
}
