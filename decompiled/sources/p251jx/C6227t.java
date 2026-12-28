package p251jx;

import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10461t;
import p488uv.C10444k0;
import p489uw.C10473f;
import p511vw.AbstractC10811a;
import pw.C8291b0;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: jx.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C6227t extends C10444k0 implements InterfaceC6209b {

    /* JADX INFO: renamed from: A2 */
    public final InterfaceC6218k f27628A2;

    /* JADX INFO: renamed from: w2 */
    public final C8291b0 f27629w2;

    /* JADX INFO: renamed from: x2 */
    public final InterfaceC9244f f27630x2;

    /* JADX INFO: renamed from: y2 */
    public final C0178c f27631y2;

    /* JADX INFO: renamed from: z2 */
    public final C9249k f27632z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6227t(InterfaceC9209l containingDeclaration, C10444k0 c10444k0, InterfaceC9542h annotations, C10473f c10473f, EnumC9187c kind, C8291b0 proto, InterfaceC9244f nameResolver, C0178c typeTable, C9249k versionRequirementTable, InterfaceC6218k interfaceC6218k, InterfaceC9216o0 interfaceC9216o0) {
        super(containingDeclaration, c10444k0, annotations, c10473f, kind, interfaceC9216o0 == null ? InterfaceC9216o0.f38079L0 : interfaceC9216o0);
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(annotations, "annotations");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        AbstractC6405j.m14278f(versionRequirementTable, "versionRequirementTable");
        this.f27629w2 = proto;
        this.f27630x2 = nameResolver;
        this.f27631y2 = typeTable;
        this.f27632z2 = versionRequirementTable;
        this.f27628A2 = interfaceC6218k;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: A */
    public final AbstractC10811a mo14023A() {
        return this.f27629w2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: M */
    public final C0178c mo14025M() {
        return this.f27631y2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: S */
    public final InterfaceC9244f mo14026S() {
        return this.f27630x2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: U */
    public final InterfaceC6218k mo14027U() {
        return this.f27628A2;
    }

    @Override // p488uv.C10444k0, p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public final AbstractC10461t mo12642b1(EnumC9187c kind, InterfaceC9209l newOwner, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h annotations, C10473f c10473f) {
        C10473f c10473f2;
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(annotations, "annotations");
        C10444k0 c10444k0 = (C10444k0) interfaceC9227u;
        if (c10473f == null) {
            C10473f name = getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            c10473f2 = name;
        } else {
            c10473f2 = c10473f;
        }
        C6227t c6227t = new C6227t(newOwner, c10444k0, annotations, c10473f2, kind, this.f27629w2, this.f27630x2, this.f27631y2, this.f27632z2, this.f27628A2, interfaceC9216o0);
        c6227t.f41843o2 = this.f41843o2;
        return c6227t;
    }
}
