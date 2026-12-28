package p291ln;

import com.google.protobuf.InterfaceC1762a9;
import com.google.protobuf.InterfaceC2000u6;
import md.C7247b;

/* JADX INFO: renamed from: ln.i0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC6766i0 implements InterfaceC1762a9 {
    STRONG(0),
    WEAK(1),
    UNRECOGNIZED(-1);

    public static final int STRONG_VALUE = 0;
    public static final int WEAK_VALUE = 1;
    private final int value;
    private static final InterfaceC2000u6 internalValueMap = new C7247b(10);
    private static final EnumC6766i0[] VALUES = values();

    EnumC6766i0(int i11) {
        this.value = i11;
    }

    @Override // com.google.protobuf.InterfaceC1988t6
    /* JADX INFO: renamed from: a */
    public final int mo3888a() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
