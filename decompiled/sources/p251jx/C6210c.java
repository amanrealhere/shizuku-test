package p251jx;

import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10461t;
import p488uv.C10439i;
import p489uw.C10473f;
import p511vw.AbstractC10811a;
import pw.C8321n;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: jx.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6210c extends C10439i implements InterfaceC6209b {

    /* JADX INFO: renamed from: A2 */
    public final C9249k f27561A2;

    /* JADX INFO: renamed from: B2 */
    public final InterfaceC6218k f27562B2;

    /* JADX INFO: renamed from: x2 */
    public final C8321n f27563x2;

    /* JADX INFO: renamed from: y2 */
    public final InterfaceC9244f f27564y2;

    /* JADX INFO: renamed from: z2 */
    public final C0178c f27565z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6210c(InterfaceC9196f containingDeclaration, InterfaceC9207k interfaceC9207k, InterfaceC9542h annotations, boolean z9, EnumC9187c kind, C8321n proto, InterfaceC9244f nameResolver, C0178c typeTable, C9249k versionRequirementTable, InterfaceC6218k interfaceC6218k, InterfaceC9216o0 interfaceC9216o0) {
        super(containingDeclaration, interfaceC9207k, annotations, z9, kind, interfaceC9216o0 == null ? InterfaceC9216o0.f38079L0 : interfaceC9216o0);
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(annotations, "annotations");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        AbstractC6405j.m14278f(versionRequirementTable, "versionRequirementTable");
        this.f27563x2 = proto;
        this.f27564y2 = nameResolver;
        this.f27565z2 = typeTable;
        this.f27561A2 = versionRequirementTable;
        this.f27562B2 = interfaceC6218k;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: A */
    public final AbstractC10811a mo14023A() {
        return this.f27563x2;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: J */
    public final boolean mo14024J() {
        return false;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: M */
    public final C0178c mo14025M() {
        return this.f27565z2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: S */
    public final InterfaceC9244f mo14026S() {
        return this.f27564y2;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: U */
    public final InterfaceC6218k mo14027U() {
        return this.f27562B2;
    }

    @Override // p488uv.C10439i, p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public final /* bridge */ /* synthetic */ AbstractC10461t mo12642b1(EnumC9187c enumC9187c, InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        return m14028q1(interfaceC9209l, interfaceC9227u, enumC9187c, interfaceC9542h, interfaceC9216o0);
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return false;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    public final boolean isInline() {
        return false;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    public final boolean isSuspend() {
        return false;
    }

    @Override // p488uv.C10439i
    /* JADX INFO: renamed from: k1 */
    public final /* bridge */ /* synthetic */ C10439i mo12642b1(EnumC9187c enumC9187c, InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        return m14028q1(interfaceC9209l, interfaceC9227u, enumC9187c, interfaceC9542h, interfaceC9216o0);
    }

    /* JADX INFO: renamed from: q1 */
    public final C6210c m14028q1(InterfaceC9209l newOwner, InterfaceC9227u interfaceC9227u, EnumC9187c kind, InterfaceC9542h annotations, InterfaceC9216o0 interfaceC9216o0) {
        AbstractC6405j.m14278f(newOwner, "newOwner");
        AbstractC6405j.m14278f(kind, "kind");
        AbstractC6405j.m14278f(annotations, "annotations");
        C6210c c6210c = new C6210c((InterfaceC9196f) newOwner, (InterfaceC9207k) interfaceC9227u, annotations, this.f41756w2, kind, this.f27563x2, this.f27564y2, this.f27565z2, this.f27561A2, this.f27562B2, interfaceC9216o0);
        c6210c.f41843o2 = this.f41843o2;
        return c6210c;
    }
}
