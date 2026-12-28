package mw;

import androidx.fragment.app.C0436e0;
import aq.C0726b0;
import ax.AbstractC0866c;
import com.google.protobuf.C1832g6;
import gw.C5195f;
import gw.C5196g;
import gw.InterfaceC5190a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.SequencedCollection;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mx.AbstractC7399g;
import mx.C7404l;
import mx.C7405m;
import p005a4.C0099k;
import p008a7.C0158t0;
import p016an.C0275a;
import p031b8.AbstractC1084g;
import p038bx.AbstractC1226e;
import p106dy.C4075x;
import p129ew.AbstractC4331r;
import p129ew.AbstractC4337x;
import p129ew.C4309b;
import p129ew.C4319g;
import p129ew.C4326m;
import p129ew.C4333t;
import p129ew.C4334u;
import p129ew.EnumC4307a;
import p129ew.EnumC4310b0;
import p180h0.C5201a;
import p201hw.C5480a;
import p225iw.C5873f;
import p225iw.C5877i;
import p250jw.C6207i;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p360ox.EnumC8069k;
import p360ox.InterfaceC8062d;
import p406qv.C8708d;
import p406qv.C8709e;
import p432rv.AbstractC9231w;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9224s0;
import p432rv.InterfaceC9227u;
import p488uv.C10438h0;
import p488uv.C10440i0;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10470c;
import p489uw.C10471d;
import p522w9.AbstractC10999cb;
import p522w9.AbstractC11364w1;
import p522w9.AbstractC11414yf;
import p528wm.AbstractC11459a;
import p545x9.AbstractC11725g;
import p545x9.AbstractC11732g6;
import p545x9.AbstractC11762j0;
import p564xv.C12111e;
import p565xw.AbstractC12138e;
import p566xx.AbstractC12172v;
import sv.C9541g;
import sv.C9543i;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: mw.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7376d {
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX INFO: renamed from: c */
    public static C5201a m15799c(AbstractC6977b0 abstractC6977b0, C0158t0 c0158t0, int i11, EnumC7389q enumC7389q, boolean z9, boolean z11) {
        InterfaceC9203i interfaceC9203iMo13435f;
        InterfaceC9196f interfaceC9196fM17866a;
        Boolean bool;
        InterfaceC7001m0 interfaceC7001m0Mo15168i0;
        Boolean bool2;
        C0099k c0099k;
        C6989g0 c6989g0M15235j;
        AbstractC6405j.m14278f(enumC7389q, "<this>");
        EnumC7389q enumC7389q2 = EnumC7389q.INFLEXIBLE;
        ?? r5 = 0;
        boolean z12 = enumC7389q != enumC7389q2;
        boolean z13 = (z11 && z9) ? false : true;
        Object obj = null;
        if ((z12 || !abstractC6977b0.mo15166R().isEmpty()) && (interfaceC9203iMo13435f = abstractC6977b0.mo15168i0().mo13435f()) != null) {
            C7377e c7377e = (C7377e) c0158t0.invoke(Integer.valueOf(i11));
            C9543i c9543i = AbstractC7392t.f31012a;
            if (enumC7389q == enumC7389q2 || !(interfaceC9203iMo13435f instanceof InterfaceC9196f)) {
                interfaceC9196fM17866a = null;
            } else if (c7377e.f30981b == EnumC7378f.READ_ONLY && enumC7389q == EnumC7389q.FLEXIBLE_LOWER) {
                InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9203iMo13435f;
                String str = C8708d.f36538a;
                C10471d c10471dM21572g = AbstractC12138e.m21572g(interfaceC9196f);
                HashMap map = C8708d.f36547j;
                if (map.containsKey(c10471dM21572g)) {
                    C10470c c10470c = (C10470c) map.get(AbstractC12138e.m21572g(interfaceC9196f));
                    if (c10470c == null) {
                        throw new IllegalArgumentException("Given class " + interfaceC9196f + " is not a mutable collection");
                    }
                    interfaceC9196fM17866a = AbstractC1226e.m2944e(interfaceC9196f).m17089j(c10470c);
                    AbstractC6405j.m14277e(interfaceC9196fM17866a, "getBuiltInClassByFqName(...)");
                } else if (c7377e.f30981b == EnumC7378f.MUTABLE) {
                    interfaceC9196fM17866a = null;
                } else {
                    interfaceC9196fM17866a = null;
                }
            } else if (c7377e.f30981b == EnumC7378f.MUTABLE || enumC7389q != EnumC7389q.FLEXIBLE_UPPER) {
                interfaceC9196fM17866a = null;
            } else {
                InterfaceC9196f interfaceC9196f2 = (InterfaceC9196f) interfaceC9203iMo13435f;
                String str2 = C8708d.f36538a;
                if (C8708d.f36548k.containsKey(AbstractC12138e.m21572g(interfaceC9196f2))) {
                    interfaceC9196fM17866a = C8709e.m17866a(interfaceC9196f2);
                } else {
                    interfaceC9196fM17866a = null;
                }
            }
            if (enumC7389q == enumC7389q2) {
                bool = null;
            } else {
                EnumC7380h enumC7380h = c7377e.f30980a;
                int i12 = enumC7380h == null ? -1 : AbstractC7391s.f31011a[enumC7380h.ordinal()];
                if (i12 == 1) {
                    bool = Boolean.TRUE;
                } else if (i12 != 2) {
                    bool = null;
                } else {
                    bool = Boolean.FALSE;
                }
            }
            if (interfaceC9196fM17866a == null || (interfaceC7001m0Mo15168i0 = interfaceC9196fM17866a.mo13451s()) == null) {
                interfaceC7001m0Mo15168i0 = abstractC6977b0.mo15168i0();
            }
            int i13 = i11 + 1;
            List listMo15166R = abstractC6977b0.mo15166R();
            List parameters = interfaceC7001m0Mo15168i0.getParameters();
            AbstractC6405j.m14277e(parameters, "getParameters(...)");
            Iterator it = listMo15166R.iterator();
            Iterator it2 = parameters.iterator();
            ArrayList arrayList = new ArrayList(Math.min(AbstractC7333p.m15774d(listMo15166R, 10), AbstractC7333p.m15774d(parameters, 10)));
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                InterfaceC9224s0 interfaceC9224s0 = (InterfaceC9224s0) it2.next();
                AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) next;
                int i14 = 7;
                if (z13) {
                    bool2 = bool;
                    if (!abstractC7007p0.mo15191c()) {
                        c0099k = m15800d(abstractC7007p0.mo15190b().mo15131s0(), c0158t0, i13, z11);
                    } else if (((C7377e) c0158t0.invoke(Integer.valueOf(i13))).f30980a == EnumC7380h.FORCE_FLEXIBILITY) {
                        AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7007p0.mo15190b().mo15131s0();
                        c0099k = new C0099k(1, 7, AbstractC6979c.m15144f(AbstractC6979c.m15151m(abstractC6978b1Mo15131s0).mo14021u0(r5), AbstractC6979c.m15136F(abstractC6978b1Mo15131s0).mo14021u0(true)));
                    } else {
                        c0099k = new C0099k(1, i14, null);
                    }
                } else {
                    bool2 = bool;
                    c0099k = new C0099k(r5, i14, obj);
                }
                i13 += c0099k.f267b;
                AbstractC7022x abstractC7022x = (AbstractC7022x) c0099k.f268c;
                if (abstractC7022x != null) {
                    EnumC6981c1 enumC6981c1Mo15189a = abstractC7007p0.mo15189a();
                    AbstractC6405j.m14277e(enumC6981c1Mo15189a, "getProjectionKind(...)");
                    c6989g0M15235j = AbstractC11732g6.m21025c(abstractC7022x, enumC6981c1Mo15189a, interfaceC9224s0);
                } else if (interfaceC9196fM17866a == null || abstractC7007p0.mo15191c()) {
                    c6989g0M15235j = interfaceC9196fM17866a != null ? AbstractC7027z0.m15235j(interfaceC9224s0) : null;
                } else {
                    AbstractC7022x abstractC7022xMo15190b = abstractC7007p0.mo15190b();
                    AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                    EnumC6981c1 enumC6981c1Mo15189a2 = abstractC7007p0.mo15189a();
                    AbstractC6405j.m14277e(enumC6981c1Mo15189a2, "getProjectionKind(...)");
                    c6989g0M15235j = AbstractC11732g6.m21025c(abstractC7022xMo15190b, enumC6981c1Mo15189a2, interfaceC9224s0);
                }
                arrayList.add(c6989g0M15235j);
                bool = bool2;
                r5 = 0;
                obj = null;
            }
            Boolean bool3 = bool;
            int i15 = i13 - i11;
            if (interfaceC9196fM17866a == null && bool3 == null) {
                if (!arrayList.isEmpty()) {
                    Iterator it3 = arrayList.iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (((AbstractC7007p0) it3.next()) == null);
                }
                return new C5201a(null, i15, false);
            }
            InterfaceC9542h annotations = abstractC6977b0.getAnnotations();
            C9543i c9543i2 = AbstractC7392t.f31013b;
            if (interfaceC9196fM17866a == null) {
                c9543i2 = null;
            }
            ArrayList arrayListM15704u = AbstractC7329l.m15704u(new InterfaceC9542h[]{annotations, c9543i2, bool3 != null ? AbstractC7392t.f31012a : null});
            int size = arrayListM15704u.size();
            if (size == 0) {
                throw new IllegalStateException("At least one Annotations object expected");
            }
            C6993i0 c6993i0M15135D = AbstractC6979c.m15135D(size != 1 ? new C9543i(1, AbstractC7332o.m15762v0(arrayListM15704u)) : (InterfaceC9542h) AbstractC7332o.m15749k0(arrayListM15704u));
            List listMo15166R2 = abstractC6977b0.mo15166R();
            Iterator it4 = arrayList.iterator();
            Iterator it5 = listMo15166R2.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(AbstractC7333p.m15774d(arrayList, 10), AbstractC7333p.m15774d(listMo15166R2, 10)));
            while (it4.hasNext() && it5.hasNext()) {
                Object next2 = it4.next();
                AbstractC7007p0 abstractC7007p1 = (AbstractC7007p0) it5.next();
                AbstractC7007p0 abstractC7007p2 = (AbstractC7007p0) next2;
                if (abstractC7007p2 != null) {
                    abstractC7007p1 = abstractC7007p2;
                }
                arrayList2.add(abstractC7007p1);
            }
            AbstractC6977b0 abstractC6977b0M15159u = AbstractC6979c.m15159u(arrayList2, c6993i0M15135D, interfaceC7001m0Mo15168i0, bool3 != null ? bool3.booleanValue() : abstractC6977b0.mo15124k0());
            if (c7377e.f30982c) {
                abstractC6977b0M15159u = new C7379g(abstractC6977b0M15159u);
            }
            return new C5201a(abstractC6977b0M15159u, i15, bool3 != null && c7377e.f30983d);
        }
        return new C5201a(null, 1, false);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX INFO: renamed from: d */
    public static C0099k m15800d(AbstractC6978b1 abstractC6978b1, C0158t0 c0158t0, int i11, boolean z9) {
        AbstractC6978b1 abstractC6978b1M15144f;
        Object objM15138H = null;
        if (AbstractC6979c.m15149k(abstractC6978b1)) {
            return new C0099k(1, 7, objM15138H);
        }
        if (!(abstractC6978b1 instanceof AbstractC7010r)) {
            if (!(abstractC6978b1 instanceof AbstractC6977b0)) {
                throw new C0436e0(7);
            }
            C5201a c5201aM15799c = m15799c((AbstractC6977b0) abstractC6978b1, c0158t0, i11, EnumC7389q.INFLEXIBLE, false, z9);
            AbstractC7022x abstractC7022xM15138H = (AbstractC6977b0) c5201aM15799c.f24286d;
            if (c5201aM15799c.f24285c) {
                abstractC7022xM15138H = AbstractC6979c.m15138H(abstractC6978b1, abstractC7022xM15138H);
            }
            return new C0099k(c5201aM15799c.f24284b, 7, abstractC7022xM15138H);
        }
        boolean z11 = abstractC6978b1 instanceof C6207i;
        AbstractC7010r abstractC7010r = (AbstractC7010r) abstractC6978b1;
        AbstractC6977b0 abstractC6977b0 = abstractC7010r.f30102c;
        AbstractC6977b0 abstractC6977b1 = abstractC7010r.f30101b;
        C5201a c5201aM15799c2 = m15799c(abstractC6977b1, c0158t0, i11, EnumC7389q.FLEXIBLE_LOWER, z11, z9);
        C5201a c5201aM15799c3 = m15799c(abstractC7010r.f30102c, c0158t0, i11, EnumC7389q.FLEXIBLE_UPPER, z11, z9);
        AbstractC6977b0 abstractC6977b2 = (AbstractC6977b0) c5201aM15799c3.f24286d;
        AbstractC6977b0 abstractC6977b3 = (AbstractC6977b0) c5201aM15799c2.f24286d;
        if (abstractC6977b3 != null || abstractC6977b2 != null) {
            if (c5201aM15799c2.f24285c) {
                if (abstractC6977b2 != null) {
                    if (abstractC6977b3 == null) {
                        abstractC6977b3 = abstractC6977b2;
                    }
                    abstractC6978b1M15144f = AbstractC6979c.m15144f(abstractC6977b3, abstractC6977b2);
                } else {
                    AbstractC6405j.m14275c(abstractC6977b3);
                    abstractC6978b1M15144f = abstractC6977b3;
                }
                objM15138H = AbstractC6979c.m15138H(abstractC6978b1, abstractC6978b1M15144f);
            } else {
                AbstractC6977b0 abstractC6977b4 = abstractC6977b3;
                if (c5201aM15799c3.f24285c) {
                    if (abstractC6977b2 != null) {
                        if (abstractC6977b3 == null) {
                            abstractC6977b3 = abstractC6977b2;
                        }
                        abstractC6978b1M15144f = AbstractC6979c.m15144f(abstractC6977b3, abstractC6977b2);
                    } else {
                        AbstractC6405j.m14275c(abstractC6977b3);
                        abstractC6978b1M15144f = abstractC6977b3;
                    }
                    objM15138H = AbstractC6979c.m15138H(abstractC6978b1, abstractC6978b1M15144f);
                } else if (z11) {
                    AbstractC6977b0 abstractC6977b5 = abstractC6977b3;
                    if (abstractC6977b3 == null) {
                        abstractC6977b5 = abstractC6977b1;
                    }
                    if (abstractC6977b2 != null) {
                        abstractC6977b0 = abstractC6977b2;
                    }
                    objM15138H = new C6207i(abstractC6977b5, abstractC6977b0);
                } else {
                    if (abstractC6977b3 == null) {
                        abstractC6977b4 = abstractC6977b1;
                    }
                    if (abstractC6977b2 != null) {
                        abstractC6977b0 = abstractC6977b2;
                    }
                    objM15138H = AbstractC6979c.m15144f(abstractC6977b4, abstractC6977b0);
                }
            }
        }
        return new C0099k(c5201aM15799c2.f24284b, 7, objM15138H);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:114:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:118:0x0207  */
    /* JADX WARN: Code duplicated, block: B:120:0x0210  */
    /* JADX WARN: Code duplicated, block: B:126:0x021b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0224  */
    /* JADX WARN: Code duplicated, block: B:129:0x0227  */
    /* JADX WARN: Code duplicated, block: B:130:0x022c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0230  */
    /* JADX WARN: Code duplicated, block: B:134:0x0238 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x023a  */
    /* JADX WARN: Code duplicated, block: B:136:0x023d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0240  */
    /* JADX WARN: Code duplicated, block: B:139:0x0243  */
    /* JADX WARN: Code duplicated, block: B:148:0x0254  */
    /* JADX WARN: Code duplicated, block: B:155:0x026b  */
    /* JADX WARN: Code duplicated, block: B:158:0x026f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0274  */
    /* JADX WARN: Code duplicated, block: B:173:0x0291  */
    /* JADX WARN: Code duplicated, block: B:176:0x0296  */
    /* JADX WARN: Code duplicated, block: B:177:0x0299  */
    /* JADX WARN: Code duplicated, block: B:179:0x029c  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:183:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:335:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:341:0x01e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x012d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0137  */
    /* JADX WARN: Code duplicated, block: B:72:0x0165  */
    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x0189  */
    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0198  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ce  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [mw.h] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v25, types: [mw.f] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [ew.m] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [mw.h] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [mw.h] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX INFO: renamed from: a */
    public AbstractC7022x m15801a(C1832g6 c1832g6, AbstractC7022x abstractC7022x, List list, C7390r c7390r, boolean z9) {
        int size;
        boolean z11;
        Iterable iterable;
        Iterable iterableM15742d0;
        InterfaceC9224s0 interfaceC9224s0M15929u;
        boolean z12;
        boolean z13;
        InterfaceC9542h annotations;
        Iterator it;
        EnumC7378f enumC7378f;
        Iterable iterable2;
        C4309b c4309b;
        C0158t0 c0158t0;
        C0726b0 c0726b0;
        Iterator it2;
        C7381i c7381i;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i11;
        C7381i c7381i2;
        C4333t c4333t;
        ?? r1;
        C7381i c7381iM4048m;
        C7381i c7381iM15804a;
        Object obj;
        boolean z14;
        C7381i c7381iM4048m2;
        ?? r5;
        boolean z15;
        C7377e c7377e;
        boolean z16;
        EnumC7380h enumC7380h;
        boolean z17;
        Object next;
        C7381i c7381iM11776g;
        Object objM11778i;
        EnumC4310b0 enumC4310b0M11777h;
        C7381i c7381iM11776g2;
        boolean z18;
        boolean z19;
        C10470c c10470cM11771d;
        EnumC7378f enumC7378f2;
        InterfaceC7001m0 interfaceC7001m0Mo15819L;
        EnumC7380h enumC7380h2;
        boolean z21;
        Object c7377e2;
        InterfaceC8062d interfaceC8062d;
        ?? M4044p;
        EnumC8069k enumC8069kM21078a;
        InterfaceC9535a interfaceC9535a = (InterfaceC9535a) c1832g6.f7591c;
        C0726b0 c0726b1 = (C0726b0) c1832g6.f7592d;
        boolean z22 = c1832g6.f7589a;
        AbstractC6405j.m14278f(abstractC7022x, "<this>");
        ArrayList arrayListM4049q = c1832g6.m4049q(abstractC7022x);
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList3.add(c1832g6.m4049q((InterfaceC8062d) it3.next()));
        }
        if (!z22 || list.isEmpty()) {
            size = arrayListM4049q.size();
            break;
        }
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                size = arrayListM4049q.size();
                break;
            }
            InterfaceC8062d other = (InterfaceC8062d) it4.next();
            AbstractC6405j.m14278f(other, "other");
            if (!((C7404l) ((C5480a) c0726b1.f3519b).f25250u).m15937a(abstractC7022x, (AbstractC7022x) other)) {
                size = 1;
                break;
            }
        }
        C7377e[] c7377eArr = new C7377e[size];
        int i12 = 0;
        while (i12 < size) {
            C7374b c7374b = (C7374b) arrayListM4049q.get(i12);
            EnumC4307a enumC4307a = (EnumC4307a) c1832g6.f7593e;
            InterfaceC8062d interfaceC8062d2 = c7374b.f30975a;
            InterfaceC9224s0 interfaceC9224s0 = c7374b.f30977c;
            C7405m c7405m = C7405m.f31036a;
            if (interfaceC8062d2 != null) {
                if (interfaceC9224s0 == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iterable = C7339v.f30921a;
                if (interfaceC8062d2 != null) {
                    iterableM15742d0 = ((AbstractC7022x) interfaceC8062d2).getAnnotations();
                } else {
                    iterableM15742d0 = iterable;
                }
                if (interfaceC8062d2 != null || (interfaceC7001m0Mo15819L = c7405m.mo15819L(interfaceC8062d2)) == null) {
                    interfaceC9224s0M15929u = null;
                } else {
                    interfaceC9224s0M15929u = AbstractC7399g.m15929u(interfaceC7001m0Mo15819L);
                }
                z12 = z22;
                if (enumC4307a == EnumC4307a.TYPE_PARAMETER_BOUNDS) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z11 != 0) {
                    if (!z13) {
                        ((C5480a) c0726b1.f3519b).f25249t.getClass();
                    }
                    if (interfaceC9535a != null && (annotations = interfaceC9535a.getAnnotations()) != null) {
                        iterable = annotations;
                    }
                    iterableM15742d0 = AbstractC7332o.m15742d0(iterable, iterableM15742d0);
                }
                ((C5480a) c0726b1.f3519b).f25246q.getClass();
                it = iterableM15742d0.iterator();
                enumC7378f = null;
                while (true) {
                    if (it.hasNext()) {
                        iterable2 = iterableM15742d0;
                        break;
                    }
                    iterable2 = iterableM15742d0;
                    c10470cM11771d = C4309b.m11771d(it.next());
                    Iterator it5 = it;
                    if (AbstractC7332o.m15710A(AbstractC4337x.f21672n, c10470cM11771d)) {
                        enumC7378f2 = EnumC7378f.READ_ONLY;
                    } else {
                        if (AbstractC7332o.m15710A(AbstractC4337x.f21673o, c10470cM11771d)) {
                            enumC7378f2 = EnumC7378f.MUTABLE;
                        } else {
                            continue;
                        }
                        iterableM15742d0 = iterable2;
                        it = it5;
                    }
                    if (enumC7378f == null && enumC7378f != enumC7378f2) {
                        enumC7378f = null;
                        break;
                    }
                    enumC7378f = enumC7378f2;
                    iterableM15742d0 = iterable2;
                    it = it5;
                }
                c4309b = ((C5480a) c0726b1.f3519b).f25246q;
                c0726b0 = c0726b1;
                c0158t0 = new C0158t0(6, c1832g6, c7374b);
                c4309b.getClass();
                it2 = iterable2.iterator();
                c7381i = null;
                while (true) {
                    if (it2.hasNext()) {
                        arrayList = arrayListM4049q;
                        arrayList2 = arrayList3;
                        i11 = size;
                        c7381i2 = null;
                        break;
                    }
                    arrayList = arrayListM4049q;
                    next = it2.next();
                    arrayList2 = arrayList3;
                    c7381iM11776g = c4309b.m11776g(next, ((Boolean) c0158t0.invoke(next)).booleanValue());
                    if (c7381iM11776g != null) {
                        i11 = size;
                    } else {
                        objM11778i = c4309b.m11778i(next);
                        if (objM11778i == null) {
                            i11 = size;
                        } else {
                            enumC4310b0M11777h = c4309b.m11777h(next);
                            if (enumC4310b0M11777h == null) {
                                enumC4310b0M11777h = ((C4334u) c4309b.f21576a.f812c).f21636a;
                            }
                            i11 = size;
                            if (enumC4310b0M11777h == EnumC4310b0.IGNORE) {
                                c7381iM11776g = null;
                            } else {
                                c7381iM11776g2 = c4309b.m11776g(objM11778i, ((Boolean) c0158t0.invoke(objM11778i)).booleanValue());
                                if (c7381iM11776g2 != null) {
                                    if (enumC4310b0M11777h == EnumC4310b0.WARN) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    c4309b = c4309b;
                                    c7381i2 = null;
                                    c7381iM11776g = C7381i.m15804a(c7381iM11776g2, null, z18, 1);
                                }
                            }
                            if (c7381i == null) {
                                c7381i = c7381iM11776g;
                            } else {
                                boolean z23 = c7381i.f30986b;
                                if (c7381iM11776g != null && !c7381iM11776g.equals(c7381i) && (!(z19 = c7381iM11776g.f30986b) || z23)) {
                                    if (z19 || !z23) {
                                        c7381i = c7381i2;
                                        break;
                                    }
                                    c7381i = c7381iM11776g;
                                }
                            }
                            c4309b = c4309b;
                            arrayListM4049q = arrayList;
                            size = i11;
                            arrayList3 = arrayList2;
                        }
                        c4309b = c4309b;
                        c7381i2 = null;
                        c7381iM11776g = null;
                        if (c7381i == null) {
                            c7381i = c7381iM11776g;
                        } else {
                            boolean z24 = c7381i.f30986b;
                            if (c7381iM11776g != null) {
                                continue;
                            }
                        }
                        c4309b = c4309b;
                        arrayListM4049q = arrayList;
                        size = i11;
                        arrayList3 = arrayList2;
                    }
                    c7381i2 = null;
                    if (c7381i == null) {
                        c7381i = c7381iM11776g;
                    } else {
                        boolean z25 = c7381i.f30986b;
                        if (c7381iM11776g != null) {
                            continue;
                        }
                    }
                    c4309b = c4309b;
                    arrayListM4049q = arrayList;
                    size = i11;
                    arrayList3 = arrayList2;
                }
                if (c7381i != null) {
                    enumC7380h = c7381i.f30985a;
                    if (enumC7380h == EnumC7380h.NOT_NULL || interfaceC9224s0M15929u == null) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    c7377e = new C7377e(enumC7380h, enumC7378f, z17, c7381i.f30986b);
                    z15 = true;
                } else {
                    if (!z11 && !z13) {
                        enumC4307a = EnumC4307a.TYPE_USE;
                    }
                    c4333t = c7374b.f30976b;
                    if (c4333t != null) {
                        r1 = (C4326m) c4333t.f21635a.get(enumC4307a);
                    } else {
                        r1 = c7381i2;
                    }
                    if (interfaceC9224s0M15929u != null) {
                        c7381iM4048m = c1832g6.m4048m(interfaceC9224s0M15929u);
                    } else {
                        c7381iM4048m = c7381i2;
                    }
                    if (c7381iM4048m != null) {
                        c7381iM15804a = C7381i.m15804a(c7381iM4048m, EnumC7380h.NOT_NULL, false, 2);
                    } else if (r1 != 0) {
                        c7381iM15804a = r1.f21612a;
                    } else {
                        c7381iM15804a = c7381i2;
                    }
                    if (c7381iM4048m != null) {
                        obj = c7381iM4048m.f30985a;
                    } else {
                        obj = c7381i2;
                    }
                    if (obj == EnumC7380h.NOT_NULL && (interfaceC9224s0M15929u == null || r1 == 0 || !r1.f21614c)) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (interfaceC9224s0 != null || (c7381iM4048m2 = c1832g6.m4048m(interfaceC9224s0)) == null) {
                        c7381iM4048m2 = c7381i2;
                    } else if (c7381iM4048m2.f30985a == EnumC7380h.NULLABLE) {
                        c7381iM4048m2 = C7381i.m15804a(c7381iM4048m2, EnumC7380h.FORCE_FLEXIBILITY, false, 2);
                    }
                    if (c7381iM4048m2 != null) {
                        EnumC7380h enumC7380h3 = c7381iM4048m2.f30985a;
                        if (c7381iM15804a == null) {
                            c7381iM15804a = c7381iM4048m2;
                        } else {
                            EnumC7380h enumC7380h4 = c7381iM15804a.f30985a;
                            boolean z26 = c7381iM15804a.f30986b;
                            z16 = c7381iM4048m2.f30986b;
                            if ((z16 || z26) && ((!z16 && z26) || (enumC7380h3.compareTo(enumC7380h4) >= 0 && enumC7380h3.compareTo(enumC7380h4) > 0))) {
                                c7381iM15804a = c7381iM4048m2;
                            }
                        }
                    }
                    if (c7381iM15804a != null) {
                        r5 = c7381iM15804a.f30985a;
                    } else {
                        r5 = c7381i2;
                    }
                    if (c7381iM15804a != null) {
                        z15 = true;
                        boolean z27 = c7381iM15804a.f30986b;
                        c7377e = new C7377e(r5, enumC7378f, z14, z27);
                    } else {
                        z15 = true;
                    }
                    c7377e = new C7377e(r5, enumC7378f, z14, z27);
                }
            } else {
                if (interfaceC9224s0 != null) {
                    EnumC6981c1 enumC6981c1Mo18457G = interfaceC9224s0.mo18457G();
                    AbstractC6405j.m14277e(enumC6981c1Mo18457G, "getVariance(...)");
                    enumC8069kM21078a = AbstractC11762j0.m21078a(enumC6981c1Mo18457G);
                } else {
                    enumC8069kM21078a = null;
                }
                if (enumC8069kM21078a == EnumC8069k.IN) {
                    c7377e = C7377e.f30979e;
                    c0726b0 = c0726b1;
                    z12 = z22;
                    arrayList = arrayListM4049q;
                    arrayList2 = arrayList3;
                    i11 = size;
                    z15 = true;
                    c7381i2 = null;
                } else {
                    if (interfaceC9224s0 == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    iterable = C7339v.f30921a;
                    if (interfaceC8062d2 != null) {
                        iterableM15742d0 = ((AbstractC7022x) interfaceC8062d2).getAnnotations();
                    } else {
                        iterableM15742d0 = iterable;
                    }
                    if (interfaceC8062d2 != null) {
                        interfaceC9224s0M15929u = null;
                    } else {
                        interfaceC9224s0M15929u = null;
                    }
                    z12 = z22;
                    if (enumC4307a == EnumC4307a.TYPE_PARAMETER_BOUNDS) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z11 != 0) {
                        if (!z13) {
                            ((C5480a) c0726b1.f3519b).f25249t.getClass();
                        }
                        if (interfaceC9535a != null) {
                            iterable = annotations;
                        }
                        iterableM15742d0 = AbstractC7332o.m15742d0(iterable, iterableM15742d0);
                    }
                    ((C5480a) c0726b1.f3519b).f25246q.getClass();
                    it = iterableM15742d0.iterator();
                    enumC7378f = null;
                    while (true) {
                        if (it.hasNext()) {
                            iterable2 = iterableM15742d0;
                            break;
                        }
                        iterable2 = iterableM15742d0;
                        c10470cM11771d = C4309b.m11771d(it.next());
                        Iterator it6 = it;
                        if (AbstractC7332o.m15710A(AbstractC4337x.f21672n, c10470cM11771d)) {
                            enumC7378f2 = EnumC7378f.READ_ONLY;
                        } else {
                            if (AbstractC7332o.m15710A(AbstractC4337x.f21673o, c10470cM11771d)) {
                                enumC7378f2 = EnumC7378f.MUTABLE;
                            } else {
                                continue;
                            }
                            iterableM15742d0 = iterable2;
                            it = it6;
                        }
                        if (enumC7378f == null) {
                        }
                        enumC7378f = enumC7378f2;
                        iterableM15742d0 = iterable2;
                        it = it6;
                    }
                    c4309b = ((C5480a) c0726b1.f3519b).f25246q;
                    c0726b0 = c0726b1;
                    c0158t0 = new C0158t0(6, c1832g6, c7374b);
                    c4309b.getClass();
                    it2 = iterable2.iterator();
                    c7381i = null;
                    while (true) {
                        if (it2.hasNext()) {
                            arrayList = arrayListM4049q;
                            arrayList2 = arrayList3;
                            i11 = size;
                            c7381i2 = null;
                            break;
                        }
                        arrayList = arrayListM4049q;
                        next = it2.next();
                        arrayList2 = arrayList3;
                        c7381iM11776g = c4309b.m11776g(next, ((Boolean) c0158t0.invoke(next)).booleanValue());
                        if (c7381iM11776g != null) {
                            i11 = size;
                        } else {
                            objM11778i = c4309b.m11778i(next);
                            if (objM11778i == null) {
                                i11 = size;
                            } else {
                                enumC4310b0M11777h = c4309b.m11777h(next);
                                if (enumC4310b0M11777h == null) {
                                    enumC4310b0M11777h = ((C4334u) c4309b.f21576a.f812c).f21636a;
                                }
                                i11 = size;
                                if (enumC4310b0M11777h == EnumC4310b0.IGNORE) {
                                    c7381iM11776g = null;
                                } else {
                                    c7381iM11776g2 = c4309b.m11776g(objM11778i, ((Boolean) c0158t0.invoke(objM11778i)).booleanValue());
                                    if (c7381iM11776g2 != null) {
                                        if (enumC4310b0M11777h == EnumC4310b0.WARN) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        c4309b = c4309b;
                                        c7381i2 = null;
                                        c7381iM11776g = C7381i.m15804a(c7381iM11776g2, null, z18, 1);
                                    }
                                }
                                if (c7381i == null) {
                                    c7381i = c7381iM11776g;
                                } else {
                                    boolean z28 = c7381i.f30986b;
                                    if (c7381iM11776g != null) {
                                        continue;
                                    }
                                }
                                c4309b = c4309b;
                                arrayListM4049q = arrayList;
                                size = i11;
                                arrayList3 = arrayList2;
                            }
                            c4309b = c4309b;
                            c7381i2 = null;
                            c7381iM11776g = null;
                            if (c7381i == null) {
                                c7381i = c7381iM11776g;
                            } else {
                                boolean z29 = c7381i.f30986b;
                                if (c7381iM11776g != null) {
                                    continue;
                                }
                            }
                            c4309b = c4309b;
                            arrayListM4049q = arrayList;
                            size = i11;
                            arrayList3 = arrayList2;
                        }
                        c7381i2 = null;
                        if (c7381i == null) {
                            c7381i = c7381iM11776g;
                        } else {
                            boolean z210 = c7381i.f30986b;
                            if (c7381iM11776g != null) {
                                continue;
                            }
                        }
                        c4309b = c4309b;
                        arrayListM4049q = arrayList;
                        size = i11;
                        arrayList3 = arrayList2;
                    }
                    if (c7381i != null) {
                        enumC7380h = c7381i.f30985a;
                        if (enumC7380h == EnumC7380h.NOT_NULL) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        c7377e = new C7377e(enumC7380h, enumC7378f, z17, c7381i.f30986b);
                        z15 = true;
                    } else {
                        if (!z11) {
                            enumC4307a = EnumC4307a.TYPE_USE;
                        }
                        c4333t = c7374b.f30976b;
                        if (c4333t != null) {
                            r1 = (C4326m) c4333t.f21635a.get(enumC4307a);
                        } else {
                            r1 = c7381i2;
                        }
                        if (interfaceC9224s0M15929u != null) {
                            c7381iM4048m = c1832g6.m4048m(interfaceC9224s0M15929u);
                        } else {
                            c7381iM4048m = c7381i2;
                        }
                        if (c7381iM4048m != null) {
                            c7381iM15804a = C7381i.m15804a(c7381iM4048m, EnumC7380h.NOT_NULL, false, 2);
                        } else if (r1 != 0) {
                            c7381iM15804a = r1.f21612a;
                        } else {
                            c7381iM15804a = c7381i2;
                        }
                        if (c7381iM4048m != null) {
                            obj = c7381iM4048m.f30985a;
                        } else {
                            obj = c7381i2;
                        }
                        if (obj == EnumC7380h.NOT_NULL) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (interfaceC9224s0 != null) {
                            c7381iM4048m2 = c7381i2;
                        } else {
                            c7381iM4048m2 = c7381i2;
                        }
                        if (c7381iM4048m2 != null) {
                            EnumC7380h enumC7380h5 = c7381iM4048m2.f30985a;
                            if (c7381iM15804a == null) {
                                c7381iM15804a = c7381iM4048m2;
                            } else {
                                EnumC7380h enumC7380h6 = c7381iM15804a.f30985a;
                                boolean z211 = c7381iM15804a.f30986b;
                                z16 = c7381iM4048m2.f30986b;
                                if (z16) {
                                    c7381iM15804a = c7381iM4048m2;
                                } else {
                                    c7381iM15804a = c7381iM4048m2;
                                }
                            }
                        }
                        if (c7381iM15804a != null) {
                            r5 = c7381iM15804a.f30985a;
                        } else {
                            r5 = c7381i2;
                        }
                        if (c7381iM15804a != null) {
                            z15 = true;
                            if (c7381iM15804a.f30986b) {
                            }
                            c7377e = new C7377e(r5, enumC7378f, z14, z27);
                        } else {
                            z15 = true;
                        }
                        c7377e = new C7377e(r5, enumC7378f, z14, z27);
                    }
                }
            }
            boolean z31 = c7377e.f30983d;
            ArrayList<C7377e> arrayList4 = new ArrayList();
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                C7374b c7374b2 = (C7374b) AbstractC7332o.m15723K(i12, (List) it7.next());
                if (c7374b2 == null || (interfaceC8062d = c7374b2.f30975a) == null) {
                    c7377e2 = c7381i2;
                } else {
                    EnumC7380h enumC7380hM4044p = C1832g6.m4044p(interfaceC8062d);
                    if (enumC7380hM4044p == null) {
                        AbstractC7022x abstractC7022xM15145g = AbstractC6979c.m15145g((AbstractC7022x) interfaceC8062d);
                        M4044p = abstractC7022xM15145g != null ? C1832g6.m4044p(abstractC7022xM15145g) : c7381i2;
                    } else {
                        M4044p = enumC7380hM4044p;
                    }
                    String str = C8708d.f36538a;
                    c7377e2 = new C7377e(M4044p, C8708d.f36548k.containsKey(C1832g6.m4043o(c7405m.mo15823P(interfaceC8062d))) ? EnumC7378f.READ_ONLY : C8708d.f36547j.containsKey(C1832g6.m4043o(c7405m.mo15863p0(interfaceC8062d))) ? EnumC7378f.MUTABLE : c7381i2, (c7405m.mo15834a(interfaceC8062d) || (((AbstractC7022x) interfaceC8062d).mo15131s0() instanceof C7379g)) ? z15 : false, M4044p != enumC7380hM4044p ? z15 : false);
                }
                if (c7377e2 != null) {
                    arrayList4.add(c7377e2);
                }
            }
            boolean z32 = (i12 == 0 && z12) ? z15 : false;
            boolean z33 = (i12 == 0 && (interfaceC9535a instanceof C10458r0) && ((C10458r0) interfaceC9535a).f41799Q != null) ? z15 : false;
            EnumC7380h enumC7380h7 = c7377e.f30980a;
            ArrayList arrayList5 = new ArrayList();
            for (C7377e c7377e3 : arrayList4) {
                Object obj2 = c7377e3.f30983d ? c7381i2 : c7377e3.f30980a;
                if (obj2 != null) {
                    arrayList5.add(obj2);
                }
            }
            Set setM15711A0 = AbstractC7332o.m15711A0(arrayList5);
            ?? r13 = z31 ? c7381i2 : enumC7380h7;
            EnumC7380h enumC7380h8 = EnumC7380h.FORCE_FLEXIBILITY;
            if (r13 != enumC7380h8) {
                enumC7380h8 = (EnumC7380h) AbstractC11414yf.m20683a(setM15711A0, EnumC7380h.NOT_NULL, EnumC7380h.NULLABLE, r13, z32);
            }
            if (enumC7380h8 == null) {
                ArrayList arrayList6 = new ArrayList();
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    EnumC7380h enumC7380h9 = ((C7377e) it8.next()).f30980a;
                    if (enumC7380h9 != null) {
                        arrayList6.add(enumC7380h9);
                    }
                }
                Set setM15711A1 = AbstractC7332o.m15711A0(arrayList6);
                enumC7380h2 = EnumC7380h.FORCE_FLEXIBILITY;
                if (enumC7380h7 != enumC7380h2) {
                    enumC7380h2 = (EnumC7380h) AbstractC11414yf.m20683a(setM15711A1, EnumC7380h.NOT_NULL, EnumC7380h.NULLABLE, enumC7380h7, z32);
                }
            } else {
                enumC7380h2 = enumC7380h8;
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it9 = arrayList4.iterator();
            while (it9.hasNext()) {
                EnumC7378f enumC7378f3 = ((C7377e) it9.next()).f30981b;
                if (enumC7378f3 != null) {
                    arrayList7.add(enumC7378f3);
                }
            }
            EnumC7378f enumC7378f4 = (EnumC7378f) AbstractC11414yf.m20683a(AbstractC7332o.m15711A0(arrayList7), EnumC7378f.MUTABLE, EnumC7378f.READ_ONLY, c7377e.f30981b, z32);
            ?? r11 = (enumC7380h2 == null || z9 || (z33 && enumC7380h2 == EnumC7380h.NULLABLE)) ? c7381i2 : enumC7380h2;
            boolean z34 = r11 != 0 && enumC7380h8 == null;
            if (r11 != EnumC7380h.NOT_NULL) {
                z21 = false;
            } else {
                if (z31 != z34 || !c7377e.f30982c) {
                    if (!arrayList4.isEmpty()) {
                        Iterator it10 = arrayList4.iterator();
                        while (true) {
                            if (it10.hasNext()) {
                                C7377e c7377e4 = (C7377e) it10.next();
                                if (c7377e4.f30983d != z34 || !c7377e4.f30982c) {
                                }
                            }
                        }
                    }
                    z21 = false;
                }
                z21 = true;
            }
            c7377eArr[i12] = new C7377e(r11, enumC7378f4, z21, z34);
            i12++;
            z22 = z12;
            c0726b1 = c0726b0;
            arrayListM4049q = arrayList;
            size = i11;
            arrayList3 = arrayList2;
        }
        return (AbstractC7022x) m15800d(abstractC7022x.mo15131s0(), new C0158t0(7, c7390r, c7377eArr), 0, c1832g6.f7590b).f268c;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC7022x m15802b(InterfaceC5190a interfaceC5190a, InterfaceC9184b interfaceC9184b, boolean z9, C0726b0 c0726b0, EnumC4307a enumC4307a, C7390r c7390r, boolean z11, Function1 function1) {
        C1832g6 c1832g6 = new C1832g6((InterfaceC9535a) interfaceC9184b, z9, c0726b0, enumC4307a, false);
        AbstractC7022x abstractC7022x = (AbstractC7022x) function1.invoke(interfaceC5190a);
        Collection collectionMo16242k = interfaceC5190a.mo16242k();
        AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
        Collection<InterfaceC9190d> collection = collectionMo16242k;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collection, 10));
        for (InterfaceC9190d interfaceC9190d : collection) {
            AbstractC6405j.m14275c(interfaceC9190d);
            arrayList.add((AbstractC7022x) function1.invoke(interfaceC9190d));
        }
        return m15801a(c1832g6, abstractC7022x, arrayList, c7390r, z11);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:105:0x0213  */
    /* JADX WARN: Code duplicated, block: B:106:0x0217  */
    /* JADX WARN: Code duplicated, block: B:108:0x021a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0221  */
    /* JADX WARN: Code duplicated, block: B:112:0x0225  */
    /* JADX WARN: Code duplicated, block: B:115:0x022b  */
    /* JADX WARN: Code duplicated, block: B:116:0x022f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0251  */
    /* JADX WARN: Code duplicated, block: B:121:0x0257  */
    /* JADX WARN: Code duplicated, block: B:122:0x0260  */
    /* JADX WARN: Code duplicated, block: B:124:0x0263  */
    /* JADX WARN: Code duplicated, block: B:126:0x0270 A[EDGE_INSN: B:126:0x0270->B:133:0x0294 BREAK  A[LOOP:4: B:128:0x0276->B:197:?]] */
    /* JADX WARN: Code duplicated, block: B:127:0x0272  */
    /* JADX WARN: Code duplicated, block: B:130:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0297  */
    /* JADX WARN: Code duplicated, block: B:136:0x0299  */
    /* JADX WARN: Code duplicated, block: B:138:0x029d  */
    /* JADX WARN: Code duplicated, block: B:139:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x02b5 A[EDGE_INSN: B:144:0x02b5->B:153:0x02d0 BREAK  A[LOOP:2: B:146:0x02bc->B:191:?]] */
    /* JADX WARN: Code duplicated, block: B:145:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:154:0x02d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:158:0x02da  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0303  */
    /* JADX WARN: Code duplicated, block: B:169:0x0307  */
    /* JADX WARN: Code duplicated, block: B:174:0x0327  */
    /* JADX WARN: Code duplicated, block: B:180:0x031f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[LOOP:4: B:128:0x0276->B:197:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0159  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [rv.b] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r25v0, types: [mw.d] */
    /* JADX WARN: Type inference failed for: r5v3, types: [rv.b, rv.d, rv.l] */
    /* JADX WARN: Type inference failed for: r5v4, types: [gw.a] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX INFO: renamed from: e */
    public ArrayList m15803e(C0726b0 c11, SequencedCollection sequencedCollection) {
        InterfaceC9542h annotations;
        AbstractC7022x type;
        C7386n c7386n;
        boolean z9;
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        InterfaceC9212m0 interfaceC9212m0;
        boolean z11;
        EnumC4307a enumC4307a;
        C7390r c7390r;
        boolean z12;
        int i11;
        AbstractC7022x abstractC7022xM15802b;
        AbstractC7022x returnType;
        boolean z13;
        Pair pair;
        ArrayList arrayList3;
        int i12;
        int i13;
        AbstractC7022x type2;
        C10462u c10462uMo16236c0;
        Iterator it;
        boolean z14;
        C10462u c10462uMo16236c1;
        boolean zM15228c;
        List listMo16231Q;
        Iterator it2;
        AbstractC7022x type3;
        boolean z15;
        C7390r c7390r2;
        C0726b0 c0726b0M20612b;
        C10440i0 c10440i0;
        C7387o c7387o = C7387o.f31005e;
        AbstractC6405j.m14278f(c11, "c");
        int i14 = 10;
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(sequencedCollection, 10));
        Iterator it3 = sequencedCollection.iterator();
        while (it3.hasNext()) {
            ?? Mo12638w = (InterfaceC9190d) it3.next();
            if (!(Mo12638w instanceof InterfaceC5190a)) {
                i12 = i14;
            } else if (Mo12638w.mo16238f() == EnumC9187c.FAKE_OVERRIDE && Mo12638w.mo16224a().mo16242k().size() == 1) {
                i12 = 10;
            } else {
                InterfaceC9203i interfaceC9203iM18480g = AbstractC9231w.m18480g(Mo12638w);
                if (interfaceC9203iM18480g == null) {
                    annotations = ((AbstractC1084g) Mo12638w).getAnnotations();
                } else {
                    C5877i c5877i = interfaceC9203iM18480g instanceof C5877i ? (C5877i) interfaceC9203iM18480g : null;
                    List list = c5877i != null ? (List) c5877i.f26417Q.getValue() : null;
                    if (list == null || list.isEmpty()) {
                        annotations = ((AbstractC1084g) Mo12638w).getAnnotations();
                    } else {
                        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(list, i14));
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            arrayList5.add(new C5873f(c11, (C12111e) it4.next(), true));
                        }
                        ArrayList arrayListM15742d0 = AbstractC7332o.m15742d0(((AbstractC1084g) Mo12638w).getAnnotations(), arrayList5);
                        annotations = arrayListM15742d0.isEmpty() ? C9541g.f39176a : new C9543i(0, arrayListM15742d0);
                    }
                }
                C0726b0 c0726b0M20612b2 = AbstractC11364w1.m20612b(c11, annotations);
                ?? r11 = (!(Mo12638w instanceof C5196g) || (c10440i0 = ((C10438h0) Mo12638w).f41751p2) == null || c10440i0.f41714f) ? Mo12638w : c10440i0;
                if (Mo12638w.mo16236c0() != null) {
                    InterfaceC9227u interfaceC9227u = r11 instanceof InterfaceC9227u ? (InterfaceC9227u) r11 : null;
                    C10458r0 c10458r0 = interfaceC9227u != null ? (C10458r0) interfaceC9227u.mo12655r(C5195f.f24234y2) : null;
                    type = m15802b((InterfaceC5190a) Mo12638w, c10458r0, false, c10458r0 != null ? AbstractC11364w1.m20612b(c0726b0M20612b2, c10458r0.getAnnotations()) : c0726b0M20612b2, EnumC4307a.VALUE_PARAMETER, null, false, C7387o.f31002b);
                } else {
                    type = null;
                }
                C5195f c5195f = Mo12638w instanceof C5195f ? (C5195f) Mo12638w : null;
                if (c5195f != null) {
                    InterfaceC9209l interfaceC9209lMo14041j = c5195f.mo14041j();
                    AbstractC6405j.m14276d(interfaceC9209lMo14041j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String strM20700c = AbstractC11459a.m20700c((InterfaceC9196f) interfaceC9209lMo14041j, AbstractC11725g.m21018a(c5195f, 3));
                    if (strM20700c == null || (c7386n = (C7386n) AbstractC7385m.f30997d.get(strM20700c)) == null) {
                        c7386n = null;
                    } else {
                        String str3 = c7386n.f31000c;
                        if (str3 != null && !AbstractC12172v.m21694o(str3, "2.", false)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (str3 != null) {
                            c7386n = c7386n.f31001d;
                        }
                    }
                } else {
                    c7386n = null;
                }
                if (c7386n != null) {
                    c7386n.f30999b.size();
                    ((C5195f) Mo12638w).mo16231Q().size();
                }
                C0275a javaTypeEnhancementState = ((C5480a) c11.f3519b).f25251v;
                AbstractC6405j.m14278f(javaTypeEnhancementState, "javaTypeEnhancementState");
                if (((C4075x) javaTypeEnhancementState.f813d).invoke(AbstractC4331r.f21627a) == EnumC4310b0.STRICT) {
                    if ((Mo12638w instanceof InterfaceC9227u) && AbstractC6405j.m14274b(Mo12638w.mo12655r(C5195f.f24235z2), Boolean.TRUE)) {
                        z9 = true;
                    }
                    List<C10458r0> listMo16231Q2 = r11.mo16231Q();
                    str = "getValueParameters(...)";
                    AbstractC6405j.m14277e(listMo16231Q2, "getValueParameters(...)");
                    arrayList = new ArrayList(AbstractC7333p.m15774d(listMo16231Q2, i14));
                    for (C10458r0 c10458r1 : listMo16231Q2) {
                        if (c7386n != null) {
                            c7390r2 = (C7390r) AbstractC7332o.m15723K(c10458r1.f41801s, c7386n.f30999b);
                        } else {
                            c7390r2 = null;
                        }
                        C4075x c4075x = new C4075x(18, c10458r1);
                        ArrayList arrayList6 = arrayList;
                        InterfaceC5190a interfaceC5190a = (InterfaceC5190a) Mo12638w;
                        if (c10458r1 != null) {
                            c0726b0M20612b = AbstractC11364w1.m20612b(c0726b0M20612b2, c10458r1.getAnnotations());
                        } else {
                            c0726b0M20612b = c0726b0M20612b2;
                        }
                        arrayList6.add(m15802b(interfaceC5190a, c10458r1, false, c0726b0M20612b, EnumC4307a.VALUE_PARAMETER, c7390r2, z9, c4075x));
                        str = str;
                        arrayList = arrayList6;
                    }
                    str2 = str;
                    arrayList2 = arrayList;
                    if (Mo12638w instanceof InterfaceC9212m0) {
                        interfaceC9212m0 = (InterfaceC9212m0) Mo12638w;
                    } else {
                        interfaceC9212m0 = null;
                    }
                    if (interfaceC9212m0 != null) {
                        z11 = true;
                        if (AbstractC10999cb.m20350a(interfaceC9212m0)) {
                            enumC4307a = EnumC4307a.FIELD;
                        }
                        EnumC4307a enumC4307a2 = enumC4307a;
                        if (c7386n != null) {
                            c7390r = c7386n.f30998a;
                        } else {
                            c7390r = null;
                        }
                        z12 = z11;
                        InterfaceC5190a interfaceC5190a2 = (InterfaceC5190a) Mo12638w;
                        i11 = 0;
                        abstractC7022xM15802b = m15802b(interfaceC5190a2, r11, true, c0726b0M20612b2, enumC4307a2, c7390r, false, C7387o.f31003c);
                        returnType = Mo12638w.getReturnType();
                        AbstractC6405j.m14275c(returnType);
                        if (AbstractC7027z0.m15228c(returnType, c7387o, null)) {
                            z13 = z12;
                        } else {
                            c10462uMo16236c1 = Mo12638w.mo16236c0();
                            if (c10462uMo16236c1 != null) {
                                zM15228c = AbstractC7027z0.m15228c(c10462uMo16236c1.getType(), c7387o, null);
                            } else {
                                zM15228c = false;
                            }
                            if (zM15228c) {
                                z13 = z12;
                            } else {
                                listMo16231Q = Mo12638w.mo16231Q();
                                AbstractC6405j.m14277e(listMo16231Q, str2);
                                if (listMo16231Q.isEmpty()) {
                                    z15 = false;
                                    break;
                                }
                                it2 = listMo16231Q.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        z15 = false;
                                        break;
                                    }
                                    type3 = ((C10458r0) it2.next()).getType();
                                    AbstractC6405j.m14277e(type3, "getType(...)");
                                    if (AbstractC7027z0.m15228c(type3, c7387o, null)) {
                                        z15 = z12;
                                        break;
                                    }
                                }
                                if (z15) {
                                    z13 = z12;
                                } else {
                                    z13 = false;
                                }
                            }
                        }
                        if (z13) {
                            pair = new Pair(AbstractC0866c.f3890a, new C4319g());
                        } else {
                            pair = null;
                        }
                        if (type == null && abstractC7022xM15802b == null) {
                            if (arrayList2.isEmpty()) {
                                z12 = false;
                                break;
                            }
                            it = arrayList2.iterator();
                            do {
                                if (it.hasNext()) {
                                    z12 = false;
                                    break;
                                }
                                if (((AbstractC7022x) it.next()) != null) {
                                    z14 = z12;
                                } else {
                                    z14 = false;
                                }
                            } while (!z14);
                            if (z12 && pair == null) {
                                i12 = 10;
                            }
                        }
                        if (type == null) {
                            c10462uMo16236c0 = Mo12638w.mo16236c0();
                            if (c10462uMo16236c0 != null) {
                                type = c10462uMo16236c0.getType();
                            } else {
                                type = null;
                            }
                        }
                        i12 = 10;
                        arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
                        for (Object obj : arrayList2) {
                            i13 = i11 + 1;
                            if (i11 >= 0) {
                                AbstractC7333p.m15785o();
                                throw null;
                            }
                            type2 = (AbstractC7022x) obj;
                            if (type2 == null) {
                                type2 = ((C10458r0) Mo12638w.mo16231Q().get(i11)).getType();
                                AbstractC6405j.m14277e(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i11 = i13;
                        }
                        if (abstractC7022xM15802b == null) {
                            abstractC7022xM15802b = Mo12638w.getReturnType();
                            AbstractC6405j.m14275c(abstractC7022xM15802b);
                        }
                        Mo12638w = interfaceC5190a2.mo12638w(type, arrayList3, abstractC7022xM15802b, pair);
                    } else {
                        z11 = true;
                    }
                    enumC4307a = EnumC4307a.METHOD_RETURN_TYPE;
                    EnumC4307a enumC4307a3 = enumC4307a;
                    if (c7386n != null) {
                        c7390r = c7386n.f30998a;
                    } else {
                        c7390r = null;
                    }
                    z12 = z11;
                    InterfaceC5190a interfaceC5190a3 = (InterfaceC5190a) Mo12638w;
                    i11 = 0;
                    abstractC7022xM15802b = m15802b(interfaceC5190a3, r11, true, c0726b0M20612b2, enumC4307a3, c7390r, false, C7387o.f31003c);
                    returnType = Mo12638w.getReturnType();
                    AbstractC6405j.m14275c(returnType);
                    if (AbstractC7027z0.m15228c(returnType, c7387o, null)) {
                        z13 = z12;
                    } else {
                        c10462uMo16236c1 = Mo12638w.mo16236c0();
                        if (c10462uMo16236c1 != null) {
                            zM15228c = AbstractC7027z0.m15228c(c10462uMo16236c1.getType(), c7387o, null);
                        } else {
                            zM15228c = false;
                        }
                        if (zM15228c) {
                            listMo16231Q = Mo12638w.mo16231Q();
                            AbstractC6405j.m14277e(listMo16231Q, str2);
                            if (listMo16231Q.isEmpty()) {
                                z15 = false;
                                break;
                            }
                            it2 = listMo16231Q.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    z15 = false;
                                    break;
                                }
                                type3 = ((C10458r0) it2.next()).getType();
                                AbstractC6405j.m14277e(type3, "getType(...)");
                                if (AbstractC7027z0.m15228c(type3, c7387o, null)) {
                                    z15 = z12;
                                    break;
                                }
                            }
                            if (z15) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z13 = z12;
                        }
                    }
                    if (z13) {
                        pair = new Pair(AbstractC0866c.f3890a, new C4319g());
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        if (arrayList2.isEmpty()) {
                            z12 = false;
                            break;
                        }
                        it = arrayList2.iterator();
                        do {
                            if (it.hasNext()) {
                                z12 = false;
                                break;
                            }
                            if (((AbstractC7022x) it.next()) != null) {
                                z14 = z12;
                            } else {
                                z14 = false;
                            }
                        } while (!z14);
                        if (z12) {
                        }
                    }
                    if (type == null) {
                        c10462uMo16236c0 = Mo12638w.mo16236c0();
                        if (c10462uMo16236c0 != null) {
                            type = c10462uMo16236c0.getType();
                        } else {
                            type = null;
                        }
                    }
                    i12 = 10;
                    arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
                    while (r7.hasNext()) {
                        i13 = i11 + 1;
                        if (i11 >= 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        type2 = (AbstractC7022x) obj;
                        if (type2 == null) {
                            type2 = ((C10458r0) Mo12638w.mo16231Q().get(i11)).getType();
                            AbstractC6405j.m14277e(type2, "getType(...)");
                        }
                        arrayList3.add(type2);
                        i11 = i13;
                    }
                    if (abstractC7022xM15802b == null) {
                        abstractC7022xM15802b = Mo12638w.getReturnType();
                        AbstractC6405j.m14275c(abstractC7022xM15802b);
                    }
                    Mo12638w = interfaceC5190a3.mo12638w(type, arrayList3, abstractC7022xM15802b, pair);
                } else {
                    ((C5480a) c0726b0M20612b2.f3519b).f25249t.getClass();
                }
                z9 = false;
                List<C10458r0> listMo16231Q3 = r11.mo16231Q();
                str = "getValueParameters(...)";
                AbstractC6405j.m14277e(listMo16231Q3, "getValueParameters(...)");
                arrayList = new ArrayList(AbstractC7333p.m15774d(listMo16231Q3, i14));
                while (r10.hasNext()) {
                    if (c7386n != null) {
                        c7390r2 = (C7390r) AbstractC7332o.m15723K(c10458r1.f41801s, c7386n.f30999b);
                    } else {
                        c7390r2 = null;
                    }
                    C4075x c4075x2 = new C4075x(18, c10458r1);
                    ArrayList arrayList7 = arrayList;
                    InterfaceC5190a interfaceC5190a4 = (InterfaceC5190a) Mo12638w;
                    if (c10458r1 != null) {
                        c0726b0M20612b = AbstractC11364w1.m20612b(c0726b0M20612b2, c10458r1.getAnnotations());
                    } else {
                        c0726b0M20612b = c0726b0M20612b2;
                    }
                    arrayList7.add(m15802b(interfaceC5190a4, c10458r1, false, c0726b0M20612b, EnumC4307a.VALUE_PARAMETER, c7390r2, z9, c4075x2));
                    str = str;
                    arrayList = arrayList7;
                }
                str2 = str;
                arrayList2 = arrayList;
                if (Mo12638w instanceof InterfaceC9212m0) {
                    interfaceC9212m0 = (InterfaceC9212m0) Mo12638w;
                } else {
                    interfaceC9212m0 = null;
                }
                if (interfaceC9212m0 != null) {
                    z11 = true;
                    if (AbstractC10999cb.m20350a(interfaceC9212m0)) {
                        enumC4307a = EnumC4307a.FIELD;
                    }
                    EnumC4307a enumC4307a4 = enumC4307a;
                    if (c7386n != null) {
                        c7390r = c7386n.f30998a;
                    } else {
                        c7390r = null;
                    }
                    z12 = z11;
                    InterfaceC5190a interfaceC5190a5 = (InterfaceC5190a) Mo12638w;
                    i11 = 0;
                    abstractC7022xM15802b = m15802b(interfaceC5190a5, r11, true, c0726b0M20612b2, enumC4307a4, c7390r, false, C7387o.f31003c);
                    returnType = Mo12638w.getReturnType();
                    AbstractC6405j.m14275c(returnType);
                    if (AbstractC7027z0.m15228c(returnType, c7387o, null)) {
                        z13 = z12;
                    } else {
                        c10462uMo16236c1 = Mo12638w.mo16236c0();
                        if (c10462uMo16236c1 != null) {
                            zM15228c = AbstractC7027z0.m15228c(c10462uMo16236c1.getType(), c7387o, null);
                        } else {
                            zM15228c = false;
                        }
                        if (zM15228c) {
                            listMo16231Q = Mo12638w.mo16231Q();
                            AbstractC6405j.m14277e(listMo16231Q, str2);
                            if (listMo16231Q.isEmpty()) {
                                z15 = false;
                                break;
                            }
                            it2 = listMo16231Q.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    z15 = false;
                                    break;
                                }
                                type3 = ((C10458r0) it2.next()).getType();
                                AbstractC6405j.m14277e(type3, "getType(...)");
                                if (AbstractC7027z0.m15228c(type3, c7387o, null)) {
                                    z15 = z12;
                                    break;
                                }
                            }
                            if (z15) {
                                z13 = z12;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z13 = z12;
                        }
                    }
                    if (z13) {
                        pair = new Pair(AbstractC0866c.f3890a, new C4319g());
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        if (arrayList2.isEmpty()) {
                            z12 = false;
                            break;
                        }
                        it = arrayList2.iterator();
                        do {
                            if (it.hasNext()) {
                                z12 = false;
                                break;
                            }
                            if (((AbstractC7022x) it.next()) != null) {
                                z14 = z12;
                            } else {
                                z14 = false;
                            }
                        } while (!z14);
                        if (z12) {
                        }
                    }
                    if (type == null) {
                        c10462uMo16236c0 = Mo12638w.mo16236c0();
                        if (c10462uMo16236c0 != null) {
                            type = c10462uMo16236c0.getType();
                        } else {
                            type = null;
                        }
                    }
                    i12 = 10;
                    arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
                    while (r7.hasNext()) {
                        i13 = i11 + 1;
                        if (i11 >= 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        type2 = (AbstractC7022x) obj;
                        if (type2 == null) {
                            type2 = ((C10458r0) Mo12638w.mo16231Q().get(i11)).getType();
                            AbstractC6405j.m14277e(type2, "getType(...)");
                        }
                        arrayList3.add(type2);
                        i11 = i13;
                    }
                    if (abstractC7022xM15802b == null) {
                        abstractC7022xM15802b = Mo12638w.getReturnType();
                        AbstractC6405j.m14275c(abstractC7022xM15802b);
                    }
                    Mo12638w = interfaceC5190a5.mo12638w(type, arrayList3, abstractC7022xM15802b, pair);
                } else {
                    z11 = true;
                }
                enumC4307a = EnumC4307a.METHOD_RETURN_TYPE;
                EnumC4307a enumC4307a5 = enumC4307a;
                if (c7386n != null) {
                    c7390r = c7386n.f30998a;
                } else {
                    c7390r = null;
                }
                z12 = z11;
                InterfaceC5190a interfaceC5190a6 = (InterfaceC5190a) Mo12638w;
                i11 = 0;
                abstractC7022xM15802b = m15802b(interfaceC5190a6, r11, true, c0726b0M20612b2, enumC4307a5, c7390r, false, C7387o.f31003c);
                returnType = Mo12638w.getReturnType();
                AbstractC6405j.m14275c(returnType);
                if (AbstractC7027z0.m15228c(returnType, c7387o, null)) {
                    z13 = z12;
                } else {
                    c10462uMo16236c1 = Mo12638w.mo16236c0();
                    if (c10462uMo16236c1 != null) {
                        zM15228c = AbstractC7027z0.m15228c(c10462uMo16236c1.getType(), c7387o, null);
                    } else {
                        zM15228c = false;
                    }
                    if (zM15228c) {
                        listMo16231Q = Mo12638w.mo16231Q();
                        AbstractC6405j.m14277e(listMo16231Q, str2);
                        if (listMo16231Q.isEmpty()) {
                            z15 = false;
                            break;
                        }
                        it2 = listMo16231Q.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                z15 = false;
                                break;
                            }
                            type3 = ((C10458r0) it2.next()).getType();
                            AbstractC6405j.m14277e(type3, "getType(...)");
                            if (AbstractC7027z0.m15228c(type3, c7387o, null)) {
                                z15 = z12;
                                break;
                            }
                        }
                        if (z15) {
                            z13 = z12;
                        } else {
                            z13 = false;
                        }
                    } else {
                        z13 = z12;
                    }
                }
                if (z13) {
                    pair = new Pair(AbstractC0866c.f3890a, new C4319g());
                } else {
                    pair = null;
                }
                if (type == null) {
                    if (arrayList2.isEmpty()) {
                        z12 = false;
                        break;
                    }
                    it = arrayList2.iterator();
                    do {
                        if (it.hasNext()) {
                            z12 = false;
                            break;
                        }
                        if (((AbstractC7022x) it.next()) != null) {
                            z14 = z12;
                        } else {
                            z14 = false;
                        }
                    } while (!z14);
                    if (z12) {
                    }
                }
                if (type == null) {
                    c10462uMo16236c0 = Mo12638w.mo16236c0();
                    if (c10462uMo16236c0 != null) {
                        type = c10462uMo16236c0.getType();
                    } else {
                        type = null;
                    }
                }
                i12 = 10;
                arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
                while (r7.hasNext()) {
                    i13 = i11 + 1;
                    if (i11 >= 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    type2 = (AbstractC7022x) obj;
                    if (type2 == null) {
                        type2 = ((C10458r0) Mo12638w.mo16231Q().get(i11)).getType();
                        AbstractC6405j.m14277e(type2, "getType(...)");
                    }
                    arrayList3.add(type2);
                    i11 = i13;
                }
                if (abstractC7022xM15802b == null) {
                    abstractC7022xM15802b = Mo12638w.getReturnType();
                    AbstractC6405j.m14275c(abstractC7022xM15802b);
                }
                Mo12638w = interfaceC5190a6.mo12638w(type, arrayList3, abstractC7022xM15802b, pair);
            }
            arrayList4.add(Mo12638w);
            i14 = i12;
        }
        return arrayList4;
    }
}
