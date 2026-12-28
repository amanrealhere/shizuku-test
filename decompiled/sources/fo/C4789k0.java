package fo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3432b1;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: fo.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4789k0 extends AbstractC3455h0 {
    private static final C4789k0 DEFAULT_INSTANCE;
    public static final int EXTRA_FIELDS_FIELD_NUMBER = 5;
    public static final int FUNCTION_FIELD_NUMBER = 4;
    public static final int ID_FIELD_NUMBER = 2;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 3;
    private int bitField0_;
    private C4783i0 function_;
    private int index_;
    private C3432b1 extraFields_ = C3432b1.f19166b;
    private String id_ = "";
    private String type_ = "";

    static {
        C4789k0 c4789k0 = new C4789k0();
        DEFAULT_INSTANCE = c4789k0;
        AbstractC3455h0.m10574q(C4789k0.class, c4789k0);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC4759a0.f23148a[enumC3451g0.ordinal()]) {
            case 1:
                return new C4789k0();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0004\u0002ለ\u0000\u0003ለ\u0001\u0004ဉ\u0002\u00052", new Object[]{"bitField0_", "index_", "id_", "type_", "function_", "extraFields_", AbstractC4786j0.f23159a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C4789k0.class) {
                    try {
                        c3447f0 = PARSER;
                        if (c3447f0 == null) {
                            c3447f0 = new C3447f0(DEFAULT_INSTANCE);
                            PARSER = c3447f0;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return c3447f0;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: s */
    public final Map m12243s() {
        return Collections.unmodifiableMap(this.extraFields_);
    }

    /* JADX INFO: renamed from: t */
    public final C4783i0 m12244t() {
        C4783i0 c4783i0 = this.function_;
        return c4783i0 == null ? C4783i0.m12237t() : c4783i0;
    }

    /* JADX INFO: renamed from: u */
    public final String m12245u() {
        return this.id_;
    }

    /* JADX INFO: renamed from: v */
    public final int m12246v() {
        return this.index_;
    }

    /* JADX INFO: renamed from: w */
    public final String m12247w() {
        return this.type_;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m12248x() {
        return (this.bitField0_ & 4) != 0;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m12249y() {
        return (this.bitField0_ & 1) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m12250z() {
        return (this.bitField0_ & 2) != 0;
    }
}
