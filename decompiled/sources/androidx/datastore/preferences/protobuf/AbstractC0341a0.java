package androidx.datastore.preferences.protobuf;

import com.google.protobuf.EnumC1814f0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0341a0 extends AbstractC0340a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0341a0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C0373k1 unknownFields;

    public AbstractC0341a0() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C0373k1.f1680f;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC0341a0 m888d(Class cls) {
        AbstractC0341a0 abstractC0341a0 = defaultInstanceMap.get(cls);
        if (abstractC0341a0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0341a0 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (abstractC0341a0 != null) {
            return abstractC0341a0;
        }
        AbstractC0341a0 abstractC0341a1 = (AbstractC0341a0) ((AbstractC0341a0) AbstractC0391q1.m1175d(cls)).mo892c(EnumC0416z.GET_DEFAULT_INSTANCE);
        if (abstractC0341a1 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC0341a1);
        return abstractC0341a1;
    }

    /* JADX INFO: renamed from: e */
    public static Object m889e(Method method, AbstractC0341a0 abstractC0341a0, Object... objArr) {
        try {
            return method.invoke(abstractC0341a0, objArr);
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

    /* JADX INFO: renamed from: f */
    public static final boolean m890f(AbstractC0341a0 abstractC0341a0, boolean z9) {
        byte bByteValue = ((Byte) abstractC0341a0.mo892c(EnumC0416z.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C0342a1 c0342a1 = C0342a1.f1611c;
        c0342a1.getClass();
        boolean zMo907c = c0342a1.m897a(abstractC0341a0.getClass()).mo907c(abstractC0341a0);
        if (z9) {
            abstractC0341a0.mo892c(EnumC0416z.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zMo907c;
    }

    /* JADX INFO: renamed from: j */
    public static void m891j(Class cls, AbstractC0341a0 abstractC0341a0) {
        abstractC0341a0.m894h();
        defaultInstanceMap.put(cls, abstractC0341a0);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0340a
    /* JADX INFO: renamed from: a */
    public final int mo886a(InterfaceC0352d1 interfaceC0352d1) {
        int iMo910f;
        int iMo910f2;
        if (m893g()) {
            if (interfaceC0352d1 == null) {
                C0342a1 c0342a1 = C0342a1.f1611c;
                c0342a1.getClass();
                iMo910f2 = c0342a1.m897a(getClass()).mo910f(this);
            } else {
                iMo910f2 = interfaceC0352d1.mo910f(this);
            }
            if (iMo910f2 >= 0) {
                return iMo910f2;
            }
            throw new IllegalStateException(AbstractC8471a.m17545f(iMo910f2, "serialized size must be non-negative, was "));
        }
        int i11 = this.memoizedSerializedSize;
        if ((i11 & EnumC1814f0.EDITION_MAX_VALUE) != Integer.MAX_VALUE) {
            return i11 & EnumC1814f0.EDITION_MAX_VALUE;
        }
        if (interfaceC0352d1 == null) {
            C0342a1 c0342a2 = C0342a1.f1611c;
            c0342a2.getClass();
            iMo910f = c0342a2.m897a(getClass()).mo910f(this);
        } else {
            iMo910f = interfaceC0352d1.mo910f(this);
        }
        m896k(iMo910f);
        return iMo910f;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0340a
    /* JADX INFO: renamed from: b */
    public final void mo887b(C0377m c0377m) {
        C0342a1 c0342a1 = C0342a1.f1611c;
        c0342a1.getClass();
        InterfaceC0352d1 interfaceC0352d1M897a = c0342a1.m897a(getClass());
        C0375l0 c0375l0 = c0377m.f1691a;
        if (c0375l0 == null) {
            c0375l0 = new C0375l0(c0377m);
        }
        interfaceC0352d1M897a.mo909e(this, c0375l0);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo892c(EnumC0416z enumC0416z);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0342a1 c0342a1 = C0342a1.f1611c;
        c0342a1.getClass();
        return c0342a1.m897a(getClass()).mo912h(this, (AbstractC0341a0) obj);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m893g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m894h() {
        this.memoizedSerializedSize &= EnumC1814f0.EDITION_MAX_VALUE;
    }

    public final int hashCode() {
        if (m893g()) {
            C0342a1 c0342a1 = C0342a1.f1611c;
            c0342a1.getClass();
            return c0342a1.m897a(getClass()).mo911g(this);
        }
        if (this.memoizedHashCode == 0) {
            C0342a1 c0342a2 = C0342a1.f1611c;
            c0342a2.getClass();
            this.memoizedHashCode = c0342a2.m897a(getClass()).mo911g(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC0341a0 m895i() {
        return (AbstractC0341a0) mo892c(EnumC0416z.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: k */
    public final void m896k(int i11) {
        if (i11 < 0) {
            throw new IllegalStateException(AbstractC8471a.m17545f(i11, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i11 & EnumC1814f0.EDITION_MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = AbstractC0396s0.f1725a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        AbstractC0396s0.m1193c(this, sb2, 0);
        return sb2.toString();
    }
}
