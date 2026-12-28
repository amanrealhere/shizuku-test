package cz;

import a10.C0009b;
import androidx.fragment.app.C0436e0;
import aq.C0726b0;
import bw.C1219i;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import lv.AbstractC6909h2;
import lv.AbstractC6911i0;
import lv.AbstractC6957w1;
import lv.C6886c;
import lv.C6891d0;
import lv.C6919k0;
import lv.C6951u1;
import lv.C6954v1;
import lv.C6960x1;
import lv.C6966z1;
import lv.InterfaceC6881a2;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7341x;
import mv.C7351e;
import mx.C7398f;
import mx.C7401i;
import p021ay.C0875c0;
import p038bx.AbstractC1226e;
import p086d7.C3950h;
import p129ew.C4333t;
import p130ex.C4350k;
import p158fw.C4896b;
import p201hw.C5480a;
import p201hw.C5483d;
import p201hw.InterfaceC5484e;
import p202hx.C5500k;
import p202hx.C5502m;
import p224iv.C5860x;
import p224iv.EnumC5861y;
import p225iw.C5877i;
import p225iw.C5885q;
import p225iw.C5890v;
import p251jx.C6216i;
import p251jx.C6228u;
import p251jx.InterfaceC6218k;
import p251jx.InterfaceC6219l;
import p271kx.C6442b;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.C6993i0;
import p295lx.C7021w0;
import p295lx.C7026z;
import p295lx.InterfaceC7001m0;
import p328nw.C7669h;
import p360ox.InterfaceC8062d;
import p406qv.C8705a;
import p406qv.C8711g;
import p406qv.C8715k;
import p406qv.C8720p;
import p432rv.AbstractC9231w;
import p432rv.EnumC9187c;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9201h;
import p432rv.InterfaceC9205j;
import p432rv.InterfaceC9207k;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9227u;
import p455t6.C9752e;
import p488uv.AbstractC10433f;
import p488uv.AbstractC10437h;
import p488uv.AbstractC10449n;
import p488uv.AbstractC10461t;
import p488uv.C10439i;
import p488uv.C10443k;
import p488uv.C10450n0;
import p488uv.C10462u;
import p488uv.C10467z;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p490ux.C10482e;
import p522w9.AbstractC11248pe;
import p532wv.C11524b;
import p535wy.AbstractC11571b;
import p564xv.C12132y;
import p565xw.AbstractC12142i;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12670uf;
import pw.C8334t0;
import pw.C8339w;
import q00.AbstractC8471a;
import rw.InterfaceC9244f;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;
import tw.AbstractC9894b;

