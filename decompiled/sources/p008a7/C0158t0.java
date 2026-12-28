package p008a7;

import androidx.fragment.app.C0436e0;
import aq.C0726b0;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.C1832g6;
import cx.C3575a;
import cz.C3604m;
import gy.C5199a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mw.C7374b;
import mw.C7377e;
import mw.C7390r;
import nu.C7654d;
import p038bx.AbstractC1226e;
import p129ew.C4309b;
import p129ew.EnumC4307a;
import p201hw.C5480a;
import p202hx.C5495f;
import p202hx.C5500k;
import p202hx.C5502m;
import p225iw.C5873f;
import p225iw.C5877i;
import p225iw.C5879k;
import p225iw.C5882n;
import p225iw.C5885q;
import p225iw.C5886r;
import p225iw.C5887s;
import p225iw.C5888t;
import p225iw.C5889u;
import p225iw.C5890v;
import p251jx.C6208a;
import p251jx.C6216i;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p294lw.EnumC6972f;
import p295lx.AbstractC7022x;
import p328nw.C7667f;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p359ow.C8055d;
import p359ow.EnumC8053b;
import p360ox.InterfaceC8062d;
import p403qr.C8642l;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9216o0;
import p455t6.C9752e;
import p488uv.C10444k0;
import p488uv.C10455q;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p522w9.AbstractC11250pg;
import p522w9.AbstractC11382x1;
import p532wv.C11524b;
import p564xv.AbstractC12109d;
import p564xv.C12122o;
import p564xv.C12128u;
import p565xw.AbstractC12149p;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12523mc;
import p578y9.AbstractC12541nc;
import p606z6.AbstractC13065x;
import pw.C8339w;
import rw.C9243e;
import sv.InterfaceC9536b;

