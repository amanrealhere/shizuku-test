package p382q0;

import androidx.compose.foundation.layout.AbstractC0289b;
import androidx.compose.material3.ColorScheme;
import androidx.compose.p017ui.graphics.AbstractC0299a;
import androidx.compose.p017ui.layout.AbstractC0302a;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p003a2.C0056t;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p023b0.AbstractC0964h;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p040c0.AbstractC1273e;
import p040c0.AbstractC1315z;
import p040c0.C1307v;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p081d2.AbstractC3740e1;
import p135f1.AbstractC4520m;
import p135f1.C4508a;
import p135f1.C4511d;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.AbstractC4969m;
import p163g0.C4966k0;
import p163g0.InterfaceC4952e;
import p163g0.InterfaceC4957g;
import p163g0.InterfaceC4996z0;
import p256k2.C6286c0;
import p299m1.AbstractC7044d0;
import p299m1.C7064p;
import p312n1.C7442e;
import p312n1.C7450m;
import p412r0.AbstractC8814d;
import p437s0.AbstractC9381t;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9687w;
import p450t0.InterfaceC9631d1;
import p450t0.InterfaceC9698z1;
import p494v2.C10644e;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11291s0;
import p578y9.AbstractC12667uc;

/* JADX INFO: renamed from: q0.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8427p {

    /* JADX INFO: renamed from: a */
    public static final float f35756a;

    /* JADX INFO: renamed from: b */
    public static final float f35757b;

    static {
        new C1307v(0.8f, 0.0f, 0.8f, 0.15f);
        float f11 = 4;
        f35756a = f11;
        f35757b = 16 - f11;
    }

    /* JADX INFO: renamed from: a */
    public static final void m17514a(InterfaceC4519l interfaceC4519l, C0972b c0972b, C6286c0 c6286c0, Function2 function2, Function3 function3, float f11, InterfaceC4996z0 interfaceC4996z0, C8466y2 c8466y2, C9663o c9663o, int i11) throws Throwable {
        int i12;
        Function3 function4 = function3;
        c9663o.m18844R(-342194911);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18861f(interfaceC4519l) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18861f(c6286c0) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18862g(false) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c9663o.m18863h(function2) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i12 |= c9663o.m18863h(function4) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c9663o.m18857c(f11) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c9663o.m18861f(interfaceC4996z0) ? 8388608 : OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c9663o.m18861f(c8466y2) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            i12 |= c9663o.m18861f(null) ? 536870912 : 268435456;
        }
        if ((306783379 & i12) == 306783378 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            if (Float.isNaN(f11) || f11 == Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            float fMo118N = ((InterfaceC10641b) c9663o.m18866k(AbstractC3740e1.f20008f)).mo118N(f11);
            if (fMo118N < 0.0f) {
                fMo118N = 0.0f;
            }
            int i13 = i12 & 1879048192;
            boolean zM18857c = (i13 == 536870912) | c9663o.m18857c(fMo118N);
            float f12 = 0.0f;
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o0 = C9654l.f39858a;
            if (zM18857c || objM18834G == c9664o0) {
                objM18834G = new C8384e0(0, 12);
                c9663o.m18852Z(objM18834G);
            }
            C9629d.m18764e((Function0) objM18834G, c9663o);
            boolean z9 = i13 == 536870912;
            Object objM18834G2 = c9663o.m18834G();
            if (z9 || objM18834G2 == c9664o0) {
                objM18834G2 = C9629d.m18784y(new C8384e0(0, 13));
                c9663o.m18852Z(objM18834G2);
            }
            float fFloatValue = ((Number) ((InterfaceC9698z1) objM18834G2).getValue()).floatValue();
            long j11 = c8466y2.f35917a;
            long j12 = c8466y2.f35918b;
            float fMo2584a = AbstractC1315z.f5425b.mo2584a(fFloatValue);
            C7450m c7450m = C7442e.f31161t;
            long jM15305a = C7064p.m15305a(j11, c7450m);
            long jM15305a2 = C7064p.m15305a(j12, c7450m);
            float fM15308d = C7064p.m15308d(jM15305a);
            float fM15312h = C7064p.m15312h(jM15305a);
            float fM15311g = C7064p.m15311g(jM15305a);
            float fM15309e = C7064p.m15309e(jM15305a);
            float fM15308d2 = C7064p.m15308d(jM15305a2);
            float fM15312h2 = C7064p.m15312h(jM15305a2);
            float fM15311g2 = C7064p.m15311g(jM15305a2);
            float fM15309e2 = C7064p.m15309e(jM15305a2);
            if (fMo2584a >= 0.0f) {
                f12 = fMo2584a;
            }
            float f13 = f12 > 1.0f ? 1.0f : f12;
            InterfaceC9698z1 interfaceC9698z1M2504a = AbstractC0964h.m2504a(C7064p.m15305a(AbstractC7044d0.m15268g(AbstractC12667uc.m22182b(fM15312h, fM15312h2, f13), AbstractC12667uc.m22182b(fM15311g, fM15311g2, f13), AbstractC12667uc.m22182b(fM15309e, fM15309e2, f13), AbstractC12667uc.m22182b(fM15308d, fM15308d2, f13), c7450m), C7064p.m15310f(j12)), AbstractC1273e.m3010h(5, null), c9663o);
            function4 = function3;
            C0972b c0972bM2520b = AbstractC0977g.m2520b(1370231018, new C0056t(13, function4), c9663o);
            c9663o.m18843Q(-1193605157);
            c9663o.m18871p(false);
            AbstractC8434q2.m17520a(interfaceC4519l.mo11932d(C4516i.f22167a), null, ((C7064p) interfaceC9698z1M2504a.getValue()).f30212a, 0L, 0.0f, 0.0f, AbstractC0977g.m2520b(-1943739546, new C8407k(interfaceC4996z0, f11, c8466y2, c0972b, c6286c0, function2, c0972bM2520b), c9663o), c9663o, 12582912, 122);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8411l(interfaceC4519l, c0972b, c6286c0, function2, function4, f11, interfaceC4996z0, c8466y2, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17515b(C0972b c0972b, InterfaceC4519l interfaceC4519l, Function2 function2, Function3 function3, float f11, InterfaceC4996z0 interfaceC4996z0, C8466y2 c8466y2, C9663o c9663o, int i11) throws Throwable {
        C8466y2 c8466y3;
        Function2 function4;
        InterfaceC4519l interfaceC4519l2;
        Function3 function5;
        float f12;
        InterfaceC4996z0 interfaceC4996z1;
        C8466y2 c8466y4;
        InterfaceC4519l interfaceC4519l3;
        Function2 function6;
        Function3 function7;
        InterfaceC4996z0 interfaceC4996z2;
        C8466y2 c8466y5;
        float f13;
        c9663o.m18844R(226148675);
        if (((i11 | 13200816) & 4793491) == 4793490 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l3 = interfaceC4519l;
            function6 = function2;
            function7 = function3;
            f13 = f11;
            interfaceC4996z2 = interfaceC4996z0;
            c8466y5 = c8466y2;
        } else {
            c9663o.m18840N();
            if ((i11 & 1) == 0 || c9663o.m18878w()) {
                C0972b c0972b2 = AbstractC8408k0.f35652a;
                C0972b c0972b3 = AbstractC8408k0.f35653b;
                float f14 = AbstractC8470z2.f35941a;
                C4966k0 c4966k0 = new C4966k0(AbstractC8814d.m18062b(c9663o), AbstractC11291s0.f44154e | 16);
                ColorScheme colorScheme = (ColorScheme) c9663o.m18866k(AbstractC8392g0.f35582a);
                C8466y2 c8466y6 = colorScheme.f1350N;
                if (c8466y6 == null) {
                    c8466y3 = new C8466y2(AbstractC8392g0.m17496c(colorScheme, AbstractC9381t.f38593a), AbstractC8392g0.m17496c(colorScheme, AbstractC9381t.f38598f), AbstractC8392g0.m17496c(colorScheme, AbstractC9381t.f38597e), AbstractC8392g0.m17496c(colorScheme, AbstractC9381t.f38595c), AbstractC8392g0.m17496c(colorScheme, AbstractC9381t.f38599g));
                    colorScheme.f1350N = c8466y3;
                } else {
                    c8466y3 = c8466y6;
                }
                function4 = c0972b2;
                interfaceC4519l2 = C4516i.f22167a;
                function5 = c0972b3;
                f12 = f14;
                interfaceC4996z1 = c4966k0;
                c8466y4 = c8466y3;
            } else {
                c9663o.m18838L();
                interfaceC4519l2 = interfaceC4519l;
                function4 = function2;
                function5 = function3;
                f12 = f11;
                interfaceC4996z1 = interfaceC4996z0;
                c8466y4 = c8466y2;
            }
            c9663o.m18872q();
            m17514a(interfaceC4519l2, c0972b, AbstractC8378c3.m17491a(AbstractC9381t.f38596d, c9663o), function4, function5, (C10644e.m19969a(f12, Float.NaN) || C10644e.m19969a(f12, Float.POSITIVE_INFINITY)) ? AbstractC8470z2.f35941a : f12, interfaceC4996z1, c8466y4, c9663o, 805530678);
            interfaceC4519l3 = interfaceC4519l2;
            function6 = function4;
            function7 = function5;
            interfaceC4996z2 = interfaceC4996z1;
            c8466y5 = c8466y4;
            f13 = f12;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8407k(c0972b, interfaceC4519l3, function6, function7, f13, interfaceC4996z2, c8466y5, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17516c(InterfaceC4519l interfaceC4519l, C8403j c8403j, long j11, long j12, long j13, C0972b c0972b, C6286c0 c6286c0, InterfaceC4957g interfaceC4957g, InterfaceC4952e interfaceC4952e, Function2 function2, C0972b c0972b2, C9663o c9663o, int i11, int i12) throws Throwable {
        int i13;
        int i14;
        int i15;
        C9663o c9663o2;
        long j14 = j13;
        C0972b c0972b3 = c0972b2;
        c9663o.m18844R(-742442296);
        if ((i11 & 6) == 0) {
            i13 = (c9663o.m18861f(interfaceC4519l) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= (i11 & 64) == 0 ? c9663o.m18861f(c8403j) : c9663o.m18863h(c8403j) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c9663o.m18860e(j11) ? 256 : 128;
        }
        int i16 = i11 & 3072;
        int i17 = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        if (i16 == 0) {
            i13 |= c9663o.m18860e(j12) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c9663o.m18860e(j14) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i13 |= c9663o.m18863h(c0972b) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c9663o.m18861f(c6286c0) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= c9663o.m18857c(1.0f) ? 8388608 : OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= c9663o.m18861f(interfaceC4957g) ? 67108864 : 33554432;
        }
        int i18 = i13;
        if ((i11 & 805306368) == 0) {
            i14 = i18 | (c9663o.m18861f(interfaceC4952e) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456);
        } else {
            i14 = i18;
        }
        if ((i12 & 6) == 0) {
            i15 = i12 | (c9663o.m18859d(0) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= c9663o.m18862g(false) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i15 |= c9663o.m18863h(function2) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if (c9663o.m18863h(c0972b3)) {
                i17 = 2048;
            }
            i15 |= i17;
        }
        int i19 = i15;
        if ((i14 & 306783379) == 306783378 && (i19 & 1171) == 1170 && c9663o.m18879x()) {
            c9663o.m18838L();
            c9663o2 = c9663o;
        } else {
            boolean z9 = ((i14 & 112) == 32 || ((i14 & 64) != 0 && c9663o.m18863h(c8403j))) | ((i14 & 1879048192) == 536870912) | ((i14 & 234881024) == 67108864) | ((i19 & 14) == 4);
            Object objM18834G = c9663o.m18834G();
            if (z9 || objM18834G == C9654l.f39858a) {
                objM18834G = new C8419n(c8403j, interfaceC4952e, interfaceC4957g);
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC0035i0 interfaceC0035i0 = (InterfaceC0035i0) objM18834G;
            int i21 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519l, c9663o);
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
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i21))) {
                AbstractC0073a.m173y(i21, c9663o, i21, c1432h3);
            }
            C1432h c1432h4 = C1438j.f5801d;
            C9629d.m18755M(interfaceC4519lM11936c, c1432h4, c9663o);
            InterfaceC4519l interfaceC4519lM785c = AbstractC0302a.m785c("navigationIcon");
            float f11 = f35756a;
            InterfaceC4519l interfaceC4519lM751i = AbstractC0289b.m751i(interfaceC4519lM785c, f11, 0.0f, 14);
            C4511d c4511d = C4508a.f22151a;
            InterfaceC0035i0 interfaceC0035i0M12398d = AbstractC4969m.m12398d(c4511d, false);
            int i22 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m2 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c2 = AbstractC4520m.m11936c(interfaceC4519lM751i, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m2, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i22))) {
                AbstractC0073a.m173y(i22, c9663o, i22, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c2, c1432h4, c9663o);
            C9687w c9687w = AbstractC8416m0.f35693a;
            C9629d.m18760a(c9687w.mo18739a(new C7064p(j11)), function2, c9663o, ((i19 >> 3) & 112) | 8);
            c9663o.m18871p(true);
            InterfaceC4519l interfaceC4519lM780a = AbstractC0299a.m780a(AbstractC0289b.m749g(AbstractC0302a.m785c("title"), f11, 0.0f, 2).mo11932d(C4516i.f22167a), 0.0f, 0.0f, null, false, 131067);
            InterfaceC0035i0 interfaceC0035i0M12398d2 = AbstractC4969m.m12398d(c4511d, false);
            int i23 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m3 = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c3 = AbstractC4520m.m11936c(interfaceC4519lM780a, c9663o);
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d2, c1432h, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m3, c1432h2, c9663o);
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i23))) {
                AbstractC0073a.m173y(i23, c9663o, i23, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c3, c1432h4, c9663o);
            int i24 = i14 >> 9;
            AbstractC8814d.m18061a(j12, c6286c0, c0972b, c9663o, (i24 & 14) | ((i14 >> 15) & 112) | (i24 & 896));
            c9663o2 = c9663o;
            c9663o2.m18871p(true);
            InterfaceC4519l interfaceC4519lM751i2 = AbstractC0289b.m751i(AbstractC0302a.m785c("actionIcons"), 0.0f, f11, 11);
            InterfaceC0035i0 interfaceC0035i0M12398d3 = AbstractC4969m.m12398d(c4511d, false);
            int i25 = c9663o2.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m4 = c9663o2.m18868m();
            InterfaceC4519l interfaceC4519lM11936c4 = AbstractC4520m.m11936c(interfaceC4519lM751i2, c9663o2);
            c9663o2.m18846T();
            if (c9663o2.f39892O) {
                c9663o2.m18867l(c1435i);
            } else {
                c9663o2.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0M12398d3, c1432h, c9663o2);
            C9629d.m18755M(interfaceC9631d1M18868m4, c1432h2, c9663o2);
            if (c9663o2.f39892O || !AbstractC6405j.m14274b(c9663o2.m18834G(), Integer.valueOf(i25))) {
                AbstractC0073a.m173y(i25, c9663o2, i25, c1432h3);
            }
            C9629d.m18755M(interfaceC4519lM11936c4, c1432h4, c9663o2);
            j14 = j13;
            c0972b3 = c0972b2;
            C9629d.m18760a(c9687w.mo18739a(new C7064p(j14)), c0972b3, c9663o2, 8 | ((i19 >> 6) & 112));
            c9663o2.m18871p(true);
            c9663o2.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o2.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8423o(interfaceC4519l, c8403j, j11, j12, j14, c0972b, c6286c0, interfaceC4957g, interfaceC4952e, function2, c0972b3, i11, i12);
        }
    }
}
