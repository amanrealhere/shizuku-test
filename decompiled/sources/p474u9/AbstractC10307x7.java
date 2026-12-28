package p474u9;

import cx.EnumC3577c;
import gw.C5195f;
import gw.InterfaceC5192c;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p038bx.AbstractC1226e;
import p129ew.AbstractC4315e;
import p295lx.AbstractC7022x;
import p328nw.AbstractC7673l;
import p328nw.C7671j;
import p328nw.C7672k;
import p328nw.C7682u;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10447m;
import p488uv.C10458r0;
import p490ux.C10480c;
import p522w9.AbstractC11193mg;
import p545x9.AbstractC11732g6;

/* JADX INFO: renamed from: u9.x7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10307x7 {
    /* JADX INFO: renamed from: a */
    public static boolean m19563a(InterfaceC9184b superDescriptor, InterfaceC9184b subDescriptor) {
        AbstractC6405j.m14278f(superDescriptor, "superDescriptor");
        AbstractC6405j.m14278f(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof C5195f) || !(superDescriptor instanceof InterfaceC9227u)) {
            return false;
        }
        C5195f c5195f = (C5195f) subDescriptor;
        c5195f.mo16231Q().size();
        InterfaceC9227u interfaceC9227u = (InterfaceC9227u) superDescriptor;
        interfaceC9227u.mo16231Q().size();
        List listMo16231Q = c5195f.mo16224a().mo16231Q();
        AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
        List listMo16231Q2 = interfaceC9227u.mo16224a().mo16231Q();
        AbstractC6405j.m14277e(listMo16231Q2, "getValueParameters(...)");
        for (Pair pair : AbstractC7332o.m15715C0(listMo16231Q, listMo16231Q2)) {
            C10458r0 c10458r0 = (C10458r0) pair.f28131a;
            C10458r0 c10458r1 = (C10458r0) pair.f28132b;
            AbstractC6405j.m14275c(c10458r0);
            boolean z9 = m19564b((InterfaceC9227u) subDescriptor, c10458r0) instanceof C7672k;
            AbstractC6405j.m14275c(c10458r1);
            if (z9 != (m19564b(interfaceC9227u, c10458r1) instanceof C7672k)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0113, code lost:
    
        if (p038bx.AbstractC1226e.m2946g(r0).equals(p038bx.AbstractC1226e.m2946g(r2)) != false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC7673l m19564b(InterfaceC9227u f11, C10458r0 c10458r0) {
        InterfaceC9209l interfaceC9209lMo14041j;
        InterfaceC9196f interfaceC9196f;
        InterfaceC9196f interfaceC9196f2;
        InterfaceC9227u interfaceC9227uM11780a;
        AbstractC6405j.m14278f(f11, "f");
        boolean zM14274b = AbstractC6405j.m14274b(((AbstractC10447m) f11).getName().m19776b(), "remove");
        C10480c c10480c = C10480c.f41931a;
        if (!zM14274b || f11.mo16231Q().size() != 1 || (AbstractC1226e.m2950k(f11).mo14041j() instanceof InterfaceC5192c) || AbstractC8039i.m17081z(f11)) {
            if (f11.mo16231Q().size() == 1) {
                interfaceC9209lMo14041j = f11.mo14041j();
                if (interfaceC9209lMo14041j instanceof InterfaceC9196f) {
                    interfaceC9196f = (InterfaceC9196f) interfaceC9209lMo14041j;
                } else {
                    interfaceC9196f = null;
                }
                if (interfaceC9196f != null) {
                    List listMo16231Q = f11.mo16231Q();
                    AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                    InterfaceC9203i interfaceC9203iMo13435f = ((C10458r0) AbstractC7332o.m15749k0(listMo16231Q)).getType().mo15168i0().mo13435f();
                    interfaceC9196f2 = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
                    if (interfaceC9196f2 != null) {
                        if (AbstractC8039i.m17078t(interfaceC9196f) != null) {
                        }
                    }
                }
            }
            AbstractC7022x type = c10458r0.getType();
            AbstractC6405j.m14277e(type, "getType(...)");
            return (AbstractC7673l) AbstractC11193mg.m20493b(type, C7682u.f32144i, c10480c);
        }
        List listMo16231Q2 = f11.mo16224a().mo16231Q();
        AbstractC6405j.m14277e(listMo16231Q2, "getValueParameters(...)");
        AbstractC7022x type2 = ((C10458r0) AbstractC7332o.m15749k0(listMo16231Q2)).getType();
        AbstractC6405j.m14277e(type2, "getType(...)");
        C7682u c7682u = C7682u.f32144i;
        AbstractC7673l abstractC7673l = (AbstractC7673l) AbstractC11193mg.m20493b(type2, c7682u, c10480c);
        C7672k c7672k = abstractC7673l instanceof C7672k ? (C7672k) abstractC7673l : null;
        if ((c7672k != null ? c7672k.f32130i : null) != EnumC3577c.INT || (interfaceC9227uM11780a = AbstractC4315e.m11780a(f11)) == null) {
            if (f11.mo16231Q().size() == 1) {
                interfaceC9209lMo14041j = f11.mo14041j();
                if (interfaceC9209lMo14041j instanceof InterfaceC9196f) {
                    interfaceC9196f = (InterfaceC9196f) interfaceC9209lMo14041j;
                } else {
                    interfaceC9196f = null;
                }
                if (interfaceC9196f != null) {
                    List listMo16231Q3 = f11.mo16231Q();
                    AbstractC6405j.m14277e(listMo16231Q3, "getValueParameters(...)");
                    InterfaceC9203i interfaceC9203iMo13435f2 = ((C10458r0) AbstractC7332o.m15749k0(listMo16231Q3)).getType().mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f2 instanceof InterfaceC9196f) {
                    }
                    if (interfaceC9196f2 != null) {
                        if (AbstractC8039i.m17078t(interfaceC9196f) != null) {
                        }
                    }
                }
            }
            AbstractC7022x type3 = c10458r0.getType();
            AbstractC6405j.m14277e(type3, "getType(...)");
            return (AbstractC7673l) AbstractC11193mg.m20493b(type3, C7682u.f32144i, c10480c);
        }
        List listMo16231Q4 = interfaceC9227uM11780a.mo16224a().mo16231Q();
        AbstractC6405j.m14277e(listMo16231Q4, "getValueParameters(...)");
        AbstractC7022x type4 = ((C10458r0) AbstractC7332o.m15749k0(listMo16231Q4)).getType();
        AbstractC6405j.m14277e(type4, "getType(...)");
        AbstractC7673l abstractC7673l2 = (AbstractC7673l) AbstractC11193mg.m20493b(type4, c7682u, c10480c);
        InterfaceC9209l interfaceC9209lMo14041j2 = interfaceC9227uM11780a.mo14041j();
        AbstractC6405j.m14277e(interfaceC9209lMo14041j2, "getContainingDeclaration(...)");
        if (!AbstractC1226e.m2947h(interfaceC9209lMo14041j2).equals(AbstractC8046p.f34039K.f41884a) || !(abstractC7673l2 instanceof C7671j) || !AbstractC6405j.m14274b(((C7671j) abstractC7673l2).f32129i, "java/lang/Object")) {
            if (f11.mo16231Q().size() == 1) {
                interfaceC9209lMo14041j = f11.mo14041j();
                if (interfaceC9209lMo14041j instanceof InterfaceC9196f) {
                    interfaceC9196f = (InterfaceC9196f) interfaceC9209lMo14041j;
                } else {
                    interfaceC9196f = null;
                }
                if (interfaceC9196f != null) {
                    List listMo16231Q5 = f11.mo16231Q();
                    AbstractC6405j.m14277e(listMo16231Q5, "getValueParameters(...)");
                    InterfaceC9203i interfaceC9203iMo13435f3 = ((C10458r0) AbstractC7332o.m15749k0(listMo16231Q5)).getType().mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f3 instanceof InterfaceC9196f) {
                    }
                    if (interfaceC9196f2 != null) {
                        if (AbstractC8039i.m17078t(interfaceC9196f) != null) {
                        }
                    }
                }
            }
            AbstractC7022x type5 = c10458r0.getType();
            AbstractC6405j.m14277e(type5, "getType(...)");
            return (AbstractC7673l) AbstractC11193mg.m20493b(type5, C7682u.f32144i, c10480c);
        }
        AbstractC7022x type6 = c10458r0.getType();
        AbstractC6405j.m14277e(type6, "getType(...)");
        return (AbstractC7673l) AbstractC11193mg.m20493b(AbstractC11732g6.m21030h(type6), C7682u.f32144i, c10480c);
    }
}
