package jo;

import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3430b;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3447f0;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3472l1;
import com.sec.spac.shaded.google.protobuf.C3476m1;
import com.sec.spac.shaded.google.protobuf.EnumC3451g0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.ArrayList;

/* JADX INFO: renamed from: jo.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C6173k extends AbstractC3455h0 {
    public static final int CHALLENGE_KEY_ID_FIELD_NUMBER = 8;
    private static final C6173k DEFAULT_INSTANCE;
    public static final int FPT_FIELD_NUMBER = 5;
    public static final int FRAUD_NONCE_FIELD_NUMBER = 7;
    public static final int LTT_FIELD_NUMBER = 1;
    public static final int OTT_BLINDED_MESSAGES_FIELD_NUMBER = 3;
    private static volatile InterfaceC3456h1 PARSER = null;
    public static final int PUBLIC_METADATA_FPT_FIELD_NUMBER = 6;
    public static final int PUBLIC_METADATA_LTT_FIELD_NUMBER = 4;
    public static final int TOKEN_KEY_ID_FIELD_NUMBER = 2;
    private AbstractC3458i challengeKeyId_;
    private AbstractC3458i fpt_;
    private AbstractC3458i fraudNonce_;
    private AbstractC3458i ltt_;
    private InterfaceC3483o0 ottBlindedMessages_;
    private AbstractC3458i publicMetadataFpt_;
    private AbstractC3458i publicMetadataLtt_;
    private String tokenKeyId_;

    static {
        C6173k c6173k = new C6173k();
        DEFAULT_INSTANCE = c6173k;
        AbstractC3455h0.m10574q(C6173k.class, c6173k);
    }

    public C6173k() {
        C3454h c3454h = AbstractC3458i.f19210b;
        this.ltt_ = c3454h;
        this.tokenKeyId_ = "";
        this.ottBlindedMessages_ = C3472l1.f19239e;
        this.publicMetadataLtt_ = c3454h;
        this.fpt_ = c3454h;
        this.publicMetadataFpt_ = c3454h;
        this.fraudNonce_ = c3454h;
        this.challengeKeyId_ = c3454h;
    }

    /* JADX INFO: renamed from: A */
    public static C6173k m13965A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: D */
    public static C6172j m13966D() {
        return (C6172j) DEFAULT_INSTANCE.m10575f();
    }

    /* JADX INFO: renamed from: s */
    public static void m13967s(C6173k c6173k, C3454h c3454h) {
        c6173k.getClass();
        c3454h.getClass();
        c6173k.ltt_ = c3454h;
    }

    /* JADX INFO: renamed from: t */
    public static void m13968t(C6173k c6173k, C3454h c3454h) {
        c6173k.getClass();
        c6173k.publicMetadataLtt_ = c3454h;
    }

    /* JADX INFO: renamed from: u */
    public static void m13969u(C6173k c6173k, AbstractC3458i abstractC3458i) {
        c6173k.getClass();
        abstractC3458i.getClass();
        c6173k.fpt_ = abstractC3458i;
    }

    /* JADX INFO: renamed from: v */
    public static void m13970v(C6173k c6173k, C3454h c3454h) {
        c6173k.getClass();
        c6173k.publicMetadataFpt_ = c3454h;
    }

    /* JADX INFO: renamed from: w */
    public static void m13971w(C6173k c6173k, AbstractC3458i abstractC3458i) {
        c6173k.getClass();
        abstractC3458i.getClass();
        c6173k.fraudNonce_ = abstractC3458i;
    }

    /* JADX INFO: renamed from: x */
    public static void m13972x(C6173k c6173k, AbstractC3458i abstractC3458i) {
        c6173k.getClass();
        abstractC3458i.getClass();
        c6173k.challengeKeyId_ = abstractC3458i;
    }

    /* JADX INFO: renamed from: y */
    public static void m13973y(C6173k c6173k, String str) {
        c6173k.getClass();
        str.getClass();
        c6173k.tokenKeyId_ = str;
    }

    /* JADX INFO: renamed from: z */
    public static void m13974z(C6173k c6173k, ArrayList arrayList) {
        InterfaceC3483o0 interfaceC3483o0 = c6173k.ottBlindedMessages_;
        if (!((AbstractC3430b) interfaceC3483o0).f19164a) {
            c6173k.ottBlindedMessages_ = interfaceC3483o0.mo10585c(interfaceC3483o0.size() * 2);
        }
        AbstractC3426a.m10431a(arrayList, c6173k.ottBlindedMessages_);
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC3458i m13975B() {
        return this.publicMetadataFpt_;
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC3458i m13976C() {
        return this.publicMetadataLtt_;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3455h0
    /* JADX INFO: renamed from: g */
    public final Object mo2151g(EnumC3451g0 enumC3451g0) {
        InterfaceC3456h1 c3447f0;
        switch (AbstractC6171i.f27492a[enumC3451g0.ordinal()]) {
            case 1:
                return new C6173k();
            case 2:
                return new C6172j(DEFAULT_INSTANCE);
            case 3:
                return new C3476m1(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0001\u0000\u0001\n\u0002Ȉ\u0003\u001b\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"ltt_", "tokenKeyId_", "ottBlindedMessages_", C6165c.class, "publicMetadataLtt_", "fpt_", "publicMetadataFpt_", "fraudNonce_", "challengeKeyId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3456h1 interfaceC3456h1 = PARSER;
                if (interfaceC3456h1 != null) {
                    return interfaceC3456h1;
                }
                synchronized (C6173k.class) {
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
