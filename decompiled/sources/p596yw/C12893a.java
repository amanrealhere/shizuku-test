package p596yw;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import mx.C7398f;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.C6993i0;
import p295lx.InterfaceC7001m0;
import p329nx.C7694l;
import p329nx.EnumC7690h;
import p360ox.InterfaceC8061c;

/* JADX INFO: renamed from: yw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12893a extends AbstractC6977b0 implements InterfaceC8061c {

    /* JADX INFO: renamed from: b */
    public final AbstractC7007p0 f47654b;

    /* JADX INFO: renamed from: c */
    public final C12895c f47655c;

    /* JADX INFO: renamed from: d */
    public final boolean f47656d;

    /* JADX INFO: renamed from: e */
    public final C6993i0 f47657e;

    public C12893a(AbstractC7007p0 typeProjection, C12895c c12895c, boolean z9, C6993i0 attributes) {
        AbstractC6405j.m14278f(typeProjection, "typeProjection");
        AbstractC6405j.m14278f(attributes, "attributes");
        this.f47654b = typeProjection;
        this.f47655c = c12895c;
        this.f47656d = z9;
        this.f47657e = attributes;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        if (z9 == this.f47656d) {
            return this;
        }
        return new C12893a(this.f47654b, this.f47655c, z9, this.f47657e);
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return new C12893a(this.f47654b, this.f47655c, this.f47656d, newAttributes);
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo14019O() {
        return C7694l.m16249a(EnumC7690h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: R */
    public final List mo15166R() {
        return C7339v.f30921a;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: a0 */
    public final C6993i0 mo15167a0() {
        return this.f47657e;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: i0 */
    public final InterfaceC7001m0 mo15168i0() {
        return this.f47655c;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        return this.f47656d;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C12893a(this.f47654b.mo15192d(kotlinTypeRefiner), this.f47655c, this.f47656d, this.f47657e);
    }

    @Override // p295lx.AbstractC6977b0
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.f47654b);
        sb2.append(')');
        sb2.append(this.f47656d ? "?" : "");
        return sb2.toString();
    }

    @Override // p295lx.AbstractC6977b0, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: u0 */
    public final AbstractC6978b1 mo14021u0(boolean z9) {
        if (z9 == this.f47656d) {
            return this;
        }
        return new C12893a(this.f47654b, this.f47655c, z9, this.f47657e);
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC6978b1 mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C12893a(this.f47654b.mo15192d(kotlinTypeRefiner), this.f47655c, this.f47656d, this.f47657e);
    }
}
