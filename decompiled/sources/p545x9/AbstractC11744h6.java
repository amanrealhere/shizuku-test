package p545x9;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p434ry.C9307j1;
import py.C8349b;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: x9.h6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11744h6 {
    /* JADX INFO: renamed from: a */
    public static final KClass m21048a(InterfaceC8354g interfaceC8354g) {
        AbstractC6405j.m14278f(interfaceC8354g, "<this>");
        if (interfaceC8354g instanceof C8349b) {
            return ((C8349b) interfaceC8354g).f35380b;
        }
        if (interfaceC8354g instanceof C9307j1) {
            return m21048a(((C9307j1) interfaceC8354g).f38299a);
        }
        return null;
    }
}
