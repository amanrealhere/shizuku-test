package p522w9;

import androidx.compose.foundation.lazy.layout.C0292b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p024b1.AbstractC0977g;
import p135f1.InterfaceC4519l;
import p206i0.C5547b0;
import p206i0.C5580u;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9663o;

/* JADX INFO: renamed from: w9.e2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11028e2 {
    /* JADX INFO: renamed from: a */
    public static final void m20367a(Function0 function0, InterfaceC4519l interfaceC4519l, C5547b0 c5547b0, Function2 function2, C9663o c9663o, int i11) {
        c9663o.m18844R(2002163445);
        if ((((c9663o.m18863h(function0) ? 4 : 2) | i11 | (c9663o.m18861f(interfaceC4519l) ? 32 : 16) | (c9663o.m18861f(c5547b0) ? 256 : 128) | (c9663o.m18863h(function2) ? SpenSettingSelectionInfo.FIND_TYPE_TABLE : SpenSettingSelectionInfo.FIND_TYPE_FORMULA)) & 1171) == 1170 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            AbstractC11066g2.m20387a(AbstractC0977g.m2520b(-1488997347, new C0292b(c5547b0, interfaceC4519l, function2, C9629d.m18751I(function0, c9663o)), c9663o), c9663o, 6);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C5580u(function0, interfaceC4519l, c5547b0, function2, i11);
        }
    }
}
