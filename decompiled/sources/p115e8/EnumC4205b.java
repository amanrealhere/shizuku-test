package p115e8;

/* JADX INFO: renamed from: e8.b */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4205b {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");

    public final String extension;

    EnumC4205b(String str) {
        this.extension = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.extension;
    }
}
