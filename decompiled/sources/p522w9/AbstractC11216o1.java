package p522w9;

import android.view.View;
import android.view.ViewParent;
import p191hb.C5373e;
import p191hb.C5375g;
import p191hb.C5377i;
import p191hb.C5379k;
import qa.C8558a;

/* JADX INFO: renamed from: w9.o1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11216o1 {
    /* JADX INFO: renamed from: a */
    public static AbstractC11197n1 m20512a(int i11) {
        if (i11 != 0 && i11 == 1) {
            return new C5373e();
        }
        return new C5379k();
    }

    /* JADX INFO: renamed from: b */
    public static void m20513b(View view, C5377i c5377i) {
        C8558a c8558a = c5377i.f24931b.f24905c;
        if (c8558a == null || !c8558a.f36170a) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        C5375g c5375g = c5377i.f24931b;
        if (c5375g.f24915m != elevation) {
            c5375g.f24915m = elevation;
            c5377i.m12887o();
        }
    }
}
