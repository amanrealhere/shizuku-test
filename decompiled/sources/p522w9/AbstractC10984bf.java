package p522w9;

import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.p017ui.graphics.AbstractC0299a;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.C1432h;
import p042c2.C1435i;
import p042c2.C1438j;
import p042c2.InterfaceC1441k;
import p081d2.AbstractC3740e1;
import p135f1.AbstractC4520m;
import p135f1.InterfaceC4519l;
import p256k2.C6286c0;
import p257k3.AbstractC6317a;
import p298m0.C7032a;
import p298m0.C7034c;
import p332o0.AbstractC7713b;
import p334o2.InterfaceC7773d;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9663o;
import p450t0.InterfaceC9631d1;

/* JADX INFO: renamed from: w9.bf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10984bf {
    /* JADX INFO: renamed from: a */
    public static final void m20345a(String str, InterfaceC4519l interfaceC4519l, C6286c0 c6286c0, int i11, boolean z9, int i12, int i13, C9663o c9663o, int i14) throws Throwable {
        int i15;
        C6286c0 c6286c1;
        c9663o.m18844R(-1186827822);
        if ((i14 & 6) == 0) {
            i15 = (c9663o.m18861f(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= c9663o.m18861f(interfaceC4519l) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            c6286c1 = c6286c0;
            i15 |= c9663o.m18861f(c6286c1) ? 256 : 128;
        } else {
            c6286c1 = c6286c0;
        }
        if ((i14 & 3072) == 0) {
            i15 |= c9663o.m18863h(null) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i14 & 24576) == 0) {
            i15 |= c9663o.m18859d(i11) ? 16384 : SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
        }
        if ((196608 & i14) == 0) {
            i15 |= c9663o.m18862g(z9) ? SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH : SpenSettingSelectionInfo.FIND_TYPE_LINK;
        }
        if ((1572864 & i14) == 0) {
            i15 |= c9663o.m18859d(i12) ? SpenSettingSelectionInfo.FIND_TYPE_MATH : SpenSettingSelectionInfo.FIND_TYPE_PLOT;
        }
        if ((12582912 & i14) == 0) {
            i15 |= c9663o.m18859d(i13) ? 8388608 : OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE;
        }
        if (((i15 | 100663296) & 38347923) == 38347922 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            if (i13 <= 0 || i12 <= 0) {
                throw new IllegalArgumentException(AbstractC6317a.m14167k("both minLines ", " and maxLines ", " must be greater than zero", i13, i12).toString());
            }
            if (i13 > i12) {
                throw new IllegalArgumentException(AbstractC6317a.m14163g(i13, i12, "minLines ", " must be less than or equal to maxLines ").toString());
            }
            if (c9663o.m18866k(AbstractC7713b.f32216a) != null) {
                throw new ClassCastException();
            }
            c9663o.m18843Q(-1588686502);
            c9663o.m18871p(false);
            c9663o.m18843Q(-1587866335);
            InterfaceC4519l interfaceC4519lMo11932d = AbstractC0299a.m780a(interfaceC4519l, 0.0f, 0.0f, null, false, 131071).mo11932d(new TextStringSimpleElement(str, c6286c1, (InterfaceC7773d) c9663o.m18866k(AbstractC3740e1.f20011i), i11, z9, i12, i13));
            c9663o.m18871p(false);
            int i16 = c9663o.f39893P;
            InterfaceC4519l interfaceC4519lM11936c = AbstractC4520m.m11936c(interfaceC4519lMo11932d, c9663o);
            InterfaceC9631d1 interfaceC9631d1M18868m = c9663o.m18868m();
            InterfaceC1441k.f5830g.getClass();
            C1435i c1435i = C1438j.f5799b;
            c9663o.m18846T();
            if (c9663o.f39892O) {
                c9663o.m18867l(c1435i);
            } else {
                c9663o.m18858c0();
            }
            C9629d.m18755M(C7034c.f30142a, C1438j.f5803f, c9663o);
            C9629d.m18755M(interfaceC9631d1M18868m, C1438j.f5802e, c9663o);
            C9629d.m18755M(interfaceC4519lM11936c, C1438j.f5801d, c9663o);
            C1432h c1432h = C1438j.f5804g;
            if (c9663o.f39892O || !AbstractC6405j.m14274b(c9663o.m18834G(), Integer.valueOf(i16))) {
                AbstractC0073a.m173y(i16, c9663o, i16, c1432h);
            }
            c9663o.m18871p(true);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C7032a(str, interfaceC4519l, c6286c0, i11, z9, i12, i13, i14);
        }
    }
}
