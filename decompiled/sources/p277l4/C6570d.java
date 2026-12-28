package p277l4;

import androidx.datastore.preferences.protobuf.AbstractC0341a0;
import androidx.datastore.preferences.protobuf.AbstractC0410x;
import androidx.datastore.preferences.protobuf.C0342a1;
import androidx.datastore.preferences.protobuf.C0349c1;
import androidx.datastore.preferences.protobuf.C0354e0;
import androidx.datastore.preferences.protobuf.C0362h;
import androidx.datastore.preferences.protobuf.C0370j1;
import androidx.datastore.preferences.protobuf.C0371k;
import androidx.datastore.preferences.protobuf.C0383o;
import androidx.datastore.preferences.protobuf.C0384o0;
import androidx.datastore.preferences.protobuf.C0413y;
import androidx.datastore.preferences.protobuf.EnumC0416z;
import androidx.datastore.preferences.protobuf.InterfaceC0352d1;
import androidx.datastore.preferences.protobuf.InterfaceC0411x0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: l4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6570d extends AbstractC0341a0 {
    private static final C6570d DEFAULT_INSTANCE;
    private static volatile InterfaceC0411x0 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C0384o0 preferences_ = C0384o0.f1704b;

    static {
        C6570d c6570d = new C6570d();
        DEFAULT_INSTANCE = c6570d;
        AbstractC0341a0.m891j(C6570d.class, c6570d);
    }

    /* JADX INFO: renamed from: l */
    public static C0384o0 m14614l(C6570d c6570d) {
        C0384o0 c0384o0 = c6570d.preferences_;
        if (!c0384o0.f1705a) {
            c6570d.preferences_ = c0384o0.m1160b();
        }
        return c6570d.preferences_;
    }

    /* JADX INFO: renamed from: n */
    public static C6568b m14615n() {
        return (C6568b) ((AbstractC0410x) DEFAULT_INSTANCE.mo892c(EnumC0416z.NEW_BUILDER));
    }

    /* JADX INFO: renamed from: o */
    public static C6570d m14616o(FileInputStream fileInputStream) {
        C6570d c6570d = DEFAULT_INSTANCE;
        C0362h c0362h = new C0362h(fileInputStream);
        C0383o c0383oM1158a = C0383o.m1158a();
        AbstractC0341a0 abstractC0341a0M895i = c6570d.m895i();
        try {
            C0342a1 c0342a1 = C0342a1.f1611c;
            c0342a1.getClass();
            InterfaceC0352d1 interfaceC0352d1M897a = c0342a1.m897a(abstractC0341a0M895i.getClass());
            C0371k c0371k = (C0371k) c0362h.f1667b;
            if (c0371k == null) {
                c0371k = new C0371k(c0362h);
            }
            interfaceC0352d1M897a.mo913i(abstractC0341a0M895i, c0371k, c0383oM1158a);
            interfaceC0352d1M897a.mo906b(abstractC0341a0M895i);
            if (AbstractC0341a0.m890f(abstractC0341a0M895i, true)) {
                return (C6570d) abstractC0341a0M895i;
            }
            throw new C0354e0(new C0370j1().getMessage());
        } catch (C0354e0 e2) {
            if (e2.f1629a) {
                throw new C0354e0(e2.getMessage(), e2);
            }
            throw e2;
        } catch (C0370j1 e11) {
            throw new C0354e0(e11.getMessage());
        } catch (IOException e12) {
            if (e12.getCause() instanceof C0354e0) {
                throw ((C0354e0) e12.getCause());
            }
            throw new C0354e0(e12.getMessage(), e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C0354e0) {
                throw ((C0354e0) e13.getCause());
            }
            throw e13;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0341a0
    /* JADX INFO: renamed from: c */
    public final Object mo892c(EnumC0416z enumC0416z) {
        InterfaceC0411x0 c0413y;
        switch (AbstractC6567a.f28745a[enumC0416z.ordinal()]) {
            case 1:
                return new C6570d();
            case 2:
                return new C6568b(DEFAULT_INSTANCE);
            case 3:
                return new C0349c1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC6569c.f28746a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC0411x0 interfaceC0411x0 = PARSER;
                if (interfaceC0411x0 != null) {
                    return interfaceC0411x0;
                }
                synchronized (C6570d.class) {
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

    /* JADX INFO: renamed from: m */
    public final Map m14617m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
