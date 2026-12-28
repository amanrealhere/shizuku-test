package p471u6;

import android.graphics.Rect;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3896m1;
import p455t6.C9749b;

/* JADX INFO: renamed from: u6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C10045j {

    /* JADX INFO: renamed from: a */
    public final C9749b f41085a;

    /* JADX INFO: renamed from: b */
    public final C3896m1 f41086b;

    public C10045j(Rect rect, C3896m1 c3896m1) {
        this.f41085a = new C9749b(rect);
        this.f41086b = c3896m1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C10045j.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        C10045j c10045j = (C10045j) obj;
        return AbstractC6405j.m14274b(this.f41085a, c10045j.f41085a) && AbstractC6405j.m14274b(this.f41086b, c10045j.f41086b);
    }

    public final int hashCode() {
        return this.f41086b.hashCode() + (this.f41085a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f41085a + ", windowInsetsCompat=" + this.f41086b + ')';
    }
}
