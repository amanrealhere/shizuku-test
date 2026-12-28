package p564xv;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p294lw.InterfaceC6967a;
import p489uw.C10473f;

/* JADX INFO: renamed from: xv.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C12115h extends AbstractC12113f implements InterfaceC6967a {

    /* JADX INFO: renamed from: b */
    public final Object[] f46049b;

    public C12115h(C10473f c10473f, Object[] objArr) {
        super(c10473f);
        this.f46049b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m21548a() {
        Object c12123p;
        Object[] objArr = this.f46049b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            AbstractC6405j.m14275c(obj);
            Class<?> cls = obj.getClass();
            List list = AbstractC12109d.f46037a;
            if (Enum.class.isAssignableFrom(cls)) {
                c12123p = new C12127t(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                c12123p = new C12114g(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                c12123p = new C12115h(null, (Object[]) obj);
            } else {
                c12123p = obj instanceof Class ? new C12123p(null, (Class) obj) : new C12129v(null, obj);
            }
            arrayList.add(c12123p);
        }
        return arrayList;
    }
}
