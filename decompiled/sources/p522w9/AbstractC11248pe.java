package p522w9;

import androidx.fragment.app.C0436e0;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.AbstractC6860i;
import lu.C6865n;
import lu.C6866o;
import lu.C6874w;
import lu.C6877z;
import lu.EnumC6861j;

/* JADX INFO: renamed from: w9.pe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11248pe {
    /* JADX INFO: renamed from: a */
    public static Lazy m20528a(EnumC6861j mode, Function0 function0) {
        C6874w c6874w = C6874w.f29847a;
        AbstractC6405j.m14278f(mode, "mode");
        int i11 = AbstractC6860i.f29830a[mode.ordinal()];
        if (i11 == 1) {
            return new C6866o(function0);
        }
        if (i11 == 2) {
            C6865n c6865n = new C6865n();
            c6865n.f29833a = function0;
            c6865n.f29834b = c6874w;
            return c6865n;
        }
        if (i11 != 3) {
            throw new C0436e0(7);
        }
        C6877z c6877z = new C6877z();
        c6877z.f29850a = function0;
        c6877z.f29851b = c6874w;
        return c6877z;
    }

    /* JADX INFO: renamed from: b */
    public static C6866o m20529b(Function0 initializer) {
        AbstractC6405j.m14278f(initializer, "initializer");
        return new C6866o(initializer);
    }
}
