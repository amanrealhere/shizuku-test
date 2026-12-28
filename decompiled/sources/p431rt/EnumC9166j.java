package p431rt;

/* JADX INFO: renamed from: rt.j */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC9166j {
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

    EnumC9166j(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: a */
    public final C9167k m18453a() {
        return (C9167k) C9167k.f38026b.get(this.value);
    }

    /* JADX INFO: renamed from: b */
    public final int m18454b() {
        return this.value;
    }
}
