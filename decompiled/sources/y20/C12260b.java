package y20;

import h00.InterfaceC5238g;

/* JADX INFO: renamed from: y20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12260b implements InterfaceC5238g {

    /* JADX INFO: renamed from: c */
    public static final C12260b f46475c = new C12260b("falcon-512", 9);

    /* JADX INFO: renamed from: d */
    public static final C12260b f46476d = new C12260b("falcon-1024", 10);

    /* JADX INFO: renamed from: a */
    public final String f46477a;

    /* JADX INFO: renamed from: b */
    public final int f46478b;

    public C12260b(String str, int i11) {
        if (i11 < 1 || i11 > 10) {
            throw new IllegalArgumentException("Log N degree should be between 1 and 10");
        }
        this.f46477a = str;
        this.f46478b = i11;
    }
}
