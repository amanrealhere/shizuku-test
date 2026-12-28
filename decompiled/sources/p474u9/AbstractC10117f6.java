package p474u9;

import androidx.compose.p017ui.draw.AbstractC0297a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p003a2.C0047o0;
import p004a3.AbstractC0073a;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p079d0.C3652j0;
import p079d0.C3653k;
import p079d0.C3654k0;
import p135f1.AbstractC4520m;
import p135f1.C4511d;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p208i2.AbstractC5613j;
import p383q1.C8490a;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;
import p522w9.AbstractC11131jb;

/* JADX INFO: renamed from: u9.f6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10117f6 {
    /* JADX INFO: renamed from: a */
    public static final void m19357a(C8490a c8490a, InterfaceC4519l interfaceC4519l, C4511d c4511d, C0047o0 c0047o0, C9663o c9663o, int i11) {
        int i12;
        c9663o.m18844R(1142754848);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(c8490a) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18861f("") ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18861f(interfaceC4519l) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18861f(c4511d) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c9663o.m18861f(c0047o0) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i12 |= c9663o.m18857c(1.0f) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c9663o.m18861f(null) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((599187 & i12) == 599186 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            c9663o.m18843Q(1040258775);
            boolean z9 = (i12 & 112) == 32;
            Object objM18834G = c9663o.m18834G();
            if (z9 || objM18834G == C9654l.f39858a) {
                objM18834G = new C3653k(1, 3);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC4519l interfaceC4519lM13123a = AbstractC5613j.m13123a(C4516i.f22167a, (Function1) objM18834G);
            c9663o.m18871p(false);
            InterfaceC4519l interfaceC4519lM776b = AbstractC0297a.m776b(AbstractC11131jb.m20428b(interfaceC4519l.mo11932d(interfaceC4519lM13123a)), c8490a, c4511d, c0047o0, null, 2);
            int i13 = c9663o.f39893P;
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM776b, c9663o);
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(C3652j0.f19670a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h);
            }
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C3654k0(c8490a, interfaceC4519l, c4511d, c0047o0, i11, 0);
        }
    }
}
