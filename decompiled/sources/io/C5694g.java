package io;

import ao.EnumC0697d;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: io.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5694g extends AbstractC3455h0 {
    public static final int ARTIFACT_HASH_FIELD_NUMBER = 2;
    public static final int ARTIFACT_TYPE_FIELD_NUMBER = 1;
    private static final C5694g DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER;
    private String artifactHash_ = "";
    private int artifactType_;

    static {
        C5694g c5694g = new C5694g();
        DEFAULT_INSTANCE = c5694g;
        AbstractC3455h0.m10574q(C5694g.class, c5694g);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5693f.f25843a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5694g();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"artifactType_", "artifactHash_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5694g.class) {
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
    public final String m13214s() {
        return this.artifactHash_;
    }

    /* JADX INFO: renamed from: t */
    public final EnumC0697d m13215t() {
        EnumC0697d enumC0697d;
        int i11 = this.artifactType_;
        if (i11 == 0) {
            enumC0697d = EnumC0697d.ARTIFACT_TYPE_UNSPECIFIED;
        } else if (i11 == 1) {
            enumC0697d = EnumC0697d.COMPUTE_NODE;
        } else if (i11 == 2) {
            enumC0697d = EnumC0697d.ENDPOINT;
        } else if (i11 == 3) {
            enumC0697d = EnumC0697d.PUBLIC_KEY;
        } else if (i11 != 4) {
            enumC0697d = i11 != 5 ? null : EnumC0697d.REVOCATION_LIST;
        } else {
            enumC0697d = EnumC0697d.POLICY;
        }
        return enumC0697d == null ? EnumC0697d.UNRECOGNIZED : enumC0697d;
    }
}
