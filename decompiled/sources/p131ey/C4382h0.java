package p131ey;

import as.C0770b;
import gs.AbstractC5156h;
import gs.C5155g;
import gt.AbstractC5163e;
import h50.InterfaceC5323a;
import ht.C5470a;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import ls.AbstractC6835b;
import ls.C6834a;
import ls.C6836c;
import ms.AbstractC7305b;
import mu.AbstractC7332o;
import p003a2.C0069z0;
import p154fs.AbstractC4874t;
import p154fs.C4872r;
import p154fs.C4873s;
import p154fs.InterfaceC4868n0;
import p199hs.AbstractC5467l;
import p199hs.C5459d;
import p199hs.C5466k;
import p199hs.EnumC5460e;
import p267ks.C6431d;
import p355os.AbstractC7994r;
import p355os.C7978e;
import p355os.C7983g0;
import p355os.C7985i;
import p355os.C7992p;
import p355os.InterfaceC7989m;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11929x;
import p545x9.AbstractC11941y;
import p566xx.AbstractC12151a;
import p619zr.C13177c;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4382h0 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public Object f21802H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f21803L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f21804e;

    /* JADX INFO: renamed from: f */
    public int f21805f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f21806s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4382h0(Object obj, Continuation continuation, int i11) {
        super(3, continuation);
        this.f21804e = i11;
        this.f21803L = obj;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f21804e) {
            case 0:
                C4382h0 c4382h0 = new C4382h0((AbstractC9534h) this.f21803L, (Continuation) obj3);
                c4382h0.f21802H = (InterfaceC4390k) obj;
                c4382h0.f21806s = obj2;
                return c4382h0.invokeSuspend(Unit.f28134a);
            case 1:
                C4382h0 c4382h1 = new C4382h0((C4872r) this.f21803L, (Continuation) obj3, 1);
                c4382h1.f21806s = (AbstractC5163e) obj;
                c4382h1.f21802H = obj2;
                return c4382h1.invokeSuspend(Unit.f28134a);
            case 2:
                C4382h0 c4382h2 = new C4382h0((C4872r) this.f21803L, (Continuation) obj3, 2);
                c4382h2.f21806s = (AbstractC5163e) obj;
                c4382h2.f21802H = (C6836c) obj2;
                return c4382h2.invokeSuspend(Unit.f28134a);
            case 3:
                C4382h0 c4382h3 = new C4382h0((C4872r) this.f21803L, (Continuation) obj3, 3);
                c4382h3.f21806s = (InterfaceC4868n0) obj;
                c4382h3.f21802H = (C6431d) obj2;
                return c4382h3.invokeSuspend(Unit.f28134a);
            case 4:
                C4382h0 c4382h4 = new C4382h0((C5155g) this.f21803L, (Continuation) obj3, 4);
                c4382h4.f21802H = (AbstractC5163e) obj;
                c4382h4.f21806s = (C6836c) obj2;
                return c4382h4.invokeSuspend(Unit.f28134a);
            case 5:
                C4382h0 c4382h5 = new C4382h0((C5466k) this.f21803L, (Continuation) obj3, 5);
                c4382h5.f21806s = (AbstractC5163e) obj;
                return c4382h5.invokeSuspend(Unit.f28134a);
            default:
                C4382h0 c4382h6 = new C4382h0((C13177c) this.f21803L, (Continuation) obj3, 6);
                c4382h6.f21802H = (AbstractC5163e) obj;
                c4382h6.f21806s = obj2;
                return c4382h6.invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x0324  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0100, code lost:
    
        if (r0 == r4) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r1v10, types: [fs.r] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10, types: [gt.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [gt.e] */
    /* JADX WARN: Type inference failed for: r2v13, types: [gt.e] */
    /* JADX WARN: Type inference failed for: r2v16, types: [ks.b] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19, types: [gt.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [gt.e] */
    /* JADX WARN: Type inference failed for: r2v31, types: [gt.e] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v5, types: [gt.e] */
    /* JADX WARN: Type inference failed for: r2v7, types: [ks.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC4390k interfaceC4390k;
        Object objInvoke;
        Object objMo12332a;
        C5470a c5470a;
        Charset charsetForName;
        Object objM12617b;
        AbstractC5163e abstractC5163e;
        Throwable th2;
        C5459d c5459d;
        AbstractC5163e abstractC5163e2;
        Object obj2;
        Object objM12624a;
        int i11 = this.f21804e;
        Object obj3 = Unit.f28134a;
        ?? r1 = this.f21803L;
        ?? M2297c = "call to 'resume' before 'invoke' with coroutine";
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f21805f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    interfaceC4390k = (InterfaceC4390k) this.f21802H;
                    Object obj4 = this.f21806s;
                    this.f21802H = interfaceC4390k;
                    this.f21805f = 1;
                    objInvoke = ((AbstractC9534h) r1).invoke(obj4, this);
                    if (objInvoke != enumC9174a) {
                    }
                    return enumC9174a;
                }
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj3;
                }
                InterfaceC4390k interfaceC4390k2 = (InterfaceC4390k) this.f21802H;
                AbstractC11267qe.m20542b(obj);
                interfaceC4390k = interfaceC4390k2;
                objInvoke = obj;
                this.f21802H = null;
                this.f21805f = 2;
                if (interfaceC4390k.mo2071h(objInvoke, this) != enumC9174a) {
                    return obj3;
                }
                return enumC9174a;
            case 1:
                C4872r c4872r = (C4872r) r1;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f21805f;
                try {
                    if (i13 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        M2297c = (AbstractC5163e) this.f21806s;
                        Object obj5 = this.f21802H;
                        ((C6431d) M2297c.f24158a).f28191f.m10773a(AbstractC4874t.f23283b, new C0069z0(13, c4872r));
                        this.f21806s = M2297c;
                        this.f21805f = 1;
                        if (M2297c.mo12621e(obj5, this) == enumC9174a2) {
                            obj3 = enumC9174a2;
                        } else {
                            obj3 = enumC9174a2;
                        }
                    } else {
                        if (i13 != 1) {
                            if (i13 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th3 = (Throwable) this.f21806s;
                            AbstractC11267qe.m20542b(obj);
                            throw th3;
                        }
                        M2297c = (AbstractC5163e) this.f21806s;
                        AbstractC11267qe.m20542b(obj);
                    }
                } catch (Throwable th4) {
                    Throwable thM15621b = AbstractC7305b.m15621b(th4);
                    M2297c = (C6431d) M2297c.f24158a;
                    InterfaceC5323a interfaceC5323a = AbstractC4874t.f23282a;
                    C4873s c4873s = new C4873s(M2297c);
                    this.f21806s = thM15621b;
                    this.f21805f = 2;
                    C4872r.m12338a(c4872r, thM15621b, c4873s, this);
                    if (obj3 != enumC9174a2) {
                        throw thM15621b;
                    }
                    obj3 = enumC9174a2;
                }
                return obj3;
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f21805f;
                try {
                    if (i14 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        M2297c = (AbstractC5163e) this.f21806s;
                        C6836c c6836c = (C6836c) this.f21802H;
                        this.f21806s = M2297c;
                        this.f21805f = 1;
                        if (M2297c.mo12621e(c6836c, this) == enumC9174a3) {
                            obj3 = enumC9174a3;
                        } else {
                            obj3 = enumC9174a3;
                        }
                    } else {
                        if (i14 != 1) {
                            if (i14 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th5 = (Throwable) this.f21806s;
                            AbstractC11267qe.m20542b(obj);
                            throw th5;
                        }
                        M2297c = (AbstractC5163e) this.f21806s;
                        AbstractC11267qe.m20542b(obj);
                    }
                } catch (Throwable th6) {
                    Throwable thM15621b2 = AbstractC7305b.m15621b(th6);
                    r1 = (C4872r) r1;
                    M2297c = ((C0770b) M2297c.f24158a).m2297c();
                    this.f21806s = thM15621b2;
                    this.f21805f = 2;
                    C4872r.m12338a(r1, thM15621b2, M2297c, this);
                    if (obj3 != enumC9174a3) {
                        throw thM15621b2;
                    }
                    obj3 = enumC9174a3;
                }
                return obj3;
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f21805f;
                if (i15 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC4868n0 interfaceC4868n0 = (InterfaceC4868n0) this.f21806s;
                    C6431d c6431d = (C6431d) this.f21802H;
                    this.f21806s = null;
                    this.f21805f = 1;
                    objMo12332a = interfaceC4868n0.mo12332a(c6431d, this);
                    if (objMo12332a == enumC9174a4) {
                        return enumC9174a4;
                    }
                } else {
                    if (i15 != 1) {
                        if (i15 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C0770b c0770b = (C0770b) this.f21806s;
                        AbstractC11267qe.m20542b(obj);
                        return c0770b;
                    }
                    AbstractC11267qe.m20542b(obj);
                    objMo12332a = obj;
                }
                C0770b c0770b2 = (C0770b) objMo12332a;
                AbstractC6835b abstractC6835bM2298e = c0770b2.m2298e();
                this.f21806s = c0770b2;
                this.f21805f = 2;
                return C4872r.m12339b((C4872r) r1, abstractC6835bM2298e, this) == enumC9174a4 ? enumC9174a4 : c0770b2;
            case 4:
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = this.f21805f;
                if (i16 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    AbstractC5163e abstractC5163e3 = (AbstractC5163e) this.f21802H;
                    C6836c c6836c2 = (C6836c) this.f21806s;
                    c5470a = c6836c2.f29773a;
                    Object obj6 = c6836c2.f29774b;
                    Object obj7 = abstractC5163e3.f24158a;
                    C7978e c7978eM21327a = AbstractC11941y.m21327a(((C0770b) obj7).m2298e());
                    if (c7978eM21327a == null) {
                        AbstractC5156h.f24137a.mo12798d("Response doesn't have \"Content-Type\" header, skipping ContentNegotiation plugin");
                        return obj3;
                    }
                    C0770b c0770b3 = (C0770b) obj7;
                    InterfaceC7989m interfaceC7989mMo2301a = c0770b3.m2297c().mo2301a();
                    Charset defaultCharset = AbstractC12151a.f46090a;
                    AbstractC6405j.m14278f(interfaceC7989mMo2301a, "<this>");
                    AbstractC6405j.m14278f(defaultCharset, "defaultCharset");
                    List list = AbstractC7994r.f33901a;
                    Iterator it = AbstractC7332o.m15754p0(AbstractC11929x.m21315a(interfaceC7989mMo2301a.mo10783n("Accept-Charset")), new C7992p()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str = ((C7985i) it.next()).f33888a;
                            if (AbstractC6405j.m14274b(str, "*")) {
                                charsetForName = defaultCharset;
                            } else if (Charset.isSupported(str)) {
                                charsetForName = Charset.forName(str);
                            }
                        } else {
                            charsetForName = null;
                        }
                    }
                    if (charsetForName != null) {
                        defaultCharset = charsetForName;
                    }
                    C7983g0 c7983g0Mo2302s = c0770b3.m2297c().mo2302s();
                    this.f21802H = abstractC5163e3;
                    this.f21806s = c5470a;
                    this.f21805f = 1;
                    objM12617b = ((C5155g) r1).m12617b(c7983g0Mo2302s, c5470a, obj6, c7978eM21327a, defaultCharset, this);
                    if (objM12617b != enumC9174a5) {
                        abstractC5163e = abstractC5163e3;
                    }
                    return enumC9174a5;
                }
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj3;
                }
                C5470a c5470a2 = (C5470a) this.f21806s;
                abstractC5163e = (AbstractC5163e) this.f21802H;
                AbstractC11267qe.m20542b(obj);
                c5470a = c5470a2;
                objM12617b = obj;
                if (objM12617b == null) {
                    return obj3;
                }
                C6836c c6836c3 = new C6836c(c5470a, objM12617b);
                this.f21802H = null;
                this.f21806s = null;
                this.f21805f = 2;
                if (abstractC5163e.mo12621e(c6836c3, this) != enumC9174a5) {
                    return obj3;
                }
                return enumC9174a5;
            case 5:
                C5466k c5466k = (C5466k) r1;
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                int i17 = this.f21805f;
                try {
                    if (i17 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        AbstractC5163e abstractC5163e4 = (AbstractC5163e) this.f21806s;
                        if (c5466k.f25196b == EnumC5460e.NONE || ((C0770b) abstractC5163e4.f24158a).getAttributes().m10774b(AbstractC5467l.f25200b)) {
                            return obj3;
                        }
                        this.f21806s = abstractC5163e4;
                        this.f21805f = 1;
                        Object objMo12620c = abstractC5163e4.mo12620c(this);
                        M2297c = abstractC5163e4;
                        break;
                    } else {
                        if (i17 != 1) {
                            if (i17 != 2) {
                                if (i17 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Throwable th7 = (Throwable) this.f21806s;
                                AbstractC11267qe.m20542b(obj);
                                throw th7;
                            }
                            c5459d = (C5459d) this.f21802H;
                            th2 = (Throwable) this.f21806s;
                            AbstractC11267qe.m20542b(obj);
                            this.f21806s = th2;
                            this.f21802H = null;
                            this.f21805f = 3;
                            if (c5459d.m13005b(this) != enumC9174a6) {
                                throw th2;
                            }
                            return enumC9174a6;
                        }
                        AbstractC5163e abstractC5163e5 = (AbstractC5163e) this.f21806s;
                        AbstractC11267qe.m20542b(obj);
                        M2297c = abstractC5163e5;
                    }
                    return obj3;
                } catch (Throwable th8) {
                    StringBuilder sb2 = new StringBuilder();
                    C5459d c5459d2 = (C5459d) ((C0770b) M2297c.f24158a).getAttributes().m10775c(AbstractC5467l.f25199a);
                    C5466k.m13013b(c5466k, sb2, ((C0770b) M2297c.f24158a).m2297c(), th8);
                    String string = sb2.toString();
                    AbstractC6405j.m14277e(string, "log.toString()");
                    this.f21806s = th8;
                    this.f21802H = c5459d2;
                    this.f21805f = 2;
                    if (c5459d2.m13007d(string, this) != enumC9174a6) {
                        th2 = th8;
                        c5459d = c5459d2;
                    }
                }
                break;
            default:
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                int i18 = this.f21805f;
                if (i18 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    abstractC5163e2 = (AbstractC5163e) this.f21802H;
                    obj2 = this.f21806s;
                    if (!(obj2 instanceof C0770b)) {
                        throw new IllegalStateException(("Error: HttpClientCall expected, but found " + obj2 + '(' + AbstractC6416u.f28156a.mo14287b(obj2.getClass()) + ").").toString());
                    }
                    C6834a c6834a = ((C13177c) r1).f48399H;
                    AbstractC6835b abstractC6835bM2298e2 = ((C0770b) obj2).m2298e();
                    this.f21802H = abstractC5163e2;
                    this.f21806s = obj2;
                    this.f21805f = 1;
                    objM12624a = c6834a.m12624a(obj3, abstractC6835bM2298e2, this);
                    if (objM12624a != enumC9174a7) {
                    }
                    return enumC9174a7;
                }
                if (i18 != 1) {
                    if (i18 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj3;
                }
                Object obj8 = this.f21806s;
                abstractC5163e2 = (AbstractC5163e) this.f21802H;
                AbstractC11267qe.m20542b(obj);
                obj2 = obj8;
                objM12624a = obj;
                AbstractC6835b response = (AbstractC6835b) objM12624a;
                C0770b c0770b4 = (C0770b) obj2;
                c0770b4.getClass();
                AbstractC6405j.m14278f(response, "response");
                c0770b4.f3740c = response;
                this.f21802H = null;
                this.f21806s = null;
                this.f21805f = 2;
                if (abstractC5163e2.mo12621e(obj2, this) != enumC9174a7) {
                    return obj3;
                }
                return enumC9174a7;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4382h0(Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.f21804e = 0;
        this.f21803L = (AbstractC9534h) function2;
    }
}
