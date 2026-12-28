package p403qr;

import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: qr.s1 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8665s1 {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);

    private final int value;
    private final byte[] valueAscii;

    EnumC8665s1(int i11) {
        this.value = i11;
        this.valueAscii = Integer.toString(i11).getBytes(StandardCharsets.US_ASCII);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17830a(EnumC8665s1 enumC8665s1) {
        return enumC8665s1.valueAscii;
    }

    /* JADX INFO: renamed from: b */
    public final C8668t1 m17831b() {
        return (C8668t1) C8668t1.f36448d.get(this.value);
    }

    /* JADX INFO: renamed from: c */
    public final int m17832c() {
        return this.value;
    }
}
