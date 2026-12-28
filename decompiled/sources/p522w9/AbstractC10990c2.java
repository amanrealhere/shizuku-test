package p522w9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p024b1.AbstractC0977g;
import p041c1.InterfaceC1318c;
import p180h0.C5208h;
import p180h0.C5209i;
import p206i0.C5578s;
import p450t0.C9641g1;
import p450t0.C9663o;

/* JADX INFO: renamed from: w9.c2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10990c2 {
    /* JADX INFO: renamed from: a */
    public static final void m20349a(C5209i c5209i, Object obj, int i11, Object obj2, C9663o c9663o, int i12) {
        int i13;
        c9663o.m18844R(1439843069);
        if ((i12 & 6) == 0) {
            i13 = (c9663o.m18861f(c5209i) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c9663o.m18861f(obj) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= c9663o.m18859d(i11) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c9663o.m18861f(obj2) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        }
        if ((i13 & 1171) == 1170 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            ((InterfaceC1318c) obj).mo3037d(obj2, AbstractC0977g.m2520b(980966366, new C5208h(i11, c5209i, obj2), c9663o), c9663o, 48);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C5578s(c5209i, obj, i11, obj2, i12);
        }
    }
}
