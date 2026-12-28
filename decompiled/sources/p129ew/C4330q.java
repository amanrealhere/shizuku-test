package p129ew;

import gw.InterfaceC5192c;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9227u;
import p474u9.AbstractC10307x7;
import p474u9.AbstractC10327z7;
import p488uv.AbstractC10447m;
import p489uw.C10473f;
import p545x9.AbstractC11725g;
import p565xw.EnumC12139f;
import p565xw.EnumC12140g;
import p565xw.InterfaceC12141h;

/* JADX INFO: renamed from: ew.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C4330q implements InterfaceC12141h {
    @Override // p565xw.InterfaceC12141h
    /* JADX INFO: renamed from: a */
    public final EnumC12139f mo11782a() {
        return EnumC12139f.CONFLICTS_ONLY;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
    
        if (kotlin.jvm.internal.AbstractC6405j.m14274b(r4, p545x9.AbstractC11725g.m21018a(r0, 2)) != false) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p565xw.InterfaceC12141h
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC12140g mo11783b(InterfaceC9184b superDescriptor, InterfaceC9184b subDescriptor, InterfaceC9196f interfaceC9196f) {
        InterfaceC9190d interfaceC9190dM19582c;
        boolean z9;
        InterfaceC9227u interfaceC9227u;
        AbstractC6405j.m14278f(superDescriptor, "superDescriptor");
        AbstractC6405j.m14278f(subDescriptor, "subDescriptor");
        if ((superDescriptor instanceof InterfaceC9190d) && (subDescriptor instanceof InterfaceC9227u) && !AbstractC8039i.m17081z(subDescriptor)) {
            int i11 = AbstractC4315e.f21592l;
            InterfaceC9227u interfaceC9227u2 = (InterfaceC9227u) subDescriptor;
            AbstractC10447m abstractC10447m = (AbstractC10447m) interfaceC9227u2;
            C10473f name = abstractC10447m.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            if (AbstractC4315e.m11781b(name)) {
                interfaceC9190dM19582c = AbstractC10327z7.m19582c((InterfaceC9190d) superDescriptor);
                z9 = superDescriptor instanceof InterfaceC9227u;
                if (z9) {
                    interfaceC9227u = (InterfaceC9227u) superDescriptor;
                } else {
                    interfaceC9227u = null;
                }
                if (interfaceC9227u == null) {
                    if (interfaceC9196f instanceof InterfaceC5192c) {
                        if (interfaceC9190dM19582c instanceof InterfaceC9227u) {
                            String strM21018a = AbstractC11725g.m21018a(interfaceC9227u2, 2);
                            InterfaceC9227u interfaceC9227uMo16224a = ((InterfaceC9227u) superDescriptor).mo16224a();
                            AbstractC6405j.m14277e(interfaceC9227uMo16224a, "getOriginal(...)");
                        }
                    }
                } else if (interfaceC9196f instanceof InterfaceC5192c) {
                    if (interfaceC9190dM19582c instanceof InterfaceC9227u) {
                        String strM21018a2 = AbstractC11725g.m21018a(interfaceC9227u2, 2);
                        InterfaceC9227u interfaceC9227uMo16224a2 = ((InterfaceC9227u) superDescriptor).mo16224a();
                        AbstractC6405j.m14277e(interfaceC9227uMo16224a2, "getOriginal(...)");
                    }
                }
                return EnumC12140g.INCOMPATIBLE;
            }
            ArrayList arrayList = AbstractC4320g0.f21597a;
            C10473f name2 = abstractC10447m.getName();
            AbstractC6405j.m14277e(name2, "getName(...)");
            if (AbstractC4320g0.f21606j.contains(name2)) {
                interfaceC9190dM19582c = AbstractC10327z7.m19582c((InterfaceC9190d) superDescriptor);
                z9 = superDescriptor instanceof InterfaceC9227u;
                if (z9) {
                    interfaceC9227u = (InterfaceC9227u) superDescriptor;
                } else {
                    interfaceC9227u = null;
                }
                if ((interfaceC9227u == null && interfaceC9227u2.mo18472o0() == interfaceC9227u.mo18472o0()) || (interfaceC9190dM19582c != null && interfaceC9227u2.mo18472o0())) {
                    if ((interfaceC9196f instanceof InterfaceC5192c) && interfaceC9227u2.mo18471W() == null && interfaceC9190dM19582c != null && !AbstractC10327z7.m19583d(interfaceC9196f, interfaceC9190dM19582c)) {
                        if ((interfaceC9190dM19582c instanceof InterfaceC9227u) && z9 && AbstractC4315e.m11780a((InterfaceC9227u) interfaceC9190dM19582c) != null) {
                            String strM21018a3 = AbstractC11725g.m21018a(interfaceC9227u2, 2);
                            InterfaceC9227u interfaceC9227uMo16224a3 = ((InterfaceC9227u) superDescriptor).mo16224a();
                            AbstractC6405j.m14277e(interfaceC9227uMo16224a3, "getOriginal(...)");
                        }
                    }
                }
                return EnumC12140g.INCOMPATIBLE;
            }
        }
        return AbstractC10307x7.m19563a(superDescriptor, subDescriptor) ? EnumC12140g.INCOMPATIBLE : EnumC12140g.UNKNOWN;
    }
}
