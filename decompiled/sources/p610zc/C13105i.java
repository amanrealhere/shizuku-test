package p610zc;

import java.util.Objects;

/* JADX INFO: renamed from: zc.i */
/* JADX INFO: loaded from: classes.dex */
public final class C13105i {

    /* JADX INFO: renamed from: d */
    public static final C13105i f48274d = new C13105i("", "", false);

    /* JADX INFO: renamed from: e */
    public static final C13105i f48275e = new C13105i("\n", "  ", true);

    /* JADX INFO: renamed from: a */
    public final String f48276a;

    /* JADX INFO: renamed from: b */
    public final String f48277b;

    /* JADX INFO: renamed from: c */
    public final boolean f48278c;

    public C13105i(String str, String str2, boolean z9) {
        Objects.requireNonNull(str, "newline == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f48276a = str;
        this.f48277b = str2;
        this.f48278c = z9;
    }
}
