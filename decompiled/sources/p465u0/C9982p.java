package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import java.util.ArrayList;
import mu.AbstractC7329l;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9625c;
import p450t0.C9629d;
import p450t0.C9674r1;

/* JADX INFO: renamed from: u0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C9982p extends AbstractC9968c0 {

    /* JADX INFO: renamed from: c */
    public static final C9982p f40861c = new C9982p(1, 0, 2);

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: a */
    public final void mo19249a(C0371k c0371k, C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) throws Throwable {
        C9625c c9625c;
        int iM18917c;
        int iM1060d = c0371k.m1060d(0);
        Throwable th2 = null;
        if (c9674r1.f39967n != 0) {
            C9629d.m18778s("Cannot move a group while inserting");
            throw null;
        }
        if (iM1060d < 0) {
            C9629d.m18778s("Parameter offset is out of bounds");
            throw null;
        }
        if (iM1060d == 0) {
            return;
        }
        int i11 = c9674r1.f39973t;
        int i12 = c9674r1.f39975v;
        int i13 = c9674r1.f39974u;
        int i14 = i11;
        while (iM1060d > 0) {
            i14 += c9674r1.f39955b[(c9674r1.m18929p(i14) * 5) + 3];
            if (i14 > i13) {
                C9629d.m18778s("Parameter offset is out of bounds");
                throw null;
            }
            iM1060d--;
        }
        int i15 = c9674r1.f39955b[(c9674r1.m18929p(i14) * 5) + 3];
        int iM18920f = c9674r1.m18920f(c9674r1.m18929p(c9674r1.f39973t), c9674r1.f39955b);
        int iM18920f2 = c9674r1.m18920f(c9674r1.m18929p(i14), c9674r1.f39955b);
        int i16 = i14 + i15;
        int iM18920f3 = c9674r1.m18920f(c9674r1.m18929p(i16), c9674r1.f39955b);
        int i17 = iM18920f3 - iM18920f2;
        c9674r1.m18932s(i17, Math.max(c9674r1.f39973t - 1, 0));
        c9674r1.m18931r(i15);
        int[] iArr = c9674r1.f39955b;
        int iM18929p = c9674r1.m18929p(i16) * 5;
        AbstractC7329l.m15692i(c9674r1.m18929p(i11) * 5, iM18929p, iArr, iArr, (i15 * 5) + iM18929p);
        if (i17 > 0) {
            Object[] objArr = c9674r1.f39956c;
            AbstractC7329l.m15691h(iM18920f, c9674r1.m18921g(iM18920f2 + i17), c9674r1.m18921g(iM18920f3 + i17), objArr, objArr);
        }
        int i18 = iM18920f2 + i17;
        int i19 = i18 - iM18920f;
        int i21 = c9674r1.f39964k;
        int i22 = c9674r1.f39965l;
        int length = c9674r1.f39956c.length;
        int i23 = c9674r1.f39966m;
        int i24 = i11 + i15;
        int i25 = i11;
        while (i25 < i24) {
            Throwable th3 = th2;
            int iM18929p2 = c9674r1.m18929p(i25);
            int i26 = i25;
            int i27 = i19;
            iArr[(iM18929p2 * 5) + 4] = C9674r1.m18902h(C9674r1.m18902h(c9674r1.m18920f(iM18929p2, iArr) - i19, i23 < iM18929p2 ? 0 : i21, i22, length), c9674r1.f39964k, c9674r1.f39965l, c9674r1.f39956c.length);
            i25 = i26 + 1;
            th2 = th3;
            i19 = i27;
            i21 = i21;
        }
        Throwable th4 = th2;
        int i28 = i16 + i15;
        int iM18927n = c9674r1.m18927n();
        int iM18771l = C9629d.m18771l(c9674r1.f39957d, i16, iM18927n);
        ArrayList arrayList = new ArrayList();
        if (iM18771l >= 0) {
            while (iM18771l < c9674r1.f39957d.size() && (iM18917c = c9674r1.m18917c((c9625c = (C9625c) c9674r1.f39957d.get(iM18771l)))) >= i16 && iM18917c < i28) {
                arrayList.add(c9625c);
                c9674r1.f39957d.remove(iM18771l);
            }
        }
        int i29 = i11 - i16;
        int size = arrayList.size();
        for (int i31 = 0; i31 < size; i31++) {
            C9625c c9625c2 = (C9625c) arrayList.get(i31);
            int iM18917c2 = c9674r1.m18917c(c9625c2) + i29;
            if (iM18917c2 >= c9674r1.f39960g) {
                c9625c2.f39757a = -(iM18927n - iM18917c2);
            } else {
                c9625c2.f39757a = iM18917c2;
            }
            c9674r1.f39957d.add(C9629d.m18771l(c9674r1.f39957d, iM18917c2, iM18927n), c9625c2);
        }
        if (c9674r1.m18904B(i16, i15)) {
            C9629d.m18778s("Unexpectedly removed anchors");
            throw th4;
        }
        c9674r1.m18925l(i12, c9674r1.f39974u, i11);
        if (i17 > 0) {
            c9674r1.m18905C(i18, i17, i16 - 1);
        }
    }

    @Override // p465u0.AbstractC9968c0
    /* JADX INFO: renamed from: b */
    public final String mo19250b(int i11) {
        return i11 == 0 ? "offset" : super.mo19250b(i11);
    }
}
