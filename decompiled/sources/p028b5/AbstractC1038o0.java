package p028b5;

import android.os.Bundle;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: b5.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1038o0 {

    /* JADX INFO: renamed from: a */
    public static final String f4633a;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4633a = Integer.toString(0, 36);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC1038o0 m2587a(Bundle bundle) {
        String str = f4633a;
        int i11 = bundle.getInt(str, -1);
        if (i11 == 0) {
            String str2 = C1035n.f4611d;
            AbstractC3927a.m11352c(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(C1035n.f4611d, false) ? new C1035n(bundle.getBoolean(C1035n.f4612e, false)) : new C1035n();
        }
        if (i11 == 1) {
            String str3 = C1028j0.f4487c;
            AbstractC3927a.m11352c(bundle.getInt(str, -1) == 1);
            float f11 = bundle.getFloat(C1028j0.f4487c, -1.0f);
            return f11 == -1.0f ? new C1028j0() : new C1028j0(f11);
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Unknown RatingType: "));
            }
            String str4 = C1044r0.f4666d;
            AbstractC3927a.m11352c(bundle.getInt(str, -1) == 3);
            return bundle.getBoolean(C1044r0.f4666d, false) ? new C1044r0(bundle.getBoolean(C1044r0.f4667e, false)) : new C1044r0();
        }
        String str5 = C1040p0.f4636d;
        AbstractC3927a.m11352c(bundle.getInt(str, -1) == 2);
        int i12 = bundle.getInt(C1040p0.f4636d, 5);
        float f12 = bundle.getFloat(C1040p0.f4637e, -1.0f);
        return f12 == -1.0f ? new C1040p0(i12) : new C1040p0(i12, f12);
    }
}
