package p382q0;

import androidx.compose.material3.ColorScheme;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p003a2.AbstractC0015b1;
import p024b1.AbstractC0977g;
import p025b2.C0988h;
import p077ct.C3542c;
import p079d0.C3665q;
import p135f1.AbstractC4520m;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4948c1;
import p163g0.InterfaceC4996z0;
import p412r0.AbstractC8814d;
import p412r0.C8816f;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.g1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8393g1 {

    /* JADX INFO: renamed from: a */
    public static final float f35584a = 16;

    /* JADX INFO: renamed from: a */
    public static final void m17499a(InterfaceC4519l interfaceC4519l, Function2 function2, Function2 function3, Function2 function4, Function2 function5, int i11, long j11, long j12, InterfaceC4996z0 interfaceC4996z0, Function3 function6, C9663o c9663o, int i12) {
        Function2 function7;
        Function2 function8;
        Function2 function9;
        long j13;
        long jM17495b;
        int i13;
        InterfaceC4996z0 interfaceC4996z0M18062b;
        InterfaceC4519l interfaceC4519l2;
        long j14;
        long j15;
        InterfaceC4996z0 interfaceC4996z1;
        Function2 function10;
        Function2 function11;
        int i14;
        Function2 function12;
        c9663o.m18844R(-1219521777);
        if (((i12 | 38497664) & 306783379) == 306783378 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l2 = interfaceC4519l;
            function12 = function3;
            function10 = function4;
            function11 = function5;
            i14 = i11;
            j14 = j11;
            j15 = j12;
            interfaceC4996z1 = interfaceC4996z0;
        } else {
            c9663o.m18840N();
            if ((i12 & 1) == 0 || c9663o.m18878w()) {
                function7 = AbstractC8412l0.f35670a;
                function8 = AbstractC8412l0.f35671b;
                function9 = AbstractC8412l0.f35672c;
                j13 = ((ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a)).f1368n;
                jM17495b = AbstractC8392g0.m17495b(j13, c9663o);
                i13 = 2;
                interfaceC4996z0M18062b = AbstractC8814d.m18062b(c9663o);
            } else {
                c9663o.m18838L();
                function7 = function3;
                function8 = function4;
                function9 = function5;
                i13 = i11;
                j13 = j11;
                jM17495b = j12;
                interfaceC4996z0M18062b = interfaceC4996z0;
            }
            c9663o.m18872q();
            boolean zM18861f = c9663o.m18861f(interfaceC4996z0M18062b);
            Object objM18834G = c9663o.m18834G();
            Object obj = C9654l.f39858a;
            if (zM18861f || objM18834G == obj) {
                objM18834G = new C8816f(interfaceC4996z0M18062b);
                c9663o.m18852Z(objM18834G);
            }
            C8816f c8816f = (C8816f) objM18834G;
            boolean zM18861f2 = c9663o.m18861f(c8816f) | c9663o.m18861f(interfaceC4996z0M18062b);
            Object objM18834G2 = c9663o.m18834G();
            if (zM18861f2 || objM18834G2 == obj) {
                objM18834G2 = new C3542c(23, c8816f, interfaceC4996z0M18062b);
                c9663o.m18852Z(objM18834G2);
            }
            C0988h c0988h = AbstractC4948c1.f23465a;
            interfaceC4519l2 = interfaceC4519l;
            Function2 function13 = function7;
            Function2 function14 = function8;
            Function2 function15 = function9;
            int i15 = i13;
            long j16 = j13;
            long j17 = jM17495b;
            AbstractC8434q2.m17520a(AbstractC4520m.m11934a(interfaceC4519l2, new C3665q(1, (Function1) objM18834G2)), null, j16, j17, 0.0f, 0.0f, AbstractC0977g.m2520b(-1979205334, new C8376c1(i15, function2, function6, function14, function15, c8816f, function13), c9663o), c9663o, 12582912, 114);
            j14 = j16;
            j15 = j17;
            interfaceC4996z1 = interfaceC4996z0M18062b;
            function10 = function14;
            function11 = function15;
            i14 = i15;
            function12 = function13;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8381d1(interfaceC4519l2, function2, function12, function10, function11, i14, j14, j15, interfaceC4996z1, function6, i12);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17500b(int i11, Function2 function2, Function3 function3, Function2 function4, Function2 function5, InterfaceC4996z0 interfaceC4996z0, Function2 function6, C9663o c9663o, int i12) throws Throwable {
        int i13;
        Function3 function7;
        InterfaceC4996z0 interfaceC4996z1;
        Function2 function8;
        c9663o.m18844R(-975511942);
        if ((i12 & 6) == 0) {
            i13 = (c9663o.m18859d(i11) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c9663o.m18863h(function2) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            function7 = function3;
            i13 |= c9663o.m18863h(function7) ? 256 : 128;
        } else {
            function7 = function3;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c9663o.m18863h(function4) ? 2048 : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i12 & 24576) == 0) {
            i13 |= c9663o.m18863h(function5) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i12) == 0) {
            interfaceC4996z1 = interfaceC4996z0;
            i13 |= c9663o.m18861f(interfaceC4996z1) ? 131072 : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        } else {
            interfaceC4996z1 = interfaceC4996z0;
        }
        if ((1572864 & i12) == 0) {
            function8 = function6;
            i13 |= c9663o.m18863h(function8) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        } else {
            function8 = function6;
        }
        if ((i13 & 599187) == 599186 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            boolean z9 = ((i13 & 112) == 32) | ((i13 & 7168) == 2048) | ((458752 & i13) == 131072) | ((57344 & i13) == 16384) | ((i13 & 14) == 4) | ((3670016 & i13) == 1048576) | ((i13 & 896) == 256);
            Object objM18834G = c9663o.m18834G();
            if (z9 || objM18834G == C9654l.f39858a) {
                C8376c1 c8376c1 = new C8376c1(function2, function4, function5, i11, interfaceC4996z1, function8, function7);
                c9663o.m18852Z(c8376c1);
                objM18834G = c8376c1;
            }
            AbstractC0015b1.m59c(null, (Function2) objM18834G, c9663o, 0);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8389f1(i11, function2, function3, function4, function5, interfaceC4996z0, function6, i12);
        }
    }
}
