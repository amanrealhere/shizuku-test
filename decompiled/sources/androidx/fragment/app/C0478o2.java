package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.fragment.app.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0478o2 {
    /* JADX INFO: renamed from: a */
    public static EnumC0486q2 m1404a(View view) {
        AbstractC6405j.m14278f(view, "<this>");
        return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? EnumC0486q2.INVISIBLE : m1405b(view.getVisibility());
    }

    /* JADX INFO: renamed from: b */
    public static EnumC0486q2 m1405b(int i11) {
        if (i11 == 0) {
            return EnumC0486q2.VISIBLE;
        }
        if (i11 == 4) {
            return EnumC0486q2.INVISIBLE;
        }
        if (i11 == 8) {
            return EnumC0486q2.GONE;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Unknown visibility "));
    }
}
