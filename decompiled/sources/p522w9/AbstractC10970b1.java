package p522w9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p038bx.AbstractC1226e;
import p130ex.InterfaceC4354o;
import p225iw.C5870d0;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p432rv.EnumC9199g;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p488uv.C10458r0;
import p489uw.C10473f;
import p565xw.AbstractC12138e;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: w9.b1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10970b1 {
    /* JADX INFO: renamed from: a */
    public static final ArrayList m20336a(ArrayList arrayList, List oldValueParameters, InterfaceC9227u interfaceC9227u) {
        AbstractC6405j.m14278f(oldValueParameters, "oldValueParameters");
        arrayList.size();
        oldValueParameters.size();
        ArrayList<Pair> arrayListM15715C0 = AbstractC7332o.m15715C0(arrayList, oldValueParameters);
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayListM15715C0, 10));
        for (Pair pair : arrayListM15715C0) {
            AbstractC7022x abstractC7022x = (AbstractC7022x) pair.f28131a;
            C10458r0 c10458r0 = (C10458r0) pair.f28132b;
            int i11 = c10458r0.f41801s;
            InterfaceC9542h annotations = c10458r0.getAnnotations();
            C10473f name = c10458r0.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            boolean zM19734a1 = c10458r0.m19734a1();
            boolean z9 = c10458r0.f41797L;
            boolean z11 = c10458r0.f41798M;
            AbstractC7022x abstractC7022xM17085f = c10458r0.f41799Q != null ? AbstractC1226e.m2949j(interfaceC9227u).mo16225e().m17085f(abstractC7022x) : null;
            InterfaceC9216o0 interfaceC9216o0Mo13478o = c10458r0.mo13478o();
            AbstractC6405j.m14277e(interfaceC9216o0Mo13478o, "getSource(...)");
            arrayList2.add(new C10458r0(interfaceC9227u, null, i11, annotations, name, abstractC7022x, zM19734a1, z9, z11, abstractC7022xM17085f, interfaceC9216o0Mo13478o));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public static final C5870d0 m20337b(InterfaceC9196f interfaceC9196f) {
        InterfaceC9196f interfaceC9196f2;
        AbstractC6405j.m14278f(interfaceC9196f, "<this>");
        int i11 = AbstractC1226e.f5141a;
        Iterator it = interfaceC9196f.mo14055n().mo15168i0().mo15193g().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC9196f2 = null;
                break;
            }
            AbstractC7022x abstractC7022x = (AbstractC7022x) it.next();
            if (!AbstractC8039i.m17079x(abstractC7022x)) {
                InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
                int i12 = AbstractC12138e.f46073a;
                if (AbstractC12138e.m21578m(interfaceC9203iMo13435f, EnumC9199g.CLASS) || AbstractC12138e.m21578m(interfaceC9203iMo13435f, EnumC9199g.ENUM_CLASS)) {
                    AbstractC6405j.m14276d(interfaceC9203iMo13435f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC9196f2 = (InterfaceC9196f) interfaceC9203iMo13435f;
                    break;
                }
            }
        }
        if (interfaceC9196f2 == null) {
            return null;
        }
        InterfaceC4354o interfaceC4354oMo13442L = interfaceC9196f2.mo13442L();
        C5870d0 c5870d0 = interfaceC4354oMo13442L instanceof C5870d0 ? (C5870d0) interfaceC4354oMo13442L : null;
        return c5870d0 == null ? m20337b(interfaceC9196f2) : c5870d0;
    }
}
