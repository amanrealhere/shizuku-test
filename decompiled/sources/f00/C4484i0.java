package f00;

import java.util.Enumeration;

/* JADX INFO: renamed from: f00.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4484i0 implements Enumeration {

    /* JADX INFO: renamed from: a */
    public final Enumeration f22035a;

    public C4484i0(Enumeration enumeration) {
        this.f22035a = enumeration;
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f22035a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        return C4480g0.m11897r(this.f22035a.nextElement());
    }
}
