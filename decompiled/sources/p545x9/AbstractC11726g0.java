package p545x9;

import kotlin.jvm.functions.Function1;
import p218ig.C5675a;

/* JADX INFO: renamed from: x9.g0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11726g0 {
    /* JADX INFO: renamed from: a */
    public static C5675a m21020a(Function1... function1Arr) {
        if (function1Arr.length > 0) {
            return new C5675a(1, function1Arr);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX INFO: renamed from: b */
    public static int m21021b(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: c */
    public static float m21022c(float f11, float... fArr) {
        for (float f12 : fArr) {
            f11 = Math.max(f11, f12);
        }
        return f11;
    }
}