/* JADX INFO: renamed from: a7.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0158t0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f456a;

    /* JADX INFO: renamed from: b */
    public final Object f457b;

    /* JADX INFO: renamed from: c */
    public final Object f458c;

    public /* synthetic */ C0158t0(int i11, Object obj, Object obj2) {
        this.f456a = i11;
        this.f457b = obj;
        this.f458c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object extractNullability) {
        C8642l c8642lM17141n;
        String str;
        Class clsM22039a;
        C11524b c11524bM22064a;
        String str2;
        Class clsM22039a2;
        C11524b c11524bM22064a2;
        InterfaceC9203i interfaceC9203iMo13435f;
        C7377e c7377e;
        int i11 = 7;
        boolean z9 = true;
        boolean z11 = false;
        switch (this.f456a) {
            case 0:
                Throwable th2 = (Throwable) extractNullability;
                if (th2 instanceof C0128e0) {
                    ((AbstractC13065x) this.f457b).m22546d(((C0128e0) th2).f344a);
                }
                ((ListenableFuture) this.f458c).cancel(false);
                return Unit.f28134a;
            case 1:
                ((CompletableFuture) this.f457b).cancel(false);
                ((C5199a) this.f458c).cont = null;
                return Unit.f28134a;
            case 2:
                C5882n c5882n = (C5882n) this.f457b;
                C0726b0 c11 = (C0726b0) this.f458c;
                C10473f name = (C10473f) extractNullability;
                AbstractC6405j.m14278f(name, "name");
                C6449i c6449i = c5882n.f26448r;
                InterfaceC9196f thisDescriptor = c5882n.f26444n;
                if (((Set) c6449i.invoke()).contains(name)) {
                    C9752e c9752e = ((C5480a) c11.f3519b).f25231b;
                    C10469b c10469bM2945f = AbstractC1226e.m2945f(thisDescriptor);
                    AbstractC6405j.m14275c(c10469bM2945f);
                    C10469b c10469bM19756d = c10469bM2945f.m19756d(name);
                    c9752e.getClass();
                    C10470c c10470c = c10469bM19756d.f41880a;
                    String strM21692m = AbstractC12172v.m21692m(c10469bM19756d.f41881b.f41884a.f41887a, '.', '$');
                    if (!c10470c.f41884a.m19765c()) {
                        strM21692m = c10470c.f41884a.f41887a + '.' + strM21692m;
                    }
                    Class clsM22039a3 = AbstractC12523mc.m22039a(c9752e.f40115a, strM21692m);
                    C12122o c12122o = clsM22039a3 != null ? new C12122o(clsM22039a3) : null;
                    if (c12122o == null) {
                        return null;
                    }
                    C5877i c5877i = new C5877i(c11, thisDescriptor, c12122o, null);
                    ((C5480a) c11.f3519b).f25248s.getClass();
                    return c5877i;
                }
                if (!((Set) c5882n.f26449s.invoke()).contains(name)) {
                    C12128u c12128u = (C12128u) ((Map) c5882n.f26450t.invoke()).get(name);
                    if (c12128u == null) {
                        return null;
                    }
                    C5480a c5480a = (C5480a) c11.f3519b;
                    InterfaceC6456p interfaceC6456p = c5480a.f25230a;
                    C5879k c5879k = new C5879k(c5882n, 2);
                    C6452l c6452l = (C6452l) interfaceC6456p;
                    c6452l.getClass();
                    return C10455q.m19732R(c5480a.f25230a, c5882n.f26444n, name, new C6449i(c6452l, c5879k), AbstractC11382x1.m20650a(c11, c12128u), c5480a.f25239j.m20734b(c12128u));
                }
                C7654d c7654dM15775e = AbstractC7333p.m15775e();
                ((C3575a) ((C5480a) c11.f3519b).f25253x).getClass();
                AbstractC6405j.m14278f(thisDescriptor, "thisDescriptor");
                AbstractC6405j.m14278f(name, "name");
                AbstractC6405j.m14278f(c11, "c");
                C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
                int iMo15650e = c7654dM15773c.mo15650e();
                if (iMo15650e == 0) {
                    return null;
                }
                if (iMo15650e == 1) {
                    return (InterfaceC9196f) AbstractC7332o.m15749k0(c7654dM15773c);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + c7654dM15773c).toString());
            case 3:
                C10444k0 c10444k0 = (C10444k0) this.f457b;
                C5882n c5882n2 = (C5882n) this.f458c;
                C10473f accessorName = (C10473f) extractNullability;
                AbstractC6405j.m14278f(accessorName, "accessorName");
                return AbstractC6405j.m14274b(c10444k0.getName(), accessorName) ? AbstractC7333p.m15779i(c10444k0) : AbstractC7332o.m15744f0(c5882n2.m13470N(accessorName), c5882n2.m13471O(accessorName));
            case 4:
                C5890v c5890v = (C5890v) this.f457b;
                C0726b0 c0726b0 = (C0726b0) this.f458c;
                C5480a c5480a2 = (C5480a) c0726b0.f3519b;
                C5886r request = (C5886r) extractNullability;
                AbstractC6405j.m14278f(request, "request");
                C5885q c5885q = c5890v.f26468o;
                C10469b c10469b = new C10469b(c5885q.f41696f, request.f26462a);
                C12122o javaClass = request.f26463b;
                if (javaClass != null) {
                    C8055d c8055d = c5480a2.f25232c;
                    C9243e metadataVersion = c5890v.m13480w();
                    c8055d.getClass();
                    AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
                    C10470c c10470cM21550c = javaClass.m21550c();
                    c8642lM17141n = (c10470cM21550c == null || (str2 = c10470cM21550c.f41884a.f41887a) == null || (clsM22039a2 = AbstractC12523mc.m22039a((ClassLoader) c8055d.f34114a, str2)) == null || (c11524bM22064a2 = AbstractC12541nc.m22064a(clsM22039a2)) == null) ? null : new C8642l(29, c11524bM22064a2);
                } else {
                    c8642lM17141n = c5480a2.f25232c.m17141n(c10469b, c5890v.m13480w());
                }
                C11524b c11524b = c8642lM17141n != null ? (C11524b) c8642lM17141n.f36396b : null;
                C10469b c10469bM21542a = c11524b != null ? AbstractC12109d.m21542a(c11524b.f44556a) : null;
                if (c10469bM21542a != null && (c10469bM21542a.m19759g() || c10469bM21542a.f41882c)) {
                    return null;
                }
                Object c5887s = C5888t.f26465a;
                if (c11524b != null) {
                    if (((EnumC8053b) c11524b.f44557b.f5163c) == EnumC8053b.CLASS) {
                        C7667f c7667f = ((C5480a) c5890v.f26373b.f3519b).f25233d;
                        c7667f.getClass();
                        C5495f c5495fM16203g = c7667f.m16203g(c11524b);
                        InterfaceC9196f interfaceC9196fM13024a = c5495fM16203g == null ? null : c7667f.m16199c().f25300t.m13024a(AbstractC12109d.m21542a(c11524b.f44556a), c5495fM16203g);
                        if (interfaceC9196fM13024a != null) {
                            c5887s = new C5887s(interfaceC9196fM13024a);
                        }
                    } else {
                        c5887s = C5889u.f26466a;
                    }
                }
                if (c5887s instanceof C5887s) {
                    return ((C5887s) c5887s).f26464a;
                }
                if (c5887s instanceof C5889u) {
                    return null;
                }
                if (!(c5887s instanceof C5888t)) {
                    throw new C0436e0(7);
                }
                if (javaClass == null) {
                    C9752e c9752e2 = c5480a2.f25231b;
                    c9752e2.getClass();
                    C10470c c10470c2 = c10469b.f41880a;
                    String strM21692m2 = AbstractC12172v.m21692m(c10469b.f41881b.f41884a.f41887a, '.', '$');
                    if (!c10470c2.f41884a.m19765c()) {
                        strM21692m2 = c10470c2.f41884a.f41887a + '.' + strM21692m2;
                    }
                    Class clsM22039a4 = AbstractC12523mc.m22039a(c9752e2.f40115a, strM21692m2);
                    javaClass = clsM22039a4 != null ? new C12122o(clsM22039a4) : null;
                }
                if (EnumC6972f.BINARY != null) {
                    C10470c c10470cM21550c2 = javaClass != null ? javaClass.m21550c() : null;
                    if (c10470cM21550c2 == null || c10470cM21550c2.f41884a.m19765c() || !c10470cM21550c2.m19761b().equals(c5885q.f41696f)) {
                        return null;
                    }
                    C5877i c5877i2 = new C5877i(c0726b0, c5885q, javaClass, null);
                    c5480a2.f25248s.getClass();
                    return c5877i2;
                }
                StringBuilder sb2 = new StringBuilder("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                sb2.append(javaClass);
                sb2.append("\nClassId: ");
                sb2.append(c10469b);
                sb2.append("\nfindKotlinClass(JavaClass) = ");
                C8055d c8055d2 = c5480a2.f25232c;
                C9243e metadataVersion2 = c5890v.m13480w();
                AbstractC6405j.m14278f(c8055d2, "<this>");
                AbstractC6405j.m14278f(javaClass, "javaClass");
                AbstractC6405j.m14278f(metadataVersion2, "metadataVersion");
                C10470c c10470cM21550c3 = javaClass.m21550c();
                C8642l c8642l = (c10470cM21550c3 == null || (str = c10470cM21550c3.f41884a.f41887a) == null || (clsM22039a = AbstractC12523mc.m22039a((ClassLoader) c8055d2.f34114a, str)) == null || (c11524bM22064a = AbstractC12541nc.m22064a(clsM22039a)) == null) ? null : new C8642l(29, c11524bM22064a);
                sb2.append(c8642l != null ? (C11524b) c8642l.f36396b : null);
                sb2.append("\nfindKotlinClass(ClassId) = ");
                sb2.append(AbstractC11250pg.m20530a(c5480a2.f25232c, c10469b, c5890v.m13480w()));
                sb2.append('\n');
                throw new IllegalStateException(sb2.toString());
            case 5:
                C0726b0 c0726b1 = (C0726b0) this.f457b;
                C6216i c6216i = (C6216i) this.f458c;
                C5502m c5502m = c6216i.f27583X;
                C10473f name2 = (C10473f) extractNullability;
                AbstractC6405j.m14278f(name2, "name");
                C8339w c8339w = (C8339w) ((LinkedHashMap) c0726b1.f3519b).get(name2);
                if (c8339w != null) {
                    return C10455q.m19732R(((C5500k) c5502m.f25308a).f25281a, c6216i, name2, (C6449i) c0726b1.f3521d, new C6208a(((C5500k) c5502m.f25308a).f25281a, new C3604m(i11, c6216i, c8339w, z11)), InterfaceC9216o0.f38079L0);
                }
                return null;
            case 6:
                C1832g6 c1832g6 = (C1832g6) this.f457b;
                C0726b0 c0726b2 = (C0726b0) c1832g6.f7592d;
                C7374b c7374b = (C7374b) this.f458c;
                AbstractC6405j.m14278f(extractNullability, "$this$extractNullability");
                InterfaceC8062d interfaceC8062d = c7374b.f30975a;
                InterfaceC9536b interfaceC9536b = (InterfaceC9536b) extractNullability;
                if (interfaceC9536b instanceof C5873f) {
                    ((C5480a) c0726b2.f3519b).f25249t.getClass();
                    if (!((C5873f) interfaceC9536b).f26406g && ((EnumC4307a) c1832g6.f7593e) != EnumC4307a.TYPE_PARAMETER_BOUNDS) {
                        if (interfaceC8062d != null) {
                            C10473f c10473f = AbstractC8039i.f34015e;
                            interfaceC9203iMo13435f = ((AbstractC7022x) interfaceC8062d).mo15168i0().mo13435f();
                            if (interfaceC9203iMo13435f != null || AbstractC8039i.m17077r(interfaceC9203iMo13435f) == null) {
                                z9 = false;
                            } else {
                                ((C5480a) c0726b2.f3519b).f25246q.getClass();
                                Object objM11770c = C4309b.m11770c(interfaceC9536b, AbstractC8046p.f34081t);
                                if (objM11770c == null) {
                                    z9 = false;
                                } else {
                                    ArrayList arrayListM11769a = C4309b.m11769a(objM11770c, false);
                                    if (arrayListM11769a.isEmpty()) {
                                        z9 = false;
                                    } else {
                                        Iterator it = arrayListM11769a.iterator();
                                        while (it.hasNext()) {
                                            if (AbstractC6405j.m14274b((String) it.next(), "TYPE")) {
                                                ((C5480a) c0726b2.f3519b).f25249t.getClass();
                                            }
                                        }
                                        z9 = false;
                                    }
                                }
                            }
                        } else {
                            z9 = false;
                        }
                    }
                } else if (interfaceC8062d != null) {
                    C10473f c10473f2 = AbstractC8039i.f34015e;
                    interfaceC9203iMo13435f = ((AbstractC7022x) interfaceC8062d).mo15168i0().mo13435f();
                    if (interfaceC9203iMo13435f != null) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 7:
                C7390r c7390r = (C7390r) this.f457b;
                C7377e[] c7377eArr = (C7377e[]) this.f458c;
                int iIntValue = ((Number) extractNullability).intValue();
                if (c7390r == null || (c7377e = (C7377e) c7390r.f31010a.get(Integer.valueOf(iIntValue))) == null) {
                    return (iIntValue < 0 || iIntValue >= c7377eArr.length) ? C7377e.f30979e : c7377eArr[iIntValue];
                }
                return c7377e;
            default:
                InterfaceC9190d second = (InterfaceC9190d) extractNullability;
                AbstractC12149p abstractC12149p = (AbstractC12149p) this.f457b;
                InterfaceC9190d interfaceC9190d = (InterfaceC9190d) this.f458c;
                AbstractC6405j.m14278f(second, "second");
                abstractC12149p.mo11804d(interfaceC9190d, second);
                return Unit.f28134a;
        }
    }
}
