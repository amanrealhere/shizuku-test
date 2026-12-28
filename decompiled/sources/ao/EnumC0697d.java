package ao;

import com.sec.spac.shaded.google.protobuf.InterfaceC3463j0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import p088d9.C3977g;

/* JADX INFO: renamed from: ao.d */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC0697d implements InterfaceC3463j0 {
    ARTIFACT_TYPE_UNSPECIFIED(0),
    COMPUTE_NODE(1),
    ENDPOINT(2),
    PUBLIC_KEY(3),
    POLICY(4),
    REVOCATION_LIST(5),
    UNRECOGNIZED(-1);

    public static final int ARTIFACT_TYPE_UNSPECIFIED_VALUE = 0;
    public static final int COMPUTE_NODE_VALUE = 1;
    public static final int ENDPOINT_VALUE = 2;
    public static final int POLICY_VALUE = 4;
    public static final int PUBLIC_KEY_VALUE = 3;
    public static final int REVOCATION_LIST_VALUE = 5;
    private static final InterfaceC3467k0 internalValueMap = new C3977g(2);
    private final int value;

    EnumC0697d(int i11) {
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
