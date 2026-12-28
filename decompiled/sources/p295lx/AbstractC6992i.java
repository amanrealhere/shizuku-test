package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import p142f8.C4652l;
import p271kx.C6455o;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: lx.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6992i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ KProperty[] f30072a;

    /* JADX INFO: renamed from: b */
    public static final C4652l f30073b;

    static {
        C6410o c6410o = new C6410o(AbstractC6992i.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1);
        C6417v c6417v = AbstractC6416u.f28156a;
        f30072a = new KProperty[]{c6417v.mo14292g(c6410o)};
        C6455o c6455o = C6993i0.f30074b;
        KClass kClassMo14287b = c6417v.mo14287b(C6990h.class);
        c6455o.getClass();
        String strMo14266i = kClassMo14287b.mo14266i();
        AbstractC6405j.m14275c(strMo14266i);
        f30073b = new C4652l(c6455o.m14362u(strMo14266i), 7);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC9542h m15200a(C6993i0 c6993i0) {
        InterfaceC9542h interfaceC9542h;
        AbstractC6405j.m14278f(c6993i0, "<this>");
        C6990h c6990h = (C6990h) f30073b.mo11628g(c6993i0, f30072a[0]);
        return (c6990h == null || (interfaceC9542h = c6990h.f30069a) == null) ? C9541g.f39176a : interfaceC9542h;
    }
}
