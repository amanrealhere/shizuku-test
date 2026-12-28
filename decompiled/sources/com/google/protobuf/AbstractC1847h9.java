package com.google.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.h9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1847h9 {

    /* JADX INFO: renamed from: a */
    public static final Class f7619a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC2027w9 f7620b;

    /* JADX INFO: renamed from: c */
    public static final C1800da f7621c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        C2062z8 c2062z8 = C2062z8.f8351c;
        AbstractC2027w9 abstractC2027w9 = null;
        f7619a = AbstractC1880k6.class;
        try {
            C2062z8 c2062z9 = C2062z8.f8351c;
            if (AbstractC1812ea.class != 0) {
                abstractC2027w9 = (AbstractC2027w9) AbstractC1812ea.class.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused) {
        }
        f7620b = abstractC2027w9;
        f7621c = new C1800da();
    }

    /* JADX INFO: renamed from: A */
    public static void m4078A(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof AbstractC1965r7)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4593x(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                Logger logger = AbstractC1993u.f8112b;
                i13 += 8;
            }
            abstractC1993u.mo4580K(i13);
            while (i12 < list.size()) {
                abstractC1993u.mo4594y(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC1993u.mo4593x(i11, abstractC1965r7.m4562j(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < 0; i16++) {
            abstractC1965r7.m4562j(i16);
            Logger logger2 = AbstractC1993u.f8112b;
            i15 += 8;
        }
        abstractC1993u.mo4580K(i15);
        while (i12 < 0) {
            abstractC1993u.mo4594y(abstractC1965r7.m4562j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m4079B(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof C1976s6)) {
            if (!z9) {
                while (i12 < list.size()) {
                    int iIntValue = ((Integer) list.get(i12)).intValue();
                    abstractC1993u.mo4579J(i11, (iIntValue >> 31) ^ (iIntValue << 1));
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4641i = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM4641i += AbstractC1993u.m4641i(((Integer) list.get(i13)).intValue());
            }
            abstractC1993u.mo4580K(iM4641i);
            while (i12 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                abstractC1993u.mo4580K((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i12++;
            }
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        if (!z9) {
            while (i12 < c1976s6.f8082c) {
                int iM4608k = c1976s6.m4608k(i12);
                abstractC1993u.mo4579J(i11, (iM4608k >> 31) ^ (iM4608k << 1));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int iM4641i2 = 0;
        for (int i14 = 0; i14 < c1976s6.f8082c; i14++) {
            iM4641i2 += AbstractC1993u.m4641i(c1976s6.m4608k(i14));
        }
        abstractC1993u.mo4580K(iM4641i2);
        while (i12 < c1976s6.f8082c) {
            int iM4608k2 = c1976s6.m4608k(i12);
            abstractC1993u.mo4580K((iM4608k2 >> 31) ^ (iM4608k2 << 1));
            i12++;
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m4080C(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof AbstractC1965r7)) {
            if (!z9) {
                while (i12 < list.size()) {
                    long jLongValue = ((Long) list.get(i12)).longValue();
                    abstractC1993u.mo4581L(i11, (jLongValue >> 63) ^ (jLongValue << 1));
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4642j = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM4642j += AbstractC1993u.m4642j(((Long) list.get(i13)).longValue());
            }
            abstractC1993u.mo4580K(iM4642j);
            while (i12 < list.size()) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                abstractC1993u.mo4582M((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i12++;
            }
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        if (!z9) {
            while (i12 < 0) {
                long jM4562j = abstractC1965r7.m4562j(i12);
                abstractC1993u.mo4581L(i11, (jM4562j >> 63) ^ (jM4562j << 1));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int iM4642j2 = 0;
        for (int i14 = 0; i14 < 0; i14++) {
            iM4642j2 += AbstractC1993u.m4642j(abstractC1965r7.m4562j(i14));
        }
        abstractC1993u.mo4580K(iM4642j2);
        while (i12 < 0) {
            long jM4562j2 = abstractC1965r7.m4562j(i12);
            abstractC1993u.mo4582M((jM4562j2 >> 63) ^ (jM4562j2 << 1));
            i12++;
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m4081D(int i11, List list, C2001u7 c2001u7) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof InterfaceC1905m7)) {
            while (i12 < list.size()) {
                abstractC1993u.mo4576G(i11, (String) list.get(i12));
                i12++;
            }
            return;
        }
        InterfaceC1905m7 interfaceC1905m7 = (InterfaceC1905m7) list;
        while (i12 < list.size()) {
            Object objMo4064p = interfaceC1905m7.mo4064p(i12);
            if (objMo4064p instanceof String) {
                abstractC1993u.mo4576G(i11, (String) objMo4064p);
            } else {
                abstractC1993u.mo4589t(i11, (ByteString) objMo4064p);
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m4082E(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof C1976s6)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4579J(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4645m = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM4645m += AbstractC1993u.m4645m(((Integer) list.get(i13)).intValue());
            }
            abstractC1993u.mo4580K(iM4645m);
            while (i12 < list.size()) {
                abstractC1993u.mo4580K(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        if (!z9) {
            while (i12 < c1976s6.f8082c) {
                abstractC1993u.mo4579J(i11, c1976s6.m4608k(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int iM4645m2 = 0;
        for (int i14 = 0; i14 < c1976s6.f8082c; i14++) {
            iM4645m2 += AbstractC1993u.m4645m(c1976s6.m4608k(i14));
        }
        abstractC1993u.mo4580K(iM4645m2);
        while (i12 < c1976s6.f8082c) {
            abstractC1993u.mo4580K(c1976s6.m4608k(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m4083F(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof AbstractC1965r7)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4581L(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4646n = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM4646n += AbstractC1993u.m4646n(((Long) list.get(i13)).longValue());
            }
            abstractC1993u.mo4580K(iM4646n);
            while (i12 < list.size()) {
                abstractC1993u.mo4582M(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC1993u.mo4581L(i11, abstractC1965r7.m4562j(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int iM4646n2 = 0;
        for (int i14 = 0; i14 < 0; i14++) {
            iM4646n2 += AbstractC1993u.m4646n(abstractC1965r7.m4562j(i14));
        }
        abstractC1993u.mo4580K(iM4646n2);
        while (i12 < 0) {
            abstractC1993u.mo4582M(abstractC1965r7.m4562j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m4084a(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1976s6)) {
            int iM4646n = 0;
            while (i11 < size) {
                iM4646n += AbstractC1993u.m4646n(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM4646n;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int iM4646n2 = 0;
        while (i11 < size) {
            iM4646n2 += AbstractC1993u.m4646n(c1976s6.m4608k(i11));
            i11++;
        }
        return iM4646n2;
    }

    /* JADX INFO: renamed from: b */
    public static int m4085b(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1993u.m4644l(i11) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static int m4086c(int i11, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC1993u.m4644l(i11) + 8) * size;
    }

    /* JADX INFO: renamed from: d */
    public static int m4087d(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1976s6)) {
            int iM4646n = 0;
            while (i11 < size) {
                iM4646n += AbstractC1993u.m4646n(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM4646n;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int iM4646n2 = 0;
        while (i11 < size) {
            iM4646n2 += AbstractC1993u.m4646n(c1976s6.m4608k(i11));
            i11++;
        }
        return iM4646n2;
    }

    /* JADX INFO: renamed from: e */
    public static int m4088e(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1965r7)) {
            int iM4646n = 0;
            while (i11 < size) {
                iM4646n += AbstractC1993u.m4646n(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM4646n;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int iM4646n2 = 0;
        while (i11 < size) {
            iM4646n2 += AbstractC1993u.m4646n(abstractC1965r7.m4562j(i11));
            i11++;
        }
        return iM4646n2;
    }

    /* JADX INFO: renamed from: f */
    public static int m4089f(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1976s6)) {
            int iM4641i = 0;
            while (i11 < size) {
                iM4641i += AbstractC1993u.m4641i(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM4641i;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int iM4641i2 = 0;
        while (i11 < size) {
            iM4641i2 += AbstractC1993u.m4641i(c1976s6.m4608k(i11));
            i11++;
        }
        return iM4641i2;
    }

    /* JADX INFO: renamed from: g */
    public static int m4090g(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1965r7)) {
            int iM4642j = 0;
            while (i11 < size) {
                iM4642j += AbstractC1993u.m4642j(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM4642j;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int iM4642j2 = 0;
        while (i11 < size) {
            iM4642j2 += AbstractC1993u.m4642j(abstractC1965r7.m4562j(i11));
            i11++;
        }
        return iM4642j2;
    }

    /* JADX INFO: renamed from: h */
    public static int m4091h(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C1976s6)) {
            int iM4645m = 0;
            while (i11 < size) {
                iM4645m += AbstractC1993u.m4645m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return iM4645m;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        int iM4645m2 = 0;
        while (i11 < size) {
            iM4645m2 += AbstractC1993u.m4645m(c1976s6.m4608k(i11));
            i11++;
        }
        return iM4645m2;
    }

    /* JADX INFO: renamed from: i */
    public static int m4092i(List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof AbstractC1965r7)) {
            int iM4646n = 0;
            while (i11 < size) {
                iM4646n += AbstractC1993u.m4646n(((Long) list.get(i11)).longValue());
                i11++;
            }
            return iM4646n;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        int iM4646n2 = 0;
        while (i11 < size) {
            iM4646n2 += AbstractC1993u.m4646n(abstractC1965r7.m4562j(i11));
            i11++;
        }
        return iM4646n2;
    }

    /* JADX INFO: renamed from: j */
    public static Object m4093j(Object obj, int i11, List list, InterfaceC2012v6 interfaceC2012v6, Object obj2, AbstractC2027w9 abstractC2027w9) {
        if (interfaceC2012v6 == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!interfaceC2012v6.m4712a(iIntValue)) {
                    obj2 = m4097n(obj, i11, iIntValue, obj2, abstractC2027w9);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Integer num = (Integer) list.get(i13);
            int iIntValue2 = num.intValue();
            if (interfaceC2012v6.m4712a(iIntValue2)) {
                if (i13 != i12) {
                    list.set(i12, num);
                }
                i12++;
            } else {
                obj2 = m4097n(obj, i11, iIntValue2, obj2, abstractC2027w9);
            }
        }
        if (i12 != size) {
            list.subList(i12, size).clear();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: k */
    public static void m4094k(AbstractC1807e5 abstractC1807e5, Object obj, Object obj2) {
        C1915n5 c1915n5Mo4012c = abstractC1807e5.mo4012c(obj2);
        if (c1915n5Mo4012c.f7865a.isEmpty()) {
            return;
        }
        C1915n5 c1915n5Mo4013d = abstractC1807e5.mo4013d(obj);
        c1915n5Mo4013d.getClass();
        C1871j9 c1871j9 = c1915n5Mo4012c.f7865a;
        int size = c1871j9.f7679a.size();
        for (int i11 = 0; i11 < size; i11++) {
            c1915n5Mo4013d.m4350r(c1871j9.m4169c(i11));
        }
        Iterator it = c1871j9.m4170d().iterator();
        while (it.hasNext()) {
            c1915n5Mo4013d.m4350r((Map.Entry) it.next());
        }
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
    /* JADX INFO: renamed from: l */
    public static void m4095l(AbstractC2027w9 abstractC2027w9, Object obj, Object obj2) {
        ((C1800da) abstractC2027w9).getClass();
        AbstractC1940p6 abstractC1940p6 = (AbstractC1940p6) obj;
        C1788ca c1788ca = abstractC1940p6.unknownFields;
        C1788ca c1788ca2 = ((AbstractC1940p6) obj2).unknownFields;
        C1788ca c1788ca3 = C1788ca.f7482f;
        if (!c1788ca3.equals(c1788ca2)) {
            if (c1788ca3.equals(c1788ca)) {
                int i11 = c1788ca.f7483a + c1788ca2.f7483a;
                int[] iArrCopyOf = Arrays.copyOf(c1788ca.f7484b, i11);
                System.arraycopy(c1788ca2.f7484b, 0, iArrCopyOf, c1788ca.f7483a, c1788ca2.f7483a);
                Object[] objArrCopyOf = Arrays.copyOf(c1788ca.f7485c, i11);
                System.arraycopy(c1788ca2.f7485c, 0, objArrCopyOf, c1788ca.f7483a, c1788ca2.f7483a);
                c1788ca = new C1788ca(i11, iArrCopyOf, objArrCopyOf, true);
            } else {
                c1788ca.getClass();
                if (!c1788ca2.equals(c1788ca3)) {
                    if (!c1788ca.f7487e) {
                        throw new UnsupportedOperationException();
                    }
                    int i12 = c1788ca.f7483a + c1788ca2.f7483a;
                    c1788ca.m3974a(i12);
                    System.arraycopy(c1788ca2.f7484b, 0, c1788ca.f7484b, c1788ca.f7483a, c1788ca2.f7483a);
                    System.arraycopy(c1788ca2.f7485c, 0, c1788ca.f7485c, c1788ca.f7483a, c1788ca2.f7483a);
                    c1788ca.f7483a = i12;
                }
            }
        }
        abstractC1940p6.unknownFields = c1788ca;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m4096m(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static Object m4097n(Object obj, int i11, int i12, Object obj2, AbstractC2027w9 abstractC2027w9) {
        if (obj2 == null) {
            obj2 = abstractC2027w9.mo3993a(obj);
        }
        ((C1800da) abstractC2027w9).getClass();
        ((C1788ca) obj2).m3976d(i11 << 3, Long.valueOf(i12));
        return obj2;
    }

    /* JADX INFO: renamed from: o */
    public static void m4098o(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (list instanceof AbstractC1861j) {
            if (z9) {
                abstractC1993u.mo4578I(i11, 2);
                abstractC1993u.mo4580K(0);
                return;
            }
            return;
        }
        if (!z9) {
            while (i12 < list.size()) {
                abstractC1993u.mo4587r(i11, ((Boolean) list.get(i12)).booleanValue());
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Boolean) list.get(i14)).getClass();
            Logger logger = AbstractC1993u.f8112b;
            i13++;
        }
        abstractC1993u.mo4580K(i13);
        while (i12 < list.size()) {
            abstractC1993u.mo4586q(((Boolean) list.get(i12)).booleanValue() ? (byte) 1 : (byte) 0);
            i12++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m4099p(int i11, List list, C2001u7 c2001u7) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2001u7.getClass();
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((AbstractC1993u) c2001u7.f8139b).mo4589t(i11, (ByteString) list.get(i12));
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m4100q(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (list instanceof AbstractC1962r4) {
            if (z9) {
                abstractC1993u.mo4578I(i11, 2);
                abstractC1993u.mo4580K(0);
                return;
            }
            return;
        }
        if (!z9) {
            while (i12 < list.size()) {
                double dDoubleValue = ((Double) list.get(i12)).doubleValue();
                abstractC1993u.getClass();
                abstractC1993u.mo4593x(i11, Double.doubleToRawLongBits(dDoubleValue));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Double) list.get(i14)).getClass();
            Logger logger = AbstractC1993u.f8112b;
            i13 += 8;
        }
        abstractC1993u.mo4580K(i13);
        while (i12 < list.size()) {
            abstractC1993u.mo4594y(Double.doubleToRawLongBits(((Double) list.get(i12)).doubleValue()));
            i12++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m4101r(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof C1976s6)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4595z(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4646n = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM4646n += AbstractC1993u.m4646n(((Integer) list.get(i13)).intValue());
            }
            abstractC1993u.mo4580K(iM4646n);
            while (i12 < list.size()) {
                abstractC1993u.mo4570A(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        if (!z9) {
            while (i12 < c1976s6.f8082c) {
                abstractC1993u.mo4595z(i11, c1976s6.m4608k(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int iM4646n2 = 0;
        for (int i14 = 0; i14 < c1976s6.f8082c; i14++) {
            iM4646n2 += AbstractC1993u.m4646n(c1976s6.m4608k(i14));
        }
        abstractC1993u.mo4580K(iM4646n2);
        while (i12 < c1976s6.f8082c) {
            abstractC1993u.mo4570A(c1976s6.m4608k(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m4102s(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof C1976s6)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4591v(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                Logger logger = AbstractC1993u.f8112b;
                i13 += 4;
            }
            abstractC1993u.mo4580K(i13);
            while (i12 < list.size()) {
                abstractC1993u.mo4592w(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        if (!z9) {
            while (i12 < c1976s6.f8082c) {
                abstractC1993u.mo4591v(i11, c1976s6.m4608k(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c1976s6.f8082c; i16++) {
            c1976s6.m4608k(i16);
            Logger logger2 = AbstractC1993u.f8112b;
            i15 += 4;
        }
        abstractC1993u.mo4580K(i15);
        while (i12 < c1976s6.f8082c) {
            abstractC1993u.mo4592w(c1976s6.m4608k(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m4103t(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof AbstractC1965r7)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4593x(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                Logger logger = AbstractC1993u.f8112b;
                i13 += 8;
            }
            abstractC1993u.mo4580K(i13);
            while (i12 < list.size()) {
                abstractC1993u.mo4594y(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC1993u.mo4593x(i11, abstractC1965r7.m4562j(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < 0; i16++) {
            abstractC1965r7.m4562j(i16);
            Logger logger2 = AbstractC1993u.f8112b;
            i15 += 8;
        }
        abstractC1993u.mo4580K(i15);
        while (i12 < 0) {
            abstractC1993u.mo4594y(abstractC1965r7.m4562j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m4104u(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (list instanceof AbstractC1963r5) {
            if (z9) {
                abstractC1993u.mo4578I(i11, 2);
                abstractC1993u.mo4580K(0);
                return;
            }
            return;
        }
        if (!z9) {
            while (i12 < list.size()) {
                float fFloatValue = ((Float) list.get(i12)).floatValue();
                abstractC1993u.getClass();
                abstractC1993u.mo4591v(i11, Float.floatToRawIntBits(fFloatValue));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            ((Float) list.get(i14)).getClass();
            Logger logger = AbstractC1993u.f8112b;
            i13 += 4;
        }
        abstractC1993u.mo4580K(i13);
        while (i12 < list.size()) {
            abstractC1993u.mo4592w(Float.floatToRawIntBits(((Float) list.get(i12)).floatValue()));
            i12++;
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m4105v(int i11, List list, C2001u7 c2001u7, InterfaceC1835g9 interfaceC1835g9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2001u7.getClass();
        for (int i12 = 0; i12 < list.size(); i12++) {
            c2001u7.m4674p(i11, list.get(i12), interfaceC1835g9);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m4106w(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof C1976s6)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4595z(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4646n = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM4646n += AbstractC1993u.m4646n(((Integer) list.get(i13)).intValue());
            }
            abstractC1993u.mo4580K(iM4646n);
            while (i12 < list.size()) {
                abstractC1993u.mo4570A(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        if (!z9) {
            while (i12 < c1976s6.f8082c) {
                abstractC1993u.mo4595z(i11, c1976s6.m4608k(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int iM4646n2 = 0;
        for (int i14 = 0; i14 < c1976s6.f8082c; i14++) {
            iM4646n2 += AbstractC1993u.m4646n(c1976s6.m4608k(i14));
        }
        abstractC1993u.mo4580K(iM4646n2);
        while (i12 < c1976s6.f8082c) {
            abstractC1993u.mo4570A(c1976s6.m4608k(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m4107x(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof AbstractC1965r7)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4581L(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int iM4646n = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iM4646n += AbstractC1993u.m4646n(((Long) list.get(i13)).longValue());
            }
            abstractC1993u.mo4580K(iM4646n);
            while (i12 < list.size()) {
                abstractC1993u.mo4582M(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        AbstractC1965r7 abstractC1965r7 = (AbstractC1965r7) list;
        if (!z9) {
            while (i12 < 0) {
                abstractC1993u.mo4581L(i11, abstractC1965r7.m4562j(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int iM4646n2 = 0;
        for (int i14 = 0; i14 < 0; i14++) {
            iM4646n2 += AbstractC1993u.m4646n(abstractC1965r7.m4562j(i14));
        }
        abstractC1993u.mo4580K(iM4646n2);
        while (i12 < 0) {
            abstractC1993u.mo4582M(abstractC1965r7.m4562j(i12));
            i12++;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m4108y(int i11, List list, C2001u7 c2001u7, InterfaceC1835g9 interfaceC1835g9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2001u7.getClass();
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((AbstractC1993u) c2001u7.f8139b).mo4572C(i11, (InterfaceC1870j8) list.get(i12), interfaceC1835g9);
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m4109z(int i11, List list, C2001u7 c2001u7, boolean z9) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC1993u abstractC1993u = (AbstractC1993u) c2001u7.f8139b;
        int i12 = 0;
        if (!(list instanceof C1976s6)) {
            if (!z9) {
                while (i12 < list.size()) {
                    abstractC1993u.mo4591v(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            abstractC1993u.mo4578I(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                Logger logger = AbstractC1993u.f8112b;
                i13 += 4;
            }
            abstractC1993u.mo4580K(i13);
            while (i12 < list.size()) {
                abstractC1993u.mo4592w(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        C1976s6 c1976s6 = (C1976s6) list;
        if (!z9) {
            while (i12 < c1976s6.f8082c) {
                abstractC1993u.mo4591v(i11, c1976s6.m4608k(i12));
                i12++;
            }
            return;
        }
        abstractC1993u.mo4578I(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < c1976s6.f8082c; i16++) {
            c1976s6.m4608k(i16);
            Logger logger2 = AbstractC1993u.f8112b;
            i15 += 4;
        }
        abstractC1993u.mo4580K(i15);
        while (i12 < c1976s6.f8082c) {
            abstractC1993u.mo4592w(c1976s6.m4608k(i12));
            i12++;
        }
    }
}
