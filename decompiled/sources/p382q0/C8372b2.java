package p382q0;

import androidx.compose.foundation.AbstractC0282a;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.material3.ColorScheme;
import androidx.compose.p017ui.graphics.AbstractC0299a;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p080d1.C3714t;
import p081d2.AbstractC3740e1;
import p134f0.C4462i;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6520e;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7051h;
import p299m1.C7064p;
import p299m1.InterfaceC7042c0;
import p333o1.C7767f;
import p333o1.InterfaceC7765d;
import p437s0.AbstractC9376o;
import p437s0.EnumC9364c;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p474u9.AbstractC10084c6;
import p494v2.EnumC10649j;
import p502vd.AbstractC10752c;
import p522w9.AbstractC11209nd;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11266qd;
import p522w9.AbstractC11304sd;

/* JADX INFO: renamed from: q0.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8372b2 {

    /* JADX INFO: renamed from: a */
    public static final C8372b2 f35460a = new C8372b2();

    /* JADX INFO: renamed from: b */
    public static final float f35461b;

    /* JADX INFO: renamed from: c */
    public static final float f35462c;

    /* JADX INFO: renamed from: d */
    public static final C7051h f35463d;

    static {
        float f11 = AbstractC9376o.f38564l;
        f35461b = f11;
        f35462c = f11;
        f35463d = AbstractC7044d0.m15267f();
    }

    /* JADX INFO: renamed from: c */
    public static C8453v1 m17487c(C9663o c9663o) {
        ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
        C8453v1 c8453v1 = colorScheme.f1353Q;
        if (c8453v1 != null) {
            return c8453v1;
        }
        long jM17496c = AbstractC8392g0.m17496c(colorScheme, AbstractC9376o.f38558f);
        EnumC9364c enumC9364c = AbstractC9376o.f38554b;
        long jM17496c2 = AbstractC8392g0.m17496c(colorScheme, enumC9364c);
        EnumC9364c enumC9364c2 = AbstractC9376o.f38562j;
        long jM17496c3 = AbstractC8392g0.m17496c(colorScheme, enumC9364c2);
        long jM17496c4 = AbstractC8392g0.m17496c(colorScheme, enumC9364c2);
        long jM17496c5 = AbstractC8392g0.m17496c(colorScheme, enumC9364c);
        long jM15270j = AbstractC7044d0.m15270j(C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9376o.f38556d), 0.38f), colorScheme.f1370p);
        EnumC9364c enumC9364c3 = AbstractC9376o.f38555c;
        long jM15306b = C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, enumC9364c3), 0.38f);
        EnumC9364c enumC9364c4 = AbstractC9376o.f38557e;
        C8453v1 c8453v2 = new C8453v1(jM17496c, jM17496c2, jM17496c3, jM17496c4, jM17496c5, jM15270j, jM15306b, C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, enumC9364c4), 0.12f), C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, enumC9364c4), 0.12f), C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, enumC9364c3), 0.38f));
        colorScheme.f1353Q = c8453v2;
        return c8453v2;
    }

    /* JADX INFO: renamed from: d */
    public static void m17488d(InterfaceC7765d interfaceC7765d, long j11, long j12, long j13, float f11, float f12) {
        long jM20504a = AbstractC11209nd.m20504a(f11, f11);
        long jM20504a2 = AbstractC11209nd.m20504a(f12, f12);
        C6519d c6519dM20540a = AbstractC11266qd.m20540a(AbstractC11247pd.m20526a(C6518c.m14522d(j11), 0.0f), AbstractC11304sd.m20561a(C6521f.m14539d(j12), C6521f.m14537b(j12)));
        C6520e c6520e = new C6520e(c6519dM20540a.f28598a, c6519dM20540a.f28599b, c6519dM20540a.f28600c, c6519dM20540a.f28601d, jM20504a, jM20504a2, jM20504a2, jM20504a);
        C7051h c7051h = f35463d;
        InterfaceC7042c0.m15260b(c7051h, c6520e);
        interfaceC7765d.mo3200K(c7051h, j13, C7767f.f32519b);
        c7051h.f30180a.rewind();
    }

    /* JADX INFO: renamed from: a */
    public final void m17489a(C4462i c4462i, InterfaceC4519l interfaceC4519l, C8453v1 c8453v1, boolean z9, long j11, C9663o c9663o, int i11) throws Throwable {
        long j12;
        InterfaceC4519l interfaceC4519l2;
        long jFloatToRawIntBits;
        long j13;
        InterfaceC4519l interfaceC4519l3;
        c9663o.m18844R(-290277409);
        int i12 = i11 | (c9663o.m18861f(c4462i) ? 4 : 2) | 48 | (c9663o.m18861f(c8453v1) ? 256 : 128) | (c9663o.m18862g(z9) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA) | 24576;
        if ((74899 & i12) == 74898 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            j13 = j11;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                j12 = AbstractC8410k2.f35658c;
                interfaceC4519l2 = C4516i.f22167a;
            } else {
                c9663o.m18838L();
                interfaceC4519l2 = interfaceC4519l;
                j12 = j11;
            }
            c9663o.m18872q();
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (objM18834G == c9664o0) {
                objM18834G = new C3714t();
                c9663o.m18852Z(objM18834G);
            }
            C3714t c3714t = (C3714t) objM18834G;
            boolean z11 = (i12 & 14) == 4;
            Object objM18834G2 = c9663o.m18834G();
            if (z11 || objM18834G2 == c9664o0) {
                objM18834G2 = new C8443t(c4462i, c3714t, null, 1);
                c9663o.m18852Z(objM18834G2);
            }
            C9629d.m18763d(c4462i, (Function2) objM18834G2, c9663o);
            if (c3714t.isEmpty()) {
                jFloatToRawIntBits = j12;
            } else {
                jFloatToRawIntBits = (SeslTokenColorPrimitives.basic_token_gray_white & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white))))) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j12 >> 32)) / 2)) << 32);
            }
            AbstractC10752c.m20083a(AbstractC0282a.m735a(AbstractC0282a.m737c(AbstractC0290c.m760h(interfaceC4519l2, jFloatToRawIntBits), c4462i), z9 ? c8453v1.f35862a : c8453v1.f35867f, AbstractC8445t1.m17524a(AbstractC9376o.f38560h, c9663o)), c9663o);
            j13 = j12;
            interfaceC4519l3 = interfaceC4519l2;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8461x1(this, c4462i, interfaceC4519l3, c8453v1, z9, j13, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17490b(C8418m2 c8418m2, InterfaceC4519l interfaceC4519l, boolean z9, C8453v1 c8453v1, Function2 function2, Function3 function3, float f11, float f12, C9663o c9663o, int i11) throws Throwable {
        int i12;
        float f13;
        float f14;
        int i13;
        InterfaceC4519l interfaceC4519l2;
        Function2 function4;
        Function3 function5;
        float f15;
        float f16;
        Function3 function6;
        C9663o c9663o2;
        float f17;
        float f18;
        Function2 function7;
        Function3 function8;
        InterfaceC4519l interfaceC4519l3;
        c9663o.m18844R(49984771);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(c8418m2) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        int i14 = i12 | 48;
        if ((i11 & 384) == 0) {
            i14 |= c9663o.m18862g(z9) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= c9663o.m18861f(c8453v1) ? 2048 : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i14 |= SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        int i15 = i14 | 14352384;
        if ((100663296 & i11) == 0) {
            i15 |= c9663o.m18861f(this) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            function7 = function2;
            function8 = function3;
            f17 = f11;
            f18 = f12;
            c9663o2 = c9663o;
        } else {
            c9663o.m18840N();
            int i16 = i11 & 1;
            C9664o0 c9664o0 = C9654l.f39858a;
            if (i16 == 0 || c9663o.m18878w()) {
                boolean z11 = ((i15 & 896) == 256) | ((((i15 & 7168) ^ 3072) > 2048 && c9663o.m18861f(c8453v1)) || (i15 & 3072) == 2048);
                Object objM18834G = c9663o.m18834G();
                if (z11 || objM18834G == c9664o0) {
                    objM18834G = new C8465y1(c8453v1, z9);
                    c9663o.m18852Z(objM18834G);
                }
                Function2 function9 = (Function2) objM18834G;
                C8404j0 c8404j0 = C8404j0.f35637d;
                f13 = AbstractC8410k2.f35659d;
                f14 = AbstractC8410k2.f35660e;
                i13 = i15 & (-57345);
                interfaceC4519l2 = C4516i.f22167a;
                function4 = function9;
                function5 = c8404j0;
            } else {
                c9663o.m18838L();
                function4 = function2;
                function5 = function3;
                f13 = f11;
                f14 = f12;
                i13 = i15 & (-57345);
                interfaceC4519l2 = interfaceC4519l;
            }
            c9663o.m18872q();
            int i17 = i13;
            long jM17526a = c8453v1.m17526a(z9, false);
            float f19 = f13;
            long jM17526a2 = c8453v1.m17526a(z9, true);
            long j11 = z9 ? c8453v1.f35866e : c8453v1.f35871j;
            long j12 = z9 ? c8453v1.f35864c : c8453v1.f35869h;
            InterfaceC4519l interfaceC4519l4 = interfaceC4519l2;
            InterfaceC4519l interfaceC4519lM754b = AbstractC0290c.m754b(interfaceC4519l2.mo11932d(AbstractC0290c.f1289a), AbstractC8410k2.f35656a);
            float f21 = c9663o.m18866k(AbstractC3740e1.f20014l) == EnumC10649j.Rtl ? 180.0f : 0.0f;
            if (f21 != 0.0f) {
                interfaceC4519lM754b = AbstractC0299a.m780a(interfaceC4519lM754b, 0.0f, f21, null, false, 130815);
            }
            boolean zM18863h = ((i17 & 3670016) == 1048576) | c9663o.m18863h(c8418m2) | c9663o.m18860e(jM17526a) | c9663o.m18860e(jM17526a2) | c9663o.m18860e(j11) | c9663o.m18860e(j12) | ((i17 & 29360128) == 8388608) | c9663o.m18861f(function4) | ((i17 & 458752) == 131072);
            Object objM18834G2 = c9663o.m18834G();
            if (zM18863h || objM18834G2 == c9664o0) {
                long j13 = j11;
                f15 = f19;
                f16 = f14;
                long j14 = j12;
                function6 = function5;
                c9663o2 = c9663o;
                C8469z1 c8469z1 = new C8469z1(c8418m2, jM17526a, jM17526a2, j13, j14, f15, f16, function4, function6);
                c9663o2.m18852Z(c8469z1);
                objM18834G2 = c8469z1;
            } else {
                f15 = f19;
                function6 = function5;
                c9663o2 = c9663o;
                f16 = f14;
            }
            AbstractC10084c6.m19334a(interfaceC4519lM754b, (Function1) objM18834G2, c9663o2, 0);
            f17 = f15;
            f18 = f16;
            function7 = function4;
            function8 = function6;
            interfaceC4519l3 = interfaceC4519l4;
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8367a2(this, c8418m2, interfaceC4519l3, z9, c8453v1, function7, function8, f17, f18, i11);
        }
    }
}
