package com.google.protobuf;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.k6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1880k6 extends AbstractC1777c implements Serializable {

    /* JADX INFO: renamed from: b */
    public final C1776ba f7740b;

    public AbstractC1880k6() {
        this.f7740b = C1776ba.f7465b;
    }

    /* JADX INFO: renamed from: D */
    public static Method m4215D(Class cls, String str, Class[] clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e2) {
            throw new IllegalStateException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e2);
        }
    }

    /* JADX INFO: renamed from: E */
    public static Object m4216E(Object obj, Method method, Object[] objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new IllegalStateException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: F */
    public static int m4217F(int i11, Object obj) {
        if (!(obj instanceof String)) {
            return AbstractC1993u.m4636d(i11, (ByteString) obj);
        }
        return AbstractC1993u.m4643k((String) obj) + AbstractC1993u.m4644l(i11);
    }

    /* JADX INFO: renamed from: G */
    public static int m4218G(Object obj) {
        if (obj instanceof String) {
            return AbstractC1993u.m4643k((String) obj);
        }
        Logger logger = AbstractC1993u.f8112b;
        int size = ((ByteString) obj).size();
        return AbstractC1993u.m4645m(size) + size;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m4219K(Object obj) {
        if (obj instanceof String) {
            return ((String) obj).isEmpty();
        }
        return ((ByteString) obj).size() == 0;
    }

    /* JADX INFO: renamed from: L */
    public static InterfaceC2036x6 m4220L(InterfaceC2036x6 interfaceC2036x6) {
        int size = interfaceC2036x6.size();
        int i11 = size >= 0 ? size * 2 : 0;
        if (i11 <= 0) {
            i11 = 10;
        }
        return interfaceC2036x6.mo4280c(i11);
    }

    /* JADX INFO: renamed from: M */
    public static void m4221M(AbstractC1993u abstractC1993u, int i11, Object obj) {
        if (obj instanceof String) {
            abstractC1993u.mo4576G(i11, (String) obj);
        } else {
            abstractC1993u.mo4589t(i11, (ByteString) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX INFO: renamed from: H */
    public final TreeMap m4222H(boolean z9) {
        TreeMap treeMap = new TreeMap();
        List listM3905n = mo3851J().f7654a.m3905n();
        int i11 = 0;
        while (i11 < listM3905n.size()) {
            C1878k4 c1878k4Mo209b = (C1878k4) listM3905n.get(i11);
            C1926o4 c1926o4 = c1878k4Mo209b.f7730X;
            if (c1926o4 != null) {
                i11 += c1926o4.f7892H - 1;
                if (C1856i6.m4130a(mo3851J(), c1926o4).mo210c(this)) {
                    c1878k4Mo209b = C1856i6.m4130a(mo3851J(), c1926o4).mo209b(this);
                    if (z9 || c1878k4Mo209b.m4203o() != EnumC1854i4.STRING) {
                        treeMap.put(c1878k4Mo209b, mo4226o(c1878k4Mo209b));
                    } else {
                        treeMap.put(c1878k4Mo209b, C1856i6.m4131b(mo3851J(), c1878k4Mo209b).mo273g(this));
                    }
                }
            } else if (c1878k4Mo209b.m4213y()) {
                List list = (List) mo4226o(c1878k4Mo209b);
                if (!list.isEmpty()) {
                    treeMap.put(c1878k4Mo209b, list);
                }
            } else if (mo4224e(c1878k4Mo209b)) {
                if (z9) {
                    treeMap.put(c1878k4Mo209b, mo4226o(c1878k4Mo209b));
                } else {
                    treeMap.put(c1878k4Mo209b, mo4226o(c1878k4Mo209b));
                }
            }
            i11++;
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: I */
    public Map mo4223I() {
        return Collections.unmodifiableMap(m4222H(true));
    }

    /* JADX INFO: renamed from: J */
    public abstract C1856i6 mo3851J();

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: e */
    public boolean mo4224e(C1878k4 c1878k4) {
        return C1856i6.m4131b(mo3851J(), c1878k4).mo269c(this);
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public void mo3884f(AbstractC1993u abstractC1993u) {
        Map mapMo4223I = mo4223I();
        boolean z9 = mo3851J().f7654a.m3908q().f8075e;
        for (Map.Entry entry : mapMo4223I.entrySet()) {
            C1878k4 c1878k4 = (C1878k4) entry.getKey();
            Object value = entry.getValue();
            if (z9 && c1878k4.f7734d.m4687U() && c1878k4.m4207s() == EnumC1866j4.MESSAGE && !c1878k4.m4213y()) {
                abstractC1993u.mo4574E(c1878k4.f7734d.f8154e, (AbstractC1777c) value);
            } else {
                C1915n5.m4339w(c1878k4, value, abstractC1993u);
            }
        }
        C1776ba c1776ba = this.f7740b;
        if (z9) {
            c1776ba.m3950l(abstractC1993u);
        } else {
            c1776ba.mo3884f(abstractC1993u);
        }
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return mo3851J().f7654a;
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public int mo3885k() {
        int i11 = this.f7468a;
        if (i11 != -1) {
            return i11;
        }
        Map mapMo4223I = mo4223I();
        boolean z9 = mo3851J().f7654a.m3908q().f8075e;
        int iM4640h = 0;
        for (Map.Entry entry : mapMo4223I.entrySet()) {
            C1878k4 c1878k4 = (C1878k4) entry.getKey();
            Object value = entry.getValue();
            iM4640h = ((z9 && c1878k4.f7734d.m4687U() && c1878k4.m4207s() == EnumC1866j4.MESSAGE && !c1878k4.m4213y()) ? AbstractC1993u.m4640h(3, (AbstractC1777c) value) + AbstractC1993u.m4645m(c1878k4.f7734d.f8154e) + AbstractC1993u.m4644l(2) + (AbstractC1993u.m4644l(1) * 2) : C1915n5.m4332f(c1878k4, value)) + iM4640h;
        }
        C1776ba c1776ba = this.f7740b;
        int iM3948h = (z9 ? c1776ba.m3948h() : c1776ba.mo3885k()) + iM4640h;
        this.f7468a = iM3948h;
        return iM3948h;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: n */
    public final C1776ba mo4225n() {
        return this.f7740b;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: o */
    public Object mo4226o(C1878k4 c1878k4) {
        return C1856i6.m4131b(mo3851J(), c1878k4).mo268b(this);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: u */
    public Map mo4227u() {
        return Collections.unmodifiableMap(m4222H(false));
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public InterfaceC2026w8 mo3887v() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    public AbstractC1880k6(AbstractC1987t5 abstractC1987t5) {
        this.f7740b = abstractC1987t5.mo4225n();
    }
}
