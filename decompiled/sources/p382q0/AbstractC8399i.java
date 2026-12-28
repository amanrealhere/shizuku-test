package p382q0;

import androidx.compose.foundation.layout.AbstractC0289b;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p003a2.C0020d0;
import p003a2.InterfaceC0035i0;
import p004a3.AbstractC0073a;
import p024b1.AbstractC0977g;
import p024b1.C0972b;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p079d0.C3654k0;
import p135f1.AbstractC4520m;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p163g0.C4970m0;
import p206i0.C5565k0;
import p299m1.InterfaceC7052h0;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9654l;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;
import p572y2.C12254k;
import p578y9.AbstractC12596qd;

/* JADX INFO: renamed from: q0.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8399i {

    /* JADX INFO: renamed from: a */
    public static final float f35610a = 280;

    /* JADX INFO: renamed from: b */
    public static final float f35611b = 560;

    /* JADX INFO: renamed from: c */
    public static final float f35612c = 8;

    /* JADX INFO: renamed from: d */
    public static final float f35613d = 12;

    /* JADX INFO: renamed from: e */
    public static final C4970m0 f35614e;

    /* JADX INFO: renamed from: f */
    public static final C4970m0 f35615f;

    /* JADX INFO: renamed from: g */
    public static final C4970m0 f35616g;

    static {
        float f11 = 24;
        f35614e = new C4970m0(f11, f11, f11, f11);
        float f12 = 16;
        AbstractC0289b.m744b(f12);
        f35615f = AbstractC0289b.m744b(f12);
        f35616g = AbstractC0289b.m744b(f11);
    }

    /* JADX INFO: renamed from: a */
    public static final void m17501a(C0972b c0972b, InterfaceC4519l interfaceC4519l, Function2 function2, Function2 function3, InterfaceC7052h0 interfaceC7052h0, long j11, float f11, long j12, long j13, long j14, long j15, C9663o c9663o, int i11) throws Throwable {
        InterfaceC4519l interfaceC4519l2;
        c9663o.m18844R(1522575799);
        int i12 = i11 | 48 | (c9663o.m18863h(null) ? 256 : 128) | (c9663o.m18863h(function2) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA) | (c9663o.m18863h(function3) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING) | (c9663o.m18861f(interfaceC7052h0) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK) | (c9663o.m18860e(j11) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT) | (c9663o.m18857c(f11) ? 8388608 : OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) | (c9663o.m18860e(j12) ? 67108864 : 33554432) | (c9663o.m18860e(j13) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456);
        int i13 = (c9663o.m18860e(j14) ? (char) 4 : (char) 2) | (c9663o.m18860e(j15) ? ' ' : (char) 16);
        if ((i12 & 306783379) == 306783378 && (i13 & 19) == 18 && c9663o.m18879x()) {
            c9663o.m18838L();
            interfaceC4519l2 = interfaceC4519l;
        } else {
            C0972b c0972bM2520b = AbstractC0977g.m2520b(-2126308228, new C8374c(function2, function3, j13, j14, j15, j12, c0972b), c9663o);
            int i14 = i12 >> 12;
            int i15 = (i14 & 896) | (i14 & 112) | 12582918 | ((i12 >> 9) & 57344);
            C4516i c4516i = C4516i.f22167a;
            AbstractC8434q2.m17520a(c4516i, interfaceC7052h0, j11, 0L, f11, 0.0f, c0972bM2520b, c9663o, i15, Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER);
            interfaceC4519l2 = c4516i;
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8379d(c0972b, interfaceC4519l2, function2, function3, interfaceC7052h0, j11, f11, j12, j13, j14, j15, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m17502b(C0972b c0972b, C9663o c9663o, int i11) throws Throwable {
        c9663o.m18844R(586821353);
        if ((i11 & 147) == 146 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Object objM18834G = c9663o.m18834G();
            if (objM18834G == C9654l.f39858a) {
                objM18834G = new C8383e();
                c9663o.m18852Z(objM18834G);
            }
            InterfaceC0035i0 interfaceC0035i0 = (InterfaceC0035i0) objM18834G;
            int i12 = c9663o.f39893P;
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(C4516i.f22167a, c9663o);
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(interfaceC0035i0, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i12))) {
                AbstractC0073a.m173y(i12, c9663o, i12, c1432h);
            }
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            c0972b.invoke(c9663o, 6);
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C5565k0(c0972b, i11, 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17503c(Function0 function0, C0972b c0972b, InterfaceC4519l interfaceC4519l, Function2 function2, Function2 function3, Function2 function4, InterfaceC7052h0 interfaceC7052h0, long j11, long j12, long j13, long j14, float f11, C12254k c12254k, C9663o c9663o, int i11, int i12) throws Throwable {
        int i13;
        C0972b c0972b2;
        Function2 function5;
        int i14;
        c9663o.m18844R(-919826268);
        if ((i11 & 6) == 0) {
            i13 = (c9663o.m18863h(function0) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            c0972b2 = c0972b;
            i13 |= c9663o.m18863h(c0972b2) ? 32 : 16;
        } else {
            c0972b2 = c0972b;
        }
        if ((i11 & 384) == 0) {
            i13 |= c9663o.m18861f(interfaceC4519l) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            function5 = function2;
            i13 |= c9663o.m18863h(function5) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        } else {
            function5 = function2;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c9663o.m18863h(null) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i11) == 0) {
            i13 |= c9663o.m18863h(function3) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c9663o.m18863h(function4) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= c9663o.m18861f(interfaceC7052h0) ? 8388608 : OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= c9663o.m18860e(j11) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= c9663o.m18860e(j12) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (c9663o.m18860e(j13) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c9663o.m18860e(j14) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= c9663o.m18857c(f11) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c9663o.m18861f(c12254k) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        int i15 = i14;
        if ((i13 & 306783379) == 306783378 && (i15 & 1171) == 1170 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            m17504d(function0, interfaceC4519l, c12254k, AbstractC0977g.m2520b(-1852840226, new C8391g(function3, function4, interfaceC7052h0, j11, f11, j12, j13, j14, function5, c0972b2), c9663o), c9663o, (i13 & 14) | 3072 | ((i13 >> 3) & 112) | ((i15 >> 3) & 896));
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C8395h(function0, c0972b, interfaceC4519l, function2, function3, function4, interfaceC7052h0, j11, j12, j13, j14, f11, c12254k, i11, i12, 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m17504d(Function0 function0, InterfaceC4519l interfaceC4519l, C12254k c12254k, C0972b c0972b, C9663o c9663o, int i11) throws Throwable {
        int i12;
        c9663o.m18844R(-1922902937);
        if ((i11 & 6) == 0) {
            i12 = (c9663o.m18863h(function0) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c9663o.m18861f(interfaceC4519l) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c9663o.m18861f(c12254k) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c9663o.m18863h(c0972b) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i12 & 1171) == 1170 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            AbstractC12596qd.m22126a(function0, c12254k, AbstractC0977g.m2520b(905289008, new C0020d0(8, interfaceC4519l, c0972b), c9663o), c9663o, ((i12 >> 3) & 112) | (i12 & 14) | 384);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C3654k0(function0, interfaceC4519l, c12254k, c0972b, i11, 1);
        }
    }
}
