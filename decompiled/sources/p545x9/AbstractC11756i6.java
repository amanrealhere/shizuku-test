package p545x9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p566xx.AbstractC12165o;
import py.C8348a;
import py.C8355h;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: x9.i6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11756i6 {
    /* JADX INFO: renamed from: a */
    public static final C8355h m21067a(String str, InterfaceC8354g[] interfaceC8354gArr, Function1 function1) {
        if (AbstractC12165o.m21648C(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C8348a c8348a = new C8348a(str);
        function1.invoke(c8348a);
        return new C8355h(str, C8358k.f35407b, c8348a.f35374c.size(), AbstractC7329l.m15681O(interfaceC8354gArr), c8348a);
    }

    /* JADX INFO: renamed from: b */
    public static final C8355h m21068b(String serialName, AbstractC11768j6 abstractC11768j6, InterfaceC8354g[] interfaceC8354gArr, Function1 function1) {
        AbstractC6405j.m14278f(serialName, "serialName");
        if (AbstractC12165o.m21648C(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (abstractC11768j6.equals(C8358k.f35407b)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C8348a c8348a = new C8348a(serialName);
        function1.invoke(c8348a);
        return new C8355h(serialName, abstractC11768j6, c8348a.f35374c.size(), AbstractC7329l.m15681O(interfaceC8354gArr), c8348a);
    }

    /* JADX INFO: renamed from: c */
    public static C8355h m21069c(String serialName, AbstractC11768j6 abstractC11768j6, InterfaceC8354g[] interfaceC8354gArr) {
        AbstractC6405j.m14278f(serialName, "serialName");
        if (AbstractC12165o.m21648C(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (abstractC11768j6.equals(C8358k.f35407b)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C8348a c8348a = new C8348a(serialName);
        return new C8355h(serialName, abstractC11768j6, c8348a.f35374c.size(), AbstractC7329l.m15681O(interfaceC8354gArr), c8348a);
    }
}
