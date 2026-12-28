package p021ay;

import kotlin.jvm.internal.AbstractC6405j;
import p405qu.AbstractC8697a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ay.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0868a0 extends AbstractC8697a {

    /* JADX INFO: renamed from: c */
    public static final C0940y f3892c = new C0940y();

    /* JADX INFO: renamed from: b */
    public final String f3893b;

    public C0868a0(String str) {
        super(f3892c);
        this.f3893b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0868a0) && AbstractC6405j.m14274b(this.f3893b, ((C0868a0) obj).f3893b);
    }

    public final int hashCode() {
        return this.f3893b.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("CoroutineName("), this.f3893b, ')');
    }
}
