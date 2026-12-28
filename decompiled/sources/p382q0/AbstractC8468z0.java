package p382q0;

import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.material3.ColorScheme;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import mu.AbstractC7332o;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p040c0.AbstractC1306u0;
import p040c0.C1271d;
import p040c0.C1291n;
import p080d1.C3714t;
import p134f0.C4457d;
import p134f0.C4459f;
import p134f0.C4462i;
import p134f0.C4464k;
import p134f0.InterfaceC4461h;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.C4970m0;
import p206i0.C5565k0;
import p208i2.AbstractC5613j;
import p299m1.C7064p;
import p299m1.InterfaceC7052h0;
import p363p0.C8080f;
import p437s0.AbstractC9365d;
import p437s0.AbstractC9367f;
import p437s0.AbstractC9370i;
import p437s0.AbstractC9378q;
import p450t0.C9629d;
import p450t0.C9638f1;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9687w;
import p450t0.InterfaceC9679t0;
import p474u9.AbstractC10084c6;
import p494v2.C10644e;
import p572y2.C12254k;

/* JADX INFO: renamed from: q0.z0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8468z0 {

    /* JADX INFO: renamed from: a */
    public static final C8080f f35931a = new C8080f(0.16f, 0.1f, 0.08f, 0.1f);

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m17530a(Function0 function0, C0972b c0972b, InterfaceC4519l interfaceC4519l, Function2 function2, Function2 function3, Function2 function4, InterfaceC7052h0 interfaceC7052h0, long j11, long j12, long j13, long j14, float f11, C12254k c12254k, C9663o c9663o, int i11, int i12) {
        Function0 function1;
        int i13;
        Function2 function5;
        int i14;
        InterfaceC4519l interfaceC4519l2;
        int i15;
        C12254k c12254k2;
        float f12;
        long j15;
        InterfaceC7052h0 interfaceC7052h1;
        long j16;
        long j17;
        long j18;
        Function2 function6;
        C12254k c12254k3;
        InterfaceC4519l interfaceC4519l3;
        float f13;
        long j19;
        long j21;
        long j22;
        long j23;
        InterfaceC7052h0 interfaceC7052h2;
        C9641g1 c9641g1M18873r;
        c9663o.m18844R(-2081346864);
        if ((i11 & 6) == 0) {
            function1 = function0;
            i13 = (c9663o.m18863h(function1) ? 4 : 2) | i11;
        } else {
            function1 = function0;
            i13 = i11;
        }
        int i16 = i13 | 384;
        int i17 = i12 & 8;
        if (i17 == 0) {
            if ((i11 & 3072) == 0) {
                function5 = function2;
                i16 |= c9663o.m18863h(function5) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            }
            i14 = i16 | 306208768;
            if ((306783379 & i14) == 306783378 || !c9663o.m18879x()) {
                c9663o.m18840N();
                if ((i11 & 1) != 0 || c9663o.m18878w()) {
                    if (i17 != 0) {
                        function5 = null;
                    }
                    float f14 = AbstractC8364a.f35416a;
                    InterfaceC7052h0 interfaceC7052h0M17524a = AbstractC8445t1.m17524a(AbstractC9365d.f38449d, c9663o);
                    long jM17497d = AbstractC8392g0.m17497d(AbstractC9365d.f38448c, c9663o);
                    long jM17497d2 = AbstractC8392g0.m17497d(AbstractC9365d.f38454i, c9663o);
                    long jM17497d3 = AbstractC8392g0.m17497d(AbstractC9365d.f38450e, c9663o);
                    long jM17497d4 = AbstractC8392g0.m17497d(AbstractC9365d.f38452g, c9663o);
                    float f15 = AbstractC8364a.f35416a;
                    C12254k c12254k4 = new C12254k();
                    interfaceC4519l2 = C4516i.f22167a;
                    i15 = i14 & (-2143289345);
                    c12254k2 = c12254k4;
                    f12 = f15;
                    j15 = jM17497d4;
                    interfaceC7052h1 = interfaceC7052h0M17524a;
                    j16 = jM17497d;
                    j17 = jM17497d2;
                    j18 = jM17497d3;
                } else {
                    c9663o.m18838L();
                    interfaceC4519l2 = interfaceC4519l;
                    interfaceC7052h1 = interfaceC7052h0;
                    j16 = j11;
                    j17 = j12;
                    j18 = j13;
                    j15 = j14;
                    f12 = f11;
                    i15 = i14 & (-2143289345);
                    c12254k2 = c12254k;
                }
                c9663o.m18872q();
                Function0 function7 = function1;
                InterfaceC4519l interfaceC4519l4 = interfaceC4519l2;
                C12254k c12254k5 = c12254k2;
                AbstractC8399i.m17503c(function7, c0972b, interfaceC4519l4, function5, function3, function4, interfaceC7052h1, j16, j17, j18, j15, f12, c12254k5, c9663o, i15 & 2147483646, 3456);
                function6 = function5;
                c12254k3 = c12254k5;
                interfaceC4519l3 = interfaceC4519l4;
                f13 = f12;
                j19 = j15;
                j21 = j18;
                j22 = j17;
                j23 = j16;
                interfaceC7052h2 = interfaceC7052h1;
            } else {
                c9663o.m18838L();
                interfaceC7052h2 = interfaceC7052h0;
                j23 = j11;
                j22 = j12;
                j21 = j13;
                j19 = j14;
                f13 = f11;
                c12254k3 = c12254k;
                function6 = function5;
                interfaceC4519l3 = interfaceC4519l;
            }
            c9641g1M18873r = c9663o.m18873r();
            if (c9641g1M18873r != null) {
                c9641g1M18873r.f39799d = new C8395h(function0, c0972b, interfaceC4519l3, function6, function3, function4, interfaceC7052h2, j23, j22, j21, j19, f13, c12254k3, i11, i12, 1);
            }
        }
        i16 = i13 | 3456;
        function5 = function2;
        i14 = i16 | 306208768;
        if ((306783379 & i14) == 306783378) {
            c9663o.m18840N();
            if ((i11 & 1) != 0) {
                if (i17 != 0) {
                    function5 = null;
                }
                float f16 = AbstractC8364a.f35416a;
                InterfaceC7052h0 interfaceC7052h0M17524a2 = AbstractC8445t1.m17524a(AbstractC9365d.f38449d, c9663o);
                long jM17497d5 = AbstractC8392g0.m17497d(AbstractC9365d.f38448c, c9663o);
                long jM17497d6 = AbstractC8392g0.m17497d(AbstractC9365d.f38454i, c9663o);
                long jM17497d7 = AbstractC8392g0.m17497d(AbstractC9365d.f38450e, c9663o);
                long jM17497d8 = AbstractC8392g0.m17497d(AbstractC9365d.f38452g, c9663o);
                float f17 = AbstractC8364a.f35416a;
                C12254k c12254k6 = new C12254k();
                interfaceC4519l2 = C4516i.f22167a;
                i15 = i14 & (-2143289345);
                c12254k2 = c12254k6;
                f12 = f17;
                j15 = jM17497d8;
                interfaceC7052h1 = interfaceC7052h0M17524a2;
                j16 = jM17497d5;
                j17 = jM17497d6;
                j18 = jM17497d7;
            } else {
                if (i17 != 0) {
                    function5 = null;
                }
                float f18 = AbstractC8364a.f35416a;
                InterfaceC7052h0 interfaceC7052h0M17524a3 = AbstractC8445t1.m17524a(AbstractC9365d.f38449d, c9663o);
                long jM17497d9 = AbstractC8392g0.m17497d(AbstractC9365d.f38448c, c9663o);
                long jM17497d10 = AbstractC8392g0.m17497d(AbstractC9365d.f38454i, c9663o);
                long jM17497d11 = AbstractC8392g0.m17497d(AbstractC9365d.f38450e, c9663o);
                long jM17497d12 = AbstractC8392g0.m17497d(AbstractC9365d.f38452g, c9663o);
                float f19 = AbstractC8364a.f35416a;
                C12254k c12254k7 = new C12254k();
                interfaceC4519l2 = C4516i.f22167a;
                i15 = i14 & (-2143289345);
                c12254k2 = c12254k7;
                f12 = f19;
                j15 = jM17497d12;
                interfaceC7052h1 = interfaceC7052h0M17524a3;
                j16 = jM17497d9;
                j17 = jM17497d10;
                j18 = jM17497d11;
            }
            c9663o.m18872q();
            Function0 function8 = function1;
            InterfaceC4519l interfaceC4519l5 = interfaceC4519l2;
            C12254k c12254k8 = c12254k2;
            AbstractC8399i.m17503c(function8, c0972b, interfaceC4519l5, function5, function3, function4, interfaceC7052h1, j16, j17, j18, j15, f12, c12254k8, c9663o, i15 & 2147483646, 3456);
            function6 = function5;
            c12254k3 = c12254k8;
            interfaceC4519l3 = interfaceC4519l5;
            f13 = f12;
            j19 = j15;
            j21 = j18;
            j22 = j17;
            j23 = j16;
            interfaceC7052h2 = interfaceC7052h1;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) != 0) {
                if (i17 != 0) {
                    function5 = null;
                }
                float f110 = AbstractC8364a.f35416a;
                InterfaceC7052h0 interfaceC7052h0M17524a4 = AbstractC8445t1.m17524a(AbstractC9365d.f38449d, c9663o);
                long jM17497d13 = AbstractC8392g0.m17497d(AbstractC9365d.f38448c, c9663o);
                long jM17497d14 = AbstractC8392g0.m17497d(AbstractC9365d.f38454i, c9663o);
                long jM17497d15 = AbstractC8392g0.m17497d(AbstractC9365d.f38450e, c9663o);
                long jM17497d16 = AbstractC8392g0.m17497d(AbstractC9365d.f38452g, c9663o);
                float f111 = AbstractC8364a.f35416a;
                C12254k c12254k9 = new C12254k();
                interfaceC4519l2 = C4516i.f22167a;
                i15 = i14 & (-2143289345);
                c12254k2 = c12254k9;
                f12 = f111;
                j15 = jM17497d16;
                interfaceC7052h1 = interfaceC7052h0M17524a4;
                j16 = jM17497d13;
                j17 = jM17497d14;
                j18 = jM17497d15;
            } else {
                if (i17 != 0) {
                    function5 = null;
                }
                float f112 = AbstractC8364a.f35416a;
                InterfaceC7052h0 interfaceC7052h0M17524a5 = AbstractC8445t1.m17524a(AbstractC9365d.f38449d, c9663o);
                long jM17497d17 = AbstractC8392g0.m17497d(AbstractC9365d.f38448c, c9663o);
                long jM17497d18 = AbstractC8392g0.m17497d(AbstractC9365d.f38454i, c9663o);
                long jM17497d19 = AbstractC8392g0.m17497d(AbstractC9365d.f38450e, c9663o);
                long jM17497d110 = AbstractC8392g0.m17497d(AbstractC9365d.f38452g, c9663o);
                float f113 = AbstractC8364a.f35416a;
                C12254k c12254k10 = new C12254k();
                interfaceC4519l2 = C4516i.f22167a;
                i15 = i14 & (-2143289345);
                c12254k2 = c12254k10;
                f12 = f113;
                j15 = jM17497d110;
                interfaceC7052h1 = interfaceC7052h0M17524a5;
                j16 = jM17497d17;
                j17 = jM17497d18;
                j18 = jM17497d19;
            }
            c9663o.m18872q();
            Function0 function9 = function1;
            InterfaceC4519l interfaceC4519l6 = interfaceC4519l2;
            C12254k c12254k11 = c12254k2;
            AbstractC8399i.m17503c(function9, c0972b, interfaceC4519l6, function5, function3, function4, interfaceC7052h1, j16, j17, j18, j15, f12, c12254k11, c9663o, i15 & 2147483646, 3456);
            function6 = function5;
            c12254k3 = c12254k11;
            interfaceC4519l3 = interfaceC4519l6;
            f13 = f12;
            j19 = j15;
            j21 = j18;
            j22 = j17;
            j23 = j16;
            interfaceC7052h2 = interfaceC7052h1;
        }
        c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8395h(function0, c0972b, interfaceC4519l3, function6, function3, function4, interfaceC7052h2, j23, j22, j21, j19, f13, c12254k3, i11, i12, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX INFO: renamed from: b */
    public static final void m17531b(Function0 function0, InterfaceC4519l interfaceC4519l, boolean z9, InterfaceC7052h0 interfaceC7052h0, C8431q c8431q, C8451v c8451v, C4970m0 c4970m0, Function3 function3, C9663o c9663o, int i11) throws Throwable {
        int i12;
        float f11;
        boolean z11;
        C1291n c1291n;
        ?? r1;
        c9663o.m18844R(650121315);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(function0) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18861f(interfaceC4519l) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18862g(z9) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18861f(interfaceC7052h0) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c9663o.m18861f(c8431q) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i12 |= c9663o.m18861f(c8451v) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c9663o.m18861f(null) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c9663o.m18861f(c4970m0) ? 8388608 : OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c9663o.m18861f(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i12 |= c9663o.m18863h(function3) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456;
        }
        if ((306783379 & i12) == 306783378 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            c9663o.m18840N();
            if ((i11 & 1) != 0 && !c9663o.m18878w()) {
                c9663o.m18838L();
            }
            c9663o.m18872q();
            c9663o.m18843Q(-239156623);
            Object objM18834G = c9663o.m18834G();
            Object obj = C9654l.f39858a;
            if (objM18834G == obj) {
                objM18834G = new C4462i();
                c9663o.m18852Z(objM18834G);
            }
            C4462i c4462i = (C4462i) objM18834G;
            c9663o.m18871p(false);
            long j11 = z9 ? c8431q.f35771a : c8431q.f35773c;
            long j12 = z9 ? c8431q.f35772b : c8431q.f35774d;
            c9663o.m18843Q(-239150048);
            if (c8451v == null) {
                c4462i = c4462i;
                j12 = j12;
                r1 = 0;
                c1291n = null;
            } else {
                int i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14);
                Object objM18834G2 = c9663o.m18834G();
                if (objM18834G2 == obj) {
                    objM18834G2 = new C3714t();
                    c9663o.m18852Z(objM18834G2);
                }
                C3714t c3714t = (C3714t) objM18834G2;
                boolean zM18861f = c9663o.m18861f(c4462i);
                Object objM18834G3 = c9663o.m18834G();
                if (zM18861f || objM18834G3 == obj) {
                    objM18834G3 = new C8443t(c4462i, c3714t, null, 0);
                    c9663o.m18852Z(objM18834G3);
                }
                C9629d.m18763d(c4462i, (Function2) objM18834G3, c9663o);
                InterfaceC4461h interfaceC4461h = (InterfaceC4461h) AbstractC7332o.m15730R(c3714t);
                if (!z9) {
                    f11 = c8451v.f35857e;
                } else if (interfaceC4461h instanceof C4464k) {
                    f11 = c8451v.f35854b;
                } else if (interfaceC4461h instanceof C4459f) {
                    f11 = c8451v.f35856d;
                } else {
                    f11 = interfaceC4461h instanceof C4457d ? c8451v.f35855c : c8451v.f35853a;
                }
                Object objM18834G4 = c9663o.m18834G();
                if (objM18834G4 == obj) {
                    objM18834G4 = new C1271d(new C10644e(f11), AbstractC1306u0.f5399c, null, 12);
                    c9663o.m18852Z(objM18834G4);
                }
                C1271d c1271d = (C1271d) objM18834G4;
                C10644e c10644e = new C10644e(f11);
                boolean zM18863h = c9663o.m18863h(c1271d) | c9663o.m18857c(f11) | ((((i13 & 14) ^ 6) > 4 && c9663o.m18862g(z9)) || (i13 & 6) == 4) | ((((i13 & 896) ^ 384) > 256 && c9663o.m18861f(c8451v)) || (i13 & 384) == 256) | c9663o.m18863h(interfaceC4461h);
                Object objM18834G5 = c9663o.m18834G();
                if (zM18863h || objM18834G5 == obj) {
                    float f12 = f11;
                    z11 = false;
                    C8447u c8447u = new C8447u(c1271d, f12, z9, c8451v, interfaceC4461h, null);
                    c9663o.m18852Z(c8447u);
                    objM18834G5 = c8447u;
                } else {
                    z11 = false;
                }
                C9629d.m18763d(c10644e, (Function2) objM18834G5, c9663o);
                c1291n = c1271d.f5271c;
                r1 = z11;
            }
            c9663o.m18871p(r1);
            float f13 = c1291n != null ? ((C10644e) c1291n.f5333b.getValue()).f42520a : (float) r1;
            InterfaceC4519l interfaceC4519lM13123a = AbstractC5613j.m13123a(interfaceC4519l, C8455w.f35873c);
            C0972b c0972bM2520b = AbstractC0977g.m2520b(956488494, new C8459x(j12, c4970m0, function3), c9663o);
            C9687w c9687w = AbstractC8434q2.f35782a;
            float f14 = ((C10644e) c9663o.m18866k(c9687w)).f42520a + ((float) r1);
            C9629d.m18761b(new C9638f1[]{AbstractC8416m0.f35693a.mo18739a(new C7064p(j12)), c9687w.mo18739a(new C10644e(f14))}, AbstractC0977g.m2520b(1279702876, new C8426o2(interfaceC4519lM13123a, interfaceC7052h0, j11, f14, c4462i, z9, function0, f13, c0972bM2520b), c9663o), c9663o, 56);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8463y(function0, interfaceC4519l, z9, interfaceC7052h0, c8431q, c8451v, c4970m0, function3, i11, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17532c(InterfaceC4519l interfaceC4519l, InterfaceC7052h0 interfaceC7052h0, C8365a0 c8365a0, C8370b0 c8370b0, C0972b c0972b, C9663o c9663o, int i11) throws Throwable {
        InterfaceC7052h0 interfaceC7052h0M17524a;
        C0972b c0972b2;
        InterfaceC7052h0 interfaceC7052h1;
        c9663o.m18844R(1179621553);
        if (((i11 | 16 | (c9663o.m18861f(c8365a0) ? 256 : 128) | (c9663o.m18861f(c8370b0) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA) | 24576) & 74899) == 74898 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC7052h1 = interfaceC7052h0;
            c0972b2 = c0972b;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                interfaceC7052h0M17524a = AbstractC8445t1.m17524a(AbstractC9370i.f38475c, c9663o);
            } else {
                c9663o.m18838L();
                interfaceC7052h0M17524a = interfaceC7052h0;
            }
            c9663o.m18872q();
            long j11 = c8365a0.f35417a;
            long j12 = c8365a0.f35418b;
            float f11 = c8370b0.f35452a;
            c9663o.m18843Q(-1763481333);
            c9663o.m18843Q(-734838460);
            Object objM18834G = c9663o.m18834G();
            if (objM18834G == C9654l.f39858a) {
                objM18834G = C9629d.m18748F(new C10644e(f11), C9664o0.f39924f);
                c9663o.m18852Z(objM18834G);
            }
            c9663o.m18871p(false);
            c9663o.m18871p(false);
            float f12 = ((C10644e) ((InterfaceC9679t0) objM18834G).getValue()).f42520a;
            c0972b2 = c0972b;
            AbstractC8434q2.m17520a(interfaceC4519l, interfaceC7052h0M17524a, j11, j12, 0.0f, f12, AbstractC0977g.m2520b(664103990, new C5565k0(c0972b2), c9663o), c9663o, 14155782, 16);
            interfaceC7052h1 = interfaceC7052h0M17524a;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8375c0(interfaceC4519l, interfaceC7052h1, c8365a0, c8370b0, c0972b2, i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m17533d(Function0 function0, InterfaceC4519l interfaceC4519l, boolean z9, InterfaceC7052h0 interfaceC7052h0, C8431q c8431q, C8451v c8451v, C4970m0 c4970m0, Function3 function3, C9663o c9663o, int i11) {
        Function0 function1;
        int i12;
        C8431q c8431q2;
        int i13;
        InterfaceC4519l interfaceC4519l2;
        C4970m0 c4970m1;
        InterfaceC7052h0 interfaceC7052h1;
        boolean z11;
        C8451v c8451v2;
        C8431q c8431q3;
        C8451v c8451v3;
        C4970m0 c4970m2;
        InterfaceC7052h0 interfaceC7052h2;
        C8431q c8431q4;
        InterfaceC4519l interfaceC4519l3;
        boolean z12;
        c9663o.m18844R(1466887385);
        if ((i11 & 6) == 0) {
            function1 = function0;
            i12 = i11 | (c9663o.m18863h(function1) ? 4 : 2);
        } else {
            function1 = function0;
            i12 = i11;
        }
        int i14 = i12 | 114894256;
        if ((306783379 & i14) == 306783378 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            z12 = z9;
            interfaceC7052h2 = interfaceC7052h0;
            c8431q4 = c8431q;
            c8451v3 = c8451v;
            c4970m2 = c4970m0;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                C4970m0 c4970m3 = AbstractC8435r.f35783a;
                InterfaceC7052h0 interfaceC7052h0M17524a = AbstractC8445t1.m17524a(AbstractC9367f.f38458c, c9663o);
                ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
                C8431q c8431q5 = colorScheme.f1347K;
                if (c8431q5 == null) {
                    c8431q2 = new C8431q(AbstractC8392g0.m17496c(colorScheme, AbstractC9367f.f38456a), AbstractC8392g0.m17496c(colorScheme, AbstractC9367f.f38466k), C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9367f.f38459d), AbstractC9367f.f38461f), C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9367f.f38462g), AbstractC9367f.f38463h));
                    colorScheme.f1347K = c8431q2;
                } else {
                    c8431q2 = c8431q5;
                }
                C8451v c8451v4 = new C8451v(AbstractC9367f.f38457b, AbstractC9367f.f38467l, AbstractC9367f.f38464i, AbstractC9367f.f38465j, AbstractC9367f.f38460e);
                C4970m0 c4970m4 = AbstractC8435r.f35783a;
                i13 = i14 & (-523265);
                interfaceC4519l2 = C4516i.f22167a;
                c4970m1 = c4970m4;
                interfaceC7052h1 = interfaceC7052h0M17524a;
                z11 = true;
                c8451v2 = c8451v4;
                c8431q3 = c8431q2;
            } else {
                c9663o.m18838L();
                z11 = z9;
                interfaceC7052h1 = interfaceC7052h0;
                c8431q3 = c8431q;
                c8451v2 = c8451v;
                c4970m1 = c4970m0;
                i13 = i14 & (-523265);
                interfaceC4519l2 = interfaceC4519l;
            }
            c9663o.m18872q();
            m17531b(function1, interfaceC4519l2, z11, interfaceC7052h1, c8431q3, c8451v2, c4970m1, function3, c9663o, 2147483646 & i13);
            c8451v3 = c8451v2;
            c4970m2 = c4970m1;
            interfaceC7052h2 = interfaceC7052h1;
            c8431q4 = c8431q3;
            interfaceC4519l3 = interfaceC4519l2;
            z12 = z11;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8463y(function0, interfaceC4519l3, z12, interfaceC7052h2, c8431q4, c8451v3, c4970m2, function3, i11, 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m17534e(InterfaceC4519l interfaceC4519l, float f11, long j11, C9663o c9663o, int i11, int i12) throws Throwable {
        int i13;
        c9663o.m18844R(75144485);
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 = i11 | 48;
        } else if ((i11 & 48) == 0) {
            i13 = (c9663o.m18857c(f11) ? 32 : 16) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 384) == 0) {
            i13 |= c9663o.m18860e(j11) ? 256 : 128;
        }
        if ((i13 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            c9663o.m18840N();
            if ((i11 & 1) != 0 && !c9663o.m18878w()) {
                c9663o.m18838L();
            } else if (i14 != 0) {
                f11 = AbstractC8428p0.f35758a;
            }
            c9663o.m18872q();
            InterfaceC4519l interfaceC4519lM754b = AbstractC0290c.m754b(interfaceC4519l.mo11932d(AbstractC0290c.f1289a), f11);
            boolean z9 = true;
            boolean z11 = (i13 & 112) == 32;
            if ((((i13 & 896) ^ 384) <= 256 || !c9663o.m18860e(j11)) && (i13 & 384) != 256) {
                z9 = false;
            }
            boolean z12 = z11 | z9;
            Object objM18834G = c9663o.m18834G();
            if (z12 || objM18834G == C9654l.f39858a) {
                objM18834G = new C8432q0(j11, f11);
                c9663o.m18852Z(objM18834G);
            }
            AbstractC10084c6.m19334a(interfaceC4519lM754b, (Function1) objM18834G, c9663o, 0);
        }
        float f12 = f11;
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8436r0(interfaceC4519l, f12, j11, i11, i12);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m17535f(Function0 function0, InterfaceC4519l interfaceC4519l, boolean z9, InterfaceC7052h0 interfaceC7052h0, C8431q c8431q, C4970m0 c4970m0, Function3 function3, C9663o c9663o, int i11) throws Throwable {
        Function0 function1;
        int i12;
        C8431q c8431q2;
        int i13;
        InterfaceC4519l interfaceC4519l2;
        C4970m0 c4970m1;
        InterfaceC7052h0 interfaceC7052h1;
        boolean z11;
        C8431q c8431q3;
        InterfaceC7052h0 interfaceC7052h2;
        C4970m0 c4970m2;
        InterfaceC4519l interfaceC4519l3;
        C8431q c8431q4;
        boolean z12;
        c9663o.m18844R(-2106428362);
        if ((i11 & 6) == 0) {
            function1 = function0;
            i12 = i11 | (c9663o.m18863h(function1) ? 4 : 2);
        } else {
            function1 = function0;
            i12 = i11;
        }
        int i14 = i12 | 115025328;
        if ((306783379 & i14) == 306783378 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            z12 = z9;
            interfaceC7052h2 = interfaceC7052h0;
            c8431q4 = c8431q;
            c4970m2 = c4970m0;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                C4970m0 c4970m3 = AbstractC8435r.f35783a;
                InterfaceC7052h0 interfaceC7052h0M17524a = AbstractC8445t1.m17524a(AbstractC9378q.f38588a, c9663o);
                ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
                C8431q c8431q5 = colorScheme.f1348L;
                if (c8431q5 == null) {
                    long j11 = C7064p.f30209f;
                    c8431q2 = new C8431q(j11, AbstractC8392g0.m17496c(colorScheme, AbstractC9378q.f38590c), j11, C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, AbstractC9378q.f38589b), 0.38f));
                    colorScheme.f1348L = c8431q2;
                } else {
                    c8431q2 = c8431q5;
                }
                C4970m0 c4970m4 = AbstractC8435r.f35784b;
                i13 = i14 & (-64513);
                interfaceC4519l2 = C4516i.f22167a;
                c4970m1 = c4970m4;
                interfaceC7052h1 = interfaceC7052h0M17524a;
                z11 = true;
                c8431q3 = c8431q2;
            } else {
                c9663o.m18838L();
                z11 = z9;
                interfaceC7052h1 = interfaceC7052h0;
                c8431q3 = c8431q;
                c4970m1 = c4970m0;
                i13 = i14 & (-64513);
                interfaceC4519l2 = interfaceC4519l;
            }
            c9663o.m18872q();
            m17531b(function1, interfaceC4519l2, z11, interfaceC7052h1, c8431q3, null, c4970m1, function3, c9663o, i13 & 2147483646);
            interfaceC7052h2 = interfaceC7052h1;
            c4970m2 = c4970m1;
            interfaceC4519l3 = interfaceC4519l2;
            c8431q4 = c8431q3;
            z12 = z11;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8467z(function0, interfaceC4519l3, z12, interfaceC7052h2, c8431q4, c4970m2, function3, i11, 0);
        }
    }
}
