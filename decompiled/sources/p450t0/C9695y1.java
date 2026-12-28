package p450t0;

import bv.InterfaceC1205a;
import java.util.Iterator;

/* JADX INFO: renamed from: t0.y1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9695y1 implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final C9668p1 f40016a;

    /* JADX INFO: renamed from: b */
    public final int f40017b;

    /* JADX INFO: renamed from: c */
    public final C9629d f40018c;

    public C9695y1(C9668p1 c9668p1, int i11, AbstractC9643h0 abstractC9643h0, C9629d c9629d) {
        this.f40016a = c9668p1;
        this.f40017b = i11;
        this.f40018c = c9629d;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C9640g0(this.f40016a, this.f40017b, null, this.f40018c);
    }
}
