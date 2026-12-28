package p522w9;

import aw.EnumC0842p;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import lv.C6889c2;
import lv.C6891d0;
import lv.C6966z1;
import mu.AbstractC7332o;
import p021ay.C0875c0;
import p224iv.InterfaceC5836d;
import p224iv.InterfaceC5857u;
import p224iv.InterfaceC5858v;

/* JADX INFO: renamed from: w9.kd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11152kd {
    /* JADX INFO: renamed from: a */
    public static final KClass m20444a(InterfaceC5836d interfaceC5836d) {
        Object obj;
        if (interfaceC5836d instanceof KClass) {
            return (KClass) interfaceC5836d;
        }
        if (!(interfaceC5836d instanceof InterfaceC5858v)) {
            throw new C0875c0("Cannot calculate JVM erasure for type: " + interfaceC5836d);
        }
        C6889c2 c6889c2 = ((C6966z1) ((InterfaceC5858v) interfaceC5836d)).f30045b;
        KProperty kProperty = C6966z1.f30043d[0];
        Object objInvoke = c6889c2.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        List list = (List) objInvoke;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC5836d interfaceC5836dMo13406e = ((InterfaceC5857u) next).mo13406e();
            C6891d0 c6891d0 = interfaceC5836dMo13406e instanceof C6891d0 ? (C6891d0) interfaceC5836dMo13406e : null;
            if (c6891d0 != null && c6891d0.m15062B() != EnumC0842p.INTERFACE && c6891d0.m15062B() != EnumC0842p.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        InterfaceC5857u interfaceC5857u = (InterfaceC5857u) obj;
        if (interfaceC5857u == null) {
            interfaceC5857u = (InterfaceC5857u) AbstractC7332o.m15722J(list);
        }
        return interfaceC5857u != null ? m20445b(interfaceC5857u) : AbstractC6416u.f28156a.mo14287b(Object.class);
    }

    /* JADX INFO: renamed from: b */
    public static final KClass m20445b(InterfaceC5857u interfaceC5857u) {
        InterfaceC5836d interfaceC5836dMo13406e = interfaceC5857u.mo13406e();
        if (interfaceC5836dMo13406e != null) {
            return m20444a(interfaceC5836dMo13406e);
        }
        throw new C0875c0("Cannot calculate JVM erasure for type: " + interfaceC5857u);
    }
}
