package u20;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: u20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10014a {

    /* JADX INFO: renamed from: b */
    public static final C10014a f40956b = new C10014a("aimer128f", 128);

    /* JADX INFO: renamed from: c */
    public static final C10014a f40957c = new C10014a("aimer192f", 192);

    /* JADX INFO: renamed from: d */
    public static final C10014a f40958d = new C10014a("aimer256f", 256);

    /* JADX INFO: renamed from: e */
    public static final C10014a f40959e = new C10014a("aimer128s", 128);

    /* JADX INFO: renamed from: f */
    public static final C10014a f40960f = new C10014a("aimer192s", 192);

    /* JADX INFO: renamed from: g */
    public static final C10014a f40961g = new C10014a("aimer256s", 256);

    /* JADX INFO: renamed from: a */
    public final String f40962a;

    public C10014a(String str, int i11) {
        this.f40962a = str;
        if (i11 != 128 && i11 != 192 && i11 != 256) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "unknown security bits: "));
        }
    }
}
