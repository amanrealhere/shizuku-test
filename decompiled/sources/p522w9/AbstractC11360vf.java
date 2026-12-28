package p522w9;

import cz.C3604m;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mv.C7350d;
import p086d7.C3950h;

/* JADX INFO: renamed from: w9.vf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11360vf {
    /* JADX INFO: renamed from: a */
    public static final Object m20608a(Class annotationClass, Map map, List methods) {
        AbstractC6405j.m14278f(annotationClass, "annotationClass");
        AbstractC6405j.m14278f(methods, "methods");
        C6866o c6866oM20529b = AbstractC11248pe.m20529b(new C3950h(22, map));
        Object objNewProxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new C7350d(annotationClass, map, AbstractC11248pe.m20529b(new C3604m(12, annotationClass, map, false)), c6866oM20529b, methods));
        AbstractC6405j.m14276d(objNewProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return objNewProxyInstance;
    }
}
