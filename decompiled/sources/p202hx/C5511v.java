package p202hx;

import bw.C1219i;
import c20.AbstractC1500l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import p010a9.C0178c;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p143f9.C4679l;
import p251jx.C6208a;
import p251jx.C6210c;
import p251jx.C6216i;
import p251jx.C6226s;
import p251jx.C6227t;
import p251jx.C6230w;
import p251jx.InterfaceC6218k;
import p271kx.C6448h;
import p295lx.AbstractC7022x;
import p432rv.C9218p0;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p488uv.AbstractC10426b0;
import p488uv.C10440i0;
import p488uv.C10442j0;
import p488uv.C10457r;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10470c;
import p489uw.C10473f;
import p511vw.AbstractC10835m;
import p522w9.AbstractC11400y1;
import p522w9.AbstractC11418z1;
import p545x9.AbstractC11722f8;
import p565xw.AbstractC12149p;
import pw.C8291b0;
import pw.C8292b1;
import pw.C8308h;
import pw.C8314j0;
import pw.C8321n;
import pw.C8334t0;
import pw.EnumC8294c0;
import pw.EnumC8297d0;
import pw.EnumC8310h1;
import rw.AbstractC9239a;
import rw.AbstractC9242d;
import rw.C9241c;
import rw.C9249k;
import rw.InterfaceC9244f;
import sv.C9540f;
import sv.C9541g;
import sv.C9543i;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: hx.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5511v {

    /* JADX INFO: renamed from: a */
    public final C5502m f25341a;

    /* JADX INFO: renamed from: b */
    public final C4679l f25342b;

    public C5511v(C5502m c5502m) {
        this.f25341a = c5502m;
        C5500k c5500k = (C5500k) c5502m.f25308a;
        this.f25342b = new C4679l(c5500k.f25282b, c5500k.f25292l);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1500l m13035a(InterfaceC9209l interfaceC9209l) {
        if (interfaceC9209l instanceof InterfaceC9197f0) {
            C10470c c10470c = ((AbstractC10426b0) ((InterfaceC9197f0) interfaceC9209l)).f41696f;
            C5502m c5502m = this.f25341a;
            return new C5513x(c10470c, (InterfaceC9244f) c5502m.f25309b, (C0178c) c5502m.f25311d, (InterfaceC6218k) c5502m.f25314g);
        }
        if (interfaceC9209l instanceof C6216i) {
            return ((C6216i) interfaceC9209l).f27593m2;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m13036b(List list, List list2, AbstractC10835m abstractC10835m, EnumC5487b enumC5487b) {
        C5511v c5511v = this;
        C5502m c5502m = c5511v.f25341a;
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        AbstractC6405j.m14276d(interfaceC9209l, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC9184b interfaceC9184b = (InterfaceC9184b) interfaceC9209l;
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9184b.mo14041j();
        AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
        AbstractC1500l abstractC1500lM13035a = c5511v.m13035a(interfaceC9209lMo14041j);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            C8334t0 c8334t0 = (C8334t0) obj;
            C8292b1 c8292b1 = (C8292b1) AbstractC7332o.m15723K(i11, list2);
            C10462u c10462uM21618e = AbstractC12149p.m21618e(interfaceC9184b, ((C1219i) c5502m.f25315h).m2924C(c8334t0), null, (abstractC1500lM13035a == null || !AbstractC9242d.f38136c.mo337d((c8292b1 == null || (c8292b1.f34935c & 1) != 1) ? 0 : c8292b1.f34936d).booleanValue()) ? C9541g.f39176a : new C6230w(((C5500k) c5502m.f25308a).f25281a, new C5510u(c5511v, abstractC1500lM13035a, abstractC10835m, enumC5487b, i11, c8292b1, 1)), i11);
            if (c10462uM21618e != null) {
                arrayList.add(c10462uM21618e);
            }
            c5511v = this;
            i11 = i12;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC9542h m13037c(AbstractC10835m abstractC10835m, int i11, EnumC5487b enumC5487b) {
        return !AbstractC9242d.f38136c.mo337d(i11).booleanValue() ? C9541g.f39176a : new C6230w(((C5500k) this.f25341a.f25308a).f25281a, new C5508s(this, abstractC10835m, enumC5487b, 0));
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC9542h m13038d(C8314j0 c8314j0, boolean z9) {
        return !AbstractC9242d.f38136c.mo337d(c8314j0.f35105d).booleanValue() ? C9541g.f39176a : new C6230w(((C5500k) this.f25341a.f25308a).f25281a, new C5509t(this, z9, c8314j0));
    }

    /* JADX INFO: renamed from: e */
    public final C6210c m13039e(C8321n c8321n, boolean z9) {
        C5502m c5502m = this.f25341a;
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        AbstractC6405j.m14276d(interfaceC9209l, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC9196f interfaceC9196f = (InterfaceC9196f) interfaceC9209l;
        int i11 = c8321n.f35189d;
        EnumC5487b enumC5487b = EnumC5487b.FUNCTION;
        C6210c c6210c = new C6210c(interfaceC9196f, null, m13037c(c8321n, i11, enumC5487b), z9, EnumC9187c.DECLARATION, c8321n, (InterfaceC9244f) c5502m.f25309b, (C0178c) c5502m.f25311d, (C9249k) c5502m.f25312e, (InterfaceC6218k) c5502m.f25314g, null);
        C5511v c5511v = (C5511v) c5502m.m13033a(c6210c, C7339v.f30921a, (InterfaceC9244f) c5502m.f25309b, (C0178c) c5502m.f25311d, (C9249k) c5502m.f25312e, (AbstractC9239a) c5502m.f25313f).f25316i;
        List list = c8321n.f35190e;
        AbstractC6405j.m14277e(list, "getValueParameterList(...)");
        c6210c.m19702n1(c5511v.m13042h(list, c8321n, enumC5487b), AbstractC11418z1.m20685a((EnumC8310h1) AbstractC9242d.f38137d.mo337d(c8321n.f35189d)));
        c6210c.m19744j1(interfaceC9196f.mo14055n());
        c6210c.f41839k2 = interfaceC9196f.mo13439D();
        c6210c.f41843o2 = !AbstractC9242d.f38148o.mo337d(c8321n.f35189d).booleanValue();
        return c6210c;
    }

    /* JADX INFO: renamed from: f */
    public final C6227t m13040f(C8291b0 proto) {
        int i11;
        AbstractC7022x abstractC7022xM2924C;
        C5502m c5502m = this.f25341a;
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c5502m.f25309b;
        C0178c c0178c = (C0178c) c5502m.f25311d;
        AbstractC6405j.m14278f(proto, "proto");
        if ((proto.f34912c & 1) == 1) {
            i11 = proto.f34913d;
        } else {
            int i12 = proto.f34914e;
            i11 = ((i12 >> 8) << 6) + (i12 & 63);
        }
        int i13 = i11;
        EnumC5487b enumC5487b = EnumC5487b.FUNCTION;
        InterfaceC9542h interfaceC9542hM13037c = m13037c(proto, i13, enumC5487b);
        int i14 = proto.f34912c;
        InterfaceC9542h c6208a = ((i14 & 32) == 32 || (i14 & 64) == 64) ? new C6208a(((C5500k) c5502m.f25308a).f25281a, new C5508s(this, proto, enumC5487b, 1)) : C9541g.f39176a;
        C6227t c6227t = new C6227t((InterfaceC9209l) c5502m.f25310c, null, interfaceC9542hM13037c, AbstractC11400y1.m20676b(interfaceC9244f, proto.f34915f), AbstractC11418z1.m20686b((EnumC8294c0) AbstractC9242d.f38149p.mo337d(i13)), proto, (InterfaceC9244f) c5502m.f25309b, c0178c, AbstractC1226e.m2946g((InterfaceC9209l) c5502m.f25310c).m19760a(AbstractC11400y1.m20676b(interfaceC9244f, proto.f34915f)).equals(AbstractC5486a0.f25263a) ? C9249k.f38171b : (C9249k) c5502m.f25312e, (InterfaceC6218k) c5502m.f25314g, null);
        List list = proto.f34904L;
        AbstractC6405j.m14277e(list, "getTypeParameterList(...)");
        C5502m c5502mM13033a = c5502m.m13033a(c6227t, list, (InterfaceC9244f) c5502m.f25309b, (C0178c) c5502m.f25311d, (C9249k) c5502m.f25312e, (AbstractC9239a) c5502m.f25313f);
        C5511v c5511v = (C5511v) c5502mM13033a.f25316i;
        C1219i c1219i = (C1219i) c5502mM13033a.f25315h;
        C8334t0 c8334t0M21005i = AbstractC11722f8.m21005i(proto, c0178c);
        C10462u c10462uM21624k = (c8334t0M21005i == null || (abstractC7022xM2924C = c1219i.m2924C(c8334t0M21005i)) == null) ? null : AbstractC12149p.m21624k(c6227t, abstractC7022xM2924C, c6208a);
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        InterfaceC9196f interfaceC9196f = interfaceC9209l instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209l : null;
        C10462u c10462uMo18460D0 = interfaceC9196f != null ? interfaceC9196f.mo18460D0() : null;
        List listM20999c = AbstractC11722f8.m20999c(proto, c0178c);
        List list2 = proto.f34907V1;
        AbstractC6405j.m14277e(list2, "getContextParameterList(...)");
        ArrayList arrayListM13036b = c5511v.m13036b(listM20999c, list2, proto, enumC5487b);
        List listM2929i = c1219i.m2929i();
        List list3 = proto.f34916h2;
        AbstractC6405j.m14277e(list3, "getValueParameterList(...)");
        c6227t.mo12649n1(c10462uM21624k, c10462uMo18460D0, arrayListM13036b, listM2929i, c5511v.m13042h(list3, proto, enumC5487b), c1219i.m2924C(AbstractC11722f8.m21007k(proto, c0178c)), C5501l.m13027e((EnumC8297d0) AbstractC9242d.f38138e.mo337d(i13)), AbstractC11418z1.m20685a((EnumC8310h1) AbstractC9242d.f38137d.mo337d(i13)), C7340w.f30922a);
        c6227t.f41834Z = AbstractC9242d.f38150q.mo337d(i13).booleanValue();
        c6227t.f41831V1 = AbstractC9242d.f38151r.mo337d(i13).booleanValue();
        c6227t.f41836h2 = AbstractC9242d.f38154u.mo337d(i13).booleanValue();
        c6227t.f41837i2 = AbstractC9242d.f38152s.mo337d(i13).booleanValue();
        c6227t.f41838j2 = AbstractC9242d.f38153t.mo337d(i13).booleanValue();
        c6227t.f41842n2 = AbstractC9242d.f38155v.mo337d(i13).booleanValue();
        c6227t.f41839k2 = AbstractC9242d.f38156w.mo337d(i13).booleanValue();
        c6227t.f41843o2 = !AbstractC9242d.f38157x.mo337d(i13).booleanValue();
        ((C5500k) c5502m.f25308a).f25293m.getClass();
        return c6227t;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0160  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [rv.f] */
    /* JADX INFO: renamed from: g */
    public final C6226s m13041g(C8314j0 proto, boolean z9) {
        int i11;
        InterfaceC9542h interfaceC9542hM13037c;
        C5511v c5511v;
        InterfaceC9542h c6208a;
        boolean z11;
        C10440i0 c10440i0M21619f;
        C6226s c6226s;
        C6448h c6448h;
        C10442j0 c10442j0M21620g;
        AbstractC7022x abstractC7022xM2924C;
        C5502m c5502m = this.f25341a;
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c5502m.f25309b;
        C0178c c0178c = (C0178c) c5502m.f25311d;
        AbstractC6405j.m14278f(proto, "proto");
        if ((proto.f35104c & 1) == 1) {
            i11 = proto.f35105d;
        } else {
            int i12 = proto.f35106e;
            i11 = ((i12 >> 8) << 6) + (i12 & 63);
        }
        C9540f c9540f = C9541g.f39176a;
        if (z9) {
            List<C8308h> list = proto.f35113m2;
            AbstractC6405j.m14277e(list, "getAnnotationList(...)");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            for (C8308h c8308h : list) {
                AbstractC6405j.m14275c(c8308h);
                arrayList.add(this.f25342b.m12129A(c8308h, interfaceC9244f));
            }
            interfaceC9542hM13037c = arrayList.isEmpty() ? c9540f : new C9543i(0, arrayList);
        } else {
            interfaceC9542hM13037c = null;
        }
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        if (interfaceC9542hM13037c == null) {
            interfaceC9542hM13037c = m13037c(proto, i11, EnumC5487b.PROPERTY);
        }
        C9241c c9241c = AbstractC9242d.f38138e;
        EnumC9237z enumC9237zM13027e = C5501l.m13027e((EnumC8297d0) c9241c.mo337d(i11));
        C9241c c9241c2 = AbstractC9242d.f38137d;
        int i13 = i11;
        C6226s c6226s2 = new C6226s(interfaceC9209l, null, interfaceC9542hM13037c, enumC9237zM13027e, AbstractC11418z1.m20685a((EnumC8310h1) c9241c2.mo337d(i11)), AbstractC9242d.f38158y.mo337d(i11).booleanValue(), AbstractC11400y1.m20676b(interfaceC9244f, proto.f35107f), AbstractC11418z1.m20686b((EnumC8294c0) AbstractC9242d.f38149p.mo337d(i11)), AbstractC9242d.f38120C.mo337d(i11).booleanValue(), AbstractC9242d.f38119B.mo337d(i11).booleanValue(), AbstractC9242d.f38122E.mo337d(i11).booleanValue(), AbstractC9242d.f38123F.mo337d(i11).booleanValue(), AbstractC9242d.f38124G.mo337d(i11).booleanValue(), proto, (InterfaceC9244f) c5502m.f25309b, c0178c, (C9249k) c5502m.f25312e, (InterfaceC6218k) c5502m.f25314g);
        List list2 = proto.f35096L;
        AbstractC6405j.m14277e(list2, "getTypeParameterList(...)");
        C5502m c5502mM13033a = c5502m.m13033a(c6226s2, list2, (InterfaceC9244f) c5502m.f25309b, (C0178c) c5502m.f25311d, (C9249k) c5502m.f25312e, (AbstractC9239a) c5502m.f25313f);
        C1219i c1219i = (C1219i) c5502mM13033a.f25315h;
        boolean zBooleanValue = AbstractC9242d.f38159z.mo337d(i13).booleanValue();
        if (zBooleanValue) {
            int i14 = proto.f35104c;
            if ((i14 & 32) == 32 || (i14 & 64) == 64) {
                c5511v = this;
                c6208a = new C6208a(((C5500k) c5502m.f25308a).f25281a, new C5508s(c5511v, proto, EnumC5487b.PROPERTY_GETTER, 1));
            } else {
                c5511v = this;
                c6208a = c9540f;
            }
        } else {
            c5511v = this;
            c6208a = c9540f;
        }
        AbstractC7022x abstractC7022xM2924C2 = c1219i.m2924C(AbstractC11722f8.m21008l(proto, c0178c));
        List listM2929i = c1219i.m2929i();
        InterfaceC9209l interfaceC9209l2 = (InterfaceC9209l) c5502m.f25310c;
        InterfaceC9196f interfaceC9196f = interfaceC9209l2 instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209l2 : null;
        C10462u c10462uMo18460D0 = interfaceC9196f != null ? interfaceC9196f.mo18460D0() : null;
        C8334t0 c8334t0M21006j = AbstractC11722f8.m21006j(proto, c0178c);
        C10462u c10462uM21624k = (c8334t0M21006j == null || (abstractC7022xM2924C = c1219i.m2924C(c8334t0M21006j)) == null) ? null : AbstractC12149p.m21624k(c6226s2, abstractC7022xM2924C, c6208a);
        C5511v c5511v2 = (C5511v) c5502mM13033a.f25316i;
        List listM21000d = AbstractC11722f8.m21000d(proto, c0178c);
        List list3 = proto.f35099V1;
        AbstractC6405j.m14277e(list3, "getContextParameterList(...)");
        EnumC5487b enumC5487b = EnumC5487b.PROPERTY_GETTER;
        c6226s2.m19698g1(abstractC7022xM2924C2, listM2929i, c10462uMo18460D0, c10462uM21624k, c5511v2.m13036b(listM21000d, list3, proto, enumC5487b));
        int iM18487b = AbstractC9242d.m18487b(AbstractC9242d.f38136c.mo337d(i13).booleanValue(), (EnumC8310h1) c9241c2.mo337d(i13), (EnumC8297d0) c9241c.mo337d(i13));
        C9218p0 c9218p0 = InterfaceC9216o0.f38079L0;
        if (zBooleanValue) {
            int i15 = (proto.f35104c & 256) == 256 ? proto.f35109i2 : iM18487b;
            boolean zBooleanValue2 = AbstractC9242d.f38128K.mo337d(i15).booleanValue();
            boolean zBooleanValue3 = AbstractC9242d.f38129L.mo337d(i15).booleanValue();
            boolean zBooleanValue4 = AbstractC9242d.f38130M.mo337d(i15).booleanValue();
            InterfaceC9542h interfaceC9542hM13037c2 = c5511v.m13037c(proto, i15, enumC5487b);
            if (zBooleanValue2) {
                EnumC9237z enumC9237zM13027e2 = C5501l.m13027e((EnumC8297d0) c9241c.mo337d(i15));
                C4328o c4328oM20685a = AbstractC11418z1.m20685a((EnumC8310h1) c9241c2.mo337d(i15));
                z11 = true;
                c10440i0M21619f = new C10440i0(c6226s2, interfaceC9542hM13037c2, enumC9237zM13027e2, c4328oM20685a, !zBooleanValue2, zBooleanValue3, zBooleanValue4, c6226s2.mo16238f(), null, c9218p0);
            } else {
                z11 = true;
                c10440i0M21619f = AbstractC12149p.m21619f(c6226s2, interfaceC9542hM13037c2);
            }
            c10440i0M21619f.m19707c1(c6226s2.getReturnType());
        } else {
            z11 = true;
            c10440i0M21619f = null;
        }
        if (AbstractC9242d.f38118A.mo337d(i13).booleanValue()) {
            if ((proto.f35104c & 512) == 512) {
                iM18487b = proto.f35110j2;
            }
            boolean zBooleanValue5 = AbstractC9242d.f38128K.mo337d(iM18487b).booleanValue();
            boolean zBooleanValue6 = AbstractC9242d.f38129L.mo337d(iM18487b).booleanValue();
            boolean zBooleanValue7 = AbstractC9242d.f38130M.mo337d(iM18487b).booleanValue();
            EnumC5487b enumC5487b2 = EnumC5487b.PROPERTY_SETTER;
            InterfaceC9542h interfaceC9542hM13037c3 = c5511v.m13037c(proto, iM18487b, enumC5487b2);
            if (zBooleanValue5) {
                C10442j0 c10442j0 = new C10442j0(c6226s2, interfaceC9542hM13037c3, C5501l.m13027e((EnumC8297d0) c9241c.mo337d(iM18487b)), AbstractC11418z1.m20685a((EnumC8310h1) c9241c2.mo337d(iM18487b)), !zBooleanValue5, zBooleanValue6, zBooleanValue7, c6226s2.mo16238f(), null, c9218p0);
                c6226s = c6226s2;
                C10458r0 c10458r0 = (C10458r0) AbstractC7332o.m15749k0(((C5511v) c5502mM13033a.m13033a(c10442j0, C7339v.f30921a, (InterfaceC9244f) c5502mM13033a.f25309b, (C0178c) c5502mM13033a.f25311d, (C9249k) c5502mM13033a.f25312e, (AbstractC9239a) c5502mM13033a.f25313f).f25316i).m13042h(AbstractC7333p.m15779i(proto.f35108h2), proto, enumC5487b2));
                if (c10458r0 == null) {
                    C10442j0.m19709E0(6);
                    throw null;
                }
                c10442j0.f41762Z = c10458r0;
                c10442j0M21620g = c10442j0;
                c6448h = null;
            } else {
                c6226s = c6226s2;
                c6448h = null;
                c10442j0M21620g = AbstractC12149p.m21620g(c6226s, interfaceC9542hM13037c3);
            }
        } else {
            c6226s = c6226s2;
            c6448h = null;
            c10442j0M21620g = null;
        }
        if (AbstractC9242d.f38121D.mo337d(i13).booleanValue()) {
            c6226s.m19697e1(c6448h, new C5507r(c5511v, proto, c6226s, 0));
        }
        InterfaceC9209l interfaceC9209l3 = (InterfaceC9209l) c5502m.f25310c;
        ?? r1 = interfaceC9209l3 instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209l3 : c6448h;
        if ((r1 != 0 ? r1.mo13444f() : c6448h) == EnumC9199g.ANNOTATION_CLASS) {
            c6226s.m19697e1(c6448h, new C5507r(c5511v, proto, c6226s, 1));
        }
        c6226s.m19696d1(c10440i0M21619f, c10442j0M21620g, new C10457r(c5511v.m13038d(proto, false)), new C10457r(c5511v.m13038d(proto, z11)));
        return c6226s;
    }

    /* JADX INFO: renamed from: h */
    public final List m13042h(List list, AbstractC10835m abstractC10835m, EnumC5487b enumC5487b) {
        int i11;
        AbstractC7022x abstractC7022x;
        InterfaceC9542h c6230w;
        C5511v c5511v = this;
        C5502m c5502m = c5511v.f25341a;
        C0178c c0178c = (C0178c) c5502m.f25311d;
        C1219i c1219i = (C1219i) c5502m.f25315h;
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        AbstractC6405j.m14276d(interfaceC9209l, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC9184b interfaceC9184b = (InterfaceC9184b) interfaceC9209l;
        InterfaceC9209l interfaceC9209lMo14041j = interfaceC9184b.mo14041j();
        AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
        AbstractC1500l abstractC1500lM13035a = c5511v.m13035a(interfaceC9209lMo14041j);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            C8292b1 c8292b1 = (C8292b1) obj;
            int i14 = (c8292b1.f34935c & 1) == 1 ? c8292b1.f34936d : 0;
            if (abstractC1500lM13035a == null || !AbstractC9242d.f38136c.mo337d(i14).booleanValue()) {
                i11 = i12;
                abstractC7022x = null;
                c6230w = C9541g.f39176a;
            } else {
                i11 = i12;
                abstractC7022x = null;
                c6230w = new C6230w(((C5500k) c5502m.f25308a).f25281a, new C5510u(c5511v, abstractC1500lM13035a, abstractC10835m, enumC5487b, i11, c8292b1, 0));
            }
            C10473f c10473fM20676b = AbstractC11400y1.m20676b((InterfaceC9244f) c5502m.f25309b, c8292b1.f34937e);
            AbstractC7022x abstractC7022xM2924C = c1219i.m2924C(AbstractC11722f8.m21011o(c8292b1, c0178c));
            boolean zBooleanValue = AbstractC9242d.f38125H.mo337d(i14).booleanValue();
            boolean zBooleanValue2 = AbstractC9242d.f38126I.mo337d(i14).booleanValue();
            boolean zBooleanValue3 = AbstractC9242d.f38127J.mo337d(i14).booleanValue();
            C8334t0 c8334t0M21014r = AbstractC11722f8.m21014r(c8292b1, c0178c);
            AbstractC7022x abstractC7022xM2924C2 = c8334t0M21014r != null ? c1219i.m2924C(c8334t0M21014r) : abstractC7022x;
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new C10458r0(interfaceC9184b, null, i11, c6230w, c10473fM20676b, abstractC7022xM2924C, zBooleanValue, zBooleanValue2, zBooleanValue3, abstractC7022xM2924C2, InterfaceC9216o0.f38079L0));
            arrayList = arrayList2;
            i12 = i13;
            c5511v = this;
        }
        return AbstractC7332o.m15762v0(arrayList);
    }
}
