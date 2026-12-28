package ao;

import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;

/* JADX INFO: renamed from: ao.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C0712r extends AbstractC3455h0 {
    public static final int CHECKPOINT_FIELD_NUMBER = 4;
    private static final C0712r DEFAULT_INSTANCE;
    public static final int HASHES_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int ROOT_HASH_FIELD_NUMBER = 1;
    public static final int TREE_SIZE_FIELD_NUMBER = 2;
    private long treeSize_;
    private String rootHash_ = "";
    private InterfaceC3483o0 hashes_ = C3472l1.f19239e;
    private String checkpoint_ = "";

    static {
        C0712r c0712r = new C0712r();
        DEFAULT_INSTANCE = c0712r;
        AbstractC3455h0.m10574q(C0712r.class, c0712r);
    }

    /* JADX INFO: renamed from: t */
    public static C0712r m2188t() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC0711q.f3497a[enumC3451g0.ordinal()]) {
            case 1:
                return new C0712r();
            case 2:
                return new C0700f(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\u0002\u0003Ț\u0004Ȉ", new Object[]{"rootHash_", "treeSize_", "hashes_", "checkpoint_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C0712r.class) {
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
    public final String m2189s() {
        return this.checkpoint_;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC3483o0 m2190u() {
        return this.hashes_;
    }

    /* JADX INFO: renamed from: v */
    public final String m2191v() {
        return this.rootHash_;
    }

    /* JADX INFO: renamed from: w */
    public final long m2192w() {
        return this.treeSize_;
    }
}
