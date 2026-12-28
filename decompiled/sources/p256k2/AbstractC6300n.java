package p256k2;

import p467u2.C10004e;
import p467u2.C10012m;
import p467u2.C10013n;
import p494v2.C10651l;
import p494v2.C10652m;
import p578y9.AbstractC12432ha;

/* JADX INFO: renamed from: k2.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6300n {

    /* JADX INFO: renamed from: a */
    public static final long f27813a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f27814b = 0;

    static {
        C10652m[] c10652mArr = C10651l.f42530b;
        f27813a = C10651l.f42531c;
    }

    /* JADX INFO: renamed from: a */
    public static final C6299m m14134a(C6299m c6299m, int i11, int i12, long j11, C10012m c10012m, C6301o c6301o, C10004e c10004e, int i13, int i14, C10013n c10013n) {
        long j12;
        C10012m c10012m2 = c10012m;
        C6301o c6301o2 = c6301o;
        C10004e c10004e2 = c10004e;
        int i15 = i13;
        int i16 = i14;
        if (i11 == Integer.MIN_VALUE || i11 == c6299m.f27804a) {
            if (AbstractC12432ha.m21945c(j11)) {
                j12 = j11;
            } else {
                j12 = j11;
                if (C10651l.m19979a(j12, c6299m.f27806c)) {
                }
            }
            if ((c10012m2 == null || c10012m2.equals(c6299m.f27807d)) && ((i12 == Integer.MIN_VALUE || i12 == c6299m.f27805b) && ((c6301o2 == null || c6301o2.equals(c6299m.f27808e)) && ((c10004e2 == null || c10004e2.equals(c6299m.f27809f)) && ((i15 == 0 || i15 == c6299m.f27810g) && ((i16 == Integer.MIN_VALUE || i16 == c6299m.f27811h) && (c10013n == null || c10013n.equals(c6299m.f27812i)))))))) {
                return c6299m;
            }
        } else {
            j12 = j11;
        }
        long j13 = AbstractC12432ha.m21945c(j12) ? c6299m.f27806c : j12;
        if (c10012m2 == null) {
            c10012m2 = c6299m.f27807d;
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = c6299m.f27804a;
        }
        int i17 = i12 == Integer.MIN_VALUE ? c6299m.f27805b : i12;
        C6301o c6301o3 = c6299m.f27808e;
        if (c6301o3 != null && c6301o2 == null) {
            c6301o2 = c6301o3;
        }
        if (c10004e2 == null) {
            c10004e2 = c6299m.f27809f;
        }
        if (i15 == 0) {
            i15 = c6299m.f27810g;
        }
        if (i16 == Integer.MIN_VALUE) {
            i16 = c6299m.f27811h;
        }
        return new C6299m(i11, i17, j13, c10012m2, c6301o2, c10004e2, i15, i16, c10013n == null ? c6299m.f27812i : c10013n);
    }
}
