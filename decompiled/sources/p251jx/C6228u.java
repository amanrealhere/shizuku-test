package p251jx;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p129ew.C4328o;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7027z0;
import p295lx.C6993i0;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p329nx.C7691i;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p488uv.AbstractC10433f;
import p488uv.C10429d;
import p488uv.C10431e;
import p489uw.C10473f;
import p511vw.AbstractC10811a;
import pw.C8338v0;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: jx.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C6228u extends AbstractC10433f implements InterfaceC6219l {

    /* JADX INFO: renamed from: Q */
    public final C8338v0 f27633Q;

    /* JADX INFO: renamed from: V1 */
    public final InterfaceC6218k f27634V1;

    /* JADX INFO: renamed from: X */
    public final InterfaceC9244f f27635X;

    /* JADX INFO: renamed from: Y */
    public final C0178c f27636Y;

    /* JADX INFO: renamed from: Z */
    public final C9249k f27637Z;

    /* JADX INFO: renamed from: h2 */
    public AbstractC6977b0 f27638h2;

    /* JADX INFO: renamed from: i2 */
    public AbstractC6977b0 f27639i2;

    /* JADX INFO: renamed from: j2 */
    public List f27640j2;

    /* JADX INFO: renamed from: k2 */
    public AbstractC6977b0 f27641k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6228u(InterfaceC6456p storageManager, InterfaceC9209l containingDeclaration, InterfaceC9542h interfaceC9542h, C10473f c10473f, C4328o visibility, C8338v0 proto, InterfaceC9244f nameResolver, C0178c typeTable, C9249k versionRequirementTable, InterfaceC6218k interfaceC6218k) {
        super(storageManager, containingDeclaration, interfaceC9542h, c10473f, visibility);
        AbstractC6405j.m14278f(storageManager, "storageManager");
        AbstractC6405j.m14278f(containingDeclaration, "containingDeclaration");
        AbstractC6405j.m14278f(visibility, "visibility");
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(typeTable, "typeTable");
        AbstractC6405j.m14278f(versionRequirementTable, "versionRequirementTable");
        this.f27633Q = proto;
        this.f27635X = nameResolver;
        this.f27636Y = typeTable;
        this.f27637Z = versionRequirementTable;
        this.f27634V1 = interfaceC6218k;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: A */
    public final AbstractC10811a mo14023A() {
        return this.f27633Q;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: M */
    public final C0178c mo14025M() {
        return this.f27636Y;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: S */
    public final InterfaceC9244f mo14026S() {
        return this.f27635X;
    }

    @Override // p251jx.InterfaceC6219l
    /* JADX INFO: renamed from: U */
    public final InterfaceC6218k mo14027U() {
        return this.f27634V1;
    }

    /* JADX INFO: renamed from: Z0 */
    public final InterfaceC9196f m14050Z0() {
        if (AbstractC6979c.m15149k(m14051a1())) {
            return null;
        }
        InterfaceC9203i interfaceC9203iMo13435f = m14051a1().mo15168i0().mo13435f();
        if (interfaceC9203iMo13435f instanceof InterfaceC9196f) {
            return (InterfaceC9196f) interfaceC9203iMo13435f;
        }
        return null;
    }

    /* JADX INFO: renamed from: a1 */
    public final AbstractC6977b0 m14051a1() {
        AbstractC6977b0 abstractC6977b0 = this.f27639i2;
        if (abstractC6977b0 != null) {
            return abstractC6977b0;
        }
        AbstractC6405j.m14283k("expandedType");
        throw null;
    }

    /* JADX INFO: renamed from: b1 */
    public final AbstractC6977b0 m14052b1() {
        AbstractC6977b0 abstractC6977b0 = this.f27638h2;
        if (abstractC6977b0 != null) {
            return abstractC6977b0;
        }
        AbstractC6405j.m14283k("underlyingType");
        throw null;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m14053c1(List list, AbstractC6977b0 underlyingType, AbstractC6977b0 expandedType) {
        InterfaceC4354o interfaceC4354oMo13454w0;
        AbstractC6977b0 abstractC6977b0M15161w;
        AbstractC6405j.m14278f(underlyingType, "underlyingType");
        AbstractC6405j.m14278f(expandedType, "expandedType");
        this.f41704H = list;
        this.f27638h2 = underlyingType;
        this.f27639i2 = expandedType;
        this.f27640j2 = AbstractC9231w.m18476c(this);
        InterfaceC9196f interfaceC9196fM14050Z0 = m14050Z0();
        if (interfaceC9196fM14050Z0 == null || (interfaceC4354oMo13454w0 = interfaceC9196fM14050Z0.mo13454w0()) == null) {
            interfaceC4354oMo13454w0 = C4353n.f21720b;
        }
        InterfaceC4354o interfaceC4354o = interfaceC4354oMo13454w0;
        C10429d c10429d = new C10429d();
        C7691i c7691i = AbstractC7027z0.f30127a;
        if (C7694l.m16254f(this)) {
            abstractC6977b0M15161w = C7694l.m16251c(EnumC7693k.UNABLE_TO_SUBSTITUTE_TYPE, toString());
        } else {
            InterfaceC7001m0 interfaceC7001m0Mo13451s = mo13451s();
            if (interfaceC7001m0Mo13451s == null) {
                AbstractC7027z0.m15226a(12);
                throw null;
            }
            List listM15229d = AbstractC7027z0.m15229d(((C10431e) interfaceC7001m0Mo13451s).getParameters());
            C6993i0.f30074b.getClass();
            abstractC6977b0M15161w = AbstractC6979c.m15161w(C6993i0.f30075c, interfaceC7001m0Mo13451s, listM15229d, false, interfaceC4354o, c10429d);
        }
        this.f27641k2 = abstractC6977b0M15161w;
    }

    @Override // p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: d */
    public final InterfaceC9211m mo14054d(C7021w0 substitutor) {
        AbstractC6405j.m14278f(substitutor, "substitutor");
        if (substitutor.f30118a.mo15198e()) {
            return this;
        }
        InterfaceC9209l interfaceC9209lMo14041j = mo14041j();
        AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
        InterfaceC9542h annotations = getAnnotations();
        AbstractC6405j.m14277e(annotations, "<get-annotations>(...)");
        C10473f name = getName();
        AbstractC6405j.m14277e(name, "getName(...)");
        C6228u c6228u = new C6228u(this.f41706f, interfaceC9209lMo14041j, annotations, name, this.f41707s, this.f27633Q, this.f27635X, this.f27636Y, this.f27637Z, this.f27634V1);
        List listMo13448p = mo13448p();
        AbstractC6977b0 abstractC6977b0M14052b1 = m14052b1();
        EnumC6981c1 enumC6981c1 = EnumC6981c1.INVARIANT;
        c6228u.m14053c1(listMo13448p, AbstractC6979c.m15140b(substitutor.m15221g(abstractC6977b0M14052b1, enumC6981c1)), AbstractC6979c.m15140b(substitutor.m15221g(m14051a1(), enumC6981c1)));
        return c6228u;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: n */
    public final AbstractC6977b0 mo14055n() {
        AbstractC6977b0 abstractC6977b0 = this.f27641k2;
        if (abstractC6977b0 != null) {
            return abstractC6977b0;
        }
        AbstractC6405j.m14283k("defaultTypeImpl");
        throw null;
    }
}
