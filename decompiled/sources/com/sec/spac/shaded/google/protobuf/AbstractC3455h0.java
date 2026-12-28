package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;
import com.google.protobuf.EnumC1814f0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p115e8.C4206c;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.h0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3455h0 extends AbstractC3426a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, AbstractC3455h0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C3429a2 unknownFields;

    public AbstractC3455h0() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C3429a2.f19158f;
    }

    /* JADX INFO: renamed from: e */
    public static void m10567e(AbstractC3455h0 abstractC3455h0) throws C3499s0 {
        if (abstractC3455h0 != null && !m10570j(abstractC3455h0, true)) {
            throw new C3499s0(new C3523z1().getMessage());
        }
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC3455h0 m10568h(Class cls) {
        Map<Class<?>, AbstractC3455h0> map = defaultInstanceMap;
        AbstractC3455h0 abstractC3455h0 = map.get(cls);
        if (abstractC3455h0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC3455h0 = map.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (abstractC3455h0 != null) {
            return abstractC3455h0;
        }
        AbstractC3455h0 abstractC3455h1 = (AbstractC3455h0) ((AbstractC3455h0) AbstractC3449f2.m10537f(cls)).mo2151g(EnumC3451g0.GET_DEFAULT_INSTANCE);
        if (abstractC3455h1 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC3455h1);
        return abstractC3455h1;
    }

    /* JADX INFO: renamed from: i */
    public static Object m10569i(Method method, AbstractC3455h0 abstractC3455h0, Object... objArr) {
        try {
            return method.invoke(abstractC3455h0, objArr);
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

    /* JADX INFO: renamed from: j */
    public static final boolean m10570j(AbstractC3455h0 abstractC3455h0, boolean z9) {
        byte bByteValue = ((Byte) abstractC3455h0.mo2151g(EnumC3451g0.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C3468k1 c3468k1 = C3468k1.f19234c;
        c3468k1.getClass();
        boolean zMo10494c = c3468k1.m10638a(abstractC3455h0.getClass()).mo10494c(abstractC3455h0);
        if (z9) {
            abstractC3455h0.mo2151g(EnumC3451g0.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zMo10494c;
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC3455h0 m10571n(AbstractC3455h0 abstractC3455h0, byte[] bArr) throws C3499s0 {
        AbstractC3455h0 abstractC3455h0M10573p = m10573p(abstractC3455h0, bArr, bArr.length, C3512w.m10748a());
        m10567e(abstractC3455h0M10573p);
        return abstractC3455h0M10573p;
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC3455h0 m10572o(AbstractC3455h0 abstractC3455h0, AbstractC3474m abstractC3474m, C3512w c3512w) throws C3499s0 {
        AbstractC3455h0 abstractC3455h0M10578m = abstractC3455h0.m10578m();
        try {
            C3468k1 c3468k1 = C3468k1.f19234c;
            c3468k1.getClass();
            InterfaceC3480n1 interfaceC3480n1M10638a = c3468k1.m10638a(abstractC3455h0M10578m.getClass());
            C0371k c0371k = abstractC3474m.f19246d;
            if (c0371k == null) {
                c0371k = new C0371k(abstractC3474m);
            }
            interfaceC3480n1M10638a.mo10501j(abstractC3455h0M10578m, c0371k, c3512w);
            interfaceC3480n1M10638a.mo10493b(abstractC3455h0M10578m);
            return abstractC3455h0M10578m;
        } catch (C3499s0 e2) {
            if (e2.f19275a) {
                throw new C3499s0(e2.getMessage(), e2);
            }
            throw e2;
        } catch (C3523z1 e11) {
            throw new C3499s0(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof C3499s0) {
                throw ((C3499s0) e12.getCause());
            }
            throw new C3499s0(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C3499s0) {
                throw ((C3499s0) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: p */
    public static AbstractC3455h0 m10573p(AbstractC3455h0 abstractC3455h0, byte[] bArr, int i11, C3512w c3512w) throws C3499s0 {
        if (i11 == 0) {
            return abstractC3455h0;
        }
        AbstractC3455h0 abstractC3455h0M10578m = abstractC3455h0.m10578m();
        try {
            C3468k1 c3468k1 = C3468k1.f19234c;
            c3468k1.getClass();
            InterfaceC3480n1 interfaceC3480n1M10638a = c3468k1.m10638a(abstractC3455h0M10578m.getClass());
            C3438d c3438d = new C3438d();
            c3512w.getClass();
            interfaceC3480n1M10638a.mo10497f(abstractC3455h0M10578m, bArr, 0, i11, c3438d);
            interfaceC3480n1M10638a.mo10493b(abstractC3455h0M10578m);
            return abstractC3455h0M10578m;
        } catch (C3499s0 e2) {
            if (e2.f19275a) {
                throw new C3499s0(e2.getMessage(), e2);
            }
            throw e2;
        } catch (C3523z1 e11) {
            throw new C3499s0(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof C3499s0) {
                throw ((C3499s0) e12.getCause());
            }
            throw new C3499s0(e12.getMessage(), e12);
        } catch (IndexOutOfBoundsException unused) {
            throw C3499s0.m10737g();
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m10574q(Class cls, AbstractC3455h0 abstractC3455h0) {
        abstractC3455h0.m10577l();
        defaultInstanceMap.put(cls, abstractC3455h0);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3426a
    /* JADX INFO: renamed from: b */
    public final int mo10432b(InterfaceC3480n1 interfaceC3480n1) {
        int iMo10499h;
        int iMo10499h2;
        if (m10576k()) {
            if (interfaceC3480n1 == null) {
                C3468k1 c3468k1 = C3468k1.f19234c;
                c3468k1.getClass();
                iMo10499h2 = c3468k1.m10638a(getClass()).mo10499h(this);
            } else {
                iMo10499h2 = interfaceC3480n1.mo10499h(this);
            }
            if (iMo10499h2 >= 0) {
                return iMo10499h2;
            }
            throw new IllegalStateException(AbstractC8471a.m17545f(iMo10499h2, "serialized size must be non-negative, was "));
        }
        int i11 = this.memoizedSerializedSize;
        if ((i11 & EnumC1814f0.EDITION_MAX_VALUE) != Integer.MAX_VALUE) {
            return i11 & EnumC1814f0.EDITION_MAX_VALUE;
        }
        if (interfaceC3480n1 == null) {
            C3468k1 c3468k2 = C3468k1.f19234c;
            c3468k2.getClass();
            iMo10499h = c3468k2.m10638a(getClass()).mo10499h(this);
        } else {
            iMo10499h = interfaceC3480n1.mo10499h(this);
        }
        m10579r(iMo10499h);
        return iMo10499h;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3426a
    /* JADX INFO: renamed from: d */
    public final void mo10434d(AbstractC3490q abstractC3490q) {
        C3468k1 c3468k1 = C3468k1.f19234c;
        c3468k1.getClass();
        InterfaceC3480n1 interfaceC3480n1M10638a = c3468k1.m10638a(getClass());
        C4206c c4206c = abstractC3490q.f19264a;
        if (c4206c == null) {
            c4206c = new C4206c(abstractC3490q);
        }
        interfaceC3480n1M10638a.mo10498g(this, c4206c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3468k1 c3468k1 = C3468k1.f19234c;
        c3468k1.getClass();
        return c3468k1.m10638a(getClass()).mo10496e(this, (AbstractC3455h0) obj);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC3443e0 m10575f() {
        return (AbstractC3443e0) mo2151g(EnumC3451g0.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo2151g(EnumC3451g0 enumC3451g0);

    public final int hashCode() {
        if (m10576k()) {
            C3468k1 c3468k1 = C3468k1.f19234c;
            c3468k1.getClass();
            return c3468k1.m10638a(getClass()).mo10500i(this);
        }
        if (this.memoizedHashCode == 0) {
            C3468k1 c3468k2 = C3468k1.f19234c;
            c3468k2.getClass();
            this.memoizedHashCode = c3468k2.m10638a(getClass()).mo10500i(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10576k() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m10577l() {
        this.memoizedSerializedSize &= EnumC1814f0.EDITION_MAX_VALUE;
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC3455h0 m10578m() {
        return (AbstractC3455h0) mo2151g(EnumC3451g0.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: r */
    public final void m10579r(int i11) {
        if (i11 < 0) {
            throw new IllegalStateException(AbstractC8471a.m17545f(i11, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i11 & EnumC1814f0.EDITION_MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC3436c1.f19171a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        AbstractC3436c1.m10451c(this, sb2, 0);
        return sb2.toString();
    }
}
