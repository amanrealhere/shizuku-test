package p329nx;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7398f;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7022x;
import p295lx.C6993i0;
import p295lx.InterfaceC7001m0;

/* JADX INFO: renamed from: nx.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7691i extends AbstractC6977b0 {

    /* JADX INFO: renamed from: H */
    public final String f32160H;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7001m0 f32161b;

    /* JADX INFO: renamed from: c */
    public final C7689g f32162c;

    /* JADX INFO: renamed from: d */
    public final EnumC7693k f32163d;

    /* JADX INFO: renamed from: e */
    public final List f32164e;

    /* JADX INFO: renamed from: f */
    public final boolean f32165f;

    /* JADX INFO: renamed from: s */
    public final String[] f32166s;

    public C7691i(InterfaceC7001m0 interfaceC7001m0, C7689g c7689g, EnumC7693k kind, List arguments, boolean z9, String... formatParams) {
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(arguments, "arguments");
        AbstractC6405j.m14278f(formatParams, "formatParams");
        this.f32161b = interfaceC7001m0;
        this.f32162c = c7689g;
        this.f32163d = kind;
        this.f32164e = arguments;
        this.f32165f = z9;
        this.f32166s = formatParams;
        String strM16247a = kind.m16247a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f32160H = String.format(strM16247a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // p295lx.AbstractC6977b0, p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: A0 */
    public final AbstractC6978b1 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return this;
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14021u0(boolean z9) {
        String[] strArr = this.f32166s;
        return new C7691i(this.f32161b, this.f32162c, this.f32163d, this.f32164e, z9, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p295lx.AbstractC6977b0
    /* JADX INFO: renamed from: E0 */
    public final AbstractC6977b0 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return this;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo14019O() {
        return this.f32162c;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: R */
    public final List mo15166R() {
        return this.f32164e;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: a0 */
    public final C6993i0 mo15167a0() {
        C6993i0.f30074b.getClass();
        return C6993i0.f30075c;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: i0 */
    public final InterfaceC7001m0 mo15168i0() {
        return this.f32161b;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        return this.f32165f;
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC6978b1 mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
