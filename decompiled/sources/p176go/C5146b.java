package p176go;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import fo.C4813s0;

/* JADX INFO: renamed from: go.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5146b extends AbstractC3455h0 {
    public static final int ATTESTATION_BUNDLE_FIELD_NUMBER = 1;
    private static final C5146b DEFAULT_INSTANCE;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int NEXT_REFRESH_FIELD_NUMBER = 4;
    public static final int NODE_ID_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER;
    private AbstractC3458i attestationBundle_;
    private int bitField0_;
    private AbstractC3458i keyId_;
    private C3520y1 nextRefresh_;
    private AbstractC3458i nodeId_;

    static {
        C5146b c5146b = new C5146b();
        DEFAULT_INSTANCE = c5146b;
        AbstractC3455h0.m10574q(C5146b.class, c5146b);
    }

    public C5146b() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.attestationBundle_ = c3454h;
        this.nodeId_ = c3454h;
        this.keyId_ = c3454h;
    }

    /* JADX INFO: renamed from: t */
    public static C5146b m12608t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC5145a.f24100a[enumC3451g0.ordinal()]) {
            case 1:
                return new C5146b();
            case 2:
                return new C4813s0(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n\u0004ဉ\u0000", new Object[]{"bitField0_", "attestationBundle_", "nodeId_", "keyId_", "nextRefresh_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C5146b.class) {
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
    public final AbstractC3458i m12609s() {
        return this.attestationBundle_;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC3458i m12610u() {
        return this.keyId_;
    }

    /* JADX INFO: renamed from: v */
    public final AbstractC3458i m12611v() {
        return this.nodeId_;
    }
}
