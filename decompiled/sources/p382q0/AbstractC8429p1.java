package p382q0;

import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.material3.ColorScheme;
import androidx.compose.p017ui.layout.AbstractC0302a;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p024b1.AbstractC0977g;
import p024b1.C0971a;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p079d0.C3663p;
import p134f0.C4462i;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4511d;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4961i;
import p163g0.AbstractC4969m;
import p163g0.AbstractC4978q0;
import p163g0.C4949d;
import p163g0.C4955f;
import p163g0.C4982s0;
import p163g0.EnumC4958g0;
import p208i2.AbstractC5613j;
import p254k0.C6248a;
import p292lp.C6803g0;
import p299m1.C7056j0;
import p299m1.C7064p;
import p299m1.InterfaceC7052h0;
import p437s0.AbstractC9371j;
import p437s0.EnumC9364c;
import p450t0.AbstractC9635e1;
import p450t0.C9629d;
import p450t0.C9638f1;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9691x0;
import p450t0.InterfaceC9631d1;
import p494v2.C10644e;

/* JADX INFO: renamed from: q0.p1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8429p1 {

    /* JADX INFO: renamed from: a */
    public static final float f35759a = 8;

    /* JADX INFO: renamed from: a */
    public static final void m17517a(C8449u1 c8449u1, boolean z9, Function0 function0, InterfaceC7052h0 interfaceC7052h0, InterfaceC4519l interfaceC4519l, boolean z11, C8401i1 c8401i1, C3663p c3663p, Function2 function2, C0972b c0972b, C9663o c9663o, int i11) {
        int i12;
        long j11;
        InterfaceC4519l interfaceC4519l2;
        C8401i1 c8401i2;
        C3663p c3663p2;
        boolean z12;
        int i13;
        long j12;
        long j13;
        C3663p c3663p3;
        boolean z13;
        C8401i1 c8401i3;
        InterfaceC4519l interfaceC4519l3;
        c9663o.m18844R(-1016574361);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18861f(c8449u1) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18862g(z9) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18863h(function0) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18861f(interfaceC7052h0) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        int i14 = 221184 | i12;
        if ((1572864 & i11) == 0) {
            i14 = 745472 | i12;
        }
        if ((12582912 & i11) == 0) {
            i14 |= OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        }
        int i15 = 100663296 | i14;
        if ((805306368 & i11) == 0) {
            i15 |= c9663o.m18863h(function2) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456;
        }
        if ((i15 & 306783379) == 306783378 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            z13 = z11;
            c8401i3 = c8401i1;
            c3663p3 = c3663p;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                float f11 = C8409k1.f35654a;
                ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
                C8401i1 c8401i4 = colorScheme.f1352P;
                if (c8401i4 == null) {
                    EnumC9364c enumC9364c = AbstractC9371j.f38488f;
                    long jM17496c = AbstractC8392g0.m17496c(colorScheme, enumC9364c);
                    long jM17496c2 = AbstractC8392g0.m17496c(colorScheme, AbstractC9371j.f38489g);
                    EnumC9364c enumC9364c2 = AbstractC9371j.f38486d;
                    long jM17496c3 = AbstractC8392g0.m17496c(colorScheme, enumC9364c2);
                    long j14 = colorScheme.f1370p;
                    long jM17496c4 = AbstractC8392g0.m17496c(colorScheme, AbstractC9371j.f38491i);
                    long jM17496c5 = AbstractC8392g0.m17496c(colorScheme, enumC9364c2);
                    long jM17496c6 = AbstractC8392g0.m17496c(colorScheme, enumC9364c);
                    EnumC9364c enumC9364c3 = AbstractC9371j.f38484b;
                    C8401i1 c8401i5 = new C8401i1(jM17496c, jM17496c2, jM17496c3, j14, jM17496c4, jM17496c5, jM17496c6, C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, enumC9364c3), 0.38f), C7064p.m15306b(AbstractC8392g0.m17496c(colorScheme, enumC9364c2), 0.12f), colorScheme.f1370p, AbstractC8392g0.m17496c(colorScheme, enumC9364c3), AbstractC8392g0.m17496c(colorScheme, enumC9364c2));
                    colorScheme.f1352P = c8401i5;
                    c8401i4 = c8401i5;
                }
                if (z9) {
                    j11 = c8401i4.f35625c;
                } else {
                    j11 = !z9 ? c8401i4.f35628f : c8401i4.f35634l;
                }
                C3663p c3663p4 = new C3663p(C8409k1.f35654a, new C7056j0(j11));
                interfaceC4519l2 = C4516i.f22167a;
                c8401i2 = c8401i4;
                c3663p2 = c3663p4;
                z12 = true;
            } else {
                c9663o.m18838L();
                interfaceC4519l2 = interfaceC4519l;
                z12 = z11;
                c8401i2 = c8401i1;
                c3663p2 = c3663p;
            }
            c9663o.m18872q();
            c9663o.m18843Q(1788214045);
            Object objM18834G = c9663o.m18834G();
            Object obj = C9654l.f39858a;
            if (objM18834G == obj) {
                objM18834G = new C4462i();
                c9663o.m18852Z(objM18834G);
            }
            C4462i c4462i = (C4462i) objM18834G;
            c9663o.m18871p(false);
            c8401i2.getClass();
            if (z12 && z9) {
                i13 = 0;
                j12 = c8401i2.f35623a;
            } else {
                i13 = 0;
                if (!z12 || z9) {
                    j12 = (z12 || !z9) ? c8401i2.f35632j : c8401i2.f35629g;
                } else {
                    j12 = c8401i2.f35626d;
                }
            }
            if (z12 && z9) {
                j13 = c8401i2.f35624b;
            } else if (!z12 || z9) {
                j13 = (z12 || !z9) ? c8401i2.f35633k : c8401i2.f35630h;
            } else {
                j13 = c8401i2.f35627e;
            }
            Object objM18834G2 = c9663o.m18834G();
            if (objM18834G2 == obj) {
                objM18834G2 = C9629d.m18747E(i13);
                c9663o.m18852Z(objM18834G2);
            }
            C9691x0 c9691x0 = (C9691x0) objM18834G2;
            boolean zM18861f = c9663o.m18861f(c4462i);
            C8401i1 c8401i6 = c8401i2;
            Object objM18834G3 = c9663o.m18834G();
            if (zM18861f || objM18834G3 == obj) {
                objM18834G3 = new C6803g0(c4462i, c9691x0, null, 6);
                c9663o.m18852Z(objM18834G3);
            }
            C9629d.m18763d(c4462i, (Function2) objM18834G3, c9663o);
            c8449u1.getClass();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
            }
            InterfaceC4519l interfaceC4519lM13123a = AbstractC5613j.m13123a(AbstractC0290c.m753a(AbstractC0302a.m784b(interfaceC4519l2.mo11932d(new LayoutWeightElement(1.0f, true)), new C8425o1(c9691x0, z9)), AbstractC8435r.f35785c, AbstractC8435r.f35786d), C8455w.f35874d);
            C0972b c0972bM2520b = AbstractC0977g.m2520b(383378045, new C8387f(function2, c0972b, 2), c9663o);
            float f12 = i13;
            AbstractC9635e1 abstractC9635e1 = AbstractC8434q2.f35782a;
            InterfaceC4519l interfaceC4519l4 = interfaceC4519l2;
            float f13 = ((C10644e) c9663o.m18866k(abstractC9635e1)).f42520a + f12;
            C3663p c3663p5 = c3663p2;
            C9629d.m18761b(new C9638f1[]{AbstractC8416m0.f35693a.mo18739a(new C7064p(j13)), abstractC9635e1.mo18739a(new C10644e(f13))}, AbstractC0977g.m2520b(-1164547968, new C8430p2(interfaceC4519lM13123a, interfaceC7052h0, j12, f13, c3663p5, z9, c4462i, z12, function0, f12, c0972bM2520b), c9663o), c9663o, 56);
            c3663p3 = c3663p5;
            z13 = z12;
            c8401i3 = c8401i6;
            interfaceC4519l3 = interfaceC4519l4;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8413l1(c8449u1, z9, function0, interfaceC7052h0, interfaceC4519l3, z13, c8401i3, c3663p3, function2, c0972b, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17518b(InterfaceC4519l interfaceC4519l, float f11, C0972b c0972b, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(-1520863498);
        if (((i11 | 48) & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            f11 = C8409k1.f35654a;
            InterfaceC4519l interfaceC4519lM752j = AbstractC0289b.m752j(AbstractC0290c.m753a(AbstractC5613j.m13123a(interfaceC4519l, C6248a.f27690b), Float.NaN, AbstractC9371j.f38483a), EnumC4958g0.Min);
            C4949d c4949d = AbstractC4961i.f23486a;
            C4982s0 c4982s0M12409a = AbstractC4978q0.m12409a(new C4955f(-f11), c9663o, 48);
            int i12 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM752j, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(c4982s0M12409a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            Object objM18834G = c9663o.m18834G();
            if (objM18834G == C9654l.f39858a) {
                objM18834G = new C8449u1();
                c9663o.m18852Z(objM18834G);
            }
            c0972b.invoke((C8449u1) objM18834G, c9663o, 54);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8417m1(interfaceC4519l, f11, c0972b, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17519c(Function2 function2, C0972b c0972b, C9663o c9663o, int i11) {
        int i12;
        c9663o.m18844R(1464121570);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(function2) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            C4511d c4511d = C4508a.f22155e;
            InterfaceC4519l interfaceC4519lM746d = AbstractC0289b.m746d(C4516i.f22167a, AbstractC8435r.f35784b);
            InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(c4511d, false);
            int i13 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lM746d, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i13))) {
                AbstractC0073a.m173y(i13, c9663o, i13, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            AbstractC8454v2.m17527a(AbstractC8378c3.m17491a(AbstractC9371j.f38485c, c9663o), AbstractC0977g.m2520b(1420592651, new C8387f(function2, c0972b, 3), c9663o), c9663o, 48);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0971a((Object) function2, c0972b, i11, 1);
        }
    }
}
