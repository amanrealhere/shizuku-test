package p450t0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p600z.C12954u;
import p600z.C12957x;

/* JADX INFO: renamed from: t0.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9641g1 {

    /* JADX INFO: renamed from: a */
    public int f39796a;

    /* JADX INFO: renamed from: b */
    public C9675s f39797b;

    /* JADX INFO: renamed from: c */
    public C9625c f39798c;

    /* JADX INFO: renamed from: d */
    public Function2 f39799d;

    /* JADX INFO: renamed from: e */
    public int f39800e;

    /* JADX INFO: renamed from: f */
    public C12954u f39801f;

    /* JADX INFO: renamed from: g */
    public C12957x f39802g;

    public C9641g1(C9675s c9675s) {
        this.f39797b = c9675s;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18789a(C9618a0 c9618a0, C12957x c12957x) {
        AbstractC6405j.m14276d(c9618a0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        InterfaceC9689w1 interfaceC9689w1 = c9618a0.f39743c;
        if (interfaceC9689w1 == null) {
            interfaceC9689w1 = C9664o0.f39924f;
        }
        return !interfaceC9689w1.mo18883a(c9618a0.m18738g().f40023f, c12957x.m22490e(c9618a0));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m18790b() {
        if (this.f39797b != null) {
            C9625c c9625c = this.f39798c;
            if (c9625c != null ? c9625c.m18741a() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC9649j0 m18791c(Object obj) {
        EnumC9649j0 enumC9649j0M18955p;
        C9675s c9675s = this.f39797b;
        return (c9675s == null || (enumC9649j0M18955p = c9675s.m18955p(this, obj)) == null) ? EnumC9649j0.IGNORED : enumC9649j0M18955p;
    }

    /* JADX INFO: renamed from: d */
    public final void m18792d() {
        C9675s c9675s = this.f39797b;
        if (c9675s != null) {
            c9675s.f39982V1 = true;
        }
        this.f39797b = null;
        this.f39801f = null;
        this.f39802g = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m18793e(boolean z9) {
        if (z9) {
            this.f39796a |= 32;
        } else {
            this.f39796a &= -33;
        }
    }
}
