package p616zn;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;

/* JADX INFO: renamed from: zn.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C13168w extends AbstractC3455h0 {
    public static final int ARTIFACT_HASH_FIELD_NUMBER = 1;
    public static final int CANONICALIZED_BODY_FIELD_NUMBER = 6;
    public static final int CANONICALIZED_LOG_PAYLOAD_FIELD_NUMBER = 5;
    private static final C13168w DEFAULT_INSTANCE;
    public static final int INCLUSION_PROOF_FIELD_NUMBER = 4;
    public static final int LOG_INDEX_FIELD_NUMBER = 2;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int TREE_KEY_ID_FIELD_NUMBER = 3;
    private int bitField0_;
    private C13153h inclusionProof_;
    private long logIndex_;
    private String artifactHash_ = "";
    private String treeKeyId_ = "";
    private String canonicalizedLogPayload_ = "";
    private String canonicalizedBody_ = "";

    static {
        C13168w c13168w = new C13168w();
        DEFAULT_INSTANCE = c13168w;
        AbstractC3455h0.m10574q(C13168w.class, c13168w);
    }

    /* JADX INFO: renamed from: v */
    public static C13168w m22656v() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC13167v.f48382a[enumC3451g0.ordinal()]) {
            case 1:
                return new C13168w();
            case 2:
                return new C13152g(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003Ȉ\u0004ဉ\u0000\u0005Ȉ\u0006Ȉ", new Object[]{"bitField0_", "artifactHash_", "logIndex_", "treeKeyId_", "inclusionProof_", "canonicalizedLogPayload_", "canonicalizedBody_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C13168w.class) {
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
    public final String m22657s() {
        return this.artifactHash_;
    }

    /* JADX INFO: renamed from: t */
    public final String m22658t() {
        return this.canonicalizedBody_;
    }

    /* JADX INFO: renamed from: u */
    public final String m22659u() {
        return this.canonicalizedLogPayload_;
    }

    /* JADX INFO: renamed from: w */
    public final C13153h m22660w() {
        C13153h c13153h = this.inclusionProof_;
        return c13153h == null ? C13153h.m22622t() : c13153h;
    }

    /* JADX INFO: renamed from: x */
    public final long m22661x() {
        return this.logIndex_;
    }

    /* JADX INFO: renamed from: y */
    public final String m22662y() {
        return this.treeKeyId_;
    }
}
