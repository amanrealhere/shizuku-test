package p382q0;

import androidx.compose.foundation.AbstractC0284c;
import androidx.compose.foundation.layout.AbstractC0290c;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.p017ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p017ui.layout.AbstractC0302a;
import androidx.compose.p017ui.semantics.AppendedSemanticsElement;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p079d0.C3627a1;
import p081d2.AbstractC3740e1;
import p108e0.AbstractC4103d0;
import p108e0.EnumC4118i0;
import p134f0.C4462i;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4511d;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4969m;
import p200hv.C5475d;
import p200hv.C5478g;
import p200hv.C5479h;
import p208i2.AbstractC5613j;
import p254k0.C6249b;
import p292lp.C6803g0;
import p355os.C7970a;
import p412r0.AbstractC8813c;
import p437s0.AbstractC9376o;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.InterfaceC9631d1;
import p494v2.EnumC10649j;
import p517w1.AbstractC10913r;
import p517w1.C10902g;
import p578y9.AbstractC12667uc;

/* JADX INFO: renamed from: q0.k2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8410k2 {

    /* JADX INFO: renamed from: a */
    public static final float f35656a = AbstractC9376o.f38563k;

    /* JADX INFO: renamed from: b */
    public static final float f35657b;

    /* JADX INFO: renamed from: c */
    public static final long f35658c;

    /* JADX INFO: renamed from: d */
    public static final float f35659d;

    /* JADX INFO: renamed from: e */
    public static final float f35660e;

    static {
        float f11 = AbstractC9376o.f38561i;
        f35657b = f11;
        f35658c = (((long) Float.floatToRawIntBits(AbstractC9376o.f38559g)) & SeslTokenColorPrimitives.basic_token_gray_white) | (Float.floatToRawIntBits(f11) << 32);
        f35659d = AbstractC9376o.f38553a;
        f35660e = 2;
    }

    /* JADX INFO: renamed from: a */
    public static final void m17506a(float f11, Function1 function1, InterfaceC4519l interfaceC4519l, boolean z9, C5475d c5475d, C8453v1 c8453v1, C4462i c4462i, C9663o c9663o, int i11) throws Throwable {
        int i12;
        InterfaceC4519l interfaceC4519l2;
        C8453v1 c8453v2;
        C4462i c4462i2;
        boolean z11;
        C8453v1 c8453v3;
        C4462i c4462i3;
        InterfaceC4519l interfaceC4519l3;
        boolean z12;
        c9663o.m18844R(-202044027);
        int i13 = i11 | (c9663o.m18857c(f11) ? 4 : 2) | (c9663o.m18863h(function1) ? 32 : 16) | 3456 | (c9663o.m18861f(c5475d) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING) | 106627072;
        if ((38347923 & i13) == 38347922 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            z12 = z9;
            c8453v3 = c8453v1;
            c4462i3 = c4462i;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                C8372b2 c8372b2 = C8372b2.f35460a;
                C8453v1 c8453v1M17487c = C8372b2.m17487c(c9663o);
                i12 = i13 & (-29360129);
                Object objM18834G = c9663o.m18834G();
                if (objM18834G == C9654l.f39858a) {
                    objM18834G = new C4462i();
                    c9663o.m18852Z(objM18834G);
                }
                interfaceC4519l2 = C4516i.f22167a;
                c8453v2 = c8453v1M17487c;
                c4462i2 = (C4462i) objM18834G;
                z11 = true;
            } else {
                c9663o.m18838L();
                i12 = i13 & (-29360129);
                interfaceC4519l2 = interfaceC4519l;
                z11 = z9;
                c8453v2 = c8453v1;
                c4462i2 = c4462i;
            }
            c9663o.m18872q();
            m17507b(f11, function1, interfaceC4519l2, z11, c8453v2, c4462i2, AbstractC0977g.m2520b(308249025, new C6249b(c4462i2, c8453v2, z11), c9663o), AbstractC0977g.m2520b(-1843234110, new C8425o1(c8453v2, z11), c9663o), c5475d, c9663o, (i12 & 14) | 905969664 | (i12 & 112) | 14183808, (i12 >> 12) & 14);
            c8453v3 = c8453v2;
            c4462i3 = c4462i2;
            interfaceC4519l3 = interfaceC4519l2;
            z12 = z11;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8377c2(f11, function1, interfaceC4519l3, z12, c5475d, c8453v3, c4462i3, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17507b(float f11, Function1 function1, InterfaceC4519l interfaceC4519l, boolean z9, C8453v1 c8453v1, C4462i c4462i, C0972b c0972b, C0972b c0972b2, C5475d c5475d, C9663o c9663o, int i11, int i12) throws Throwable {
        int i13;
        C8453v1 c8453v2;
        C0972b c0972b3;
        int i14;
        c9663o.m18844R(1191170377);
        if ((i11 & 6) == 0) {
            i13 = (c9663o.m18857c(f11) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c9663o.m18863h(function1) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c9663o.m18861f(interfaceC4519l) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c9663o.m18862g(z9) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c9663o.m18863h(null) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            c8453v2 = c8453v1;
            i13 |= c9663o.m18861f(c8453v2) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        } else {
            c8453v2 = c8453v1;
        }
        if ((1572864 & i11) == 0) {
            i13 |= c9663o.m18861f(c4462i) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((12582912 & i11) == 0) {
            i13 |= c9663o.m18859d(0) ? 8388608 : OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        }
        if ((100663296 & i11) == 0) {
            i13 |= c9663o.m18863h(c0972b) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            c0972b3 = c0972b2;
            i13 |= c9663o.m18863h(c0972b3) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456;
        } else {
            c0972b3 = c0972b2;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (c9663o.m18861f(c5475d) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i13 & 306783379) == 306783378 && (i14 & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            c9663o.m18840N();
            if ((i11 & 1) != 0 && !c9663o.m18878w()) {
                c9663o.m18838L();
            }
            c9663o.m18872q();
            boolean z11 = ((29360128 & i13) == 8388608) | ((((i14 & 14) ^ 6) > 4 && c9663o.m18861f(c5475d)) || (i14 & 6) == 4);
            Object objM18834G = c9663o.m18834G();
            if (z11 || objM18834G == C9654l.f39858a) {
                objM18834G = new C8418m2(f11, c5475d);
                c9663o.m18852Z(objM18834G);
            }
            C8418m2 c8418m2 = (C8418m2) objM18834G;
            c8418m2.getClass();
            c8418m2.f35699c = function1;
            c8418m2.m17513c(f11);
            int i15 = ((i13 >> 3) & 1008) | ((i13 >> 6) & 57344);
            int i16 = i13 >> 9;
            m17508c(c8418m2, interfaceC4519l, z9, null, c4462i, c0972b, c0972b3, c9663o, i15 | (458752 & i16) | (i16 & 3670016));
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8382d2(f11, function1, interfaceC4519l, z9, c8453v2, c4462i, c0972b, c0972b2, c5475d, i11, i12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17508c(C8418m2 c8418m2, InterfaceC4519l interfaceC4519l, boolean z9, C8453v1 c8453v1, C4462i c4462i, C0972b c0972b, C0972b c0972b2, C9663o c9663o, int i11) throws Throwable {
        int i12;
        int i13;
        C8453v1 c8453v1M17487c;
        C8453v1 c8453v2;
        c9663o.m18844R(-1303883986);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(c8418m2) ? 4 : 2) | i11;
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
            i12 |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c9663o.m18861f(c4462i) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c9663o.m18863h(c0972b2) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((599187 & i12) == 599186 && c9663o.m18879x()) {
            c9663o.m18838L();
            c8453v2 = c8453v1;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                C8372b2 c8372b2 = C8372b2.f35460a;
                i13 = i12 & (-7169);
                c8453v1M17487c = C8372b2.m17487c(c9663o);
            } else {
                c9663o.m18838L();
                i13 = i12 & (-7169);
                c8453v1M17487c = c8453v1;
            }
            c9663o.m18872q();
            int i14 = i13 >> 3;
            m17509d(interfaceC4519l, c8418m2, z9, c4462i, c0972b, c0972b2, c9663o, (i13 & 896) | (i14 & 14) | ((i13 << 3) & 112) | (i14 & 7168) | (57344 & i14) | (i14 & 458752));
            c8453v2 = c8453v1M17487c;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8467z(c8418m2, interfaceC4519l, z9, c8453v2, c4462i, c0972b, c0972b2, i11, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final void m17509d(InterfaceC4519l interfaceC4519l, C8418m2 c8418m2, boolean z9, C4462i c4462i, C0972b c0972b, C0972b c0972b2, C9663o c9663o, int i11) throws Throwable {
        int i12;
        InterfaceC4519l suspendPointerInputElement;
        boolean z11;
        c9663o.m18844R(1390990089);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18861f(interfaceC4519l) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18863h(c8418m2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18862g(z9) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18861f(c4462i) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i12 |= c9663o.m18863h(c0972b2) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        int i13 = i12;
        if ((74899 & i13) == 74898 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            c8418m2.f35702f = c9663o.m18866k(AbstractC3740e1.f20014l) == EnumC10649j.Rtl;
            Continuation continuation = null;
            if (z9) {
                C6803g0 c6803g0 = new C6803g0(c8418m2, continuation, 7);
                C10902g c10902g = AbstractC10913r.f43498a;
                suspendPointerInputElement = new SuspendPointerInputElement(c8418m2, c4462i, c6803g0, 4);
            } else {
                suspendPointerInputElement = C4516i.f22167a;
            }
            EnumC4118i0 enumC4118i0 = EnumC4118i0.Horizontal;
            InterfaceC4519l interfaceC4519l2 = suspendPointerInputElement;
            boolean z12 = c8418m2.f35702f;
            boolean zBooleanValue = ((Boolean) c8418m2.f35705i.getValue()).booleanValue();
            boolean zM18863h = c9663o.m18863h(c8418m2);
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (zM18863h || objM18834G == c9664o0) {
                objM18834G = new C8402i2(c8418m2, null);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC4519l interfaceC4519lM11544a = AbstractC4103d0.m11544a(c8418m2, enumC4118i0, z9, c4462i, zBooleanValue, (Function3) objM18834G, z12, 32);
            C9620a2 c9620a2 = AbstractC8440s0.f35815a;
            InterfaceC4519l interfaceC4519lMo11932d = AbstractC5613j.m13123a(AbstractC0290c.m758f(interfaceC4519l.mo11932d(MinimumInteractiveModifier.f1381a), f35657b, f35656a), new C7970a(z9, c8418m2)).mo11932d(AbstractC8813c.f36758b);
            float fM18963d = c8418m2.f35698b.m18963d();
            C5475d c5475d = c8418m2.f35697a;
            InterfaceC4519l interfaceC4519lMo11932d2 = AbstractC0284c.m738a(interfaceC4519lMo11932d.mo11932d(new AppendedSemanticsElement(new C3627a1(fM18963d, new C5475d(c5475d.f25220a, c5475d.f25221b)), true)), z9, c4462i).mo11932d(interfaceC4519l2).mo11932d(interfaceC4519lM11544a);
            boolean zM18863h2 = c9663o.m18863h(c8418m2);
            Object objM18834G2 = c9663o.m18834G();
            if (zM18863h2 || objM18834G2 == c9664o0) {
                objM18834G2 = new C8394g2(c8418m2);
                c9663o.m18852Z(objM18834G2);
            }
            InterfaceC0035i0 interfaceC0035i0 = (InterfaceC0035i0) objM18834G2;
            int i14 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lMo11932d2, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C1432h c1432h = C1438j.f5803f;
            C9629d.m18755M(interfaceC0035i0, c1432h, c9663o);
            C1432h c1432h2 = C1438j.f5802e;
            C9629d.m18755M(interfaceC9631d1M18868m, c1432h2, c9663o);
            C1432h c1432h3 = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i14))) {
                AbstractC0073a.m173y(i14, c9663o, i14, c1432h3);
            }
            C1432h c1432h4 = C1438j.f5801d;
            C9629d.m18755M(interfaceC4519lM11936c, c1432h4, c9663o);
            InterfaceC4519l interfaceC4519lM764l = AbstractC0290c.m764l(AbstractC0302a.m785c(EnumC8457w1.THUMB));
            boolean zM18863h3 = c9663o.m18863h(c8418m2);
            Object objM18834G3 = c9663o.m18834G();
            if (zM18863h3 || objM18834G3 == c9664o0) {
                z11 = false;
                objM18834G3 = new C8386e2(c8418m2, 0 == true ? 1 : 0);
                c9663o.m18852Z(objM18834G3);
            } else {
                z11 = false;
            }
            InterfaceC4519l interfaceC4519lM786d = AbstractC0302a.m786d(interfaceC4519lM764l, (Function1) objM18834G3);
            C4511d c4511d = C4508a.f22151a;
            InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(c4511d, z11);
            int i15 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(interfaceC4519lM786d, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m2, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i15))) {
                AbstractC0073a.m173y(i15, c9663o, i15, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c2, c1432h4, c9663o);
            int i16 = (i13 >> 3) & 14;
            c0972b.invoke(c8418m2, c9663o, Integer.valueOf(((i13 >> 9) & 112) | i16));
            c9663o.m18871p(true);
            InterfaceC4519l interfaceC4519lM785c = AbstractC0302a.m785c(EnumC8457w1.TRACK);
            InterfaceC0035i0 interfaceC0035i0M12398d2 = AbstractC4969m.m12398d(c4511d, false);
            int i17 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m3 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c3 = AbstractC4520m.m11936c(interfaceC4519lM785c, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d2, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m3, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i17))) {
                AbstractC0073a.m173y(i17, c9663o, i17, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c3, c1432h4, c9663o);
            c0972b2.invoke(c8418m2, c9663o, Integer.valueOf(i16 | ((i13 >> 12) & 112)));
            c9663o.m18871p(true);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8398h2(interfaceC4519l, c8418m2, z9, c4462i, c0972b, c0972b2, i11);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final float m17510e(float f11, float[] fArr, float f12, float f13) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f14 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f14);
            } else {
                float fAbs = Math.abs(AbstractC12667uc.m22182b(f12, f13, f14) - f11);
                C5478g it = new C5479h(1, length, 1).iterator();
                while (it.f25227c) {
                    float f15 = fArr[it.nextInt()];
                    float fAbs2 = Math.abs(AbstractC12667uc.m22182b(f12, f13, f15) - f11);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f14 = f15;
                        fAbs = fAbs2;
                    }
                }
                fValueOf = Float.valueOf(f14);
            }
        }
        return fValueOf != null ? AbstractC12667uc.m22182b(f12, f13, fValueOf.floatValue()) : f11;
    }
}
