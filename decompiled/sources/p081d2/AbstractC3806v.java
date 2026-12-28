package p081d2;

import android.R;
import p111e4.C4176b;
import p111e4.C4179e;
import p208i2.AbstractC5611h;
import p208i2.C5604a;
import p208i2.C5612i;
import p208i2.C5616m;

/* JADX INFO: renamed from: d2.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3806v {
    /* JADX INFO: renamed from: a */
    public static final void m11161a(C4179e c4179e, C5616m c5616m) {
        if (AbstractC3763k0.m11088f(c5616m)) {
            C5612i c5612i = c5616m.f25625d;
            Object obj = c5612i.f25615a.get(AbstractC5611h.f25595g);
            if (obj == null) {
                obj = null;
            }
            C5604a c5604a = (C5604a) obj;
            if (c5604a != null) {
                c4179e.m11580b(new C4176b(R.id.accessibilityActionSetProgress, c5604a.f25576a));
            }
        }
    }
}
