package p277l4;

import androidx.datastore.preferences.protobuf.AbstractC0341a0;
import androidx.datastore.preferences.protobuf.AbstractC0344b;
import androidx.datastore.preferences.protobuf.AbstractC0348c0;
import androidx.datastore.preferences.protobuf.AbstractC0410x;
import androidx.datastore.preferences.protobuf.C0346b1;
import androidx.datastore.preferences.protobuf.C0349c1;
import androidx.datastore.preferences.protobuf.C0356f;
import androidx.datastore.preferences.protobuf.C0413y;
import androidx.datastore.preferences.protobuf.EnumC0416z;
import androidx.datastore.preferences.protobuf.InterfaceC0345b0;
import androidx.datastore.preferences.protobuf.InterfaceC0360g0;
import androidx.datastore.preferences.protobuf.InterfaceC0411x0;
import androidx.datastore.preferences.protobuf.InterfaceC0414y0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: l4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6572f extends AbstractC0341a0 {
    private static final C6572f DEFAULT_INSTANCE;
    private static volatile InterfaceC0411x0 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0345b0 strings_ = C0346b1.f1615d;

    static {
        C6572f c6572f = new C6572f();
        DEFAULT_INSTANCE = c6572f;
        AbstractC0341a0.m891j(C6572f.class, c6572f);
    }

    /* JADX INFO: renamed from: l */
    public static void m14618l(C6572f c6572f, Iterable iterable) {
        InterfaceC0345b0 interfaceC0345b0 = c6572f.strings_;
        if (!((AbstractC0344b) interfaceC0345b0).f1614a) {
            C0346b1 c0346b1 = (C0346b1) interfaceC0345b0;
            int i11 = c0346b1.f1617c;
            c6572f.strings_ = c0346b1.m900h(i11 == 0 ? 10 : i11 * 2);
        }
        RandomAccess randomAccess = c6572f.strings_;
        Charset charset = AbstractC0348c0.f1620a;
        if (iterable instanceof InterfaceC0360g0) {
            List listM995b = ((InterfaceC0360g0) iterable).m995b();
            if (randomAccess != null) {
                throw new ClassCastException();
            }
            ((C0346b1) randomAccess).getClass();
            Iterator it = listM995b.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof C0356f) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                C0356f.m954h(0, bArr.length, bArr);
                throw null;
            }
            return;
        }
        if (iterable instanceof InterfaceC0414y0) {
            ((AbstractC0344b) randomAccess).addAll((Collection) iterable);
            return;
        }
        if ((randomAccess instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) randomAccess).ensureCapacity(((Collection) iterable).size() + ((C0346b1) randomAccess).f1617c);
        }
        C0346b1 c0346b2 = (C0346b1) randomAccess;
        int i12 = c0346b2.f1617c;
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (c0346b2.f1617c - i12) + " is null.";
                for (int i13 = c0346b2.f1617c - 1; i13 >= i12; i13--) {
                    c0346b2.remove(i13);
                }
                throw new NullPointerException(str);
            }
            c0346b2.add(obj);
        }
    }

    /* JADX INFO: renamed from: m */
    public static C6572f m14619m() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: o */
    public static C6571e m14620o() {
        return (C6571e) ((AbstractC0410x) DEFAULT_INSTANCE.mo892c(EnumC0416z.NEW_BUILDER));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0341a0
    /* JADX INFO: renamed from: c */
    public final Object mo892c(EnumC0416z enumC0416z) {
        InterfaceC0411x0 c0413y;
        switch (AbstractC6567a.f28745a[enumC0416z.ordinal()]) {
            case 1:
                return new C6572f();
            case 2:
                return new C6571e(DEFAULT_INSTANCE);
            case 3:
                return new C0349c1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC0411x0 interfaceC0411x0 = PARSER;
                if (interfaceC0411x0 != null) {
                    return interfaceC0411x0;
                }
                synchronized (C6572f.class) {
                    try {
                        c0413y = PARSER;
                        if (c0413y == null) {
                            c0413y = new C0413y();
                            PARSER = c0413y;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return c0413y;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC0345b0 m14621n() {
        return this.strings_;
    }
}
