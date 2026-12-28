package p082d3;

import java.util.ArrayList;

/* JADX INFO: renamed from: d3.n */
/* JADX INFO: loaded from: classes.dex */
public final class C3839n {

    /* JADX INFO: renamed from: a */
    public AbstractC3845t f20353a;

    /* JADX INFO: renamed from: b */
    public ArrayList f20354b;

    /* JADX INFO: renamed from: a */
    public static long m11212a(C3832g c3832g, long j11) {
        AbstractC3845t abstractC3845t = c3832g.f20340d;
        ArrayList arrayList = c3832g.f20347k;
        if (abstractC3845t instanceof C3836k) {
            return j11;
        }
        int size = arrayList.size();
        long jMin = j11;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC3829d interfaceC3829d = (InterfaceC3829d) arrayList.get(i11);
            if (interfaceC3829d instanceof C3832g) {
                C3832g c3832g2 = (C3832g) interfaceC3829d;
                if (c3832g2.f20340d != abstractC3845t) {
                    jMin = Math.min(jMin, m11212a(c3832g2, ((long) c3832g2.f20342f) + j11));
                }
            }
        }
        C3832g c3832g3 = abstractC3845t.f20373i;
        C3832g c3832g4 = abstractC3845t.f20372h;
        if (c3832g != c3832g3) {
            return jMin;
        }
        long jMo11185j = j11 - abstractC3845t.mo11185j();
        return Math.min(Math.min(jMin, m11212a(c3832g4, jMo11185j)), jMo11185j - ((long) c3832g4.f20342f));
    }

    /* JADX INFO: renamed from: b */
    public static long m11213b(C3832g c3832g, long j11) {
        AbstractC3845t abstractC3845t = c3832g.f20340d;
        ArrayList arrayList = c3832g.f20347k;
        if (abstractC3845t instanceof C3836k) {
            return j11;
        }
        int size = arrayList.size();
        long jMax = j11;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC3829d interfaceC3829d = (InterfaceC3829d) arrayList.get(i11);
            if (interfaceC3829d instanceof C3832g) {
                C3832g c3832g2 = (C3832g) interfaceC3829d;
                if (c3832g2.f20340d != abstractC3845t) {
                    jMax = Math.max(jMax, m11213b(c3832g2, ((long) c3832g2.f20342f) + j11));
                }
            }
        }
        C3832g c3832g3 = abstractC3845t.f20372h;
        C3832g c3832g4 = abstractC3845t.f20373i;
        if (c3832g != c3832g3) {
            return jMax;
        }
        long jMo11185j = abstractC3845t.mo11185j() + j11;
        return Math.max(Math.max(jMax, m11213b(c3832g4, jMo11185j)), jMo11185j - ((long) c3832g4.f20342f));
    }
}
