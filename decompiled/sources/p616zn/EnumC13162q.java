package p616zn;

import com.sec.spac.shaded.google.protobuf.InterfaceC3463j0;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import p191hb.C5374f;

/* JADX INFO: renamed from: zn.q */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC13162q implements InterfaceC3463j0 {
    TEE_PLATFORM_UNSPECIFIED(0),
    TEE_PLATFORM_INTEL_TDX(1),
    UNRECOGNIZED(-1);

    public static final int TEE_PLATFORM_INTEL_TDX_VALUE = 1;
    public static final int TEE_PLATFORM_UNSPECIFIED_VALUE = 0;
    private static final InterfaceC3467k0 internalValueMap = new C5374f(23);
    private final int value;

    EnumC13162q(int i11) {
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
