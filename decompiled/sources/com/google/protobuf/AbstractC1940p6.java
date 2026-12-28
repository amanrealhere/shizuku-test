package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.google.protobuf.p6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1940p6 extends AbstractC1801e {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1940p6> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C1788ca unknownFields = C1788ca.f7482f;

    /* JADX INFO: renamed from: A */
    public static Object m4457A(Method method, AbstractC1940p6 abstractC1940p6, Object... objArr) {
        try {
            return method.invoke(abstractC1940p6, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m4458B(AbstractC1940p6 abstractC1940p6, boolean z9) {
        byte bByteValue = ((Byte) abstractC1940p6.mo4467y(EnumC1928o6.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C2062z8 c2062z8 = C2062z8.f8351c;
        c2062z8.getClass();
        boolean zMo4053c = c2062z8.m4781a(abstractC1940p6.getClass()).mo4053c(abstractC1940p6);
        if (z9) {
            abstractC1940p6.mo4467y(EnumC1928o6.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zMo4053c;
    }

    /* JADX INFO: renamed from: G */
    public static AbstractC1940p6 m4459G(AbstractC1940p6 abstractC1940p6, AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        AbstractC1940p6 abstractC1940p6M4465F = abstractC1940p6.m4465F();
        try {
            C2062z8 c2062z8 = C2062z8.f8351c;
            c2062z8.getClass();
            InterfaceC1835g9 interfaceC1835g9M4781a = c2062z8.m4781a(abstractC1940p6M4465F.getClass());
            C0371k c0371k = abstractC1957r.f8023c;
            if (c0371k == null) {
                c0371k = new C0371k(abstractC1957r);
            }
            interfaceC1835g9M4781a.mo4058h(abstractC1940p6M4465F, c0371k, c1795d5);
            interfaceC1835g9M4781a.mo4052b(abstractC1940p6M4465F);
            return abstractC1940p6M4465F;
        } catch (C1760a7 e2) {
            if (e2.f7420a) {
                throw new C1760a7(e2.getMessage(), e2);
            }
            throw e2;
        } catch (C2015v9 e11) {
            throw e11.m4713a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof C1760a7) {
                throw ((C1760a7) e12.getCause());
            }
            throw new C1760a7(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C1760a7) {
                throw ((C1760a7) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m4460H(Class cls, AbstractC1940p6 abstractC1940p6) {
        abstractC1940p6.m4464E();
        defaultInstanceMap.put(cls, abstractC1940p6);
    }

    /* JADX INFO: renamed from: z */
    public static AbstractC1940p6 m4461z(Class cls) {
        AbstractC1940p6 abstractC1940p6 = defaultInstanceMap.get(cls);
        if (abstractC1940p6 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1940p6 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (abstractC1940p6 != null) {
            return abstractC1940p6;
        }
        AbstractC1940p6 abstractC1940p7 = (AbstractC1940p6) ((AbstractC1940p6) AbstractC1896la.m4286b(cls)).mo4467y(EnumC1928o6.GET_DEFAULT_INSTANCE);
        if (abstractC1940p7 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC1940p7);
        return abstractC1940p7;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m4462C() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: D */
    public final void m4463D() {
        C2062z8 c2062z8 = C2062z8.f8351c;
        c2062z8.getClass();
        c2062z8.m4781a(getClass()).mo4052b(this);
        m4464E();
    }

    /* JADX INFO: renamed from: E */
    public final void m4464E() {
        this.memoizedSerializedSize &= EnumC1814f0.EDITION_MAX_VALUE;
    }

    /* JADX INFO: renamed from: F */
    public final AbstractC1940p6 m4465F() {
        return (AbstractC1940p6) mo4467y(EnumC1928o6.NEW_MUTABLE_INSTANCE);
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final AbstractC1904m6 mo3883d() {
        AbstractC1904m6 abstractC1904m6 = (AbstractC1904m6) mo4467y(EnumC1928o6.NEW_BUILDER);
        abstractC1904m6.m4308B(this);
        return abstractC1904m6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return (AbstractC1940p6) mo4467y(EnumC1928o6.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return m4458B(this, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2062z8 c2062z8 = C2062z8.f8351c;
        c2062z8.getClass();
        return c2062z8.m4781a(getClass()).mo4059i(this, (AbstractC1940p6) obj);
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        C2062z8 c2062z8 = C2062z8.f8351c;
        c2062z8.getClass();
        InterfaceC1835g9 interfaceC1835g9M4781a = c2062z8.m4781a(getClass());
        C2001u7 c2001u7 = abstractC1993u.f8114a;
        if (c2001u7 == null) {
            c2001u7 = new C2001u7(abstractC1993u);
        }
        interfaceC1835g9M4781a.mo4055e(this, c2001u7);
    }

    @Override // com.google.protobuf.AbstractC1801e
    /* JADX INFO: renamed from: h */
    public final int mo3954h() {
        return this.memoizedSerializedSize & EnumC1814f0.EDITION_MAX_VALUE;
    }

    public final int hashCode() {
        if (m4462C()) {
            C2062z8 c2062z8 = C2062z8.f8351c;
            c2062z8.getClass();
            return c2062z8.m4781a(getClass()).mo4057g(this);
        }
        if (this.memoizedHashCode == 0) {
            C2062z8 c2062z9 = C2062z8.f8351c;
            c2062z9.getClass();
            this.memoizedHashCode = c2062z9.m4781a(getClass()).mo4057g(this);
        }
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.AbstractC1801e
    /* JADX INFO: renamed from: j */
    public final int mo3995j(InterfaceC1835g9 interfaceC1835g9) {
        int iMo4060j;
        int iMo4060j2;
        if (m4462C()) {
            if (interfaceC1835g9 == null) {
                C2062z8 c2062z8 = C2062z8.f8351c;
                c2062z8.getClass();
                iMo4060j2 = c2062z8.m4781a(getClass()).mo4060j(this);
            } else {
                iMo4060j2 = interfaceC1835g9.mo4060j(this);
            }
            if (iMo4060j2 >= 0) {
                return iMo4060j2;
            }
            throw new IllegalStateException(AbstractC8471a.m17545f(iMo4060j2, "serialized size must be non-negative, was "));
        }
        if (mo3954h() != Integer.MAX_VALUE) {
            return mo3954h();
        }
        if (interfaceC1835g9 == null) {
            C2062z8 c2062z9 = C2062z8.f8351c;
            c2062z9.getClass();
            iMo4060j = c2062z9.m4781a(getClass()).mo4060j(this);
        } else {
            iMo4060j = interfaceC1835g9.mo4060j(this);
        }
        mo3956x(iMo4060j);
        return iMo4060j;
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        return mo3995j(null);
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return (AbstractC1904m6) mo4467y(EnumC1928o6.NEW_BUILDER);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC1894l8.f7802a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        AbstractC1894l8.m4284c(this, sb2, 0);
        return sb2.toString();
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return (InterfaceC2026w8) mo4467y(EnumC1928o6.GET_PARSER);
    }

    @Override // com.google.protobuf.AbstractC1801e
    /* JADX INFO: renamed from: x */
    public final void mo3956x(int i11) {
        if (i11 < 0) {
            throw new IllegalStateException(AbstractC8471a.m17545f(i11, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i11 & EnumC1814f0.EDITION_MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    /* JADX INFO: renamed from: y */
    public abstract Object mo4467y(EnumC1928o6 enumC1928o6);
}
