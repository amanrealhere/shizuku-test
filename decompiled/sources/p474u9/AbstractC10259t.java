package p474u9;

import androidx.fragment.app.C0436e0;
import aw.C0807b1;
import aw.C0810c1;
import aw.C0816e1;
import aw.C0841o0;
import aw.C0843p0;
import aw.C0844q;
import aw.C0845q0;
import aw.C0849s0;
import aw.C0855v0;
import aw.C0859x0;
import aw.C0861y0;
import aw.C0863z0;
import aw.EnumC0813d1;
import aw.EnumC0819f1;
import aw.EnumC0822g1;
import bw.AbstractC1221k;
import bw.C1219i;
import com.samsung.android.sdk.cover.ScoverState;
import cw.C3567d;
import cw.InterfaceC3570g;
import cw.InterfaceC3571h;
import cw.InterfaceC3574k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6855d;
import mu.AbstractC7332o;
import p010a9.C0178c;
import p010a9.C0179d;
import p105dw.C4044d;
import p105dw.C4045e;
import p105dw.C4046f;
import p105dw.C4047g;
import p390q9.AbstractC8554e;
import p448sw.AbstractC9559j;
import p448sw.C9552c;
import p448sw.C9553d;
import p511vw.C10823g;
import p511vw.C10838o;
import p545x9.AbstractC11710e8;
import p545x9.AbstractC11722f8;
import pw.C8292b1;
import pw.C8299e;
import pw.C8304f1;
import pw.C8308h;
import pw.C8314j0;
import pw.C8330r0;
import pw.C8334t0;
import pw.C8344y0;
import pw.C8345z;
import pw.EnumC8297d0;
import pw.EnumC8298d1;
import pw.EnumC8301e1;
import pw.EnumC8310h1;
import pw.EnumC8328q0;
import pw.EnumC8342x0;
import pw.EnumC8343y;
import rw.AbstractC9242d;
import rw.AbstractC9247i;
import rw.C9248j;
import rw.C9249k;
import rw.InterfaceC9244f;
import tw.C9896d;
import tw.C9900h;

