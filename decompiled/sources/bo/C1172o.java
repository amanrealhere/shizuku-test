package bo;

import ao.C0700f;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import p176go.C5146b;

/* JADX INFO: renamed from: bo.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C1172o extends AbstractC3455h0 {
    public static final int ATTESTATION_FIELD_NUMBER = 3;
    private static final C1172o DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int RESPONSE_CHUNK_FIELD_NUMBER = 2;
    public static final int SETUP_ACK_FIELD_NUMBER = 1;
    private int typeCase_ = 0;
    private Object type_;

    static {
        C1172o c1172o = new C1172o();
        DEFAULT_INSTANCE = c1172o;
        AbstractC3455h0.m10574q(C1172o.class, c1172o);
    }

    /* JADX INFO: renamed from: t */
    public static C1172o m2842t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC1168m.f5034a[enumC3451g0.ordinal()]) {
            case 1:
                return new C1172o();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"type_", "typeCase_", C1182y.class, C1148c.class, C5146b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C1172o.class) {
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
    public final C5146b m2843s() {
        return this.typeCase_ == 3 ? (C5146b) this.type_ : C5146b.m12608t();
    }

    /* JADX INFO: renamed from: u */
    public final C1148c m2844u() {
        return this.typeCase_ == 2 ? (C1148c) this.type_ : C1148c.m2805u();
    }

    /* JADX INFO: renamed from: v */
    public final C1182y m2845v() {
        return this.typeCase_ == 1 ? (C1182y) this.type_ : C1182y.m2859s();
    }

    /* JADX INFO: renamed from: w */
    public final EnumC1170n m2846w() {
        int i11 = this.typeCase_;
        if (i11 == 0) {
            return EnumC1170n.TYPE_NOT_SET;
        }
        if (i11 == 1) {
            return EnumC1170n.SETUP_ACK;
        }
        if (i11 == 2) {
            return EnumC1170n.RESPONSE_CHUNK;
        }
        if (i11 != 3) {
            return null;
        }
        return EnumC1170n.ATTESTATION;
    }
}
