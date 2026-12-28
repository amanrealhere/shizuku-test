package sr;

/* JADX INFO: renamed from: sr.r */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC9500r {
    HEADER_TABLE_SIZE(1),
    ENABLE_PUSH(2),
    MAX_CONCURRENT_STREAMS(4),
    MAX_FRAME_SIZE(5),
    MAX_HEADER_LIST_SIZE(6),
    INITIAL_WINDOW_SIZE(7);

    private final int bit;

    EnumC9500r(int i11) {
        this.bit = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m18660a() {
        return this.bit;
    }
}
