package ao;

import com.sec.spac.shaded.google.protobuf.InterfaceC3463j0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import p191hb.C5374f;

/* JADX INFO: renamed from: ao.p */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC0710p implements InterfaceC3463j0 {
    IDP_TYPE_UNSPECIFIED(0),
    SAMSUNG_ACCOUNT(1),
    SAK(2),
    SAMSUNG_ACCOUNT_AND_SAK(3),
    TIZEN_ATTESTATION(4),
    UNRECOGNIZED(-1);

    public static final int IDP_TYPE_UNSPECIFIED_VALUE = 0;
    public static final int SAK_VALUE = 2;
    public static final int SAMSUNG_ACCOUNT_AND_SAK_VALUE = 3;
    public static final int SAMSUNG_ACCOUNT_VALUE = 1;
    public static final int TIZEN_ATTESTATION_VALUE = 4;
    private static final InterfaceC3467k0 internalValueMap = new C5374f(2);
    private final int value;

    EnumC0710p(int i11) {
        this.value = i11;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3463j0
    /* JADX INFO: renamed from: a */
    public final int mo2163a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
