package io;

import ao.C0698d0;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import fo.C4813s0;

/* JADX INFO: renamed from: io.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5710i extends AbstractC3455h0 {
    private static final C5710i DEFAULT_INSTANCE;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int REVOCATION_ITEM_FIELD_NUMBER = 1;
    public static final int TRANSPARENCY_PROOF_FIELD_NUMBER = 2;
    private int bitField0_;
    private InterfaceC3483o0 revocationItem_ = C3472l1.f19239e;
    private C0698d0 transparencyProof_;

    static {
        C5710i c5710i = new C5710i();
        DEFAULT_INSTANCE = c5710i;
        AbstractC3455h0.m10574q(C5710i.class, c5710i);
    }

    /* JADX INFO: renamed from: s */
    public static C5710i m13253s() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5709h.f25889a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5710i();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"bitField0_", "revocationItem_", C5694g.class, "transparencyProof_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5710i.class) {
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

    /* JADX INFO: renamed from: t */
    public final InterfaceC3483o0 m13254t() {
        return this.revocationItem_;
    }

    /* JADX INFO: renamed from: u */
    public final C0698d0 m13255u() {
        C0698d0 c0698d0 = this.transparencyProof_;
        return c0698d0 == null ? C0698d0.m2164v() : c0698d0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m13256v() {
        return (this.bitField0_ & 1) != 0;
    }
}
