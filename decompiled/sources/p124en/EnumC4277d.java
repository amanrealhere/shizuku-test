package p124en;

/* JADX INFO: renamed from: en.d */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4277d {
    ONE_DEPTH("\u0002", "\u0003"),
    TWO_DEPTH("\u0004", "\u0005"),
    THREE_DEPTH("\u0006", "\u0007");

    private final String collDlm;
    private final String keyValueDlm;

    EnumC4277d(String str, String str2) {
        this.collDlm = str;
        this.keyValueDlm = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m11736a() {
        return this.collDlm;
    }

    /* JADX INFO: renamed from: b */
    public final String m11737b() {
        return this.keyValueDlm;
    }
}
