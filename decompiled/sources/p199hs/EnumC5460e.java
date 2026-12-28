package p199hs;

/* JADX INFO: renamed from: hs.e */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5460e {
    ALL(true, true, true),
    HEADERS(true, true, false),
    BODY(true, false, true),
    INFO(true, false, false),
    NONE(false, false, false);

    private final boolean body;
    private final boolean headers;
    private final boolean info;

    EnumC5460e(boolean z9, boolean z11, boolean z12) {
        this.info = z9;
        this.headers = z11;
        this.body = z12;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13009a() {
        return this.body;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13010b() {
        return this.headers;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13011c() {
        return this.info;
    }
}
