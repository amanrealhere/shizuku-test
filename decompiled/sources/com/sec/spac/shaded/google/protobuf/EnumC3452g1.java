package com.sec.spac.shaded.google.protobuf;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.g1 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3452g1 implements InterfaceC3463j0 {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final InterfaceC3467k0 internalValueMap = new C3439d0(5);
    private final int value;

    EnumC3452g1(int i11) {
        this.value = i11;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3463j0
    /* JADX INFO: renamed from: a */
    public final int mo2163a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        byte[] bArr = AbstractC3487p0.f19263a;
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
