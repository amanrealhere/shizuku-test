package p255k1;

import androidx.room.C0648i0;
import androidx.room.C0656l;
import p600z.AbstractC12936e0;
import p600z.C12958y;

/* JADX INFO: renamed from: k1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6259f {

    /* JADX INFO: renamed from: a */
    public final C0656l f27705a;

    /* JADX INFO: renamed from: b */
    public final C0648i0 f27706b;

    /* JADX INFO: renamed from: c */
    public final C12958y f27707c;

    /* JADX INFO: renamed from: d */
    public final C12958y f27708d;

    /* JADX INFO: renamed from: e */
    public final C12958y f27709e;

    /* JADX INFO: renamed from: f */
    public final C12958y f27710f;

    public C6259f(C0656l c0656l, C0648i0 c0648i0) {
        this.f27705a = c0656l;
        this.f27706b = c0648i0;
        int i11 = AbstractC12936e0.f47852a;
        this.f27707c = new C12958y();
        this.f27708d = new C12958y();
        this.f27709e = new C12958y();
        this.f27710f = new C12958y();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14116a() {
        return this.f27707c.m22502h() || this.f27709e.m22502h() || this.f27708d.m22502h();
    }

    /* JADX INFO: renamed from: b */
    public final void m14117b(C12958y c12958y, Object obj) {
        if (c12958y.m22495a(obj) && this.f27707c.f47930d + this.f27708d.f47930d + this.f27709e.f47930d == 1) {
            this.f27705a.invoke(new C0648i0(0, this, C6259f.class, "invalidateNodes", "invalidateNodes()V", 0, 24));
        }
    }
}
