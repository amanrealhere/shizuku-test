package p522w9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function1;
import p003a2.AbstractC0051q0;
import p023b0.C0960d;
import p024b1.C0972b;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3715u;
import p206i0.C5578s;
import p206i0.C5583x;
import p206i0.C5584y;
import p450t0.AbstractC9635e1;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9691x0;

/* JADX INFO: renamed from: w9.f2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11047f2 {
    /* JADX INFO: renamed from: a */
    public static final void m20379a(Object obj, int i11, C5584y c5584y, C0972b c0972b, C9663o c9663o, int i12) {
        int i13;
        c9663o.m18844R(-2079116560);
        if ((i12 & 6) == 0) {
            i13 = (c9663o.m18863h(obj) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c9663o.m18859d(i11) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= c9663o.m18863h(c5584y) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c9663o.m18863h(c0972b) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i13 & 1171) == 1170 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            boolean zM18861f = c9663o.m18861f(obj) | c9663o.m18861f(c5584y);
            Object objM18834G = c9663o.m18834G();
            Object obj2 = C9654l.f39858a;
            if (zM18861f || objM18834G == obj2) {
                objM18834G = new C5583x(obj, c5584y);
                c9663o.m18852Z(objM18834G);
            }
            C5583x c5583x = (C5583x) objM18834G;
            C9691x0 c9691x0 = c5583x.f25529c;
            C9619a1 c9619a1 = c5583x.f25531e;
            C9619a1 c9619a2 = c5583x.f25532f;
            c9691x0.m18966g(i11);
            AbstractC9635e1 abstractC9635e1 = AbstractC0051q0.f101a;
            C5583x c5583x2 = (C5583x) c9663o.m18866k(abstractC9635e1);
            AbstractC3702h abstractC3702hM10991c = AbstractC3715u.m10991c();
            Function1 function1Mo10929f = abstractC3702hM10991c != null ? abstractC3702hM10991c.mo10929f() : null;
            AbstractC3702h abstractC3702hM10992d = AbstractC3715u.m10992d(abstractC3702hM10991c);
            try {
                if (c5583x2 != ((C5583x) c9619a2.getValue())) {
                    c9619a2.setValue(c5583x2);
                    if (c5583x.f25530d.m18965d() > 0) {
                        C5583x c5583x3 = (C5583x) c9619a1.getValue();
                        if (c5583x3 != null) {
                            c5583x3.m13103b();
                        }
                        if (c5583x2 != null) {
                            c5583x2.m13102a();
                        } else {
                            c5583x2 = null;
                        }
                        c9619a1.setValue(c5583x2);
                    }
                }
                AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                boolean zM18861f2 = c9663o.m18861f(c5583x);
                Object objM18834G2 = c9663o.m18834G();
                if (zM18861f2 || objM18834G2 == obj2) {
                    objM18834G2 = new C0960d(22, c5583x);
                    c9663o.m18852Z(objM18834G2);
                }
                C9629d.m18762c(c5583x, (Function1) objM18834G2, c9663o);
                C9629d.m18760a(abstractC9635e1.mo18739a(c5583x), c0972b, c9663o, ((i13 >> 6) & 112) | 8);
            } catch (Throwable th2) {
                AbstractC3715u.m10994f(abstractC3702hM10991c, abstractC3702hM10992d, function1Mo10929f);
                throw th2;
            }
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C5578s(obj, i11, c5584y, c0972b, i12);
        }
    }
}
