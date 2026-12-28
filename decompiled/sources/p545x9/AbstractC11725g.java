package p545x9;

import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p328nw.AbstractC7673l;
import p328nw.C7682u;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10447m;
import p488uv.C10440i0;
import p488uv.C10444k0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10473f;
import p490ux.C10480c;
import p522w9.AbstractC11193mg;
import p528wm.AbstractC11459a;
import p565xw.AbstractC12138e;

/* JADX INFO: renamed from: x9.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11725g {
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static String m21018a(InterfaceC9227u interfaceC9227u, int i11) {
        String strM19776b;
        boolean z9 = (i11 & 1) != 0;
        boolean z11 = (i11 & 2) != 0;
        AbstractC6405j.m14278f(interfaceC9227u, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (interfaceC9227u instanceof InterfaceC9207k) {
                strM19776b = "<init>";
            } else {
                strM19776b = ((AbstractC10447m) interfaceC9227u).getName().m19776b();
                AbstractC6405j.m14277e(strM19776b, "asString(...)");
            }
            sb2.append(strM19776b);
        }
        sb2.append("(");
        C10462u c10462uMo16236c0 = interfaceC9227u.mo16236c0();
        C10480c c10480c = C10480c.f41931a;
        if (c10462uMo16236c0 != null) {
            AbstractC7022x type = c10462uMo16236c0.getType();
            AbstractC6405j.m14277e(type, "getType(...)");
            sb2.append((AbstractC7673l) AbstractC11193mg.m20493b(type, C7682u.f32144i, c10480c));
        }
        Iterator it = interfaceC9227u.mo16231Q().iterator();
        while (it.hasNext()) {
            AbstractC7022x type2 = ((C10458r0) it.next()).getType();
            AbstractC6405j.m14277e(type2, "getType(...)");
            sb2.append((AbstractC7673l) AbstractC11193mg.m20493b(type2, C7682u.f32144i, c10480c));
        }
        sb2.append(")");
        if (z9) {
            if (interfaceC9227u instanceof InterfaceC9207k) {
                sb2.append("V");
            } else {
                AbstractC7022x returnType = interfaceC9227u.getReturnType();
                AbstractC6405j.m14275c(returnType);
                C10473f c10473f = AbstractC8039i.f34015e;
                if (AbstractC8039i.m17069D(returnType, AbstractC8046p.f34061d)) {
                    AbstractC7022x returnType2 = interfaceC9227u.getReturnType();
                    AbstractC6405j.m14275c(returnType2);
                    if (!AbstractC7027z0.m15230e(returnType2) && !(interfaceC9227u instanceof C10440i0)) {
                        sb2.append("V");
                    }
                }
                AbstractC7022x returnType3 = interfaceC9227u.getReturnType();
                AbstractC6405j.m14275c(returnType3);
                sb2.append((AbstractC7673l) AbstractC11193mg.m20493b(returnType3, C7682u.f32144i, c10480c));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final String m21019b(InterfaceC9184b interfaceC9184b) {
        AbstractC6405j.m14278f(interfaceC9184b, "<this>");
        if (!AbstractC12138e.m21579n(interfaceC9184b)) {
            InterfaceC9209l interfaceC9209lMo14041j = interfaceC9184b.mo14041j();
            InterfaceC9196f interfaceC9196f = interfaceC9209lMo14041j instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo14041j : null;
            if (interfaceC9196f != null && !interfaceC9196f.getName().f41893b) {
                InterfaceC9184b interfaceC9184bMo16224a = interfaceC9184b.mo16224a();
                C10444k0 c10444k0 = interfaceC9184bMo16224a instanceof C10444k0 ? (C10444k0) interfaceC9184bMo16224a : null;
                if (c10444k0 != null) {
                    return AbstractC11459a.m20700c(interfaceC9196f, m21018a(c10444k0, 3));
                }
            }
        }
        return null;
    }
}
