package p467u2;

import p494v2.C10651l;
import p494v2.C10652m;
import p578y9.AbstractC12432ha;

/* JADX INFO: renamed from: u2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C10012m {

    /* JADX INFO: renamed from: c */
    public static final C10012m f40949c = new C10012m(AbstractC12432ha.m21944b(0), AbstractC12432ha.m21944b(0));

    /* JADX INFO: renamed from: a */
    public final long f40950a;

    /* JADX INFO: renamed from: b */
    public final long f40951b;

    public C10012m(long j11, long j12) {
        this.f40950a = j11;
        this.f40951b = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10012m)) {
            return false;
        }
        C10012m c10012m = (C10012m) obj;
        return C10651l.m19979a(this.f40950a, c10012m.f40950a) && C10651l.m19979a(this.f40951b, c10012m.f40951b);
    }

    public final int hashCode() {
        C10652m[] c10652mArr = C10651l.f42530b;
        return Long.hashCode(this.f40951b) + (Long.hashCode(this.f40950a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) C10651l.m19982d(this.f40950a)) + ", restLine=" + ((Object) C10651l.m19982d(this.f40951b)) + ')';
    }
}
