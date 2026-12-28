package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6843a;
import mt.C7308b;
import p247jt.AbstractC6191b;

/* JADX INFO: renamed from: w9.ae */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10964ae {
    /* JADX INFO: renamed from: a */
    public static final int m20329a(AbstractC6843a abstractC6843a, C7308b c7308b, int i11) {
        AbstractC6405j.m14278f(abstractC6843a, "<this>");
        int iMin = Math.min(c7308b.f29796c - c7308b.f29795b, i11);
        int i12 = abstractC6843a.f29798e;
        int i13 = abstractC6843a.f29796c;
        int i14 = i12 - i13;
        if (i14 <= iMin) {
            int i15 = abstractC6843a.f29799f;
            if ((i15 - i12) + i14 < iMin) {
                throw new IllegalArgumentException("Can't append buffer: not enough free space at the end");
            }
            if ((i13 + iMin) - i12 > 0) {
                abstractC6843a.f29798e = i15;
            }
        }
        AbstractC6191b.m14007a(c7308b.f29794a, abstractC6843a.f29794a, c7308b.f29795b, iMin, i13);
        c7308b.m15022c(iMin);
        abstractC6843a.m15020a(iMin);
        return iMin;
    }
}
