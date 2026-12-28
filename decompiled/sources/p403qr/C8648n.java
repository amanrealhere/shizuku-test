package p403qr;

import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C8648n {

    /* JADX INFO: renamed from: a */
    public final EnumC8645m f36413a;

    /* JADX INFO: renamed from: b */
    public final C8668t1 f36414b;

    public C8648n(EnumC8645m enumC8645m, C8668t1 c8668t1) {
        AbstractC12580pf.m22112i(enumC8645m, "state is null");
        this.f36413a = enumC8645m;
        AbstractC12580pf.m22112i(c8668t1, "status is null");
        this.f36414b = c8668t1;
    }

    /* JADX INFO: renamed from: a */
    public static C8648n m17816a(EnumC8645m enumC8645m) {
        AbstractC12580pf.m22108e(enumC8645m != EnumC8645m.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new C8648n(enumC8645m, C8668t1.f36449e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8648n)) {
            return false;
        }
        C8648n c8648n = (C8648n) obj;
        return this.f36413a.equals(c8648n.f36413a) && this.f36414b.equals(c8648n.f36414b);
    }

    public final int hashCode() {
        return this.f36414b.hashCode() ^ this.f36413a.hashCode();
    }

    public final String toString() {
        C8668t1 c8668t1 = this.f36414b;
        boolean zM17839f = c8668t1.m17839f();
        EnumC8645m enumC8645m = this.f36413a;
        if (zM17839f) {
            return enumC8645m.toString();
        }
        return enumC8645m + "(" + c8668t1 + ")";
    }
}
