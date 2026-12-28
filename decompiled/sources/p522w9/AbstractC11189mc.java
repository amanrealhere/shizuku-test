package p522w9;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import lv.C6960x1;
import lv.InterfaceC6895e0;
import mu.AbstractC7333p;
import p021ay.C0875c0;
import p224iv.C5860x;
import p224iv.EnumC5861y;
import p224iv.InterfaceC5836d;
import p249jv.AbstractC6198a;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7022x;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: w9.mc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11189mc {
    /* JADX INFO: renamed from: a */
    public static final C6960x1 m20488a(InterfaceC5836d interfaceC5836d, List arguments, boolean z9, List annotations) {
        InterfaceC9203i descriptor;
        C6993i0 c6993i0;
        C6989g0 c6989g0;
        AbstractC6405j.m14278f(interfaceC5836d, "<this>");
        AbstractC6405j.m14278f(arguments, "arguments");
        AbstractC6405j.m14278f(annotations, "annotations");
        InterfaceC6895e0 interfaceC6895e0 = interfaceC5836d instanceof InterfaceC6895e0 ? (InterfaceC6895e0) interfaceC5836d : null;
        if (interfaceC6895e0 == null || (descriptor = interfaceC6895e0.getDescriptor()) == null) {
            throw new C0875c0("Cannot create type for an unsupported classifier: " + interfaceC5836d + " (" + interfaceC5836d.getClass() + ')');
        }
        InterfaceC7001m0 interfaceC7001m0Mo13451s = descriptor.mo13451s();
        AbstractC6405j.m14277e(interfaceC7001m0Mo13451s, "getTypeConstructor(...)");
        List parameters = interfaceC7001m0Mo13451s.getParameters();
        AbstractC6405j.m14277e(parameters, "getParameters(...)");
        if (parameters.size() != arguments.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
        }
        if (annotations.isEmpty()) {
            C6993i0.f30074b.getClass();
            c6993i0 = C6993i0.f30075c;
        } else {
            C6993i0.f30074b.getClass();
            c6993i0 = C6993i0.f30075c;
        }
        List parameters2 = interfaceC7001m0Mo13451s.getParameters();
        AbstractC6405j.m14277e(parameters2, "getParameters(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arguments, 10));
        int i11 = 0;
        for (Object obj : arguments) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            C5860x c5860x = (C5860x) obj;
            C6960x1 c6960x1 = (C6960x1) c5860x.f26364b;
            AbstractC7022x abstractC7022x = c6960x1 != null ? c6960x1.f30029a : null;
            EnumC5861y enumC5861y = c5860x.f26363a;
            int i13 = enumC5861y == null ? -1 : AbstractC6198a.f27541a[enumC5861y.ordinal()];
            if (i13 == -1) {
                Object obj2 = parameters2.get(i11);
                AbstractC6405j.m14277e(obj2, "get(...)");
                c6989g0 = new C6989g0((InterfaceC9224s0) obj2);
            } else if (i13 == 1) {
                EnumC6981c1 enumC6981c1 = EnumC6981c1.INVARIANT;
                AbstractC6405j.m14275c(abstractC7022x);
                c6989g0 = new C6989g0(abstractC7022x, enumC6981c1);
            } else if (i13 == 2) {
                EnumC6981c1 enumC6981c2 = EnumC6981c1.IN_VARIANCE;
                AbstractC6405j.m14275c(abstractC7022x);
                c6989g0 = new C6989g0(abstractC7022x, enumC6981c2);
            } else {
                if (i13 != 3) {
                    throw new C0436e0(7);
                }
                EnumC6981c1 enumC6981c3 = EnumC6981c1.OUT_VARIANCE;
                AbstractC6405j.m14275c(abstractC7022x);
                c6989g0 = new C6989g0(abstractC7022x, enumC6981c3);
            }
            arrayList.add(c6989g0);
            i11 = i12;
        }
        return new C6960x1(AbstractC6979c.m15159u(arrayList, c6993i0, interfaceC7001m0Mo13451s, z9), null);
    }
}
