package p226ix;

import aq.C0726b0;
import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p086d7.C3950h;
import p130ex.InterfaceC4354o;
import p202hx.C5490c0;
import p202hx.C5500k;
import p251jx.C6225r;
import p271kx.C6452l;
import p407qw.C8724a;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9197f0;
import p488uv.AbstractC10426b0;
import p489uw.C10470c;
import pw.C8303f0;
import pw.C8309h0;
import pw.C8322n0;
import pw.C8324o0;
import rw.C9246h;

/* JADX INFO: renamed from: ix.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5897c extends AbstractC10426b0 implements InterfaceC9197f0 {

    /* JADX INFO: renamed from: H */
    public final C8724a f26485H;

    /* JADX INFO: renamed from: L */
    public final C9246h f26486L;

    /* JADX INFO: renamed from: M */
    public final C0726b0 f26487M;

    /* JADX INFO: renamed from: Q */
    public C8309h0 f26488Q;

    /* JADX INFO: renamed from: X */
    public C6225r f26489X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5897c(C10470c fqName, C6452l c6452l, InterfaceC9182a0 module, C8309h0 c8309h0, C8724a c8724a) {
        super(module, fqName);
        AbstractC6405j.m14278f(fqName, "fqName");
        AbstractC6405j.m14278f(module, "module");
        this.f26485H = c8724a;
        C8324o0 c8324o0 = c8309h0.f35042d;
        AbstractC6405j.m14277e(c8324o0, "getStrings(...)");
        C8322n0 c8322n0 = c8309h0.f35043e;
        AbstractC6405j.m14277e(c8322n0, "getQualifiedNames(...)");
        C9246h c9246h = new C9246h(c8324o0, c8322n0);
        this.f26486L = c9246h;
        this.f26487M = new C0726b0(c8309h0, c9246h, c8724a, new C5490c0(this));
        this.f26488Q = c8309h0;
    }

    @Override // p432rv.InterfaceC9197f0
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo13477O() {
        C6225r c6225r = this.f26489X;
        if (c6225r != null) {
            return c6225r;
        }
        AbstractC6405j.m14283k("_memberScope");
        throw null;
    }

    /* JADX INFO: renamed from: a1 */
    public final void m13482a1(C5500k components) {
        AbstractC6405j.m14278f(components, "components");
        C8309h0 c8309h0 = this.f26488Q;
        if (c8309h0 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f26488Q = null;
        C8303f0 c8303f0 = c8309h0.f35044f;
        AbstractC6405j.m14277e(c8303f0, "getPackage(...)");
        this.f26489X = new C6225r(this, c8303f0, this.f26486L, this.f26485H, null, components, "scope of " + this, new C3950h(7, this));
    }

    @Override // p488uv.AbstractC10426b0, p488uv.AbstractC10447m, p031b8.AbstractC1084g
    public final String toString() {
        return "builtins package fragment for " + this.f41696f + " from " + AbstractC1226e.m2949j(this);
    }
}
