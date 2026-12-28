package p024b1;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6856e;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9675s;

/* JADX INFO: renamed from: b1.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0977g {

    /* JADX INFO: renamed from: a */
    public static final C0976f f4112a = new C0976f(0, new long[0], new Object[0]);

    /* JADX INFO: renamed from: a */
    public static final int m2519a(int i11, int i12) {
        return i11 << (((i12 % 10) * 3) + 1);
    }

    /* JADX INFO: renamed from: b */
    public static final C0972b m2520b(int i11, InterfaceC6856e interfaceC6856e, C9663o c9663o) {
        Object objM18834G = c9663o.m18834G();
        if (objM18834G == C9654l.f39858a) {
            objM18834G = new C0972b(interfaceC6856e, i11, true);
            c9663o.m18852Z(objM18834G);
        }
        C0972b c0972b = (C0972b) objM18834G;
        if (!AbstractC6405j.m14274b(c0972b.f4098c, interfaceC6856e)) {
            boolean z9 = c0972b.f4098c == null;
            c0972b.f4098c = interfaceC6856e;
            if (!z9 && c0972b.f4097b) {
                C9641g1 c9641g1 = c0972b.f4099d;
                if (c9641g1 != null) {
                    C9675s c9675s = c9641g1.f39797b;
                    if (c9675s != null) {
                        c9675s.m18955p(c9641g1, null);
                    }
                    c0972b.f4099d = null;
                }
                ArrayList arrayList = c0972b.f4100e;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        C9641g1 c9641g2 = (C9641g1) arrayList.get(i12);
                        C9675s c9675s2 = c9641g2.f39797b;
                        if (c9675s2 != null) {
                            c9675s2.m18955p(c9641g2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return c0972b;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m2521c(C9641g1 c9641g1, C9641g1 c9641g2) {
        if (c9641g1 == null) {
            return true;
        }
        if (c9641g1 instanceof C9641g1) {
            return !c9641g1.m18790b() || c9641g1.equals(c9641g2) || AbstractC6405j.m14274b(c9641g1.f39798c, c9641g2.f39798c);
        }
        return false;
    }
}
