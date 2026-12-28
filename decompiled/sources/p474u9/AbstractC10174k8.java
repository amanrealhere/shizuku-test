package p474u9;

import android.util.Pair;
import p028b5.AbstractC1054w0;
import p028b5.C1009c;
import p028b5.C1011c1;
import p028b5.C1017e1;
import p028b5.C1019f0;
import p028b5.C1020f1;
import p028b5.C1021g;
import p028b5.C1030k0;
import p028b5.C1032l0;
import p028b5.C1034m0;
import p028b5.C1036n0;
import p045c5.C1552b;
import p084d5.AbstractC3927a;
import p139f5.C4595n0;
import p139f5.C4599p0;
import p139f5.C4613w0;

/* JADX INFO: renamed from: u9.k8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10174k8 {
    /* JADX INFO: renamed from: a */
    public static Pair m19431a(C4599p0 c4599p0, C4595n0 c4595n0, C4599p0 c4599p1, C4595n0 c4595n1, C1034m0 c1034m0) {
        C4595n0 c4595n2;
        C4599p0 c4599p0M12048a;
        boolean z9 = c4595n1.f22589a;
        boolean z11 = c4595n1.f22590b;
        if (z9 && c1034m0.f4610a.f4486a.get(17) && !c4595n0.f22589a) {
            c4599p0M12048a = c4599p1.m12048a(c4599p0.f22649j);
            c4595n2 = new C4595n0(false, z11);
        } else {
            c4595n2 = c4595n1;
            c4599p0M12048a = c4599p1;
        }
        if (z11 && c1034m0.f4610a.f4486a.get(30) && !c4595n0.f22590b) {
            C1017e1 c1017e1 = c4599p0.f22638D;
            C1030k0 c1030k0 = c4599p0M12048a.f22640a;
            int i11 = c4599p0M12048a.f22641b;
            C4613w0 c4613w0 = c4599p0M12048a.f22642c;
            C1036n0 c1036n0 = c4599p0M12048a.f22643d;
            C1036n0 c1036n1 = c4599p0M12048a.f22644e;
            int i12 = c4599p0M12048a.f22645f;
            C1032l0 c1032l0 = c4599p0M12048a.f22646g;
            int i13 = c4599p0M12048a.f22647h;
            boolean z12 = c4599p0M12048a.f22648i;
            AbstractC1054w0 abstractC1054w0 = c4599p0M12048a.f22649j;
            int i14 = c4599p0M12048a.f22650k;
            C1020f1 c1020f1 = c4599p0M12048a.f22651l;
            C1019f0 c1019f0 = c4599p0M12048a.f22652m;
            float f11 = c4599p0M12048a.f22653n;
            C1009c c1009c = c4599p0M12048a.f22654o;
            C1552b c1552b = c4599p0M12048a.f22655p;
            C1021g c1021g = c4599p0M12048a.f22656q;
            int i15 = c4599p0M12048a.f22657r;
            boolean z13 = c4599p0M12048a.f22658s;
            boolean z14 = c4599p0M12048a.f22659t;
            int i16 = c4599p0M12048a.f22660u;
            boolean z15 = c4599p0M12048a.f22661v;
            boolean z16 = c4599p0M12048a.f22662w;
            int i17 = c4599p0M12048a.f22663x;
            int i18 = c4599p0M12048a.f22664y;
            C1019f0 c1019f1 = c4599p0M12048a.f22665z;
            long j11 = c4599p0M12048a.f22635A;
            long j12 = c4599p0M12048a.f22636B;
            long j13 = c4599p0M12048a.f22637C;
            C1011c1 c1011c1 = c4599p0M12048a.f22639E;
            AbstractC3927a.m11354e(abstractC1054w0.m2600h() || c4613w0.f22740a.f4622a < abstractC1054w0.mo2591g());
            C4599p0 c4599p2 = new C4599p0(c1030k0, i11, c4613w0, c1036n0, c1036n1, i12, c1032l0, i13, z12, c1020f1, abstractC1054w0, i14, c1019f0, f11, c1009c, c1552b, c1021g, i15, z13, z14, i16, i17, i18, z15, z16, c1019f1, j11, j12, j13, c1017e1, c1011c1);
            c4595n2 = new C4595n0(c4595n2.f22589a, false);
            c4599p0M12048a = c4599p2;
        }
        return new Pair(c4599p0M12048a, c4595n2);
    }
}
