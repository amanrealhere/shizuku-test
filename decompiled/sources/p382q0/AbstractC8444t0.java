package p382q0;

import androidx.compose.foundation.AbstractC0285d;
import androidx.compose.material3.ColorScheme;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function2;
import p003a2.C0020d0;
import p024b1.AbstractC0977g;
import p079d0.C3654k0;
import p079d0.InterfaceC3656l0;
import p299m1.C7064p;
import p332o0.AbstractC7715d;
import p332o0.C7714c;
import p363p0.AbstractC8093s;
import p450t0.C9629d;
import p450t0.C9638f1;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9661n0;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.t0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8444t0 {
    static {
        new C9661n0(C8384e0.f35525H);
    }

    /* JADX INFO: renamed from: a */
    public static final void m17523a(ColorScheme colorScheme, C8437r1 c8437r1, C8368a3 c8368a3, Function2 function2, C9663o c9663o, int i11) {
        int i12;
        C8437r1 c8437r2;
        c9663o.m18844R(-2127166334);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18861f(colorScheme) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18861f(c8368a3) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18863h(function2) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i12 & 1171) == 1170 && c9663o.m18879x()) {
            c9663o.m18838L();
            c8437r2 = c8437r1;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                c8437r2 = (C8437r1) c9663o.m18866k(AbstractC8445t1.f35826a);
            } else {
                c9663o.m18838L();
                c8437r2 = c8437r1;
            }
            c9663o.m18872q();
            InterfaceC3656l0 interfaceC3656l0M17486a = AbstractC8366a1.m17486a(0.0f, c9663o, 0, 7);
            long j11 = colorScheme.f1355a;
            boolean zM18860e = c9663o.m18860e(j11);
            Object objM18834G = c9663o.m18834G();
            if (zM18860e || objM18834G == C9654l.f39858a) {
                objM18834G = new C7714c(j11, C7064p.m15306b(j11, 0.4f));
                c9663o.m18852Z(objM18834G);
            }
            C9629d.m18761b(new C9638f1[]{AbstractC8392g0.f35582a.mo18739a(colorScheme), AbstractC0285d.f1247a.mo18739a(interfaceC3656l0M17486a), AbstractC8093s.f34213a.mo18739a(C8396h0.f35602a), AbstractC8445t1.f35826a.mo18739a(c8437r2), AbstractC7715d.f32219a.mo18739a((C7714c) objM18834G), AbstractC8378c3.f35491a.mo18739a(c8368a3)}, AbstractC0977g.m2520b(-1066563262, new C0020d0(10, c8368a3, function2), c9663o), c9663o, 56);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C3654k0(colorScheme, c8437r2, c8368a3, function2, i11, 2);
        }
    }
}
