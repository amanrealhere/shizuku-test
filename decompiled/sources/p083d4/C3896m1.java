package p083d4;

import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: d4.m1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3896m1 {

    /* JADX INFO: renamed from: b */
    public static final C3896m1 f20457b = C3887j1.f20452g;

    /* JADX INFO: renamed from: a */
    public final C3890k1 f20458a;

    public C3896m1(WindowInsets windowInsets) {
        this.f20458a = new C3887j1(this, windowInsets);
    }

    /* JADX INFO: renamed from: f */
    public static C3896m1 m11308f(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        C3896m1 c3896m1 = new C3896m1(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            C3896m1 c3896m1M11290a = AbstractC3883i0.m11290a(view);
            C3890k1 c3890k1 = c3896m1.f20458a;
            c3890k1.mo11256o(c3896m1M11290a);
            c3890k1.mo11282d(view.getRootView());
            c3890k1.mo11257p(view.getWindowSystemUiVisibility());
        }
        return c3896m1;
    }

    /* JADX INFO: renamed from: a */
    public final int m11309a() {
        return this.f20458a.mo11253i().f30403d;
    }

    /* JADX INFO: renamed from: b */
    public final int m11310b() {
        return this.f20458a.mo11253i().f30400a;
    }

    /* JADX INFO: renamed from: c */
    public final int m11311c() {
        return this.f20458a.mo11253i().f30402c;
    }

    /* JADX INFO: renamed from: d */
    public final int m11312d() {
        return this.f20458a.mo11253i().f30401b;
    }

    /* JADX INFO: renamed from: e */
    public final WindowInsets m11313e() {
        C3890k1 c3890k1 = this.f20458a;
        if (c3890k1 instanceof AbstractC3869d1) {
            return ((AbstractC3869d1) c3890k1).f20436c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3896m1) {
            return Objects.equals(this.f20458a, ((C3896m1) obj).f20458a);
        }
        return false;
    }

    public final int hashCode() {
        C3890k1 c3890k1 = this.f20458a;
        if (c3890k1 == null) {
            return 0;
        }
        return c3890k1.hashCode();
    }

    public C3896m1() {
        this.f20458a = new C3890k1(this);
    }
}
