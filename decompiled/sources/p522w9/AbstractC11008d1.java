package p522w9;

import androidx.compose.foundation.lazy.layout.AbstractC0293c;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p042c2.C1448m0;
import p081d2.AbstractC3740e1;
import p108e0.C4129m;
import p108e0.EnumC4118i0;
import p115e8.C4206c;
import p135f1.C4509b;
import p135f1.InterfaceC4519l;
import p163g0.C4970m0;
import p163g0.InterfaceC4957g;
import p180h0.C5203c;
import p180h0.C5204d;
import p180h0.C5205e;
import p180h0.C5210j;
import p180h0.C5211k;
import p180h0.C5212l;
import p180h0.C5214n;
import p180h0.C5222v;
import p203hy.C5518c;
import p206i0.C5568m;
import p224iv.InterfaceC5854r;
import p299m1.InterfaceC7069u;
import p306m8.C7238b;
import p450t0.AbstractC9692x1;
import p450t0.C9618a0;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.C9664o0;
import p450t0.C9684v;
import p450t0.InterfaceC9679t0;
import p450t0.InterfaceC9698z1;
import p474u9.AbstractC10139h6;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: w9.d1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11008d1 {
    /* JADX WARN: Code duplicated, block: B:143:0x024b  */
    /* JADX WARN: Code duplicated, block: B:153:0x0266  */
    /* JADX WARN: Code duplicated, block: B:215:0x0360  */
    /* JADX WARN: Code duplicated, block: B:216:0x036a  */
    /* JADX WARN: Code duplicated, block: B:218:0x0381  */
    /* JADX WARN: Code duplicated, block: B:220:0x0387  */
    /* JADX WARN: Code duplicated, block: B:223:0x038c  */
    /* JADX WARN: Code duplicated, block: B:227:0x03a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r41v0, types: [t0.o] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX INFO: renamed from: a */
    public static final void m20357a(InterfaceC4519l interfaceC4519l, C5222v c5222v, C4970m0 c4970m0, C4129m c4129m, boolean z9, C4509b c4509b, InterfaceC4957g interfaceC4957g, Function1 function1, C9663o c9663o, int i11, int i12) {
        int i13;
        boolean z11;
        boolean z12;
        Object c5214n;
        C5222v c5222v2;
        boolean z13;
        ?? r14;
        InterfaceC5854r interfaceC5854r;
        C9664o0 c9664o0;
        Object obj;
        C5205e c5205e;
        C4206c c4206c;
        EnumC10649j enumC10649j;
        int i14;
        ?? r17;
        boolean z14;
        Object obj2;
        C5222v c5222v3;
        c9663o.m18844R(620764179);
        if ((i11 & 6) == 0) {
            i13 = (c9663o.m18861f(interfaceC4519l) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c9663o.m18861f(c5222v) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c9663o.m18861f(c4970m0) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c9663o.m18862g(false) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c9663o.m18862g(true) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i13 |= c9663o.m18861f(c4129m) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c9663o.m18862g(z9) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        int i15 = i13 | 12582912;
        if ((i11 & 100663296) == 0) {
            i15 |= c9663o.m18861f(c4509b) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i15 |= c9663o.m18861f(interfaceC4957g) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456;
        }
        int i16 = i12 | 54;
        if ((i12 & 384) == 0) {
            i16 |= c9663o.m18863h(function1) ? 256 : 128;
        }
        int i17 = i16;
        if ((i15 & 306783379) == 306783378 && (i17 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
            c5222v3 = c5222v;
        } else {
            int i18 = (i15 >> 3) & 14;
            int i19 = ((i17 >> 3) & 112) | i18;
            InterfaceC9679t0 interfaceC9679t0M18751I = C9629d.m18751I(function1, c9663o);
            boolean z15 = (((i19 & 14) ^ 6) > 4 && c9663o.m18861f(c5222v)) || (i19 & 6) == 4;
            Object objM18834G = c9663o.m18834G();
            C9664o0 c9664o1 = C9654l.f39858a;
            if (z15 || objM18834G == c9664o1) {
                C5203c c5203c = new C5203c();
                c5203c.f24295a = C9629d.m18747E(EnumC1814f0.EDITION_MAX_VALUE);
                c5203c.f24296b = C9629d.m18747E(EnumC1814f0.EDITION_MAX_VALUE);
                C5211k c5211k = new C5211k(interfaceC9679t0M18751I, 0);
                C9664o0 c9664o2 = C9664o0.f39922d;
                C7238b c7238b = AbstractC9692x1.f40011a;
                objM18834G = new C5210j(0, 0, InterfaceC9698z1.class, new C9618a0(new C1448m0(new C9618a0(c5211k, c9664o2), c5222v, c5203c, 5), c9664o2), "value", "getValue()Ljava/lang/Object;");
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC5854r interfaceC5854r2 = (InterfaceC5854r) objM18834G;
            int i21 = ((i15 >> 9) & 112) | i18;
            boolean z16 = ((((i21 & 112) ^ 48) > 32 && c9663o.m18862g(true)) || (i21 & 48) == 32) | ((((i21 & 14) ^ 6) > 4 && c9663o.m18861f(c5222v)) || (i21 & 6) == 4);
            Object objM18834G2 = c9663o.m18834G();
            Object obj3 = objM18834G2;
            if (z16 || objM18834G2 == c9664o1) {
                C5204d c5204d = new C5204d(c5222v);
                c9663o.m18852Z(c5204d);
                obj3 = c5204d;
            }
            C5204d c5204d2 = (C5204d) obj3;
            Object objM18834G3 = c9663o.m18834G();
            if (objM18834G3 == c9664o1) {
                C9684v c9684v = new C9684v(C9629d.m18780u(c9663o));
                c9663o.m18852Z(c9684v);
                objM18834G3 = c9684v;
            }
            C5518c c5518c = ((C9684v) objM18834G3).f40004a;
            InterfaceC7069u interfaceC7069u = (InterfaceC7069u) c9663o.m18866k(AbstractC3740e1.f20007e);
            boolean z17 = !((Boolean) c9663o.m18866k(AbstractC3740e1.f20022t)).booleanValue();
            int i22 = i15 & 7168;
            int i23 = i15 >> 6;
            int i24 = i17 << 21;
            int i25 = i15;
            int i26 = (i15 & 65520) | (i23 & 458752) | (i23 & 3670016) | (i24 & 29360128) | (i24 & 234881024) | (i15 & 1879048192);
            boolean z18 = ((((i26 & 896) ^ 384) > 256 && c9663o.m18861f(c4970m0)) || (i26 & 384) == 256) | ((((i26 & 112) ^ 48) > 32 && c9663o.m18861f(c5222v)) || (i26 & 48) == 32);
            if (((i26 & 7168) ^ 3072) > 2048 && c9663o.m18862g(false)) {
                z11 = true;
            } else if ((i26 & 3072) == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z19 = z18 | z11;
            if (((57344 & i26) ^ 24576) > 16384 && c9663o.m18862g(true)) {
                z12 = true;
            } else if ((i26 & 24576) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zM18861f = (((i26 & 29360128) ^ 12582912) > 8388608 && c9663o.m18861f(null)) | z19 | z12 | ((((i26 & 3670016) ^ 1572864) > 1048576 && c9663o.m18861f(c4509b)) || (i26 & 1572864) == 1048576) | (((i26 & 234881024) ^ 100663296) > 67108864 && c9663o.m18861f(null)) | ((((i26 & 1879048192) ^ 805306368) > 536870912 && c9663o.m18861f(interfaceC4957g)) || (i26 & 805306368) == 536870912) | c9663o.m18861f(interfaceC7069u) | c9663o.m18862g(z17);
            Object objM18834G4 = c9663o.m18834G();
            if (zM18861f || objM18834G4 == c9664o1) {
                c5222v2 = c5222v;
                z13 = true;
                r14 = 0;
                c5214n = new C5214n(c5222v2, c4970m0, interfaceC5854r2, interfaceC4957g, z17, c5518c, interfaceC7069u, c4509b);
                interfaceC5854r = interfaceC5854r2;
                c9663o.m18852Z(c5214n);
            } else {
                c5214n = objM18834G4;
                interfaceC5854r = interfaceC5854r2;
                r14 = 0;
                z13 = true;
                c5222v2 = c5222v;
            }
            Function2 function2 = (Function2) c5214n;
            EnumC4118i0 enumC4118i0 = EnumC4118i0.Vertical;
            InterfaceC4519l interfaceC4519lM770a = AbstractC0293c.m770a(interfaceC4519l.mo11932d(c5222v2.f24391Q).mo11932d(c5222v2.f24393X), interfaceC5854r, c5204d2, enumC4118i0, z9);
            int i27 = ((i25 >> 18) & 112) | i18;
            int i28 = ((((i27 & 112) ^ 48) <= 32 || !c9663o.m18859d(r14)) ? r14 : z13 ? 1 : 0) | (((((i27 & 14) ^ 6) <= 4 || !c9663o.m18861f(c5222v2)) && (i27 & 6) != 4) ? r14 : z13 ? 1 : 0);
            Object objM18834G5 = c9663o.m18834G();
            if (i28 == 0) {
                c9664o0 = c9664o1;
                obj = objM18834G5;
                if (objM18834G5 == c9664o0) {
                }
                c5205e = (C5205e) obj;
                c4206c = c5222v2.f24395Z;
                enumC10649j = (EnumC10649j) c9663o.m18866k(AbstractC3740e1.f20014l);
                i14 = 512 | i22 | (i25 & 3670016);
                if (z9) {
                    c9663o.m18843Q(-1890632411);
                    int i29 = (c9663o.m18861f(c5205e) ? 1 : 0) | (c9663o.m18861f(c4206c) ? 1 : 0);
                    if (((i14 & 7168) ^ 3072) > 2048) {
                        r17 = z13;
                        if (!c9663o.m18862g(r14)) {
                            r17 = z13;
                            if ((i14 & 3072) != 2048) {
                                r17 = r14;
                            }
                        }
                    } else {
                        r17 = z13;
                        if ((i14 & 3072) != 2048) {
                            r17 = r14;
                        }
                    }
                    z14 = ((i29 | r17) == true ? 1 : 0) | (c9663o.m18861f(enumC10649j) ? 1 : 0) | (c9663o.m18861f(enumC4118i0) ? 1 : 0);
                    Object objM18834G6 = c9663o.m18834G();
                    obj2 = objM18834G6;
                    if (z14 || objM18834G6 == c9664o0) {
                        C5568m c5568m = new C5568m(c5205e, c4206c, enumC10649j, enumC4118i0);
                        c9663o.m18852Z(c5568m);
                        obj2 = c5568m;
                    }
                    interfaceC4519lM770a = interfaceC4519lM770a.mo11932d((C5568m) obj2);
                    c9663o.m18871p(r14);
                } else {
                    c9663o.m18843Q(-1890658823);
                    c9663o.m18871p(r14);
                }
                c5222v3 = c5222v2;
                AbstractC11028e2.m20367a(interfaceC5854r, AbstractC10139h6.m19385a(interfaceC4519lM770a.mo11932d(c5222v2.f24394Y.f1309i), c5222v2, enumC4118i0, z9, c4129m, c5222v2.f24401f, c9663o), c5222v3.f24392V1, function2, c9663o, 0);
            } else {
                c9664o0 = c9664o1;
            }
            C5205e c5205e2 = new C5205e(c5222v2);
            c9663o.m18852Z(c5205e2);
            obj = c5205e2;
            c5205e = (C5205e) obj;
            c4206c = c5222v2.f24395Z;
            enumC10649j = (EnumC10649j) c9663o.m18866k(AbstractC3740e1.f20014l);
            i14 = 512 | i22 | (i25 & 3670016);
            if (z9) {
                c9663o.m18843Q(-1890658823);
                c9663o.m18871p(r14);
            } else {
                c9663o.m18843Q(-1890632411);
                int i210 = (c9663o.m18861f(c5205e) ? 1 : 0) | (c9663o.m18861f(c4206c) ? 1 : 0);
                if (((i14 & 7168) ^ 3072) > 2048) {
                    r17 = z13;
                    if (!c9663o.m18862g(r14)) {
                        r17 = z13;
                        if ((i14 & 3072) != 2048) {
                            r17 = r14;
                        }
                    }
                } else {
                    r17 = z13;
                    if ((i14 & 3072) != 2048) {
                        r17 = r14;
                    }
                }
                z14 = ((i210 | r17) == true ? 1 : 0) | (c9663o.m18861f(enumC10649j) ? 1 : 0) | (c9663o.m18861f(enumC4118i0) ? 1 : 0);
                Object objM18834G7 = c9663o.m18834G();
                obj2 = objM18834G7;
                if (z14) {
                    C5568m c5568m2 = new C5568m(c5205e, c4206c, enumC10649j, enumC4118i0);
                    c9663o.m18852Z(c5568m2);
                    obj2 = c5568m2;
                } else {
                    C5568m c5568m3 = new C5568m(c5205e, c4206c, enumC10649j, enumC4118i0);
                    c9663o.m18852Z(c5568m3);
                    obj2 = c5568m3;
                }
                interfaceC4519lM770a = interfaceC4519lM770a.mo11932d((C5568m) obj2);
                c9663o.m18871p(r14);
            }
            c5222v3 = c5222v2;
            AbstractC11028e2.m20367a(interfaceC5854r, AbstractC10139h6.m19385a(interfaceC4519lM770a.mo11932d(c5222v2.f24394Y.f1309i), c5222v2, enumC4118i0, z9, c4129m, c5222v2.f24401f, c9663o), c5222v3.f24392V1, function2, c9663o, 0);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C5212l(interfaceC4519l, c5222v3, c4970m0, c4129m, z9, c4509b, interfaceC4957g, function1, i11, i12);
        }
    }
}
