package p545x9;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import lu.C6867p;
import mu.AbstractC7333p;
import p191hb.C5374f;
import p224iv.InterfaceC5857u;
import p330ny.C7703h;
import p330ny.InterfaceC7696a;
import p434ry.AbstractC9301h1;
import p434ry.AbstractC9354z0;
import p434ry.C9285d;
import p434ry.C9290e0;
import p434ry.C9304i1;
import p434ry.C9328q1;
import p434ry.C9330r0;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: x9.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11761j {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7696a m21074a(KClass kClass, ArrayList arrayList, Function0 function0) {
        InterfaceC7696a c9285d;
        InterfaceC7696a c9304i1;
        AbstractC6405j.m14278f(kClass, "<this>");
        C6417v c6417v = AbstractC6416u.f28156a;
        if (kClass.equals(c6417v.mo14287b(Collection.class)) || kClass.equals(c6417v.mo14287b(List.class)) || kClass.equals(c6417v.mo14287b(List.class)) || kClass.equals(c6417v.mo14287b(ArrayList.class))) {
            c9285d = new C9285d((InterfaceC7696a) arrayList.get(0), 0);
        } else if (kClass.equals(c6417v.mo14287b(HashSet.class))) {
            c9285d = new C9285d((InterfaceC7696a) arrayList.get(0), 1);
        } else if (kClass.equals(c6417v.mo14287b(Set.class)) || kClass.equals(c6417v.mo14287b(Set.class)) || kClass.equals(c6417v.mo14287b(LinkedHashSet.class))) {
            c9285d = new C9285d((InterfaceC7696a) arrayList.get(0), 2);
        } else if (kClass.equals(c6417v.mo14287b(HashMap.class))) {
            c9285d = new C9290e0((InterfaceC7696a) arrayList.get(0), (InterfaceC7696a) arrayList.get(1), 0);
        } else if (kClass.equals(c6417v.mo14287b(Map.class)) || kClass.equals(c6417v.mo14287b(Map.class)) || kClass.equals(c6417v.mo14287b(LinkedHashMap.class))) {
            c9285d = new C9290e0((InterfaceC7696a) arrayList.get(0), (InterfaceC7696a) arrayList.get(1), 1);
        } else {
            if (kClass.equals(c6417v.mo14287b(Map.Entry.class))) {
                InterfaceC7696a keySerializer = (InterfaceC7696a) arrayList.get(0);
                InterfaceC7696a valueSerializer = (InterfaceC7696a) arrayList.get(1);
                AbstractC6405j.m14278f(keySerializer, "keySerializer");
                AbstractC6405j.m14278f(valueSerializer, "valueSerializer");
                c9304i1 = new C9330r0(keySerializer, valueSerializer, 0);
            } else if (kClass.equals(c6417v.mo14287b(Pair.class))) {
                InterfaceC7696a keySerializer2 = (InterfaceC7696a) arrayList.get(0);
                InterfaceC7696a valueSerializer2 = (InterfaceC7696a) arrayList.get(1);
                AbstractC6405j.m14278f(keySerializer2, "keySerializer");
                AbstractC6405j.m14278f(valueSerializer2, "valueSerializer");
                c9304i1 = new C9330r0(keySerializer2, valueSerializer2, 1);
            } else if (kClass.equals(c6417v.mo14287b(C6867p.class))) {
                InterfaceC7696a aSerializer = (InterfaceC7696a) arrayList.get(0);
                InterfaceC7696a bSerializer = (InterfaceC7696a) arrayList.get(1);
                InterfaceC7696a cSerializer = (InterfaceC7696a) arrayList.get(2);
                AbstractC6405j.m14278f(aSerializer, "aSerializer");
                AbstractC6405j.m14278f(bSerializer, "bSerializer");
                AbstractC6405j.m14278f(cSerializer, "cSerializer");
                c9285d = new C9328q1(aSerializer, bSerializer, cSerializer);
            } else if (AbstractC12670uf.m22192b(kClass).isArray()) {
                Object objInvoke = function0.invoke();
                AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                InterfaceC7696a elementSerializer = (InterfaceC7696a) arrayList.get(0);
                AbstractC6405j.m14278f(elementSerializer, "elementSerializer");
                c9304i1 = new C9304i1((KClass) objInvoke, elementSerializer);
            } else {
                c9285d = null;
            }
            c9285d = c9304i1;
        }
        if (c9285d != null) {
            return c9285d;
        }
        InterfaceC7696a[] interfaceC7696aArr = (InterfaceC7696a[]) arrayList.toArray(new InterfaceC7696a[0]);
        return AbstractC9354z0.m18517d(kClass, (InterfaceC7696a[]) Arrays.copyOf(interfaceC7696aArr, interfaceC7696aArr.length));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7696a m21075b(C5374f c5374f, InterfaceC5857u type) {
        AbstractC6405j.m14278f(c5374f, "<this>");
        AbstractC6405j.m14278f(type, "type");
        InterfaceC7696a interfaceC7696aM21084a = AbstractC11773k.m21084a(c5374f, type, true);
        if (interfaceC7696aM21084a != null) {
            return interfaceC7696aM21084a;
        }
        String strMo14268k = AbstractC9354z0.m18521h(type).mo14268k();
        if (strMo14268k == null) {
            strMo14268k = "<local class name not available>";
        }
        throw new C7703h(AbstractC2834b.m8493j("Serializer for class '", strMo14268k, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7696a m21076c(KClass kClass) {
        AbstractC6405j.m14278f(kClass, "<this>");
        InterfaceC7696a interfaceC7696aM18517d = AbstractC9354z0.m18517d(kClass, new InterfaceC7696a[0]);
        return interfaceC7696aM18517d == null ? (InterfaceC7696a) AbstractC9301h1.f38290a.get(kClass) : interfaceC7696aM18517d;
    }

    /* JADX INFO: renamed from: d */
    public static final ArrayList m21077d(C5374f c5374f, List typeArguments, boolean z9) {
        AbstractC6405j.m14278f(c5374f, "<this>");
        AbstractC6405j.m14278f(typeArguments, "typeArguments");
        if (z9) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(typeArguments, 10));
            Iterator it = typeArguments.iterator();
            while (it.hasNext()) {
                arrayList.add(m21075b(c5374f, (InterfaceC5857u) it.next()));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(typeArguments, 10));
        Iterator it2 = typeArguments.iterator();
        while (it2.hasNext()) {
            InterfaceC5857u type = (InterfaceC5857u) it2.next();
            AbstractC6405j.m14278f(type, "type");
            InterfaceC7696a interfaceC7696aM21084a = AbstractC11773k.m21084a(c5374f, type, false);
            if (interfaceC7696aM21084a == null) {
                return null;
            }
            arrayList2.add(interfaceC7696aM21084a);
        }
        return arrayList2;
    }
}
