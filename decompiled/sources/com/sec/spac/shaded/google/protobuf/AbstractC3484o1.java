package com.sec.spac.shaded.google.protobuf;

import java.util.Arrays;
import java.util.List;
import p115e8.C4206c;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.o1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3484o1 {

    /* JADX INFO: renamed from: a */
    public static final Class f19257a;

    /* JADX INFO: renamed from: b */
    public static final C3439d0 f19258b;

    static {
        Class<?> cls;
        Class cls2 = AbstractC3434c.f19168a;
        try {
            cls = Class.forName("com.sec.spac.shaded.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f19257a = cls;
        f19258b = new C3439d0(1);
    }

    /* JADX INFO: renamed from: a */
    public static int m10681a(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3459i0)) {
            int iM10722g = 0;
            while (i11 < size) {
                iM10722g += AbstractC3490q.m10722g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM10722g;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        int iM10722g2 = 0;
        while (i11 < size) {
            iM10722g2 += AbstractC3490q.m10722g(c3459i0.m10588j(i11));
            i11++;
        }
        return iM10722g2;
    }

    /* JADX INFO: renamed from: b */
    public static int m10682b(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3490q.m10720e(i11) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m10683c(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC3490q.m10720e(i11) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m10684d(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3459i0)) {
            int iM10722g = 0;
            while (i11 < size) {
                iM10722g += AbstractC3490q.m10722g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM10722g;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        int iM10722g2 = 0;
        while (i11 < size) {
            iM10722g2 += AbstractC3490q.m10722g(c3459i0.m10588j(i11));
            i11++;
        }
        return iM10722g2;
    }

    /* JADX INFO: renamed from: e */
    public static int m10685e(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC3519y0)) {
            int iM10722g = 0;
            while (i11 < size) {
                iM10722g += AbstractC3490q.m10722g(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM10722g;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        int iM10722g2 = 0;
        while (i11 < size) {
            iM10722g2 += AbstractC3490q.m10722g(abstractC3519y0.m10757h(i11));
            i11++;
        }
        return iM10722g2;
    }

    /* JADX INFO: renamed from: f */
    public static int m10686f(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3459i0)) {
            int iM10718c = 0;
            while (i11 < size) {
                iM10718c += AbstractC3490q.m10718c(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM10718c;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        int iM10718c2 = 0;
        while (i11 < size) {
            iM10718c2 += AbstractC3490q.m10718c(c3459i0.m10588j(i11));
            i11++;
        }
        return iM10718c2;
    }

    /* JADX INFO: renamed from: g */
    public static int m10687g(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC3519y0)) {
            int iM10719d = 0;
            while (i11 < size) {
                iM10719d += AbstractC3490q.m10719d(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM10719d;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        int iM10719d2 = 0;
        while (i11 < size) {
            iM10719d2 += AbstractC3490q.m10719d(abstractC3519y0.m10757h(i11));
            i11++;
        }
        return iM10719d2;
    }

    /* JADX INFO: renamed from: h */
    public static int m10688h(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3459i0)) {
            int iM10721f = 0;
            while (i11 < size) {
                iM10721f += AbstractC3490q.m10721f(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM10721f;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        int iM10721f2 = 0;
        while (i11 < size) {
            iM10721f2 += AbstractC3490q.m10721f(c3459i0.m10588j(i11));
            i11++;
        }
        return iM10721f2;
    }

    /* JADX INFO: renamed from: i */
    public static int m10689i(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC3519y0)) {
            int iM10722g = 0;
            while (i11 < size) {
                iM10722g += AbstractC3490q.m10722g(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM10722g;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        int iM10722g2 = 0;
        while (i11 < size) {
            iM10722g2 += AbstractC3490q.m10722g(abstractC3519y0.m10757h(i11));
            i11++;
        }
        return iM10722g2;
    }

    /* JADX INFO: renamed from: j */
    public static Object m10690j(Object obj, int i11, InterfaceC3483o0 interfaceC3483o0, Object obj2, C3439d0 c3439d0) {
        return obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: k */
    public static void m10691k(C3439d0 c3439d0, Object obj, Object obj2) {
        c3439d0.getClass();
        AbstractC3455h0 abstractC3455h0 = (AbstractC3455h0) obj;
        C3429a2 c3429a2 = abstractC3455h0.unknownFields;
        C3429a2 c3429a3 = ((AbstractC3455h0) obj2).unknownFields;
        C3429a2 c3429a4 = C3429a2.f19158f;
        if (!c3429a4.equals(c3429a3)) {
            if (c3429a4.equals(c3429a2)) {
                int i11 = c3429a2.f19159a + c3429a3.f19159a;
                int[] iArrCopyOf = Arrays.copyOf(c3429a2.f19160b, i11);
                System.arraycopy(c3429a3.f19160b, 0, iArrCopyOf, c3429a2.f19159a, c3429a3.f19159a);
                Object[] objArrCopyOf = Arrays.copyOf(c3429a2.f19161c, i11);
                System.arraycopy(c3429a3.f19161c, 0, objArrCopyOf, c3429a2.f19159a, c3429a3.f19159a);
                c3429a2 = new C3429a2(i11, iArrCopyOf, objArrCopyOf, true);
            } else {
                c3429a2.getClass();
                if (!c3429a3.equals(c3429a4)) {
                    if (!c3429a2.f19163e) {
                        throw new UnsupportedOperationException();
                    }
                    int i12 = c3429a2.f19159a + c3429a3.f19159a;
                    c3429a2.m10436a(i12);
                    System.arraycopy(c3429a3.f19160b, 0, c3429a2.f19160b, c3429a2.f19159a, c3429a3.f19159a);
                    System.arraycopy(c3429a3.f19161c, 0, c3429a2.f19161c, c3429a2.f19159a, c3429a3.f19159a);
                    c3429a2.f19159a = i12;
                }
            }
        }
        abstractC3455h0.unknownFields = c3429a2;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m10692l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static void m10693m(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (list instanceof AbstractC3442e) {
            if (z9) {
                abstractC3490q.mo10678x(i11, 2);
                abstractC3490q.mo10680z(0);
                return;
            }
            return;
        }
        if (!z9) {
            while (i12 < list.size()) {
                abstractC3490q.mo10664j(i11, ((Boolean) list.get(i12)).booleanValue());
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Boolean) list.get(i14)).getClass();
            i13++;
        }
        abstractC3490q.mo10680z(i13);
        while (i12 < list.size()) {
            abstractC3490q.mo10663i(((Boolean) list.get(i12)).booleanValue() ? (byte) 1 : (byte) 0);
            i12++;
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m10694n(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof AbstractC3494r)) {
            if (!z9) {
                while (i12 < list.size()) {
                    double dDoubleValue = ((Double) list.get(i12)).doubleValue();
                    abstractC3490q.getClass();
                    abstractC3490q.mo10670p(i11, Double.doubleToRawLongBits(dDoubleValue));
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Double) list.get(i14)).getClass();
                i13 += 8;
            }
            abstractC3490q.mo10680z(i13);
            while (i12 < list.size()) {
                abstractC3490q.mo10671q(Double.doubleToRawLongBits(((Double) list.get(i12)).doubleValue()));
                i12++;
            }
            return;
        }
        AbstractC3494r abstractC3494r = (AbstractC3494r) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC3494r.m10725h(i12);
                double d11 = abstractC3494r.f19267b[i12];
                abstractC3490q.getClass();
                abstractC3490q.mo10670p(i11, Double.doubleToRawLongBits(d11));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < 0; i16++) {
            abstractC3494r.m10725h(i16);
            double d12 = abstractC3494r.f19267b[i16];
            i15 += 8;
        }
        abstractC3490q.mo10680z(i15);
        while (i12 < 0) {
            abstractC3494r.m10725h(i12);
            abstractC3490q.mo10671q(Double.doubleToRawLongBits(abstractC3494r.f19267b[i12]));
            i12++;
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m10695o(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof C3459i0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10672r(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int iM10722g = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM10722g += AbstractC3490q.m10722g(((Integer) list.get(i13)).intValue());
            }
            abstractC3490q.mo10680z(iM10722g);
            while (i12 < list.size()) {
                abstractC3490q.mo10673s(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        if (!z9) {
            while (i12 < c3459i0.f19216c) {
                abstractC3490q.mo10672r(i11, c3459i0.m10588j(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int iM10722g2 = 0;
        for (int i14 = 0; i14 < c3459i0.f19216c; i14++) {
            iM10722g2 += AbstractC3490q.m10722g(c3459i0.m10588j(i14));
        }
        abstractC3490q.mo10680z(iM10722g2);
        while (i12 < c3459i0.f19216c) {
            abstractC3490q.mo10673s(c3459i0.m10588j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m10696p(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof C3459i0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10668n(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                i13 += 4;
            }
            abstractC3490q.mo10680z(i13);
            while (i12 < list.size()) {
                abstractC3490q.mo10669o(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        if (!z9) {
            while (i12 < c3459i0.f19216c) {
                abstractC3490q.mo10668n(i11, c3459i0.m10588j(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c3459i0.f19216c; i16++) {
            c3459i0.m10588j(i16);
            i15 += 4;
        }
        abstractC3490q.mo10680z(i15);
        while (i12 < c3459i0.f19216c) {
            abstractC3490q.mo10669o(c3459i0.m10588j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m10697q(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof AbstractC3519y0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10670p(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                i13 += 8;
            }
            abstractC3490q.mo10680z(i13);
            while (i12 < list.size()) {
                abstractC3490q.mo10671q(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC3490q.mo10670p(i11, abstractC3519y0.m10757h(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < 0; i16++) {
            abstractC3519y0.m10757h(i16);
            i15 += 8;
        }
        abstractC3490q.mo10680z(i15);
        while (i12 < 0) {
            abstractC3490q.mo10671q(abstractC3519y0.m10757h(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m10698r(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof AbstractC3435c0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    float fFloatValue = ((Float) list.get(i12)).floatValue();
                    abstractC3490q.getClass();
                    abstractC3490q.mo10668n(i11, Float.floatToRawIntBits(fFloatValue));
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Float) list.get(i14)).getClass();
                i13 += 4;
            }
            abstractC3490q.mo10680z(i13);
            while (i12 < list.size()) {
                abstractC3490q.mo10669o(Float.floatToRawIntBits(((Float) list.get(i12)).floatValue()));
                i12++;
            }
            return;
        }
        AbstractC3435c0 abstractC3435c0 = (AbstractC3435c0) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC3435c0.m10448h(i12);
                float f11 = abstractC3435c0.f19170b[i12];
                abstractC3490q.getClass();
                abstractC3490q.mo10668n(i11, Float.floatToRawIntBits(f11));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < 0; i16++) {
            abstractC3435c0.m10448h(i16);
            float f12 = abstractC3435c0.f19170b[i16];
            i15 += 4;
        }
        abstractC3490q.mo10680z(i15);
        while (i12 < 0) {
            abstractC3435c0.m10448h(i12);
            abstractC3490q.mo10669o(Float.floatToRawIntBits(abstractC3435c0.f19170b[i12]));
            i12++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m10699s(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof C3459i0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10672r(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int iM10722g = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM10722g += AbstractC3490q.m10722g(((Integer) list.get(i13)).intValue());
            }
            abstractC3490q.mo10680z(iM10722g);
            while (i12 < list.size()) {
                abstractC3490q.mo10673s(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        if (!z9) {
            while (i12 < c3459i0.f19216c) {
                abstractC3490q.mo10672r(i11, c3459i0.m10588j(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int iM10722g2 = 0;
        for (int i14 = 0; i14 < c3459i0.f19216c; i14++) {
            iM10722g2 += AbstractC3490q.m10722g(c3459i0.m10588j(i14));
        }
        abstractC3490q.mo10680z(iM10722g2);
        while (i12 < c3459i0.f19216c) {
            abstractC3490q.mo10673s(c3459i0.m10588j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m10700t(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof AbstractC3519y0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10659A(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int iM10722g = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM10722g += AbstractC3490q.m10722g(((Long) list.get(i13)).longValue());
            }
            abstractC3490q.mo10680z(iM10722g);
            while (i12 < list.size()) {
                abstractC3490q.mo10660B(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC3490q.mo10659A(i11, abstractC3519y0.m10757h(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int iM10722g2 = 0;
        for (int i14 = 0; i14 < 0; i14++) {
            iM10722g2 += AbstractC3490q.m10722g(abstractC3519y0.m10757h(i14));
        }
        abstractC3490q.mo10680z(iM10722g2);
        while (i12 < 0) {
            abstractC3490q.mo10660B(abstractC3519y0.m10757h(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m10701u(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof C3459i0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10668n(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                i13 += 4;
            }
            abstractC3490q.mo10680z(i13);
            while (i12 < list.size()) {
                abstractC3490q.mo10669o(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        if (!z9) {
            while (i12 < c3459i0.f19216c) {
                abstractC3490q.mo10668n(i11, c3459i0.m10588j(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c3459i0.f19216c; i16++) {
            c3459i0.m10588j(i16);
            i15 += 4;
        }
        abstractC3490q.mo10680z(i15);
        while (i12 < c3459i0.f19216c) {
            abstractC3490q.mo10669o(c3459i0.m10588j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m10702v(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof AbstractC3519y0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10670p(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                i13 += 8;
            }
            abstractC3490q.mo10680z(i13);
            while (i12 < list.size()) {
                abstractC3490q.mo10671q(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC3490q.mo10670p(i11, abstractC3519y0.m10757h(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < 0; i16++) {
            abstractC3519y0.m10757h(i16);
            i15 += 8;
        }
        abstractC3490q.mo10680z(i15);
        while (i12 < 0) {
            abstractC3490q.mo10671q(abstractC3519y0.m10757h(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m10703w(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof C3459i0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    int iIntValue = ((Integer) list.get(i12)).intValue();
                    abstractC3490q.mo10679y(i11, (iIntValue >> 31) ^ (iIntValue << 1));
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int iM10718c = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM10718c += AbstractC3490q.m10718c(((Integer) list.get(i13)).intValue());
            }
            abstractC3490q.mo10680z(iM10718c);
            while (i12 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                abstractC3490q.mo10680z((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i12++;
            }
            return;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        if (!z9) {
            while (i12 < c3459i0.f19216c) {
                int iM10588j = c3459i0.m10588j(i12);
                abstractC3490q.mo10679y(i11, (iM10588j >> 31) ^ (iM10588j << 1));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int iM10718c2 = 0;
        for (int i14 = 0; i14 < c3459i0.f19216c; i14++) {
            iM10718c2 += AbstractC3490q.m10718c(c3459i0.m10588j(i14));
        }
        abstractC3490q.mo10680z(iM10718c2);
        while (i12 < c3459i0.f19216c) {
            int iM10588j2 = c3459i0.m10588j(i12);
            abstractC3490q.mo10680z((iM10588j2 >> 31) ^ (iM10588j2 << 1));
            i12++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m10704x(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof AbstractC3519y0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    long jLongValue = ((Long) list.get(i12)).longValue();
                    abstractC3490q.mo10659A(i11, (jLongValue >> 63) ^ (jLongValue << 1));
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int iM10719d = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM10719d += AbstractC3490q.m10719d(((Long) list.get(i13)).longValue());
            }
            abstractC3490q.mo10680z(iM10719d);
            while (i12 < list.size()) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                abstractC3490q.mo10660B((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i12++;
            }
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        if (!z9) {
            while (i12 < 0) {
                long jM10757h = abstractC3519y0.m10757h(i12);
                abstractC3490q.mo10659A(i11, (jM10757h >> 63) ^ (jM10757h << 1));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int iM10719d2 = 0;
        for (int i14 = 0; i14 < 0; i14++) {
            iM10719d2 += AbstractC3490q.m10719d(abstractC3519y0.m10757h(i14));
        }
        abstractC3490q.mo10680z(iM10719d2);
        while (i12 < 0) {
            long jM10757h2 = abstractC3519y0.m10757h(i12);
            abstractC3490q.mo10660B((jM10757h2 >> 63) ^ (jM10757h2 << 1));
            i12++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m10705y(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof C3459i0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10679y(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int iM10721f = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM10721f += AbstractC3490q.m10721f(((Integer) list.get(i13)).intValue());
            }
            abstractC3490q.mo10680z(iM10721f);
            while (i12 < list.size()) {
                abstractC3490q.mo10680z(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C3459i0 c3459i0 = (C3459i0) list;
        if (!z9) {
            while (i12 < c3459i0.f19216c) {
                abstractC3490q.mo10679y(i11, c3459i0.m10588j(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int iM10721f2 = 0;
        for (int i14 = 0; i14 < c3459i0.f19216c; i14++) {
            iM10721f2 += AbstractC3490q.m10721f(c3459i0.m10588j(i14));
        }
        abstractC3490q.mo10680z(iM10721f2);
        while (i12 < c3459i0.f19216c) {
            abstractC3490q.mo10680z(c3459i0.m10588j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m10706z(int i11, List list, C4206c c4206c, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC3490q abstractC3490q = (AbstractC3490q) c4206c.f21320b;
        int i12 = 0;
        if (!(list instanceof AbstractC3519y0)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC3490q.mo10659A(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC3490q.mo10678x(i11, 2);
            int iM10722g = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM10722g += AbstractC3490q.m10722g(((Long) list.get(i13)).longValue());
            }
            abstractC3490q.mo10680z(iM10722g);
            while (i12 < list.size()) {
                abstractC3490q.mo10660B(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC3519y0 abstractC3519y0 = (AbstractC3519y0) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC3490q.mo10659A(i11, abstractC3519y0.m10757h(i12));
                i12++;
            }
            return;
        }
        abstractC3490q.mo10678x(i11, 2);
        int iM10722g2 = 0;
        for (int i14 = 0; i14 < 0; i14++) {
            iM10722g2 += AbstractC3490q.m10722g(abstractC3519y0.m10757h(i14));
        }
        abstractC3490q.mo10680z(iM10722g2);
        while (i12 < 0) {
            abstractC3490q.mo10660B(abstractC3519y0.m10757h(i12));
            i12++;
        }
    }
}
