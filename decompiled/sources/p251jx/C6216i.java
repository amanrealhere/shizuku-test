package p251jx;

import androidx.room.C0656l;
import aq.C0726b0;
import bw.C1219i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mx.C7398f;
import mx.C7404l;
import p010a9.C0178c;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p130ex.AbstractC4355p;
import p130ex.C4353n;
import p130ex.C4358s;
import p130ex.InterfaceC4354o;
import p159fx.C4905a;
import p202hx.AbstractC5514y;
import p202hx.C5500k;
import p202hx.C5501l;
import p202hx.C5502m;
import p202hx.C5512w;
import p225iw.C5876h;
import p271kx.C6448h;
import p271kx.C6449i;
import p271kx.C6452l;
import p295lx.AbstractC6977b0;
import p295lx.InterfaceC7001m0;
import p432rv.AbstractC9226t0;
import p432rv.C9214n0;
import p432rv.C9218p0;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p488uv.AbstractC10425b;
import p488uv.C10439i;
import p488uv.C10462u;
import p489uw.C10469b;
import p489uw.C10473f;
import p522w9.AbstractC11190md;
import p522w9.AbstractC11400y1;
import p522w9.AbstractC11418z1;
import p545x9.AbstractC11722f8;
import p545x9.AbstractC11734g8;
import p622zv.EnumC13187c;
import pw.C8307g1;
import pw.C8315k;
import pw.C8334t0;
import pw.C8346z0;
import pw.EnumC8297d0;
import pw.EnumC8310h1;
import pw.EnumC8313j;
import rw.AbstractC9239a;
import rw.AbstractC9242d;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: jx.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6216i extends AbstractC10425b implements InterfaceC9209l {

    /* JADX INFO: renamed from: H */
    public final C10469b f27578H;

    /* JADX INFO: renamed from: L */
    public final EnumC9237z f27579L;

    /* JADX INFO: renamed from: M */
    public final C4328o f27580M;

    /* JADX INFO: renamed from: Q */
    public final EnumC9199g f27581Q;

    /* JADX INFO: renamed from: V1 */
    public final C9214n0 f27582V1;

    /* JADX INFO: renamed from: X */
    public final C5502m f27583X;

    /* JADX INFO: renamed from: Y */
    public final AbstractC4355p f27584Y;

    /* JADX INFO: renamed from: Z */
    public final C5876h f27585Z;

    /* JADX INFO: renamed from: e */
    public final C8315k f27586e;

    /* JADX INFO: renamed from: f */
    public final AbstractC9239a f27587f;

    /* JADX INFO: renamed from: h2 */
    public final C0726b0 f27588h2;

    /* JADX INFO: renamed from: i2 */
    public final InterfaceC9209l f27589i2;

    /* JADX INFO: renamed from: j2 */
    public final C6448h f27590j2;

    /* JADX INFO: renamed from: k2 */
    public final C6449i f27591k2;

    /* JADX INFO: renamed from: l2 */
    public final C6448h f27592l2;

    /* JADX INFO: renamed from: m2 */
    public final C5512w f27593m2;

    /* JADX INFO: renamed from: n2 */
    public final InterfaceC9542h f27594n2;

    /* JADX INFO: renamed from: s */
    public final InterfaceC9216o0 f27595s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6216i(C5502m outerContext, C8315k classProto, InterfaceC9244f nameResolver, AbstractC9239a abstractC9239a, InterfaceC9216o0 sourceElement) {
        EnumC9199g enumC9199g;
        AbstractC4355p c4358s;
        super(((C5500k) outerContext.f25308a).f25281a, AbstractC11400y1.m20675a(nameResolver, classProto.f35135e).m19758f());
        AbstractC6405j.m14278f(outerContext, "outerContext");
        AbstractC6405j.m14278f(classProto, "classProto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(sourceElement, "sourceElement");
        this.f27586e = classProto;
        this.f27587f = abstractC9239a;
        this.f27595s = sourceElement;
        this.f27578H = AbstractC11400y1.m20675a(nameResolver, classProto.f35135e);
        this.f27579L = C5501l.m13027e((EnumC8297d0) AbstractC9242d.f38138e.mo337d(classProto.f35134d));
        this.f27580M = AbstractC11418z1.m20685a((EnumC8310h1) AbstractC9242d.f38137d.mo337d(classProto.f35134d));
        EnumC8313j enumC8313j = (EnumC8313j) AbstractC9242d.f38139f.mo337d(classProto.f35134d);
        switch (enumC8313j == null ? -1 : AbstractC5514y.f25350b[enumC8313j.ordinal()]) {
            case 1:
                enumC9199g = EnumC9199g.CLASS;
                break;
            case 2:
                enumC9199g = EnumC9199g.INTERFACE;
                break;
            case 3:
                enumC9199g = EnumC9199g.ENUM_CLASS;
                break;
            case 4:
                enumC9199g = EnumC9199g.ENUM_ENTRY;
                break;
            case 5:
                enumC9199g = EnumC9199g.ANNOTATION_CLASS;
                break;
            case 6:
            case 7:
                enumC9199g = EnumC9199g.OBJECT;
                break;
            default:
                enumC9199g = EnumC9199g.CLASS;
                break;
        }
        EnumC9199g enumC9199g2 = enumC9199g;
        this.f27581Q = enumC9199g2;
        List list = classProto.f35148s;
        AbstractC6405j.m14277e(list, "getTypeParameterList(...)");
        C8346z0 c8346z0 = classProto.f35149s2;
        AbstractC6405j.m14277e(c8346z0, "getTypeTable(...)");
        C0178c c0178c = new C0178c(c8346z0);
        C9249k c9249k = C9249k.f38171b;
        C8307g1 c8307g1 = classProto.f35151u2;
        AbstractC6405j.m14277e(c8307g1, "getVersionRequirementTable(...)");
        C5502m c5502mM13033a = outerContext.m13033a(this, list, nameResolver, c0178c, AbstractC11734g8.m21033a(c8307g1), abstractC9239a);
        C5500k c5500k = (C5500k) c5502mM13033a.f25308a;
        this.f27583X = c5502mM13033a;
        boolean zBooleanValue = AbstractC9242d.f38146m.mo337d(classProto.f35134d).booleanValue();
        EnumC9199g enumC9199g3 = EnumC9199g.ENUM_CLASS;
        int i11 = 0;
        if (enumC9199g2 == enumC9199g3) {
            c4358s = new C4358s(c5500k.f25281a, this, zBooleanValue || AbstractC6405j.m14274b(c5500k.f25299s.mo13029b(), Boolean.TRUE));
        } else {
            c4358s = C4353n.f21720b;
        }
        this.f27584Y = c4358s;
        this.f27585Z = new C5876h(this);
        C9218p0 c9218p0 = C9214n0.f38074d;
        C6452l storageManager = c5500k.f25281a;
        C6452l c6452l = c5500k.f25281a;
        ((C7404l) c5500k.f25297q).getClass();
        C0656l c0656l = new C0656l(1, this, C6215h.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0, 9);
        c9218p0.getClass();
        AbstractC6405j.m14278f(storageManager, "storageManager");
        this.f27582V1 = new C9214n0(this, storageManager, c0656l);
        this.f27588h2 = enumC9199g2 == enumC9199g3 ? new C0726b0(this) : null;
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) outerContext.f25310c;
        this.f27589i2 = interfaceC9209l;
        C6211d c6211d = new C6211d(this, i11);
        c6452l.getClass();
        this.f27590j2 = new C6448h(c6452l, c6211d);
        this.f27591k2 = new C6449i(c6452l, new C6211d(this, 1));
        new C6448h(c6452l, new C6211d(this, 2));
        c6452l.m14337a(new C6211d(this, 3));
        this.f27592l2 = new C6448h(c6452l, new C6211d(this, 4));
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c5502mM13033a.f25309b;
        C0178c c0178c2 = (C0178c) c5502mM13033a.f25311d;
        C6216i c6216i = interfaceC9209l instanceof C6216i ? (C6216i) interfaceC9209l : null;
        this.f27593m2 = new C5512w(classProto, interfaceC9244f, c0178c2, sourceElement, c6216i != null ? c6216i.f27593m2 : null);
        this.f27594n2 = !AbstractC9242d.f38136c.mo337d(classProto.f35134d).booleanValue() ? C9541g.f39176a : new C6230w(c6452l, new C6211d(this, 5));
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: B0 */
    public final boolean mo13438B0() {
        return AbstractC9242d.f38141h.mo337d(this.f27586e.f35134d).booleanValue();
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return AbstractC9242d.f38143j.mo337d(this.f27586e.f35134d).booleanValue();
    }

    @Override // p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: F */
    public final boolean mo13440F() {
        return AbstractC9242d.f38140g.mo337d(this.f27586e.f35134d).booleanValue();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: K */
    public final C10439i mo13441K() {
        return (C10439i) this.f27590j2.invoke();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: L */
    public final InterfaceC4354o mo13442L() {
        return this.f27584Y;
    }

    /* JADX INFO: renamed from: R */
    public final C6215h m14039R() {
        ((C7404l) ((C5500k) this.f27583X.f25308a).f25297q).getClass();
        C9214n0 c9214n0 = this.f27582V1;
        AbstractC1226e.m2949j(c9214n0.f38076a);
        return (C6215h) ((InterfaceC4354o) AbstractC11190md.m20489a(c9214n0.f38078c, C9214n0.f38075e[0]));
    }

    /* JADX INFO: renamed from: a0 */
    public final AbstractC6977b0 m14040a0(C10473f c10473f) {
        Iterator it = m14039R().mo11796c(c10473f, EnumC13187c.FROM_DESERIALIZATION).iterator();
        boolean z9 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z9) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((InterfaceC9212m0) next).mo16236c0() == null) {
                if (!z9) {
                    z9 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        InterfaceC9212m0 interfaceC9212m0 = (InterfaceC9212m0) obj;
        return (AbstractC6977b0) (interfaceC9212m0 != null ? interfaceC9212m0.getType() : null);
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: f */
    public final EnumC9199g mo13444f() {
        return this.f27581Q;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        return this.f27579L;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return this.f27594n2;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x, p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        return this.f27580M;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: h */
    public final boolean mo13446h() {
        return AbstractC9242d.f38144k.mo337d(this.f27586e.f35134d).booleanValue() && this.f27587f.m18484a(1, 4, 2);
    }

    @Override // p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return AbstractC9242d.f38142i.mo337d(this.f27586e.f35134d).booleanValue();
    }

    @Override // p432rv.InterfaceC9196f
    public final boolean isInline() {
        if (!AbstractC9242d.f38144k.mo337d(this.f27586e.f35134d).booleanValue()) {
            return false;
        }
        AbstractC9239a abstractC9239a = this.f27587f;
        int i11 = abstractC9239a.f38113b;
        if (i11 >= 1) {
            if (i11 > 1) {
                return false;
            }
            int i12 = abstractC9239a.f38114c;
            if (i12 >= 4 && (i12 > 4 || abstractC9239a.f38115d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        return this.f27589i2;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: m */
    public final InterfaceC4354o mo13447m(C7398f c7398f) {
        C9214n0 c9214n0 = this.f27582V1;
        AbstractC1226e.m2949j(c9214n0.f38076a);
        return (InterfaceC4354o) AbstractC11190md.m20489a(c9214n0.f38078c, C9214n0.f38075e[0]);
    }

    @Override // p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo13478o() {
        return this.f27595s;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        return ((C1219i) this.f27583X.f25315h).m2929i();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: r0 */
    public final AbstractC9226t0 mo13450r0() {
        return (AbstractC9226t0) this.f27592l2.invoke();
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        return this.f27585Z;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: t */
    public final boolean mo13452t() {
        return AbstractC9242d.f38139f.mo337d(this.f27586e.f35134d) == EnumC8313j.COMPANION_OBJECT;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("deserialized ");
        sb2.append(mo13439D() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: v */
    public final Collection mo13453v() {
        return (Collection) this.f27591k2.invoke();
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return false;
    }

    @Override // p488uv.AbstractC10425b, p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: y0 */
    public final List mo14042y0() {
        C5502m c5502m = this.f27583X;
        List listM20998b = AbstractC11722f8.m20998b(this.f27586e, (C0178c) c5502m.f25311d);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM20998b, 10));
        Iterator it = listM20998b.iterator();
        while (it.hasNext()) {
            arrayList.add(new C10462u(mo18460D0(), new C4905a(this, ((C1219i) c5502m.f25315h).m2924C((C8334t0) it.next()), (C10473f) null), C9541g.f39176a));
        }
        return arrayList;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: z */
    public final boolean mo13456z() {
        return AbstractC9242d.f38145l.mo337d(this.f27586e.f35134d).booleanValue();
    }
}
