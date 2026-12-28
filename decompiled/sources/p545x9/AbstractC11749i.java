package p545x9;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8734d;
import p434ry.AbstractC9277b;
import p434ry.AbstractC9354z0;

/* JADX INFO: renamed from: x9.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11749i {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7696a m21057a(AbstractC9277b abstractC9277b, InterfaceC8731a interfaceC8731a, String str) {
        AbstractC6405j.m14278f(abstractC9277b, "<this>");
        InterfaceC7696a interfaceC7696aMo16256a = abstractC9277b.mo16256a(interfaceC8731a, str);
        if (interfaceC7696aMo16256a != null) {
            return interfaceC7696aMo16256a;
        }
        AbstractC9354z0.m18523j(str, abstractC9277b.mo16255c());
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7696a m21058b(AbstractC9277b abstractC9277b, InterfaceC8734d interfaceC8734d, Object value) {
        AbstractC6405j.m14278f(abstractC9277b, "<this>");
        AbstractC6405j.m14278f(value, "value");
        InterfaceC7696a interfaceC7696aMo16257b = abstractC9277b.mo16257b(interfaceC8734d, value);
        if (interfaceC7696aMo16257b != null) {
            return interfaceC7696aMo16257b;
        }
        KClass kClassMo14287b = AbstractC6416u.f28156a.mo14287b(value.getClass());
        KClass baseClass = abstractC9277b.mo16255c();
        AbstractC6405j.m14278f(baseClass, "baseClass");
        String strMo14268k = kClassMo14287b.mo14268k();
        if (strMo14268k == null) {
            strMo14268k = String.valueOf(kClassMo14287b);
        }
        AbstractC9354z0.m18523j(strMo14268k, baseClass);
        throw null;
    }
}
