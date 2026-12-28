package p363p0;

import android.view.View;
import java.util.LinkedHashMap;
import p003a2.C0069z0;
import p042c2.AbstractC1426f;
import p042c2.C1439j0;
import p081d2.AbstractC3787q0;
import p104dv.AbstractC4040a;
import p134f0.C4464k;
import p271kx.C6455o;
import p299m1.AbstractC7041c;
import p299m1.InterfaceC7062n;

/* JADX INFO: renamed from: p0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8076b extends AbstractC8090p implements InterfaceC8087m {

    /* JADX INFO: renamed from: p2 */
    public C8086l f34156p2;

    /* JADX INFO: renamed from: q2 */
    public C8088n f34157q2;

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        C8086l c8086l = this.f34156p2;
        if (c8086l != null) {
            mo17163x();
            C6455o c6455o = c8086l.f34192d;
            C8088n c8088n = (C8088n) ((LinkedHashMap) c6455o.f28242b).get(this);
            if (c8088n != null) {
                c8088n.m17174c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c6455o.f28242b;
                C8088n c8088n2 = (C8088n) linkedHashMap.get(this);
                if (c8088n2 != null) {
                }
                linkedHashMap.remove(this);
                c8086l.f34191c.add(c8088n);
            }
        }
    }

    @Override // p363p0.AbstractC8090p
    /* JADX INFO: renamed from: v0 */
    public final void mo17164v0(C4464k c4464k, long j11, float f11) {
        C8086l c8086lM17178a = this.f34156p2;
        if (c8086lM17178a == null) {
            c8086lM17178a = AbstractC8094t.m17178a(AbstractC8094t.m17179b((View) AbstractC1426f.m3124i(this, AbstractC3787q0.f20156f)));
            this.f34156p2 = c8086lM17178a;
        }
        C8088n c8088nM17171a = c8086lM17178a.m17171a(this);
        int iM11465b = AbstractC4040a.m11465b(f11);
        long jM11612T = this.f34205i2.m11612T();
        this.f34206j2.invoke();
        c8088nM17171a.m17173b(c4464k, this.f34202V1, j11, iM11465b, jM11612T, 0.1f, new C0069z0(18, this));
        this.f34157q2 = c8088nM17171a;
        AbstractC1426f.m3129n(this);
    }

    @Override // p363p0.AbstractC8090p
    /* JADX INFO: renamed from: w0 */
    public final void mo17165w0(C1439j0 c1439j0) {
        InterfaceC7062n interfaceC7062nM15564q = c1439j0.f5805a.f32515b.m15564q();
        C8088n c8088n = this.f34157q2;
        if (c8088n != null) {
            long j11 = this.f34209m2;
            long jM11612T = this.f34205i2.m11612T();
            this.f34206j2.invoke();
            c8088n.m17176e(j11, jM11612T, 0.1f);
            c8088n.draw(AbstractC7041c.m15258a(interfaceC7062nM15564q));
        }
    }

    @Override // p363p0.InterfaceC8087m
    /* JADX INFO: renamed from: x */
    public final void mo17163x() {
        this.f34157q2 = null;
        AbstractC1426f.m3129n(this);
    }

    @Override // p363p0.AbstractC8090p
    /* JADX INFO: renamed from: y0 */
    public final void mo17166y0(C4464k c4464k) {
        C8088n c8088n = this.f34157q2;
        if (c8088n != null) {
            c8088n.m17175d();
        }
    }
}
