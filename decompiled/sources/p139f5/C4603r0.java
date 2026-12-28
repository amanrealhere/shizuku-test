package p139f5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0231q;
import java.util.Objects;
import p028b5.AbstractC1054w0;
import p028b5.C1006b;
import p028b5.C1048t0;
import p028b5.C1052v0;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4603r0 extends AbstractC1054w0 {

    /* JADX INFO: renamed from: g */
    public static final C4603r0 f22669g;

    /* JADX INFO: renamed from: h */
    public static final Object f22670h;

    /* JADX INFO: renamed from: e */
    public final AbstractC0220f f22671e;

    /* JADX INFO: renamed from: f */
    public final C4601q0 f22672f;

    static {
        C0216b c0216b = AbstractC0220f.f671b;
        f22669g = new C4603r0(C0231q.f701e, null);
        f22670h = new Object();
    }

    public C4603r0(AbstractC0220f abstractC0220f, C4601q0 c4601q0) {
        this.f22671e = abstractC0220f;
        this.f22672f = c4601q0;
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: d */
    public final C1048t0 mo2588d(int i11, C1048t0 c1048t0) {
        C4601q0 c4601q0M12054i = m12054i(i11);
        Long lValueOf = Long.valueOf(c4601q0M12054i.f22667b);
        long jM11367b = AbstractC3933g.m11367b(c4601q0M12054i.f22668c);
        C1006b c1006b = C1006b.f4190f;
        c1048t0.f4684a = lValueOf;
        c1048t0.f4685b = i11;
        c1048t0.f4686c = jM11367b;
        c1048t0.f4687d = 0L;
        c1048t0.f4689f = c1006b;
        c1048t0.f4688e = false;
        return c1048t0;
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: e */
    public final int mo2589e() {
        return mo2591g();
    }

    @Override // p028b5.AbstractC1054w0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4603r0)) {
            return false;
        }
        C4603r0 c4603r0 = (C4603r0) obj;
        return Objects.equals(this.f22671e, c4603r0.f22671e) && Objects.equals(this.f22672f, c4603r0.f22672f);
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: f */
    public final C1052v0 mo2590f(int i11, C1052v0 c1052v0) {
        C4601q0 c4601q0M12054i = m12054i(i11);
        c1052v0.m2598a(f22670h, c4601q0M12054i.f22666a, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0L, AbstractC3933g.m11367b(c4601q0M12054i.f22668c), i11, i11, 0L);
        return c1052v0;
    }

    @Override // p028b5.AbstractC1054w0
    /* JADX INFO: renamed from: g */
    public final int mo2591g() {
        return this.f22671e.size() + (this.f22672f == null ? 0 : 1);
    }

    @Override // p028b5.AbstractC1054w0
    public final int hashCode() {
        return Objects.hash(this.f22671e, this.f22672f);
    }

    /* JADX INFO: renamed from: i */
    public final C4601q0 m12054i(int i11) {
        C4601q0 c4601q0;
        AbstractC0220f abstractC0220f = this.f22671e;
        return (i11 != abstractC0220f.size() || (c4601q0 = this.f22672f) == null) ? (C4601q0) abstractC0220f.get(i11) : c4601q0;
    }
}