/* JADX INFO: renamed from: u9.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10259t {
    /* JADX INFO: renamed from: a */
    public static final int m19528a(int i11) {
        return AbstractC9242d.m18487b(AbstractC9242d.f38136c.mo337d(i11).booleanValue(), (EnumC8310h1) AbstractC9242d.f38137d.mo337d(i11), (EnumC8297d0) AbstractC9242d.f38138e.mo337d(i11));
    }

    /* JADX INFO: renamed from: b */
    public static final C0179d m19529b(int i11, C1219i c1219i) {
        C9248j c9248j;
        EnumC6855d enumC6855d;
        C0179d c0179d;
        EnumC0822g1 enumC0822g1;
        EnumC0819f1 enumC0819f1;
        C0179d c0179d2 = new C0179d(2, false);
        InterfaceC9244f nameResolver = (InterfaceC9244f) c1219i.f5119b;
        C9249k c9249k = (C9249k) c1219i.f5121d;
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        C8304f1 c8304f1 = (C8304f1) AbstractC7332o.m15723K(i11, c9249k.f38172a);
        C9248j c9248j2 = C9248j.f38167d;
        if (c8304f1 == null) {
            c0179d = null;
        } else {
            Integer numValueOf = (c8304f1.f35007b & 1) == 1 ? Integer.valueOf(c8304f1.f35008c) : null;
            Integer numValueOf2 = (c8304f1.f35007b & 2) == 2 ? Integer.valueOf(c8304f1.f35009d) : null;
            if (numValueOf2 != null) {
                c9248j = new C9248j(numValueOf2.intValue() & ScoverState.TYPE_NFC_SMART_COVER, (numValueOf2.intValue() >> 8) & ScoverState.TYPE_NFC_SMART_COVER, (numValueOf2.intValue() >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
            } else {
                c9248j = numValueOf != null ? new C9248j(numValueOf.intValue() & 7, (numValueOf.intValue() >> 3) & 15, (numValueOf.intValue() >> 7) & 127) : c9248j2;
            }
            EnumC8298d1 enumC8298d1 = c8304f1.f35010e;
            AbstractC6405j.m14275c(enumC8298d1);
            int i12 = AbstractC9247i.f38166a[enumC8298d1.ordinal()];
            if (i12 == 1) {
                enumC6855d = EnumC6855d.WARNING;
            } else if (i12 == 2) {
                enumC6855d = EnumC6855d.ERROR;
            } else {
                if (i12 != 3) {
                    throw new C0436e0(7);
                }
                enumC6855d = EnumC6855d.HIDDEN;
            }
            EnumC6855d enumC6855d2 = enumC6855d;
            Integer numValueOf3 = (c8304f1.f35007b & 8) == 8 ? Integer.valueOf(c8304f1.f35011f) : null;
            String string = (c8304f1.f35007b & 16) == 16 ? nameResolver.getString(c8304f1.f35012s) : null;
            EnumC8301e1 enumC8301e1 = c8304f1.f35003H;
            AbstractC6405j.m14277e(enumC8301e1, "getVersionKind(...)");
            c0179d = new C0179d(c9248j, enumC8301e1, enumC6855d2, numValueOf3, string);
        }
        if (c0179d == null) {
            throw new C0844q("No VersionRequirement with the given id in the table");
        }
        EnumC8301e1 enumC8301e2 = c0179d != null ? (EnumC8301e1) c0179d.f524c : null;
        int i13 = enumC8301e2 == null ? -1 : AbstractC1221k.f5128c[enumC8301e2.ordinal()];
        if (i13 == -1) {
            enumC0822g1 = EnumC0822g1.UNKNOWN;
        } else if (i13 == 1) {
            enumC0822g1 = EnumC0822g1.LANGUAGE_VERSION;
        } else if (i13 == 2) {
            enumC0822g1 = EnumC0822g1.COMPILER_VERSION;
        } else {
            if (i13 != 3) {
                throw new C0436e0(7);
            }
            enumC0822g1 = EnumC0822g1.API_VERSION;
        }
        EnumC6855d enumC6855d3 = c0179d != null ? (EnumC6855d) c0179d.f525d : null;
        int i14 = enumC6855d3 == null ? -1 : AbstractC1221k.f5129d[enumC6855d3.ordinal()];
        if (i14 == -1) {
            enumC0819f1 = EnumC0819f1.HIDDEN;
        } else if (i14 == 1) {
            enumC0819f1 = EnumC0819f1.WARNING;
        } else if (i14 != 2) {
            if (i14 != 3) {
                throw new C0436e0(7);
            }
            enumC0819f1 = EnumC0819f1.HIDDEN;
        } else {
            enumC0819f1 = EnumC0819f1.ERROR;
        }
        AbstractC6405j.m14278f(enumC0822g1, "<set-?>");
        c0179d2.f523b = enumC0822g1;
        AbstractC6405j.m14278f(enumC0819f1, "<set-?>");
        c0179d2.f524c = enumC0819f1;
        c0179d2.f525d = c0179d != null ? (Integer) c0179d.f526e : null;
        c0179d2.f526e = c0179d != null ? (String) c0179d.f527f : null;
        if (c0179d != null) {
            c9248j2 = (C9248j) c0179d.f523b;
        }
        c0179d2.f527f = new C0816e1(c9248j2.f38168a, c9248j2.f38169b, c9248j2.f38170c);
        return c0179d2;
    }

    /* JADX INFO: renamed from: c */
    public static final C0849s0 m19530c(C8345z c8345z, C1219i c1219i) {
        C0849s0 c0849s0 = new C0849s0(0);
        int i11 = c8345z.f35356c;
        if ((c8345z.f35355b & 4) == 4) {
            EnumC8343y enumC8343y = c8345z.f35358e;
            if (enumC8343y == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i12 = AbstractC1221k.f5132g[enumC8343y.ordinal()];
            if (i12 != 1 && i12 != 2 && i12 != 3) {
                throw new C0436e0(7);
            }
        }
        C0178c c0178c = (C0178c) c1219i.f5120c;
        int i13 = c8345z.f35355b;
        C8334t0 c8334t0M409a = (i13 & 8) == 8 ? c8345z.f35359f : (i13 & 16) == 16 ? c0178c.m409a(c8345z.f35360s) : null;
        if (c8334t0M409a != null) {
            m19532e(c8334t0M409a, c1219i);
        }
        List<C8345z> list = c8345z.f35350H;
        AbstractC6405j.m14277e(list, "getAndArgumentList(...)");
        for (C8345z c8345z2 : list) {
            AbstractC6405j.m14275c(c8345z2);
            c0849s0.f3848a.add(m19530c(c8345z2, c1219i));
        }
        List<C8345z> list2 = c8345z.f35351L;
        AbstractC6405j.m14277e(list2, "getOrArgumentList(...)");
        for (C8345z c8345z3 : list2) {
            AbstractC6405j.m14275c(c8345z3);
            c0849s0.f3849b.add(m19530c(c8345z3, c1219i));
        }
        return c0849s0;
    }

    /* JADX INFO: renamed from: d */
    public static final C0859x0 m19531d(C8314j0 c8314j0, C1219i c1219i) {
        ArrayList arrayList;
        AbstractC6405j.m14278f(c8314j0, "<this>");
        C0859x0 c0859x0 = new C0859x0(((InterfaceC9244f) c1219i.f5119b).getString(c8314j0.f35107f), c8314j0.f35105d, (c8314j0.f35104c & 256) == 256 ? c8314j0.f35109i2 : m19528a(c8314j0.f35105d), (c8314j0.f35104c & 512) == 512 ? c8314j0.f35110j2 : m19528a(c8314j0.f35105d));
        List list = c8314j0.f35096L;
        AbstractC6405j.m14277e(list, "getTypeParameterList(...)");
        C1219i c1219iM2925E = c1219i.m2925E(list);
        C0178c c0178c = (C0178c) c1219iM2925E.f5120c;
        List<C8344y0> list2 = c8314j0.f35096L;
        AbstractC6405j.m14277e(list2, "getTypeParameterList(...)");
        for (C8344y0 c8344y0 : list2) {
            AbstractC6405j.m14275c(c8344y0);
            c0859x0.f3871d.add(m19533f(c8344y0, c1219iM2925E));
        }
        C8334t0 c8334t0M21006j = AbstractC11722f8.m21006j(c8314j0, c0178c);
        if (c8334t0M21006j != null) {
            m19532e(c8334t0M21006j, c1219iM2925E);
        }
        List list3 = c8314j0.f35099V1;
        AbstractC6405j.m14277e(list3, "getContextParameterList(...)");
        Iterator it = list3.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = c0859x0.f3873f;
            if (!zHasNext) {
                break;
            }
            C8292b1 c8292b1 = (C8292b1) it.next();
            AbstractC6405j.m14275c(c8292b1);
            arrayList.add(m19534g(c8292b1, c1219iM2925E));
        }
        if (c8314j0.f35099V1.isEmpty()) {
            List list4 = c8314j0.f35100X;
            AbstractC6405j.m14277e(list4, "getContextReceiverTypeList(...)");
            if (!list4.isEmpty()) {
                Iterator it2 = AbstractC11722f8.m21000d(c8314j0, c0178c).iterator();
                while (it2.hasNext()) {
                    m19532e((C8334t0) it2.next(), c1219iM2925E);
                    arrayList.add(new C0810c1(0, "_"));
                }
            }
        }
        if ((c8314j0.f35104c & 128) == 128) {
            C8292b1 c8292b2 = c8314j0.f35108h2;
            AbstractC6405j.m14277e(c8292b2, "getSetterValueParameter(...)");
            m19534g(c8292b2, c1219iM2925E);
        }
        m19532e(AbstractC11722f8.m21008l(c8314j0, c0178c), c1219iM2925E);
        List<Integer> list5 = c8314j0.f35111k2;
        AbstractC6405j.m14277e(list5, "getVersionRequirementList(...)");
        for (Integer num : list5) {
            AbstractC6405j.m14275c(num);
            c0859x0.f3874g.add(m19529b(num.intValue(), c1219iM2925E));
        }
        Iterator it3 = ((List) c1219iM2925E.f5124s).iterator();
        while (it3.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it3.next())).getClass();
            InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c1219iM2925E.f5119b;
            C3567d type = C4045e.f20903a;
            AbstractC6405j.m14278f(type, "type");
            List<C8308h> list6 = c8314j0.f35113m2;
            AbstractC6405j.m14277e(list6, "getAnnotationList(...)");
            for (C8308h c8308h : list6) {
                AbstractC6405j.m14275c(c8308h);
                c0859x0.f3875h.add(AbstractC10249s.m19522b(c8308h, interfaceC9244f));
            }
            List<C8308h> list7 = c8314j0.f35114n2;
            AbstractC6405j.m14277e(list7, "getGetterAnnotationList(...)");
            ArrayList arrayList2 = c0859x0.f3869b.f3881b;
            for (C8308h c8308h2 : list7) {
                AbstractC6405j.m14275c(c8308h2);
                arrayList2.add(AbstractC10249s.m19522b(c8308h2, interfaceC9244f));
            }
            C0861y0 c0861y0 = c0859x0.f3870c;
            if (c0861y0 != null) {
                List<C8308h> list8 = c8314j0.f35115o2;
                AbstractC6405j.m14277e(list8, "getSetterAnnotationList(...)");
                ArrayList arrayList3 = c0861y0.f3881b;
                for (C8308h c8308h3 : list8) {
                    AbstractC6405j.m14275c(c8308h3);
                    arrayList3.add(AbstractC10249s.m19522b(c8308h3, interfaceC9244f));
                }
            }
            List<C8308h> list9 = c8314j0.f35116p2;
            AbstractC6405j.m14277e(list9, "getExtensionReceiverAnnotationList(...)");
            for (C8308h c8308h4 : list9) {
                AbstractC6405j.m14275c(c8308h4);
                c0859x0.f3872e.add(AbstractC10249s.m19522b(c8308h4, interfaceC9244f));
            }
            List<C8308h> list10 = c8314j0.f35117q2;
            AbstractC6405j.m14277e(list10, "getBackingFieldAnnotationList(...)");
            for (C8308h c8308h5 : list10) {
                AbstractC6405j.m14275c(c8308h5);
                c0859x0.f3876i.add(AbstractC10249s.m19522b(c8308h5, interfaceC9244f));
            }
            List<C8308h> list11 = c8314j0.f35118r2;
            AbstractC6405j.m14277e(list11, "getDelegateFieldAnnotationList(...)");
            for (C8308h c8308h6 : list11) {
                AbstractC6405j.m14275c(c8308h6);
                c0859x0.f3877j.add(AbstractC10249s.m19522b(c8308h6, interfaceC9244f));
            }
            C10823g c10823g = C9900h.f40568a;
            C9896d c9896dM19131b = C9900h.m19131b(c8314j0, interfaceC9244f, c0178c, true);
            C10838o propertySignature = AbstractC9559j.f39252d;
            AbstractC6405j.m14277e(propertySignature, "propertySignature");
            C9553d c9553d = (C9553d) AbstractC11710e8.m20983a(c8314j0, propertySignature);
            C9552c c9552c = null;
            C9552c c9552c2 = (c9553d == null || !c9553d.m18704i()) ? null : c9553d.f39214e;
            C9552c c9552c3 = (c9553d == null || (c9553d.f39211b & 8) != 8) ? null : c9553d.f39215f;
            Object objM20213k = c8314j0.m20213k(AbstractC9559j.f39253e);
            AbstractC6405j.m14277e(objM20213k, "getExtension(...)");
            ((Number) objM20213k).intValue();
            if (c9896dM19131b != null) {
                String name = c9896dM19131b.f40559b;
                String descriptor = c9896dM19131b.f40560c;
                AbstractC6405j.m14278f(name, "name");
                AbstractC6405j.m14278f(descriptor, "descriptor");
            }
            if (c9552c2 != null) {
                interfaceC9244f.getString(c9552c2.f39202c);
                interfaceC9244f.getString(c9552c2.f39203d);
            }
            if (c9552c3 != null) {
                interfaceC9244f.getString(c9552c3.f39202c);
                interfaceC9244f.getString(c9552c3.f39203d);
            }
            C9552c c9552c4 = (c9553d == null || (c9553d.f39211b & 2) != 2) ? null : c9553d.f39213d;
            if (c9552c4 != null) {
                interfaceC9244f.getString(c9552c4.f39202c);
                interfaceC9244f.getString(c9552c4.f39203d);
            }
            if (c9553d != null && (c9553d.f39211b & 16) == 16) {
                c9552c = c9553d.f39216s;
            }
            if (c9552c != null) {
                interfaceC9244f.getString(c9552c.f39202c);
                interfaceC9244f.getString(c9552c.f39203d);
            }
        }
        return c0859x0;
    }

    /* JADX INFO: renamed from: e */
    public static final C0863z0 m19532e(C8334t0 c8334t0, C1219i c1219i) {
        AbstractC8554e c0845q0;
        C0178c c0178c = (C0178c) c1219i.f5120c;
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c1219i.f5119b;
        C0863z0 c0863z0 = new C0863z0((c8334t0.f35263e ? 1 : 0) + (c8334t0.f35266i2 << 1));
        if (c8334t0.m17456q()) {
            c0845q0 = new C0841o0(AbstractC10249s.m19521a(interfaceC9244f, c8334t0.f35253L));
        } else {
            int i11 = c8334t0.f35261c;
            if ((i11 & 128) == 128) {
                c0845q0 = new C0843p0(AbstractC10249s.m19521a(interfaceC9244f, c8334t0.f35257X));
            } else if ((i11 & 32) == 32) {
                c0845q0 = new C0845q0(c8334t0.f35254M);
            } else {
                if ((i11 & 64) != 64) {
                    throw new C0844q("No classifier (class, type alias or type parameter) recorded for Type");
                }
                Integer numM2930k = c1219i.m2930k(c8334t0.f35255Q);
                if (numM2930k == null) {
                    throw new C0844q("No type parameter id for ".concat(interfaceC9244f.getString(c8334t0.f35255Q)));
                }
                c0845q0 = new C0845q0(numM2930k.intValue());
            }
        }
        c0863z0.f3884b = c0845q0;
        Iterator it = c8334t0.f35262d.iterator();
        while (true) {
            C0855v0 c0855v0 = null;
            EnumC0813d1 enumC0813d1 = null;
            if (!it.hasNext()) {
                C8334t0 c8334t0M20997a = AbstractC11722f8.m20997a(c8334t0, c0178c);
                c0863z0.f3886d = c8334t0M20997a != null ? m19532e(c8334t0M20997a, c1219i) : null;
                C8334t0 c8334t0M21004h = AbstractC11722f8.m21004h(c8334t0, c0178c);
                c0863z0.f3887e = c8334t0M21004h != null ? m19532e(c8334t0M21004h, c1219i) : null;
                C8334t0 c8334t0M21002f = AbstractC11722f8.m21002f(c8334t0, c0178c);
                if (c8334t0M21002f != null) {
                    C0863z0 c0863z0M19532e = m19532e(c8334t0M21002f, c1219i);
                    String string = (c8334t0.f35261c & 2) == 2 ? interfaceC9244f.getString(c8334t0.f35264f) : null;
                    C0855v0 c0855v1 = new C0855v0();
                    c0855v1.f3855a = c0863z0M19532e;
                    c0855v1.f3856b = string;
                    c0855v0 = c0855v1;
                }
                c0863z0.f3888f = c0855v0;
                Iterator it2 = ((List) c1219i.f5124s).iterator();
                while (it2.hasNext()) {
                    ((C4044d) ((InterfaceC3574k) it2.next())).getClass();
                    C3567d type = C4046f.f20904c;
                    AbstractC6405j.m14278f(type, "type");
                    C4046f c4046f = (C4046f) ((InterfaceC3570g) AbstractC10325z5.m19578a(c0863z0.f3889g, type));
                    Object objM20213k = c8334t0.m20213k(AbstractC9559j.f39255g);
                    AbstractC6405j.m14277e(objM20213k, "getExtension(...)");
                    c4046f.f20905a = ((Boolean) objM20213k).booleanValue();
                    for (C8308h c8308h : (List) c8334t0.m20213k(AbstractC9559j.f39254f)) {
                        ArrayList arrayList = c4046f.f20906b;
                        AbstractC6405j.m14275c(c8308h);
                        arrayList.add(AbstractC10249s.m19522b(c8308h, interfaceC9244f));
                    }
                }
                return c0863z0;
            }
            C8330r0 c8330r0 = (C8330r0) it.next();
            EnumC8328q0 enumC8328q0 = c8330r0.f35230c;
            if (enumC8328q0 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i12 = AbstractC1221k.f5127b[enumC8328q0.ordinal()];
            if (i12 == 1) {
                enumC0813d1 = EnumC0813d1.f3796IN;
            } else if (i12 == 2) {
                enumC0813d1 = EnumC0813d1.OUT;
            } else if (i12 == 3) {
                enumC0813d1 = EnumC0813d1.INVARIANT;
            } else if (i12 != 4) {
                throw new C0436e0(7);
            }
            ArrayList arrayList2 = c0863z0.f3885c;
            if (enumC0813d1 != null) {
                C8334t0 c8334t0M21010n = AbstractC11722f8.m21010n(c8330r0, c0178c);
                if (c8334t0M21010n == null) {
                    throw new C0844q("No type argument for non-STAR projection in Type");
                }
                arrayList2.add(new C0807b1(enumC0813d1, m19532e(c8334t0M21010n, c1219i)));
            } else {
                arrayList2.add(C0807b1.f3787c);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final C0849s0 m19533f(C8344y0 c8344y0, C1219i c1219i) {
        EnumC0813d1 enumC0813d1;
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c1219i.f5119b;
        EnumC8342x0 enumC8342x0 = c8344y0.f35347s;
        if (enumC8342x0 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int i11 = AbstractC1221k.f5126a[enumC8342x0.ordinal()];
        if (i11 == 1) {
            enumC0813d1 = EnumC0813d1.f3796IN;
        } else if (i11 == 2) {
            enumC0813d1 = EnumC0813d1.OUT;
        } else {
            if (i11 != 3) {
                throw new C0436e0(7);
            }
            enumC0813d1 = EnumC0813d1.INVARIANT;
        }
        boolean z9 = c8344y0.f35346f;
        C0849s0 c0849s0 = new C0849s0(z9 ? 1 : 0, interfaceC9244f.getString(c8344y0.f35345e), enumC0813d1);
        Iterator it = AbstractC11722f8.m21013q(c8344y0, (C0178c) c1219i.f5120c).iterator();
        while (it.hasNext()) {
            c0849s0.f3848a.add(m19532e((C8334t0) it.next(), c1219i));
        }
        Iterator it2 = ((List) c1219i.f5124s).iterator();
        while (it2.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it2.next())).getClass();
            C3567d type = C4047g.f20907b;
            AbstractC6405j.m14278f(type, "type");
            C4047g c4047g = (C4047g) ((InterfaceC3571h) AbstractC10325z5.m19578a(c0849s0.f3849b, type));
            for (C8308h c8308h : (List) c8344y0.m20213k(AbstractC9559j.f39256h)) {
                ArrayList arrayList = c4047g.f20908a;
                AbstractC6405j.m14275c(c8308h);
                arrayList.add(AbstractC10249s.m19522b(c8308h, interfaceC9244f));
            }
        }
        return c0849s0;
    }

    /* JADX INFO: renamed from: g */
    public static final C0810c1 m19534g(C8292b1 c8292b1, C1219i c1219i) {
        int i11 = c8292b1.f34936d;
        int i12 = c8292b1.f34937e;
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c1219i.f5119b;
        C0810c1 c0810c1 = new C0810c1(i11, interfaceC9244f.getString(i12));
        C0178c c0178c = (C0178c) c1219i.f5120c;
        m19532e(AbstractC11722f8.m21011o(c8292b1, c0178c), c1219i);
        C8334t0 c8334t0M21014r = AbstractC11722f8.m21014r(c8292b1, c0178c);
        if (c8334t0M21014r != null) {
            m19532e(c8334t0M21014r, c1219i);
        }
        if ((c8292b1.f34935c & 64) == 64) {
            C8299e c8299e = c8292b1.f34931Q;
            AbstractC6405j.m14277e(c8299e, "getAnnotationParameterDefaultValue(...)");
            AbstractC10249s.m19523c(c8299e, interfaceC9244f);
        }
        Iterator it = ((List) c1219i.f5124s).iterator();
        while (it.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it.next())).getClass();
            List<C8308h> list = c8292b1.f34930M;
            AbstractC6405j.m14277e(list, "getAnnotationList(...)");
            for (C8308h c8308h : list) {
                AbstractC6405j.m14275c(c8308h);
                c0810c1.f3793b.add(AbstractC10249s.m19522b(c8308h, interfaceC9244f));
            }
        }
        return c0810c1;
    }
}
