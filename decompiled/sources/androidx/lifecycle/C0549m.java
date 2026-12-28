package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.lifecycle.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0549m {
    /* JADX INFO: renamed from: a */
    public static EnumC0553o m1505a(EnumC0555p state) {
        AbstractC6405j.m14278f(state, "state");
        int i11 = AbstractC0547l.f2164a[state.ordinal()];
        if (i11 == 1) {
            return EnumC0553o.ON_DESTROY;
        }
        if (i11 == 2) {
            return EnumC0553o.ON_STOP;
        }
        if (i11 != 3) {
            return null;
        }
        return EnumC0553o.ON_PAUSE;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC0553o m1506b(EnumC0555p state) {
        AbstractC6405j.m14278f(state, "state");
        int i11 = AbstractC0547l.f2164a[state.ordinal()];
        if (i11 == 1) {
            return EnumC0553o.ON_START;
        }
        if (i11 == 2) {
            return EnumC0553o.ON_RESUME;
        }
        if (i11 != 5) {
            return null;
        }
        return EnumC0553o.ON_CREATE;
    }
}
