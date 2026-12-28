package lv;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lv.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6890d {

    /* JADX INFO: renamed from: a */
    public static final C6894e f29895a;

    /* JADX INFO: renamed from: b */
    public static final C6894e f29896b;

    /* JADX INFO: renamed from: c */
    public static final C6894e f29897c;

    /* JADX INFO: renamed from: d */
    public static final C6894e f29898d;

    static {
        C6886c c6886c = C6886c.f29884b;
        int i11 = AbstractC6882b.f29871a;
        f29895a = new C6894e(0, c6886c);
        f29896b = new C6894e(0, C6886c.f29885c);
        f29897c = new C6894e(0, C6886c.f29886d);
        new C6894e(0, C6886c.f29887e);
        f29898d = new C6894e(0, C6886c.f29888f);
    }

    /* JADX INFO: renamed from: a */
    public static final C6891d0 m15059a(Class jClass) {
        AbstractC6405j.m14278f(jClass, "jClass");
        Object objM15069a = f29895a.m15069a(jClass);
        AbstractC6405j.m14276d(objM15069a, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (C6891d0) objM15069a;
    }
}
