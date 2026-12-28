package androidx.fragment.app;

import android.view.View;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.fragment.app.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0451i {

    /* JADX INFO: renamed from: a */
    public final C0470m2 f1916a;

    public AbstractC0451i(C0470m2 operation) {
        AbstractC6405j.m14278f(operation, "operation");
        this.f1916a = operation;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1336a() {
        EnumC0486q2 enumC0486q2M1404a;
        C0470m2 c0470m2 = this.f1916a;
        View view = c0470m2.f1987c.mView;
        if (view != null) {
            EnumC0486q2.Companion.getClass();
            enumC0486q2M1404a = C0478o2.m1404a(view);
        } else {
            enumC0486q2M1404a = null;
        }
        EnumC0486q2 enumC0486q2 = c0470m2.f1985a;
        if (enumC0486q2M1404a == enumC0486q2) {
            return true;
        }
        EnumC0486q2 enumC0486q3 = EnumC0486q2.VISIBLE;
        return (enumC0486q2M1404a == enumC0486q3 || enumC0486q2 == enumC0486q3) ? false : true;
    }
}
