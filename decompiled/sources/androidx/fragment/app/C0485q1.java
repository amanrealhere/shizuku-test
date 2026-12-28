package androidx.fragment.app;

import androidx.lifecycle.EnumC0555p;

/* JADX INFO: renamed from: androidx.fragment.app.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0485q1 {

    /* JADX INFO: renamed from: a */
    public int f2049a;

    /* JADX INFO: renamed from: b */
    public Fragment f2050b;

    /* JADX INFO: renamed from: c */
    public boolean f2051c = true;

    /* JADX INFO: renamed from: d */
    public int f2052d;

    /* JADX INFO: renamed from: e */
    public int f2053e;

    /* JADX INFO: renamed from: f */
    public int f2054f;

    /* JADX INFO: renamed from: g */
    public int f2055g;

    /* JADX INFO: renamed from: h */
    public EnumC0555p f2056h;

    /* JADX INFO: renamed from: i */
    public EnumC0555p f2057i;

    public C0485q1(Fragment fragment, int i11) {
        this.f2049a = i11;
        this.f2050b = fragment;
        EnumC0555p enumC0555p = EnumC0555p.RESUMED;
        this.f2056h = enumC0555p;
        this.f2057i = enumC0555p;
    }

    public C0485q1(int i11, Fragment fragment, int i12) {
        this.f2049a = i11;
        this.f2050b = fragment;
        EnumC0555p enumC0555p = EnumC0555p.RESUMED;
        this.f2056h = enumC0555p;
        this.f2057i = enumC0555p;
    }
}
