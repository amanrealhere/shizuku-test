package p251jx;

import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p129ew.C4328o;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p488uv.C10438h0;
import p489uw.C10473f;
import p511vw.AbstractC10811a;
import pw.C8314j0;
import rw.AbstractC9242d;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: jx.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C6226s extends C10438h0 implements InterfaceC6209b {

    /* JADX INFO: renamed from: t2 */
    public final C8314j0 f27623t2;

    /* JADX INFO: renamed from: u2 */
    public final InterfaceC9244f f27624u2;

    /* JADX INFO: renamed from: v2 */
    public final C0178c f27625v2;

    /* JADX INFO: renamed from: w2 */
    public final C9249k f27626w2;

    /* JADX INFO: renamed from: x2 */
    public final InterfaceC6218k f27627x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6226s(InterfaceC9209l containingDeclaration, InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h annotations, EnumC9237z modality, C4328o visibility, boolean z9, C10473f name, EnumC9187c kind, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, C8314j0 proto, InterfaceC9244f nameResolver, C0178c typeTable, C9249k versionRequirementTable, InterfaceC6218k interfaceC6218k) {
        super(containingDeclaration, interfaceC9212m0, annotations, modality, visibility, z9, name, kind, InterfaceC9216o0.f38079L0, z11, z12, z15, z13, z14);
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(annotations, "annotations");
        AbstractC6405j.m14278f(modality, "modality");
        AbstractC6405j.m14278f(visibility, "visibility");
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        AbstractC6405j.m14278f(versionRequirementTable, "versionRequirementTable");
        this.f27623t2 = proto;
        this.f27624u2 = nameResolver;
        this.f27625v2 = typeTable;
        this.f27626w2 = versionRequirementTable;
        this.f27627x2 = interfaceC6218k;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: A */
    public final AbstractC10811a mo14023A() {
        return this.f27623t2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: M */
    public final C0178c mo14025M() {
        return this.f27625v2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: S */
    public final InterfaceC9244f mo14026S() {
        return this.f27624u2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: U */
    public final InterfaceC6218k mo14027U() {
        return this.f27627x2;
    }

    @Override // p488uv.C10438h0
    /* JADX INFO: renamed from: b1 */
    public final C10438h0 mo12653b1(InterfaceC9209l newOwner, EnumC9237z newModality, C4328o newVisibility, InterfaceC9212m0 interfaceC9212m0, EnumC9187c kind, C10473f newName) {
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(newModality, "newModality");
        AbstractC6405j.m14278f(newVisibility, "newVisibility");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(newName, "newName");
        return new C6226s(newOwner, interfaceC9212m0, getAnnotations(), newModality, newVisibility, this.f41754s, newName, kind, this.f41739V1, this.f41743h2, isExternal(), this.f41746k2, this.f41744i2, this.f27623t2, this.f27624u2, this.f27625v2, this.f27626w2, this.f27627x2);
    }

    @Override // p488uv.C10438h0, p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return AbstractC9242d.f38122E.mo337d(this.f27623t2.f35105d).booleanValue();
    }
}