/* JADX INFO: renamed from: cz.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C3604m implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19484a;

    /* JADX INFO: renamed from: b */
    public final Object f19485b;

    /* JADX INFO: renamed from: c */
    public final Object f19486c;

    public /* synthetic */ C3604m(int i11, Object obj, Object obj2) {
        this.f19484a = i11;
        this.f19486c = obj;
        this.f19485b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0480  */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r1v80, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        EnumC3589c enumC3589c;
        Collection collectionMo15065q;
        ArrayList arrayList;
        String strMo15075a;
        C5860x c5860x;
        Class cls;
        C6891d0 c6891d0M15113c;
        Object objMo16223Z;
        switch (this.f19484a) {
            case 0:
                C3610s c3610s = (C3610s) this.f19486c;
                C3614w c3614w = (C3614w) this.f19485b;
                EnumC3589c enumC3589c2 = EnumC3589c.INTERNAL_ERROR;
                IOException iOException = null;
                try {
                    if (!c3614w.m10852a(true, this)) {
                        throw new IOException("Required SETTINGS preface not received");
                    }
                    while (c3614w.m10852a(false, this)) {
                    }
                    enumC3589c = EnumC3589c.NO_ERROR;
                    try {
                        try {
                            c3610s.m10842a(enumC3589c, EnumC3589c.CANCEL, null);
                        } catch (IOException e2) {
                            iOException = e2;
                            EnumC3589c enumC3589c3 = EnumC3589c.PROTOCOL_ERROR;
                            c3610s.m10842a(enumC3589c3, enumC3589c3, iOException);
                        }
                        AbstractC11571b.m20824d(c3614w);
                        return Unit.f28134a;
                    } catch (Throwable th2) {
                        th = th2;
                        c3610s.m10842a(enumC3589c, enumC3589c2, iOException);
                        AbstractC11571b.m20824d(c3614w);
                        throw th;
                    }
                } catch (IOException e11) {
                    iOException = e11;
                    enumC3589c = enumC3589c2;
                } catch (Throwable th3) {
                    th = th3;
                    enumC3589c = enumC3589c2;
                    c3610s.m10842a(enumC3589c, enumC3589c2, iOException);
                    AbstractC11571b.m20824d(c3614w);
                    throw th;
                }
                break;
            case 1:
                AbstractC6977b0 abstractC6977b0Mo14055n = ((C5480a) ((C0726b0) this.f19485b).f3519b).f25244o.mo16225e().m17089j(((C4896b) this.f19486c).f23332a).mo14055n();
                AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
                return abstractC6977b0Mo14055n;
            case 2:
                C0726b0 c0726b0 = (C0726b0) this.f19485b;
                InterfaceC9542h additionalAnnotations = ((InterfaceC9201h) this.f19486c).getAnnotations();
                AbstractC6405j.m14278f(c0726b0, "<this>");
                AbstractC6405j.m14278f(additionalAnnotations, "additionalAnnotations");
                return ((C5480a) c0726b0.f3519b).f25246q.m11775b((C4333t) c0726b0.f3521d.getValue(), additionalAnnotations);
            case 3:
                C0726b0 c0726b1 = (C0726b0) this.f19485b;
                InterfaceC9542h additionalAnnotations2 = (InterfaceC9542h) this.f19486c;
                AbstractC6405j.m14278f(c0726b1, "<this>");
                AbstractC6405j.m14278f(additionalAnnotations2, "additionalAnnotations");
                return ((C5480a) c0726b1.f3519b).f25246q.m11775b((C4333t) c0726b1.f3521d.getValue(), additionalAnnotations2);
            case 4:
                return new C5885q(((C5483d) this.f19485b).f25260a, (C12132y) this.f19486c);
            case 5:
                C1219i c1219i = (C1219i) this.f19485b;
                C8334t0 c8334t0 = (C8334t0) this.f19486c;
                C5502m c5502m = (C5502m) c1219i.f5119b;
                return ((C5500k) c5502m.f25308a).f25285e.mo12152q(c8334t0, (InterfaceC9244f) c5502m.f25309b);
            case 6:
                C0726b0 c0726b2 = (C0726b0) this.f19485b;
                C5890v c5890v = (C5890v) this.f19486c;
                C9752e c9752e = ((C5480a) c0726b2.f3519b).f25231b;
                C10470c packageFqName = c5890v.f26468o.f41696f;
                c9752e.getClass();
                AbstractC6405j.m14278f(packageFqName, "packageFqName");
                return null;
            case 7:
                C6216i c6216i = (C6216i) this.f19485b;
                return AbstractC7332o.m15762v0(((C5500k) c6216i.f27583X.f25308a).f25285e.mo12153r(c6216i.f27593m2, (C8339w) this.f19486c));
            case 8:
                C6919k0 c6919k0 = (C6919k0) this.f19485b;
                String str = (String) this.f19486c;
                AbstractC6911i0 abstractC6911i0 = c6919k0.f29933H;
                String signature = c6919k0.f29934L;
                abstractC6911i0.getClass();
                AbstractC6405j.m14278f(signature, "signature");
                if (str.equals("<init>")) {
                    collectionMo15065q = AbstractC7332o.m15762v0(abstractC6911i0.mo15064p());
                    arrayList = new ArrayList();
                    for (Object obj : collectionMo15065q) {
                        InterfaceC9207k interfaceC9207k = (InterfaceC9207k) obj;
                        if (interfaceC9207k.mo18463x()) {
                            InterfaceC9205j interfaceC9205jMo14041j = interfaceC9207k.mo14041j();
                            AbstractC6405j.m14277e(interfaceC9205jMo14041j, "getContainingDeclaration(...)");
                            if (AbstractC12142i.m21587c(interfaceC9205jMo14041j)) {
                                String strMo15075a2 = AbstractC6909h2.m15074c(interfaceC9207k).mo15075a();
                                if (!AbstractC12172v.m21694o(strMo15075a2, "constructor-impl", false) || !AbstractC12172v.m21686g(strMo15075a2, ")V", false)) {
                                    throw new IllegalArgumentException(("Invalid signature of " + interfaceC9207k + ": " + strMo15075a2).toString());
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(AbstractC12165o.m21656K(strMo15075a2, "V"));
                                InterfaceC9205j interfaceC9205jMo14041j2 = interfaceC9207k.mo14041j();
                                AbstractC6405j.m14277e(interfaceC9205jMo14041j2, "getContainingDeclaration(...)");
                                C10469b c10469bM2945f = AbstractC1226e.m2945f(interfaceC9205jMo14041j2);
                                AbstractC6405j.m14275c(c10469bM2945f);
                                sb2.append(AbstractC9894b.m19128b(c10469bM2945f.m19755b()));
                                strMo15075a = sb2.toString();
                            } else {
                                strMo15075a = AbstractC6909h2.m15074c(interfaceC9207k).mo15075a();
                            }
                        } else {
                            strMo15075a = AbstractC6909h2.m15074c(interfaceC9207k).mo15075a();
                        }
                        if (AbstractC6405j.m14274b(strMo15075a, signature)) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    collectionMo15065q = abstractC6911i0.mo15065q(C10473f.m19773e(str));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : collectionMo15065q) {
                        if (AbstractC6405j.m14274b(AbstractC6909h2.m15074c((InterfaceC9227u) obj2).mo15075a(), signature)) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList = arrayList2;
                }
                if (arrayList.size() == 1) {
                    return (InterfaceC9227u) AbstractC7332o.m15749k0(arrayList);
                }
                String strM15727O = AbstractC7332o.m15727O(collectionMo15065q, "\n", null, null, C6886c.f29878M, 30);
                StringBuilder sbM17555p = AbstractC8471a.m17555p("Function '", str, "' (JVM signature: ", signature, ") not resolved in ");
                sbM17555p.append(abstractC6911i0);
                sbM17555p.append(':');
                sbM17555p.append(strM15727O.length() == 0 ? " no members found" : "\n".concat(strM15727O));
                throw new C0875c0(sbM17555p.toString());
            case 9:
                C6960x1 c6960x1 = (C6960x1) this.f19485b;
                Function0 function0 = (Function0) this.f19486c;
                List listMo15166R = c6960x1.f30029a.mo15166R();
                if (listMo15166R.isEmpty()) {
                    return C7339v.f30921a;
                }
                Lazy lazyM20528a = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6951u1(c6960x1, 1));
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listMo15166R, 10));
                int i11 = 0;
                for (Object obj3 : listMo15166R) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) obj3;
                    if (abstractC7007p0.mo15191c()) {
                        c5860x = C5860x.f26362c;
                    } else {
                        AbstractC7022x abstractC7022xMo15190b = abstractC7007p0.mo15190b();
                        AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                        C6960x1 c6960x2 = new C6960x1(abstractC7022xMo15190b, function0 != null ? new C6954v1(c6960x1, i11, lazyM20528a) : null);
                        int i13 = AbstractC6957w1.f30022a[abstractC7007p0.mo15189a().ordinal()];
                        if (i13 == 1) {
                            c5860x = new C5860x(EnumC5861y.INVARIANT, c6960x2);
                        } else if (i13 == 2) {
                            c5860x = new C5860x(EnumC5861y.f26365IN, c6960x2);
                        } else {
                            if (i13 != 3) {
                                throw new C0436e0(7);
                            }
                            c5860x = new C5860x(EnumC5861y.OUT, c6960x2);
                        }
                    }
                    arrayList3.add(c5860x);
                    i11 = i12;
                }
                return arrayList3;
            case 10:
                InterfaceC6881a2 interfaceC6881a2 = (InterfaceC6881a2) this.f19485b;
                C6966z1 c6966z1 = (C6966z1) this.f19486c;
                if (interfaceC6881a2 != null) {
                    return interfaceC6881a2;
                }
                InterfaceC9209l interfaceC9209lMo14041j = c6966z1.f30044a.mo14041j();
                AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
                if (interfaceC9209lMo14041j instanceof InterfaceC9196f) {
                    objMo16223Z = C6966z1.m15113c((InterfaceC9196f) interfaceC9209lMo14041j);
                } else {
                    if (!(interfaceC9209lMo14041j instanceof InterfaceC9190d)) {
                        throw new C0875c0("Unknown type parameter container: " + interfaceC9209lMo14041j);
                    }
                    InterfaceC9209l interfaceC9209lMo14041j2 = ((InterfaceC9190d) interfaceC9209lMo14041j).mo14041j();
                    AbstractC6405j.m14277e(interfaceC9209lMo14041j2, "getContainingDeclaration(...)");
                    if (interfaceC9209lMo14041j2 instanceof InterfaceC9196f) {
                        c6891d0M15113c = C6966z1.m15113c((InterfaceC9196f) interfaceC9209lMo14041j2);
                    } else {
                        InterfaceC6219l interfaceC6219l = interfaceC9209lMo14041j instanceof InterfaceC6219l ? (InterfaceC6219l) interfaceC9209lMo14041j : null;
                        if (interfaceC6219l == null) {
                            throw new C0875c0("Non-class callable descriptor must be deserialized: " + interfaceC9209lMo14041j);
                        }
                        InterfaceC6218k interfaceC6218kMo14027U = interfaceC6219l.mo14027U();
                        C7669h c7669h = interfaceC6218kMo14027U instanceof C7669h ? (C7669h) interfaceC6218kMo14027U : null;
                        C11524b c11524b = c7669h != null ? c7669h.f32127c : null;
                        C11524b c11524b2 = c11524b instanceof C11524b ? c11524b : null;
                        if (c11524b2 == null || (cls = c11524b2.f44556a) == null) {
                            throw new C0875c0("Container of deserialized member is not resolved: " + interfaceC6219l);
                        }
                        c6891d0M15113c = (C6891d0) AbstractC12670uf.m22195e(cls);
                    }
                    objMo16223Z = interfaceC9209lMo14041j.mo16223Z(new C0009b(25, c6891d0M15113c), Unit.f28134a);
                }
                return (InterfaceC6881a2) objMo16223Z;
            case 11:
                C7398f c7398f = (C7398f) this.f19485b;
                InterfaceC8062d type = (InterfaceC8062d) ((C7026z) this.f19486c).f30125c.invoke();
                c7398f.getClass();
                AbstractC6405j.m14278f(type, "type");
                return (AbstractC7022x) type;
            case 12:
                Class cls2 = (Class) this.f19485b;
                Map map = (Map) this.f19486c;
                StringBuilder sb3 = new StringBuilder();
                sb3.append('@');
                sb3.append(cls2.getCanonicalName());
                AbstractC7332o.m15726N(map.entrySet(), sb3, ArcCommonLog.TAG_COMMA, "(", ")", C7351e.f30950a, 48);
                return sb3.toString();
            case 13:
                C7401i c7401i = (C7401i) this.f19485b;
                C7398f c7398f2 = (C7398f) this.f19486c;
                Iterable iterable = (List) c7401i.f31030e.getValue();
                if (iterable == null) {
                    iterable = C7339v.f30921a;
                }
                ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((AbstractC6978b1) it.next()).mo14022z0(c7398f2));
                }
                return arrayList4;
            case 14:
                C8711g c8711g = (C8711g) this.f19485b;
                C6452l c6452l = (C6452l) this.f19486c;
                Function1 function1 = c8711g.f36561b;
                C10467z c10467z = c8711g.f36560a;
                C10443k c10443k = new C10443k((InterfaceC9209l) function1.invoke(c10467z), C8711g.f36558g, EnumC9237z.ABSTRACT, EnumC9199g.INTERFACE, AbstractC7333p.m15779i(c10467z.f41875e.m17084e()), c6452l);
                c10443k.m19713R(new C8705a(c6452l, c10443k), C7341x.f30923a, null);
                return c10443k;
            case 15:
                C8715k c8715k = (C8715k) this.f19485b;
                C6452l c6452l2 = (C6452l) this.f19486c;
                C10467z c10467zM17091l = c8715k.m17091l();
                AbstractC6405j.m14277e(c10467zM17091l, "getBuiltInsModule(...)");
                return new C8720p(c10467zM17091l, c6452l2, new C3950h(24, c8715k));
            case 16:
                C8720p c8720p = (C8720p) this.f19485b;
                C6452l c6452l3 = (C6452l) this.f19486c;
                C10467z c10467z2 = c8720p.m17875g().f36563a;
                C8711g.f36555d.getClass();
                return AbstractC9231w.m18479f(c10467z2, C8711g.f36559h, new C0726b0(c6452l3, c8720p.m17875g().f36563a)).mo14055n();
            case 17:
                C5877i c5877i = (C5877i) this.f19485b;
                InterfaceC9196f interfaceC9196f = (InterfaceC9196f) this.f19486c;
                C0726b0 c0726b3 = c5877i.f26416M;
                C5480a c5480a = (C5480a) c0726b3.f3519b;
                C0726b0 c0726b4 = new C0726b0(new C5480a(c5480a.f25230a, c5480a.f25231b, c5480a.f25232c, c5480a.f25233d, c5480a.f25234e, c5480a.f25235f, c5480a.f25237h, c5480a.f25238i, c5480a.f25239j, c5480a.f25240k, c5480a.f25241l, c5480a.f25242m, c5480a.f25243n, c5480a.f25244o, c5480a.f25245p, c5480a.f25246q, c5480a.f25247r, c5480a.f25248s, c5480a.f25249t, c5480a.f25250u, c5480a.f25251v, c5480a.f25252w), (InterfaceC5484e) c0726b3.f3520c, (Lazy) c0726b3.f3521d);
                InterfaceC9209l interfaceC9209lMo14041j3 = c5877i.mo14041j();
                AbstractC6405j.m14277e(interfaceC9209lMo14041j3, "getContainingDeclaration(...)");
                return new C5877i(c0726b4, interfaceC9209lMo14041j3, c5877i.f26414H, interfaceC9196f);
            case 18:
                C6993i0.f30074b.getClass();
                C6993i0 c6993i0 = C6993i0.f30075c;
                InterfaceC7001m0 interfaceC7001m0Mo13451s = ((AbstractC10437h) this.f19486c).mo13451s();
                List list = Collections.EMPTY_LIST;
                C3950h c3950h = new C3950h(28, this);
                C6442b NO_LOCKS = C6452l.f28237e;
                AbstractC6405j.m14277e(NO_LOCKS, "NO_LOCKS");
                return AbstractC6979c.m15160v(new C4350k(NO_LOCKS, c3950h), list, c6993i0, interfaceC7001m0Mo13451s, false);
            case 19:
                C10482e c10482e = new C10482e();
                Iterator it2 = ((AbstractC10461t) this.f19486c).mo16242k().iterator();
                while (it2.hasNext()) {
                    c10482e.add(((InterfaceC9227u) it2.next()).mo14054d((C7021w0) this.f19485b));
                }
                return c10482e;
            default:
                C10450n0 c10450n0 = (C10450n0) this.f19485b;
                C10439i c10439i = (C10439i) this.f19486c;
                InterfaceC6456p interfaceC6456p = c10450n0.f41778w2;
                InterfaceC9222r0 interfaceC9222r0 = c10450n0.f41779x2;
                InterfaceC9542h annotations = c10439i.getAnnotations();
                C10439i c10439i2 = c10439i;
                EnumC9187c enumC9187cMo16238f = c10439i2.mo16238f();
                AbstractC6405j.m14277e(enumC9187cMo16238f, "getKind(...)");
                InterfaceC9535a interfaceC9535a = c10450n0.f41779x2;
                InterfaceC9216o0 interfaceC9216o0Mo13478o = ((AbstractC10449n) interfaceC9535a).mo13478o();
                AbstractC6405j.m14277e(interfaceC9216o0Mo13478o, "getSource(...)");
                C10450n0 c10450n1 = new C10450n0(interfaceC6456p, interfaceC9222r0, c10439i, c10450n0, annotations, enumC9187cMo16238f, interfaceC9216o0Mo13478o);
                C10450n0.f41777z2.getClass();
                C6228u c6228u = (C6228u) interfaceC9535a;
                C7021w0 c7021w0M15217d = c6228u.m14050Z0() == null ? null : C7021w0.m15217d(c6228u.m14051a1());
                if (c7021w0M15217d == null) {
                    return null;
                }
                C10462u c10462u = c10439i2.f41830Q;
                C10462u c10462uMo14054d = c10462u != null ? c10462u.mo14054d(c7021w0M15217d) : null;
                List listMo16240h0 = c10439i2.mo16240h0();
                AbstractC6405j.m14277e(listMo16240h0, "getContextReceiverParameters(...)");
                ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(listMo16240h0, 10));
                Iterator it3 = listMo16240h0.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(((C10462u) it3.next()).mo14054d(c7021w0M15217d));
                }
                AbstractC10433f abstractC10433f = (AbstractC10433f) interfaceC9535a;
                List listMo13448p = abstractC10433f.mo13448p();
                List listMo16231Q = c10450n0.mo16231Q();
                AbstractC7022x abstractC7022x = c10450n0.f41827H;
                AbstractC6405j.m14275c(abstractC7022x);
                c10450n1.mo19716e1(null, c10462uMo14054d, arrayList5, listMo13448p, listMo16231Q, abstractC7022x, EnumC9237z.FINAL, abstractC10433f.f41707s);
                return c10450n1;
        }
    }

    public /* synthetic */ C3604m(int i11, Object obj, Object obj2, boolean z9) {
        this.f19484a = i11;
        this.f19485b = obj;
        this.f19486c = obj2;
    }
}
