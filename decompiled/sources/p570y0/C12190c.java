package p570y0;

import mu.AbstractC7320f;
import p005a4.C0099k;
import p601z0.C12960a;

/* JADX INFO: renamed from: y0.c */
/* JADX INFO: loaded from: classes.dex */
public class C12190c extends AbstractC7320f {

    /* JADX INFO: renamed from: c */
    public static final C12190c f46162c = new C12190c(C12198k.f46177e, 0);

    /* JADX INFO: renamed from: a */
    public final C12198k f46163a;

    /* JADX INFO: renamed from: b */
    public final int f46164b;

    public C12190c(C12198k c12198k, int i11) {
        this.f46163a = c12198k;
        this.f46164b = i11;
    }

    /* JADX INFO: renamed from: a */
    public final C12190c m21706a(Object obj, C12960a c12960a) {
        C0099k c0099kM21730u = this.f46163a.m21730u(obj, obj != null ? obj.hashCode() : 0, c12960a, 0);
        return c0099kM21730u == null ? this : new C12190c((C12198k) c0099kM21730u.f268c, this.f46164b + c0099kM21730u.f267b);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f46163a.m21714d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f46163a.m21717g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
