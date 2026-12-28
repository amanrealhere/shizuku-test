package p197ho;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: ho.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5439i extends AbstractC3455h0 {
    private static final C5439i DEFAULT_INSTANCE;
    public static final int ENCAPSULATED_KEM_SECRET_FIELD_NUMBER = 5;
    public static final int HPKE_AEAD_ID_FIELD_NUMBER = 4;
    public static final int HPKE_KDF_ID_FIELD_NUMBER = 3;
    public static final int HPKE_KEM_ID_FIELD_NUMBER = 2;
    public static final int KEY_ID_FIELD_NUMBER = 1;
    private static volatile InterfaceC3456h1 PARSER;
    private int hpkeAeadId_;
    private int hpkeKdfId_;
    private int hpkeKemId_;
    private String keyId_ = "";
    private AbstractC3458i encapsulatedKemSecret_ = AbstractC3458i.f19210b;

    static {
        C5439i c5439i = new C5439i();
        DEFAULT_INSTANCE = c5439i;
        AbstractC3455h0.m10574q(C5439i.class, c5439i);
    }

    /* JADX INFO: renamed from: s */
    public static void m12982s(C5439i c5439i, String str) {
        c5439i.getClass();
        str.getClass();
        c5439i.keyId_ = str;
    }

    /* JADX INFO: renamed from: t */
    public static void m12983t(C5439i c5439i, AbstractC3458i abstractC3458i) {
        c5439i.getClass();
        abstractC3458i.getClass();
        c5439i.encapsulatedKemSecret_ = abstractC3458i;
    }

    /* JADX INFO: renamed from: u */
    public static void m12984u(C5439i c5439i) {
        c5439i.hpkeKemId_ = 16;
    }

    /* JADX INFO: renamed from: v */
    public static void m12985v(C5439i c5439i) {
        c5439i.hpkeKdfId_ = 1;
    }

    /* JADX INFO: renamed from: w */
    public static void m12986w(C5439i c5439i) {
        c5439i.hpkeAeadId_ = 1;
    }

    /* JADX INFO: renamed from: x */
    public static C5438h m12987x() {
        return (C5438h) DEFAULT_INSTANCE.m10575f();
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5437g.f25149a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5439i();
            case 2:
                return new C5438h(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003\u000b\u0004\u000b\u0005\n", new Object[]{"keyId_", "hpkeKemId_", "hpkeKdfId_", "hpkeAeadId_", "encapsulatedKemSecret_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5439i.class) {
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
}
